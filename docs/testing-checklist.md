# Manual verification checklist

This checklist is intended for a real Android device with Shizuku installed. Source inspection cannot prove that Android permissions, OEM behavior, the native encoder, or file metadata work on a particular device.

## 1. Shizuku connection lifecycle

- [ ] Start Shizuku using the supported setup for the device.
- [ ] Open Screenshot.
- [ ] Confirm the home screen initially shows a checking/connecting state.
- [ ] Confirm a connecting toast appears when a real UserService bind attempt starts.
- [ ] Grant Screenshot permission in Shizuku if prompted.
- [ ] Confirm the home screen changes to Connected without requiring manual refresh.
- [ ] Confirm the connected toast appears.
- [ ] If practical, simulate a bind that never delivers a connection callback; after 15 seconds confirm the manager enters FAILED, displays a timeout toast, and records USER_SERVICE_BIND_TIMEOUT.
- [ ] Confirm the in-app capture button is disabled before connection and enabled only after connection.
- [ ] Confirm the diagnostics screen contains bind-request and bind-success events.
- [ ] Confirm the full failure reason is shown if Shizuku is stopped or permission is missing.

## 2. Process lifetime and Recents behavior

- [ ] Enable the floating overlay and confirm its foreground notification is present.
- [ ] Open the app and wait until the screenshot service is connected.
- [ ] Remove the Activity task from Recents without force-stopping the app.
- [ ] Confirm the overlay and foreground notification remain.
- [ ] Trigger a screenshot from the overlay.
- [ ] Confirm it reuses the existing connection rather than showing a new bind attempt.
- [ ] Reopen the app and confirm the home screen immediately reflects the manager's current state.
- [ ] Separately test the Android active-apps Stop action or force stop. Confirm the app does not claim that the old Binder survived; on the next process start it must establish a new connection.

The expected behavior is process-lifetime reuse, not an immortal connection. Android may terminate the process, and Shizuku can restart independently.

## 3. Disconnected overlay behavior

- [ ] Stop Shizuku while the overlay is visible.
- [ ] Confirm the home screen state changes through the connection listener.
- [ ] Confirm the overlay itself remains visible and is not disabled.
- [ ] Tap the overlay capture action.
- [ ] Confirm a toast explains why capture cannot proceed.
- [ ] Confirm a failed capture report is saved when storage permits.
- [ ] Confirm an OVERLAY_CAPTURE_BLOCKED diagnostic event is queued or persisted.
- [ ] Confirm the manager attempts reconnection when Shizuku becomes available again.
- [ ] Confirm a later overlay capture works after the manager reports Connected.

## 4. Main-screen capture

- [ ] Capture from the main-screen button.
- [ ] Confirm the capture uses the same AIDL captureScreenshot() operation.
- [ ] Confirm a PNG file is created.
- [ ] Confirm the final filename uses the human-readable foreground app label.
- [ ] Confirm the report records the final path and finalization status.
- [ ] Confirm there is no separate rename/finalization request from MainActivity.

## 5. Floating overlay and assistant timer

- [ ] Capture using the floating overlay button.
- [ ] Capture using the assistant timer.
- [ ] Confirm both use the same screenshot engine and produce the same metadata fields.
- [ ] Confirm the overlay is restored after the capture operation.
- [ ] Confirm capture requests do not create concurrent engine executions; the engine serializes them.

## 6. Foreground package and activity metadata

- [ ] Capture while a normal third-party app is foregrounded.
- [ ] Inspect the event CAPTURE_FOREGROUND_RESOLVED.
- [ ] Confirm package ID is correct.
- [ ] Confirm activity name is fully qualified.
- [ ] Confirm the friendly app label is resolved by the app-process PackageManager callback.
- [ ] Capture while the foreground app has an unusual/alias activity and verify the resolved component.
- [ ] Test a package-label lookup failure if practical; confirm package ID fallback and a diagnostic event.

