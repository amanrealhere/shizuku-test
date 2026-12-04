# Code-change and maintenance guide

## Owning source files

| Change | Primary implementation | Owning documentation |
|---|---|---|
| Main UI/state | MainActivity.java, MainScreen.kt, MainScreenState.kt | ui-and-settings.md |
| Overlay and timer | FloatingOverlayService.java, FloatingAssistantMenu.kt | floating-overlay-and-assistant-timer.md |
| Shizuku connection | ScreenshotUserServiceManager.java | shizuku-connection.md |
| Remote service | ScreenshotUserService.java | architecture.md and AIDL |
| Screenshot pipeline | ScreenshotCaptureEngine.java | screenshot-pipeline.md |
| Native PNG/XMP | ScreenshotNativeBridge.java, screenshot_native_bridge.cpp | native-image-processing.md |
| Reports and diagnostics | CaptureReportStore.java | report-lifecycle-and-recovery.md, diagnostics.md |
| App-process fallback | ReportStorage.java | storage-fallback-and-diagnostics.md |
| Categories | CaptureCategoryStore.java | save-locations-and-storage-layout.md |
| Diagnostic UI parsing | DiagnosticEventReader.kt | diagnostics.md, diagnostic-event-catalog.md |
| Permissions | AndroidManifest.xml | permissions-and-platform-integration.md |
| Native build | CMakeLists.txt, build.yml | build-and-dependencies.md |

## Cross-process changes

For any app/UserService change:
1. identify app-side callers;
2. inspect the AIDL signature and transaction ID;
3. inspect the UserService implementation;
4. identify the true operation owner;
5. determine whether fallback is permitted;
6. update both interface sides and every caller;
7. update relevant docs;
8. build the exact main commit.

AIDL methods have explicit transaction IDs. Never renumber an existing method; assign a new unused ID.

## Storage ownership

Screenshot PNG, XMP, and final screenshot naming belong only to the Shizuku UserService pipeline. Reports, diagnostics, history reads, raw diagnostic reads, and exports are Shizuku-first and may use ReportStorage's All files access fallback. The native self-test uses an app-private file.

Do not introduce SAF, document-tree, MediaStore, or ContentResolver as an alternate writer without an explicit architecture change and documentation update.

## Schema discipline

Capture reports use schema 7. Diagnostic events use schema 6. The Diagnostics response envelope uses schema 1. These are independent versions.

Update writers, readers, exports, examples, and docs together when a persisted contract changes. Do not persist temporary UI-only fields. New event names and optional details do not automatically require a schema bump.

## Native discipline

Keep Java JNI declarations and C++ symbols synchronized. Keep screenshot_native_bridge consistent in Java, CMake, APK verification, and docs. Preserve safe buffer arithmetic and the 16-byte screencap header contract. Update dependency pins and cache inputs when CMake/native versions change.

## Diagnostic discipline

Preserve one JSON object per NDJSON line and the original raw line for inspection. Keep .diagnostics-paused authoritative. Keep the in-memory connection queue capped at 256. Do not add a file-size cap or automatic rotation unless explicitly requested. Diagnostic failures must not prevent a valid screenshot. Never put secrets or screen contents in diagnostic details.

## Version and review checklist

The Android app version is 5; the UserService version is 2. They are not interchangeable.

- [ ] Confirm main is checked out.
- [ ] Read the owning code and every caller.
- [ ] Check AIDL signatures/IDs.
- [ ] Check storage ownership and fallback policy.
- [ ] Check diagnostic pause behavior when touching event writes.
- [ ] Check report/event schema compatibility.
- [ ] Update docs and cross-links.
- [ ] Review the full diff.
- [ ] Build the exact main commit when code changes.
- [ ] Separate source verification, CI verification, and device testing in the final report.
