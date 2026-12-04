# Screenshot capture pipeline

## Single entry point

Every screenshot source uses the same AIDL method:

- main-screen capture button;
- floating overlay button;
- assistant timer.

The app-side callers invoke IScreenshotUserService.captureScreenshot(...). ScreenshotUserService delegates to ScreenshotCaptureEngine. The engine is the only owner of the complete screenshot pipeline. The previous split between a raw capture Binder call and a separate rename/finalization Binder call has been removed.

The engine serializes capture requests so two requests do not run the full pipeline concurrently.

## Stage 1 — Validate the request and prepare the destination

The engine validates the capture settings, including PNG compression level (0 through 9), and prepares the destination directory. It creates a unique raw PNG path before starting the screenshot process so that a failed or interrupted operation has a known working file to clean up or report.

Capture identifiers, source information, timer values, category values, and timestamps are carried through the operation and report.

## Stage 2 — Identify the foreground application

The UserService runs a shell command through ProcessBuilder:

~~~sh
dumpsys activity activities | grep -E -m 2 'topResumedActivity=|mResumedActivity='
dumpsys window | grep -m 1 mCurrentFocus
~~~

The command is assembled as a shell pipeline. The parser prefers topResumedActivity, then mResumedActivity, then mCurrentFocus. It extracts the Android user marker and component value, for example:

~~~text
ActivityRecord{... u0 com.example/.app.exampleActivity t20}
~~~

From that component it obtains:
- package ID: com.example;
- activity class: com.example.app.exampleActivity (the relative activity form is expanded to a full class name).

The package ID is the stable identifier. The activity is the fully qualified activity class.

### Resolving the friendly app label

The UserService runs under Shizuku's identity and does not use the app's normal PackageManager. After it discovers the package ID, it calls the app-process callback IScreenshotAppBridge.getApplicationLabel(packageName).

The app process uses PackageManager.getApplicationInfo() and PackageManager.getApplicationLabel(). The manifest declares QUERY_ALL_PACKAGES for this cross-package lookup. If lookup fails, the package ID is used as a fallback and a diagnostic event records the failure.

The display label is kept separate from the package ID:
- package ID identifies the app;
- activity identifies the exact foreground activity;
- app label is the human-readable name used in metadata and the screenshot filename.

## Stage 3 — Capture raw display pixels with screencap

The engine starts Android's screencap utility without the -p option:

~~~sh
screencap
~~~

The process writes binary data to stdout. Standard error is redirected to a temporary diagnostic file so error text cannot corrupt the binary pixel stream.

### Relevant screencap options

The current AOSP parser accepts these relevant options:

| Option | Meaning |
|---|---|
| -h / --help | Print help |
| -a | Capture all active displays; when writing files, add an index suffix |
| -d display-id | Select one display |
| -p / --png | Encode PNG output |
| -j / --jpeg | Encode JPEG output |
| --hint-for-seamless | Use SurfaceFlinger's seamless-transition hint path |
| FILENAME | Optional output file; if omitted, write to stdout |

The AOSP usage string lists the common short options as screencap [-a] [-h] [-p] [-d display-id] [FILENAME]; the option parser also accepts -j and --jpeg. With no filename, screencap writes its result to stdout.

The app intentionally invokes screencap with no flags and no filename. This selects the default display and writes raw header + pixels to stdout. It does not use -p because the app needs the raw RGBA buffer so it can apply its own libpng compression setting and then write XMP metadata. It does not use -j because JPEG would discard the exact RGBA/alpha pipeline.

