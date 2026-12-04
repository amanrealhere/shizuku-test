# Troubleshooting guide

Start with the exact UI message and the first relevant diagnostic event. Change one variable at a time.

## Capture button is disabled

Owner: ScreenshotUserServiceManager / Shizuku.

1. Open System / Diagnostics and inspect UserService status.
2. Start Shizuku if its Binder is unavailable.
3. Authorize Screenshot inside Shizuku if permission is missing.
4. Wait for CONNECTED, then retry.

Useful events: USER_SERVICE_BIND_BLOCKED, USER_SERVICE_BIND_REQUESTED, USER_SERVICE_BIND_FAILED, USER_SERVICE_BIND_TIMEOUT, USER_SERVICE_BIND_SUCCEEDED.

All files access does not enable screenshot capture.

## Overlay is visible but screenshot fails

Overlay visibility and Shizuku connection are independent. A disconnected overlay request fails immediately, records or queues OVERLAY_CAPTURE_BLOCKED, may save a failed report if storage permits, and asks the shared manager to reconnect.

All files access can help persist reports/diagnostics. It cannot run screencap or write the screenshot.

## Shizuku bind timeout

The manager waits 15 seconds for onServiceConnected. USER_SERVICE_BIND_TIMEOUT means that callback did not arrive in time; it does not identify the underlying cause by itself.

Check Shizuku server state, app authorization, whether Shizuku restarted, and the full event details. A new process must establish a new Binder connection after process death.

## Foreground app label is wrong or missing

The UserService discovers package/activity identity. It asks the app process through IScreenshotAppBridge to resolve the friendly label with PackageManager. If that callback fails, the package ID is used as fallback.

Inspect CAPTURE_APP_LABEL_LOOKUP_FAILED or CAPTURE_APP_LABEL_UNAVAILABLE. Package ID and activity name are the stable identifiers.

## Screencap fails

Inspect CAPTURE_FOREGROUND_LOOKUP_INCOMPLETE, CAPTURE_SCREENCAP_STARTED, CAPTURE_SCREENCAP_HEADER_READ, and CAPTURE_SCREENCAP_FAILED.

The current parser expects a 16-byte little-endian header, pixel-format value 1 (RGBA_8888), and four bytes per pixel. It rejects unsupported formats rather than guessing a conversion. Record the actual tablet build and event details before changing the parser.

## PNG encoding fails

Inspect CAPTURE_PNG_ENCODING_FAILED and the native result. The encoder checks direct-buffer capacity, dimensions, compression level 0–9, RGBA format, and exact header-plus-payload size.

The APK must contain lib/arm64-v8a/libscreenshot_native_bridge.so. The native metadata self-test checks the packaged bridge and a test XMP property; it does not test the complete Shizuku capture pipeline.

## PNG exists but metadata or filename is unexpected

Separate:
- PNG encoding failure;
- XMP write/read-back warning;
- final filename rename failure.

An XMP warning can leave a usable PNG. A filename failure can leave the raw source path. Inspect CAPTURE_RAW_PATH, CAPTURE_PATH, CAPTURE_FINALIZATION_STATUS, and XMP_VERIFICATION_STATUS before deleting anything.

The current XMP fields are flat CustomMetadata properties, not a nested Fields object.

## Report or diagnostic storage fails

Normal storage is Shizuku-first. ReportStorage may use app-process direct file access for report, diagnostic, history, raw-file, and export operations only when All files access is granted.

If the fallback cannot be used, the app must show a failure rather than claiming persistence. There is no SAF, MediaStore, or document-picker writer fallback. Screenshot creation remains Shizuku-only.

## Diagnostic logging appears stopped

Check the Diagnostics switch. When paused, .diagnostics-paused exists and ordinary events are suppressed. DIAGNOSTIC_LOGGING_PAUSED is the final pause transition event; DIAGNOSTIC_LOGGING_RESUMED is written before the marker is removed on resume.

Pausing does not stop screenshots or capture-report saving and does not delete history. If the setting cannot be read or changed, Shizuku or permitted All files access is required.

## Diagnostic file is large

The active NDJSON file intentionally has no size cap or automatic rotation. The raw viewer assembles the file into one app-process String, so very large files can be expensive to display or copy. Use Export All Logs for large histories.

## Category folder is rejected or not writable

Category validation checks the path string, not whether the UserService identity can actually write to it. Confirm it is absolute, does not contain a path component equal to .., is not the filesystem root, and is writable by the Shizuku service identity.

The folder picker resolves supported local external-storage DocumentsProvider IDs to paths; it is not the screenshot writer. Reports and diagnostics stay under the fixed Screenshot Test root.

## Timer does not restore

Timer restoration checks elapsed-realtime against wall-clock delta. A difference greater than 60 seconds invalidates saved state. Duration must be 1–999 seconds. A pending timer capture is in-memory and is not guaranteed across force stop or process death.

## CI build fails

Inspect the exact run's head SHA and first failing step. Java compile failures usually indicate a missing method/import/signature or a mismatch between call sites and declarations. Native failures require checking the pinned dependencies, ANDROID_DEPS_PREFIX, NDK, and CMake configuration. Publish failure is distinct from a successful Gradle build.

After fixing source, push to main and trigger a new run against main. A previous successful run validates only the commit it built.

## Preserve when reporting a problem

Record the main commit SHA, workflow run ID if relevant, Android/One UI version, Shizuku state, exact UI message, relevant event name/raw line, All files access state, diagnostic pause state, and raw/final screenshot path.