## 7. Raw screencap and PNG encoding

- [ ] Confirm the capture engine starts screencap without -p.
- [ ] Confirm the 16-byte header is read.
- [ ] Confirm width, height, and pixel format are recorded.
- [ ] Confirm the current implementation accepts RGBA_8888 format value 1.
- [ ] Confirm an unsupported pixel format fails clearly rather than being treated as RGBA.
- [ ] Test compression levels 0, 1, and 9.
- [ ] Confirm the default remains level 1.
- [ ] Confirm output PNGs open correctly and have the expected dimensions.

## 8. XMP metadata and filename finalization

- [ ] Inspect the final PNG with an Exiv2-capable desktop tool.
- [ ] Confirm Xmp.CustomMetadata.AppName.
- [ ] Confirm Xmp.CustomMetadata.PackageName.
- [ ] Confirm Xmp.CustomMetadata.ActivityName.
- [ ] Confirm Xmp.CustomMetadata.CaptureDateTime.
- [ ] Confirm Xmp.CustomMetadata.PackageActivity.
- [ ] Confirm the app label is used in the final filename.
- [ ] Capture repeatedly within the same millisecond/name collision scenario if practical; confirm a numeric suffix is added rather than overwriting an existing screenshot.
- [ ] Confirm an XMP verification warning preserves the PNG and reports WARNING rather than falsely claiming metadata success.
- [ ] Confirm a filename rename failure does not cause the engine to report a nonexistent final path.

## 9. Diagnostic reader

- [ ] Open Diagnostics after several connection and capture events.
- [ ] Confirm events appear as readable cards with severity, category, time, title, and explanation.
- [ ] Confirm connection failures include their detailed error text.
- [ ] Confirm capture events identify the failing stage.
- [ ] Confirm the raw JSON copy action still returns the event data.
- [ ] Confirm Export All Logs still contains the stored NDJSON history.
- [ ] Confirm merely viewing diagnostics does not rewrite the stored event files.

## 10. User-controlled diagnostic logging

- [ ] Confirm diagnostic logging is enabled by default on a fresh install.
- [ ] Pause diagnostic logging from the Diagnostics screen.
- [ ] Confirm DIAGNOSTIC_LOGGING_PAUSED is the final new line in diagnostic-events.ndjson.
- [ ] Trigger main-screen, overlay, connection, and capture operations while paused; confirm no additional diagnostic event lines are appended.
- [ ] Confirm screenshot capture and capture-report saving continue to work while diagnostic logging is paused.
- [ ] Force-stop and reopen the app; confirm the paused state remains.
- [ ] Resume diagnostic logging; confirm DIAGNOSTIC_LOGGING_RESUMED is the first new event and normal events resume afterward.
- [ ] Confirm existing diagnostic history is preserved when pausing and resuming.
- [ ] Repeat the pause/resume operation with Shizuku unavailable and All files access granted.
- [ ] With both Shizuku and All files access unavailable, confirm the switch reverts and an error is shown rather than claiming that logging was paused.

## 11. Storage fallback and raw diagnostic inspection