See the [AOSP screencap usage and option parser](https://android.googlesource.com/platform/frameworks/base/+/master/cmds/screencap/screencap.cpp).

The current Android screencap implementation writes a 16-byte header followed by pixel rows. The four 32-bit header values are:

| Offset | Value | Meaning |
|---:|---|---|
| 0 | width | Display width in pixels |
| 4 | height | Display height in pixels |
| 8 | pixel format | Android pixel-format value |
| 12 | dataspace | Display color-space/dataspace value |

The current app reads the full 16-byte header as little-endian integers. It accepts pixel format value 1, which is RGBA_8888, and expects four bytes per pixel.

The app validates the dimensions and expected payload size before allocating the raw buffer. It reads the exact pixel payload and checks that the screencap process completed successfully.

The current implementation assumes tightly packed RGBA rows. AOSP's screencap output path writes width × bytes-per-pixel bytes for each row. The app currently does not transform other pixel formats or interpret the dataspace value.

This is a deliberate current compatibility boundary: if a device returns a different pixel format, the app rejects the capture instead of guessing how to reinterpret the bytes.

References:
- [AOSP screencap source](https://android.googlesource.com/platform/frameworks/base/+/master/cmds/screencap/screencap.cpp)
- [Android PixelFormat](https://developer.android.com/reference/android/graphics/PixelFormat)

## Stage 4 — Build the in-memory raw buffer

The Java engine builds a direct ByteBuffer containing the same 16-byte header followed by the RGBA pixel payload.

A direct buffer is memory that JNI can access without first copying it into a separate Java byte array. The engine passes this buffer to the native encoder.

The old file-based raw-RGBA encoder was unused and has been removed. The active implementation is the in-memory direct-buffer method.

## Stage 5 — Encode PNG with libpng

ScreenshotNativeBridge calls the native implementation in screenshot_native_bridge.cpp. The encoder validates the header and buffer capacity again before writing the image.

The native code writes:
- 8 bits per channel;
- PNG_COLOR_TYPE_RGBA;
- non-interlaced PNG;
- the selected zlib/libpng compression level;
- PNG_FILTER_NONE.

The native function checks the PNG signature after closing the output file. A success result includes the image dimensions and compression level.

The encoder writes directly to the screenshot path from inside the Shizuku UserService process. The direct RGBA buffer is not returned to the app process for a second storage write. The same UserService process then performs XMP metadata writing/verification and final filename handling. All files access is not part of this screenshot-file write path.

See [Native image processing](native-image-processing.md) for the exact libpng calls and dependency versions.

## Stage 6 — Write and verify XMP metadata

After PNG encoding, the engine resolves the app label through the callback and asks Exiv2 to write XMP metadata into the PNG.

The metadata includes the app label, package ID, full activity class, capture date/time, and a combined package/activity value.

Exiv2 reopens the image and verifies the written values. A metadata verification failure does not automatically discard the PNG. The engine preserves the screenshot and reports a finalization warning.

## Stage 7 — Finalize the filename

The final filename is based on the capture timestamp and the sanitized friendly app label:

~~~text
Screenshot_yyyyMMdd_HHmmss_SSS_AppLabel.png
~~~

If a file with that name already exists, a numeric suffix is added:

~~~text
Screenshot_yyyyMMdd_HHmmss_SSS_AppLabel_1.png
~~~

The engine reserves a unique target name, writes/verifies metadata on the source PNG, then renames the source file to the reserved final name. If metadata verification fails but the rename succeeds, the image is retained and the result reports a warning. If the rename fails, the temporary target reservation is removed and the source file remains available as the capture path.

## Result values

The capture result is a structured text response returned through AIDL. Important fields include:

| Field | Meaning |
|---|---|
| CAPTURE_RAW_PATH | Working/raw PNG path before final filename creation |
| CAPTURE_PATH | Path to the screenshot that should be treated as the result |
| SCREENSHOT_NAME | Final screenshot filename |
| PACKAGE_NAME | Foreground package ID |
| ACTIVITY_NAME | Full foreground activity class |
| APP_LABEL | Human-readable app label |
| PACKAGE_ACTIVITY | Package ID plus full activity class |
| CAPTURE_FINALIZATION_STATUS | COMPLETE or WARNING |
| XMP_VERIFICATION_STATUS | Whether the metadata read-back check succeeded |
| SCREENSHOT_SIZE_BYTES | Final file size when available |

If finalization fails, the engine can return the raw capture path rather than claiming that a final file exists.

## Failure handling

The engine distinguishes failures in foreground lookup, screencap execution, raw-buffer validation, PNG encoding, metadata writing, and final filename creation. It records stage-specific diagnostic events.

An XMP warning is not the same as a PNG encoding failure:
- PNG encoding failure means a valid output image was not produced.
- XMP verification failure means the PNG may be valid but metadata could not be confirmed.
- Filename finalization failure means the source image may still exist even though the desired final name was not created.

The caller stores the report and displays the result. The overlay and main screen do not implement separate versions of these stages.
