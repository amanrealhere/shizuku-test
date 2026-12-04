# Native image processing: libpng, zlib, Exiv2, and JNI

## Native bridge

The Java wrapper is ScreenshotNativeBridge.java. It loads the native shared library named screenshot_native_bridge and declares JNI methods.

The C++ implementation is app/src/main/cpp/screenshot_native_bridge.cpp. It contains two active responsibilities:

1. encode the direct RGBA buffer into PNG using libpng;
2. write and verify custom XMP metadata in the PNG using Exiv2.

The Java ScreenshotCaptureEngine owns the operation order and error handling. The C++ layer performs the native image-format operations.

## libpng and zlib: RGBA to PNG

The live encoder is nativeEncodeRawRgbaBufferToPng(). The old file-based nativeEncodeRawRgbaToPng() implementation was removed because the application uses the in-memory direct-buffer path.

### Input contract

The direct buffer contains:
- 16-byte screencap header;
- width and height;
- pixel-format value;
- dataspace value;
- tightly packed RGBA_8888 pixel bytes.

The encoder checks:
- non-null direct buffer;
- sufficient buffer capacity;
- compression level from 0 through 9;
- non-zero, bounded dimensions;
- pixel-format value 1;
- exact expected buffer length: 16 + width × height × 4.

The current encoder ignores the dataspace word after reading the header. It treats the payload as RGBA bytes.

### Exact libpng configuration

The active C++ code uses these operations:

~~~cpp
png_init_io(png, out);
png_set_compression_level(png, compressionLevel);
png_set_filter(png, PNG_FILTER_TYPE_BASE, PNG_FILTER_NONE);
png_set_IHDR(
    png, info,
    width, height,
    8,
    PNG_COLOR_TYPE_RGBA,
    PNG_INTERLACE_NONE,
    PNG_COMPRESSION_TYPE_BASE,
    PNG_FILTER_TYPE_BASE
);
png_write_info(png, info);

for (uint32_t y = 0; y < height; ++y) {
    png_write_row(png, pixels + (size_t) y * width * 4U);
}

png_write_end(png, info);
~~~

Interpretation:

- 8 bits per channel means each RGBA channel is one byte.
- PNG_COLOR_TYPE_RGBA means red, green, blue, and alpha channels.
- PNG_INTERLACE_NONE means the image is not Adam7-interlaced.
- png_set_compression_level() passes the app's selected compression level to libpng/zlib.
- PNG_FILTER_NONE disables PNG row filters. It is a speed/size trade-off, not a color or quality setting.

The app's default compression level is 1. The setting is stored in app preferences and clamped to the valid libpng range 0–9.

A higher compression level generally spends more CPU time to reduce output size; it does not change the source pixel colors. Level 0 minimizes compression effort. Level 1 is the current default.

After writing, the encoder closes the output and checks the PNG signature. A failed native operation removes the incomplete output file.

Official reference:
- [libpng manual](https://github.com/pnggroup/libpng/blob/libpng16/libpng-manual.txt)
- [libpng API reference](https://www.libpng.org/pub/png/libpng-manual.txt)

## Exiv2: XMP metadata in PNG

The same native bridge uses Exiv2. The current CMake configuration enables Exiv2 XMP support and PNG image support.

The metadata writer uses the Exiv2 C++ API directly. It does not spawn the Exiv2 command-line executable, so there are no Exiv2 CLI flags in the app's capture path.

The metadata writer:
1. opens the PNG through Exiv2 ImageFactory;
2. reads existing metadata;
3. copies the existing XmpData so unrelated XMP properties are preserved;
4. updates the app's custom properties;
5. writes metadata;
6. reopens the PNG;
7. reads metadata again;
8. verifies each expected property/value.

### Namespace

The application registers this namespace URI:

~~~text
https://amanrealhere.github.io/ns/1.0/
~~~

with the XMP prefix:

~~~text
CustomMetadata
~~~

### Properties

The current writer stores these properties:

| XMP property | Value |
|---|---|
| Xmp.CustomMetadata.AppName | Human-readable app label returned by the app-process PackageManager callback |
| Xmp.CustomMetadata.PackageName | Foreground package ID, for example com.example |
| Xmp.CustomMetadata.ActivityName | Fully qualified foreground activity class |
| Xmp.CustomMetadata.CaptureDateTime | Capture date/time in ISO-8601 form |
| Xmp.CustomMetadata.PackageActivity | Package ID + slash + full activity class |

The first four properties are the existing flat custom XMP fields. PackageActivity is an additive field that stores the combined package/activity value.

The native implementation uses the Exiv2 API sequence below (simplified to omit JNI string conversion and error handling):

~~~cpp
Exiv2::XmpProperties::registerNs(
    "https://amanrealhere.github.io/ns/1.0/", "CustomMetadata");

auto image = Exiv2::ImageFactory::open(imagePath);
image->readMetadata();

Exiv2::XmpData xmp = image->xmpData();
xmp["Xmp.CustomMetadata.AppName"] = app;
xmp["Xmp.CustomMetadata.PackageName"] = packageId;
xmp["Xmp.CustomMetadata.ActivityName"] = activity;
xmp["Xmp.CustomMetadata.CaptureDateTime"] = captureTime;
xmp["Xmp.CustomMetadata.PackageActivity"] = packageId + "/" + activity;

image->setXmpData(xmp);
image->writeMetadata();

// The app then reopens the PNG and verifies each property.
~~~

The app also has a separate native XMP self-test method. It registers the prefix aman, writes Xmp.aman.Qorvex to a test image, reopens the image, and checks the stored value. This test property is not part of normal screenshot metadata.

### About the remembered “Fields” group

The repository's current C++ implementation and the inspected earlier metadata-bridge revisions use flat properties under the CustomMetadata namespace. They do not define a literal nested XMP structure named Fields.

A metadata viewer may visually group custom properties under a generic “Fields” heading, but that UI grouping is not the same as an XMP path such as Xmp.CustomMetadata.Fields.PackageName. The code should not invent a nested Fields structure unless a specific downstream reader or export contract requires that exact path.

### Friendly app label and filename suffix

The UserService discovers the package ID and activity through dumpsys. It then calls the app process through IScreenshotAppBridge to resolve the label with PackageManager.getApplicationLabel().

The original unsanitized label is written to XMP. A filename-safe version of that label is used as the screenshot filename suffix. If the callback fails, the package ID is used as a fallback and a diagnostic event records the lookup failure.

The manifest declares QUERY_ALL_PACKAGES. This is relevant to Android package visibility and may be subject to distribution-store policy review.

Official references:
- [Exiv2 documentation](https://exiv2.org/doc/)
- [Exiv2 project](https://github.com/Exiv2/exiv2)
- [Android package visibility](https://developer.android.com/training/package-visibility)
- [PackageManager.getApplicationLabel](https://developer.android.com/reference/android/content/pm/PackageManager#getApplicationLabel(android.content.pm.ApplicationInfo))

## Build linkage

CMake builds one shared JNI library, screenshot_native_bridge, and links it against Exiv2::exiv2lib and PNG::PNG.

The build uses static zlib, libpng, and Expat libraries from the workflow's Android dependency prefix. Expat is used by Exiv2's XMP/XML support.

See [Build and native dependencies](build-and-dependencies.md) for exact pinned versions and workflow details.
