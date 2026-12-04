# Android 14 / One UI 6.1 tablet validation

## Target

This checklist is tailored to the owner's stated tablet target: Android 14 with Samsung One UI 6.1. Exact model, build fingerprint, resolution, density, and ABI must be recorded from the actual device.

Unchecked items are not completed tests.

## Before testing

- [ ] Record model, build number, security patch, display resolution/density, and ABI.
- [ ] Record installed APK filename, app version, and source commit SHA.
- [ ] Confirm arm64-v8a support.
- [ ] Start Shizuku and authorize Screenshot.
- [ ] Record All files access, overlay access, and notification permission states.

## Android 14 and One UI behavior

- [ ] Deny overlay access and confirm no floating window appears.
- [ ] Grant overlay access and confirm the floating control appears.
- [ ] Confirm foreground notification and status text reflect connection state.
- [ ] Test with POST_NOTIFICATIONS granted.
- [ ] If possible, test with notification permission denied and record actual One UI behavior.
- [ ] Confirm special-use foreground-service start succeeds.
- [ ] Remove Activity from Recents and confirm overlay continues while process remains alive.
- [ ] Separately test system Stop / force-stop and confirm the old Binder is not assumed to survive.

## Capture and native pipeline

- [ ] Capture from main screen, overlay, and assistant timer.
- [ ] Confirm the three entry points use the same pipeline.
- [ ] Confirm output PNG opens and dimensions match the captured display.
- [ ] Verify foreground app label, package ID, and activity.
- [ ] Verify final filename uniqueness.
- [ ] Inspect XMP properties with an external metadata reader.
- [ ] Record actual screencap pixel-format value and confirm RGBA_8888 value 1.

## Tablet-specific observations

- [ ] Check overlay position after rotation and display-size changes.
- [ ] Check assistant menu fit in portrait and landscape.
- [ ] Drag overlay to each screen edge and confirm it remains in bounds.
- [ ] Record screencap dimensions in each display mode.
- [ ] Test a secure/protected app screen and record whether capture is blocked or blank.
- [ ] Observe behavior under memory/thermal pressure with large direct RGBA buffers.

These are questions to test on the actual tablet, not claims about all One UI devices.

## Storage and diagnostics

- [ ] Capture to Default and a custom category.
- [ ] Confirm reports and diagnostics stay under the fixed Screenshot Test root.
- [ ] Stop Shizuku with All files access granted; confirm report/log fallback and toast.
- [ ] Confirm screenshot capture still fails without Shizuku.
- [ ] Revoke All files access while Shizuku is unavailable; confirm no false-success message.
- [ ] Pause diagnostics; confirm DIAGNOSTIC_LOGGING_PAUSED is the final new line.
- [ ] Capture while paused; confirm screenshot and capture report still work.
- [ ] Restart app while paused; confirm state persists.
- [ ] Resume; confirm DIAGNOSTIC_LOGGING_RESUMED precedes ordinary events.
- [ ] Confirm report schema 7 and diagnostic event schema 6.
- [ ] Export reports and logs and inspect the resulting files.

## Test record

Record date/time, device model/build, installed APK, app version, main commit SHA, Actions run URL, pass/fail/not-tested state, capture IDs, and diagnostic event names. CI success is not a substitute for this device checklist.
