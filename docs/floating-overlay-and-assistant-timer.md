# Floating overlay and assistant timer

## Components

The floating control is implemented by `FloatingOverlayService.java`. Its assistant menu is a short-lived Compose window implemented by `FloatingAssistantMenu.kt`.

The overlay service runs in the app process. It is not the Shizuku UserService and it does not create its own Shizuku binding. It observes the process-wide `ScreenshotUserServiceManager`.

The manifest declares the overlay service as non-exported, `stopWithTask=false`, and `foregroundServiceType=specialUse`. The service enters foreground state with a persistent low-importance notification and returns `START_STICKY` while the overlay is enabled and allowed.

## Starting and stopping

The overlay preference defaults to enabled. MainActivity starts the service when the preference is enabled and Android overlay permission is granted. The service checks the preference again when started or recreated.

If overlay permission is missing, the service updates its notification, removes the floating control, and stops. If the user turns the feature off, MainActivity sends the explicit stop action. That action cancels the timer, dismisses the menu, removes the overlay, removes the foreground notification, and stops the service.

The service's sticky restart behavior is conditional: on recreation it honors the saved enabled switch and checks overlay permission before adding the control. It is not a guarantee that Android will keep the process alive indefinitely.

## Floating button interaction

The floating button is a 48 dp window. On Android 8.0 and later it uses `TYPE_APPLICATION_OVERLAY`; older supported versions use `TYPE_PHONE`.

The button can be dragged. Its position is clamped to the display bounds. When released after a drag, it animates horizontally to the nearest screen edge and saves its x/y coordinates in the `floating_overlay` preferences.

Tap behavior is intentionally delayed to distinguish a single tap from a double tap:

- A single tap triggers a screenshot.
- A double tap opens or closes the assistant menu.
- Dragging moves the button and does not trigger a screenshot.

The double-tap recognition window is 250 ms. A pending single tap is cancelled when the second tap arrives.

Before a normal overlay capture, the service snapshots the active category ID/name/path, animates and hides the floating button, then starts the capture shortly afterward. It restores the overlay after the capture flow.

## Assistant menu

The menu is a separate Compose window attached through WindowManager. It has three screens:

- **Screenshot** — shows the current save location, Capture screenshot, and either the active timer/cancel action or Set timer.
- **Save location** — allows selecting Default or one of the saved categories.
- **Timer** — offers 3, 5, 10, and 15 second presets, plus a numeric custom duration.

Custom timer values are restricted to 1–999 seconds. The menu itself does not own the timer lifecycle; timer state lives in FloatingOverlayService. Closing the menu does not cancel an active timer.

Selecting a category changes the shared active category preference. The service displays a short confirmation toast.

## Timer state and persistence

The timer uses `SystemClock.elapsedRealtime()` for its start and end values. This is monotonic time within the current boot and is not affected by ordinary wall-clock changes.

The service stores:

- `assistant_timer_start_elapsed`;
- `assistant_timer_end_elapsed`;
- `assistant_timer_duration_seconds`;
- `assistant_timer_wall_start`;
- the selected category ID, name, and path snapshot.

The wall-clock start is stored alongside elapsed-realtime values so the service can detect whether the saved timer appears to belong to the current boot. On restoration it compares wall-clock elapsed time with elapsed-realtime elapsed time; a difference greater than 60 seconds causes the timer state to be discarded. The duration must also be within 1–999 seconds.

The service updates the displayed remaining seconds and schedules the next update at intervals of at most 250 ms. When the deadline is reached, it clears the persisted timer fields and initiates a timer capture.

The timer captures to the category snapshot taken when the timer was started. Changing the active category after starting the timer does not redirect that already scheduled capture.

If a screenshot is already in progress when the timer expires, the timer capture is queued in memory and begins after the current capture finishes. The pending timer request is not a durable job across process death.

## Capture behavior

Overlay button captures use source `Floating Overlay`. Timer captures use source `Assistant Timer` and include configured duration and elapsed-before-capture values in the request/report.

Both use the same `IScreenshotUserService.captureScreenshot(...)` Binder operation as the main-screen capture. The overlay does not implement a second screencap, PNG encoder, XMP writer, or final filename implementation.

The overlay capture executor is single-threaded. ScreenshotCaptureEngine also serializes capture execution.

## Disconnected Shizuku behavior

The floating control remains available when the UserService is disconnected. This is deliberate: overlay availability is separate from screenshot availability.

If a screenshot is requested without a live UserService Binder:

1. the capture request fails immediately rather than waiting for a future reconnection;
2. the service updates the foreground notification and shows user feedback;
3. it records or queues a blocked-capture diagnostic event;
4. it attempts to save a failed capture report through ReportStorage if the report fallback is permitted;
5. it asks the shared manager to reconnect.

All files access may allow the failed report/diagnostic to be persisted, but it cannot perform the screenshot itself.

## Process-lifetime limitations

Removing the Activity from Recents is not equivalent to force-stopping the app. The foreground overlay service can continue running in the same app process, and the shared UserService binding can continue while that process remains alive.

However:

- the foreground service is not a separate process;
- Android can still terminate the app process;
- Shizuku can stop or restart independently;
- force stop, reboot, permission revocation, crashes, and OEM background restrictions can interrupt the service;
- a pending timer capture or in-memory queue is not guaranteed to survive process death.

The implementation provides lifecycle handling and reconnection behavior, not an immortal background process.