- [ ] With Shizuku connected, trigger a diagnostic event and confirm it is written by the UserService without an all-files fallback toast.
- [ ] Stop Shizuku while All files access is granted.
- [ ] Trigger an operation that records a diagnostic event; confirm an APP_STORAGE_FALLBACK_USED event and the requested event are appended to diagnostic-events.ndjson.
- [ ] Confirm a toast explicitly says all-files access was used instead of Shizuku.
- [ ] Save a failed capture report with Shizuku unavailable; confirm the report is written by the app-process fallback and the fallback toast appears.
- [ ] Refresh report history, refresh diagnostics, and export logs while Shizuku is unavailable; confirm the all-files fallback is used and each operation shows its toast.
- [ ] Open a diagnostic card's raw event line; confirm it displays one JSON object and Copy raw line copies that object.
- [ ] Open the raw NDJSON file viewer; confirm it displays the active file contents as newline-delimited JSON and Copy full file copies the full contents.
- [ ] Revoke All files access while Shizuku is unavailable; repeat a diagnostic/report operation and confirm an error toast appears, no false success is shown, and no SAF/MediaStore picker or fallback is attempted.
- [ ] Confirm screenshot capture still fails without Shizuku even when All files access is granted. Confirm no app-process screenshot, PNG, or XMP fallback occurs.
- [ ] Restore Shizuku and confirm pending in-memory connection diagnostics are flushed after reconnection.
- [ ] Append diagnostic events until diagnostic-events.ndjson exceeds 5 MiB; confirm no size-triggered rotation or refusal occurs and the same active file continues growing.
- [ ] Confirm historical diagnostic-events-*.ndjson archives from earlier versions remain readable.

## 12. Save locations and categories

- [ ] Confirm Default resolves to /storage/emulated/0/Pictures/Screenshot Test.
- [ ] Create a category with a unique name and a local absolute path.
- [ ] Confirm names longer than 48 characters and duplicate names are rejected.
- [ ] Confirm more than 30 user-created categories cannot be added.
- [ ] Select the category and capture; confirm the screenshot is written to that folder.
- [ ] Confirm the capture report and diagnostic NDJSON remain under the shared default root, not inside the selected category.
- [ ] Browse to a local folder through the document-tree picker and confirm it resolves to a filesystem path.
- [ ] Choose an unsupported provider location and confirm the app rejects it rather than treating the URI as a writable screenshot destination.
- [ ] Delete a category and confirm existing screenshot files are not moved or deleted.
- [ ] Change the active category after starting a timer; confirm that timer still uses the category snapshot taken when it was started.

## 13. Overlay gestures and timer lifecycle

- [ ] Drag the floating button and confirm it clamps to display bounds and snaps to the nearest horizontal edge.
- [ ] Confirm its position is restored after service recreation when the preference remains enabled.
- [ ] Single-tap the button and confirm it captures.
- [ ] Double-tap within the 250 ms recognition window and confirm it opens/closes the assistant menu rather than starting a screenshot.
- [ ] Start a timer using a preset and a custom duration; confirm custom values outside 1–999 are rejected.
- [ ] Close the assistant menu while a timer is running; confirm the timer continues.
- [ ] Cancel the timer and confirm its persisted timer fields are cleared.
- [ ] Recreate the overlay service in the same boot and confirm a valid timer is restored.
- [ ] Change wall-clock time or simulate a reboot and confirm stale timer state is discarded when the wall-clock/elapsed-time consistency check fails.
- [ ] Let a timer expire during another capture and confirm the timer capture is queued until the current capture finishes.
- [ ] Force-stop the app with a timer pending and confirm no guarantee of a queued capture after process death is assumed.

## 14. Android permission combinations

- [ ] Deny overlay permission and confirm the overlay service does not add a floating window.
- [ ] Grant overlay permission and confirm the overlay can be enabled.
- [ ] Deny notification permission on Android 13+ and confirm the service behavior/notification visibility matches the platform version.
- [ ] Grant Shizuku authorization while All files access is denied; confirm normal screenshot capture and UserService storage still work.
- [ ] Stop Shizuku while All files access is granted; confirm report/diagnostic fallback works but screenshot capture does not.
- [ ] Review the package-label callback for a package visibility failure and confirm package ID fallback is reported.

## 15. Build and release verification

- [ ] Run the requested GitHub Actions build against the intended main commit.
- [ ] Confirm the Build APK job succeeded.
- [ ] Confirm the publish job succeeded.
- [ ] Confirm the release tag points to the intended commit.
- [ ] Confirm the release contains the expected APK and checksum.
- [ ] Install the APK and repeat the device checks above.

Do not mark the build, release, or device checks complete based only on a source commit.
