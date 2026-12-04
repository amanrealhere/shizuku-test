# Architecture overview

## Purpose

The app has three screenshot entry points but one screenshot implementation:

- the capture button on the main screen;
- the floating overlay button;
- the assistant timer.

All three call the same remote AIDL method, IScreenshotUserService.captureScreenshot(). The UserService delegates the operation to ScreenshotCaptureEngine, which owns the full capture pipeline.

## Components and ownership

| Component | Responsibility | Does not own |
|---|---|---|
| MainActivity | Main-screen lifecycle, user actions, permission requests, and capture-result presentation | Shizuku binding or PNG/XMP implementation |
| MainScreen.kt | Compose UI for the home, history, settings, and diagnostics screens | Android service lifecycle |
| MainScreenState.kt | Observable screen state and UI action contract | Binder connection state decisions |
| FloatingOverlayService | Foreground service, overlay window, assistant timer, and overlay-triggered capture | A separate Shizuku binding |
| ScreenshotUserServiceManager | One process-wide Shizuku UserService binding, connection state, listeners, reconnect behavior, and connection diagnostics | Screenshot encoding or file metadata |
| ScreenshotUserService | AIDL/Binder entry point in the Shizuku UserService process; report and storage operations | Main-screen UI |
| ScreenshotCaptureEngine | Complete screenshot capture, raw-buffer parsing, PNG encoding, XMP metadata, verification, and filename finalization | Activity or overlay presentation |
| ScreenshotNativeBridge | JNI declarations and native-library loading | Android UI or Shizuku connection lifecycle |
| screenshot_native_bridge.cpp | libpng encoding and Exiv2 XMP writing/verification | User interaction |
| CaptureReportStore | Durable report and diagnostic-event persistence | UI formatting |
| CaptureCategoryStore | App-private save-location/category preferences and path validation | Screenshot-file writing or report persistence |
| DiagnosticEventReader.kt | Converts stored diagnostic event JSON into readable UI models | Modifying the stored event file |

## Process boundaries

There are two relevant processes:

1. The app process. It contains MainActivity, FloatingOverlayService, the singleton connection manager, Compose UI, and the app-side package-label callback.
2. The Shizuku UserService process. Shizuku launches ScreenshotUserService using the configured service tag and process suffix. It performs operations that require the Shizuku-provided shell identity, including screencap, dumpsys, writing screenshot files, and native image processing.

The processes communicate through Android Binder. AIDL defines the callable interface. The app does not directly invoke Java methods inside the other process.

### Screenshot and report storage ownership

The Shizuku UserService performs the screenshot file write. ScreenshotCaptureEngine reads the raw screencap output into a direct in-memory buffer, but that buffer stays in the UserService process: the native PNG encoder writes the PNG to the destination path there, and the same process writes/verifies XMP metadata and finalizes the filename. The app process does not receive the image buffer and re-save the screenshot through ordinary Android storage APIs. Shizuku is therefore required for both screenshot capture and screenshot-file creation in the current implementation.

Capture reports, diagnostic events, history listing, and exports also use CaptureReportStore in the UserService during normal operation. ReportStorage provides an app-process fallback for those report/log operations when the UserService is unavailable or an operation fails. That fallback uses ordinary file APIs and requires All files access on Android 11+ (MANAGE_EXTERNAL_STORAGE). Diagnostic connection events also attempt this fallback while disconnected; if neither writer is available, they remain in a process-local pending queue for a later reconnection and are not durable across process death. Direct fallback use is surfaced with a toast and an APP_STORAGE_FALLBACK_USED event where the file can be written. This permission is not required for the normal Shizuku path and does not enable screenshot capture or screenshot writing by itself. A disconnected overlay can use it to persist a failed pre-capture report even though it cannot capture a screenshot.

### High-level request path

~~~text
Main-screen button ───────┐
Floating overlay button ─┼──> ScreenshotUserServiceManager
Assistant timer ─────────┘              |
                                       | shared UserService Binder
                                       v
                           IScreenshotUserService.captureScreenshot()
                                       |
                                       v
                            ScreenshotUserService
                                       |
                                       v
                            ScreenshotCaptureEngine
                                       |
                 ┌─────────────────────┼──────────────────────┐
                 v                     v                      v
              screencap             libpng                 Exiv2
                 |                     |                      |
                 └──────────────> final PNG <─────────────────┘
                                       |
                                       v
                             final filename + result
~~~

The package-label lookup is a callback in the opposite direction: the UserService discovers the foreground package/activity, then asks the app process to resolve the display label through its normal Android PackageManager.

## One connection owner

ScreenshotUserServiceManager is a process-wide singleton. It creates one Shizuku.UserServiceArgs and one ServiceConnection. Both the Activity and overlay register listeners with it.

The Activity does not unbind the service when it is destroyed. The overlay does not create a second binding. The manager retains the Binder reference while the app process is alive and publishes state transitions to listeners.

The configured daemon(false) ties the UserService lifetime to the client app process. The overlay's foreground service runs in the app process and is configured with android:stopWithTask="false", so removing the Activity task from Recents does not itself request that the overlay service stop. This improves continuity but is not a guarantee that Android will never kill the process.

See [Shizuku connection and process lifetime](shizuku-connection.md) for the detailed lifecycle and limitations. See [Save locations and filesystem layout](save-locations-and-storage-layout.md) for the distinction between category screenshot folders and the fixed report/diagnostic root.

## One capture owner

The Activity and overlay pass capture settings and a callback binder to captureScreenshot(). They do not call screencap, libpng, Exiv2, or a separate rename operation.

ScreenshotCaptureEngine serializes capture requests and owns:
1. capture validation and destination preparation;
2. foreground package/activity discovery;
3. screencap process execution;
4. raw header and RGBA payload validation;
5. in-memory buffer preparation;
6. libpng encoding through JNI;
7. display-label lookup through the app callback;
8. XMP metadata writing and read-back verification;
9. final filename reservation and rename;
10. structured diagnostic events and the returned result.

The AIDL-facing ScreenshotUserService delegates to the engine and remains responsible for the remote service interface and other report/storage calls.

## UI state is event-driven

The connection manager publishes a ConnectionSnapshot to listeners. The Activity maps it into MainScreenState; Compose redraws when that state changes.

The UI does not run a polling loop against Shizuku. The Activity performs a lifecycle refresh when it starts or resumes, and the manager responds to Shizuku binder events and Android ServiceConnection callbacks.

The in-app capture button is enabled only when the manager reports CONNECTED. The overlay remains usable as an overlay; if a screenshot is requested while disconnected, it reports the current connection error, shows a toast, records a failure report/diagnostic, and lets the manager reconnect independently.

## Persistence boundaries

- Screenshot report format: screenshot-capture-report, schema version 7.
- Diagnostic event format: screenshot-diagnostic-event, schema version 6, one JSON object per line.
- The diagnostics UI receives a separate JSON response envelope and interprets it with DiagnosticEventReader. Each event retains its original raw line for inspection, and separate AIDL methods read the exact active NDJSON file size and transfer its bytes in bounded chunks. The stored NDJSON records are not reformatted or rewritten for display.
- The active diagnostic NDJSON file has no size cap or automatic rotation. Successful appends remain in the active file.
- See [report-format-v7.md](report-format-v7.md), [report-lifecycle-and-recovery.md](report-lifecycle-and-recovery.md), and [diagnostics.md](diagnostics.md).
