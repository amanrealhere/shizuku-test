# App lifecycle, process boundaries, and concurrency

## Two relevant processes

The normal Android app process contains MainActivity, Compose UI/state, FloatingOverlayService, FloatingAssistantMenu, ScreenshotUserServiceManager, ReportStorage fallback, and the PackageManager callback for app labels.

Shizuku launches ScreenshotUserService in a separate process. That process owns the AIDL entry point, ScreenshotCaptureEngine, raw screencap, direct RGBA buffer, native PNG/XMP work, screenshot-file creation, and the normal CaptureReportStore.

The app communicates with the UserService through Binder/AIDL. It does not directly call methods in the remote process.

## Connection ownership

ScreenshotUserServiceManager is a process-wide singleton and the sole normal owner of the Shizuku UserService binding.

| Setting | Current value |
|---|---|
| Component | com.aman.shizukutest/.ScreenshotUserService |
| Tag | ScreenshotUserService |
| Process suffix | screenshot |
| UserService version | 2 |
| daemon | false |
| Bind timeout | 15 seconds |
| Reconnect delay | 750 ms |
| Pending connection-diagnostic queue | 256 entries |

The Activity and overlay register listeners. Neither creates its own binding or unbinds the shared UserService when its own component is destroyed. The UserService version is separate from APK version 5.

## Activity and overlay lifetime

MainActivity obtains the singleton early in onCreate, registers its listener, and warms the connection. UI state is a projection of manager snapshots.

FloatingOverlayService is a foreground service inside the app process, not a separate process. It observes the same manager. stopWithTask=false and START_STICKY improve continuity when the Activity task is removed, but Android can still terminate the process. Force stop, reboot, Shizuku restart, crashes, and OEM controls can interrupt it.

## Serialization and worker threads

- FloatingOverlayService uses a single-thread capture executor.
- ScreenshotCaptureEngine.capture is synchronized and serializes the actual capture pipeline.
- ScreenshotUserServiceManager uses a single-thread executor for connection diagnostic persistence.
- MainActivity performs longer operations away from the UI thread and posts UI updates through its main Handler.

These are separate execution paths; do not assume every report read, diagnostic read, export, and UI update is globally serialized.

## Assistant timer clock model

The timer uses SystemClock.elapsedRealtime() for start/end and stores wall-clock start as a reboot-consistency check. A wall-clock/elapsed-time delta difference greater than 60 seconds causes saved timer state to be discarded. Duration is limited to 1–999 seconds, and the countdown refresh interval is at most 250 ms.

The selected category is snapshotted when the timer starts. If a timer expires during another capture, its pending request is held in memory and starts after the current capture. It is not a durable job across process death.

## Pending diagnostic queue

The manager's pending connection-diagnostic queue is process-local and capped at 256. It can be flushed after reconnection, but it is lost on process death. Pausing diagnostic logging clears pending work and resets the diagnostic executor.

This queue is distinct from diagnostic-events.ndjson, which has no application-imposed size cap or automatic rotation.

## Capture journal versus completed report

The UserService creates a pending capture journal before screenshot work. The completed schema 7 report is saved after the service result returns to the app-side caller. On later UserService initialization, valid pending records without completed reports can be recovered as INTERRUPTED.

The journal is not the image and does not guarantee recovery if its own write fails.

## Invariants

1. Only ScreenshotUserServiceManager owns the normal Shizuku binding.
2. The UserService owns screenshot capture and screenshot-file writing.
3. ScreenshotCaptureEngine serializes the capture pipeline.
4. Pending timer and pending diagnostic work are in-memory, not durable job queues.
5. Foreground-service state does not override Android process management.
6. Diagnostic pause suppresses diagnostic appends, not screenshots or capture reports.

Related: [Architecture](architecture.md), [Shizuku connection](shizuku-connection.md), [Overlay and timer](floating-overlay-and-assistant-timer.md), [Report recovery](report-lifecycle-and-recovery.md).
