# Documentation-to-code verification audit — main

## Scope and baseline

This audit compares docs/ with source, manifest, Gradle configuration, AIDL contracts, native build, and GitHub Actions workflows on the default main branch.

- Repository: amanrealhere/shizuku-test
- Source branch inspected: main only
- Source baseline: ef775a98706268342d413d9bdb9ff6f2f355732e
- Audit date: 2026-12-04
- No other branch was used as an implementation source or comparison baseline.

The documentation changes for this audit are committed directly to main. The source baseline identifies the implementation reviewed before the documentation-only changes.

## Repository and documentation size

At the source baseline, the recursive tree contained 77 entries: 56 tracked files and 21 directories. docs/ contained 19 Markdown files totaling 154,721 bytes (151.1 KiB).

That is a substantial documentation set for a compact Android app: much more than a minimal README or a few notes. The handbook additions expand it into a developer and operations reference.

The previous audit's inventory (11 docs / 94,108 bytes / 69 tree entries) was stale relative to this main snapshot and has been replaced.

## Existing documents audited

All 19 Markdown documents present at the source baseline were read:

1. README.md
2. architecture.md
3. build-and-dependencies.md
4. data-and-privacy-boundaries.md
5. diagnostics.md
6. floating-overlay-and-assistant-timer.md
7. implementation-audit-main.md
8. native-image-processing.md
9. permissions-and-platform-integration.md
10. release-and-ci.md
11. report-format-v7.md
12. report-lifecycle-and-recovery.md
13. save-locations-and-storage-layout.md
14. screenshot-pipeline.md
15. shizuku-connection.md
16. source-layout.md
17. storage-fallback-and-diagnostics.md
18. testing-checklist.md
19. ui-and-settings.md

## Source areas inspected

The audit inspected app/build.gradle, root Gradle settings, AndroidManifest.xml, both AIDL interfaces, MainActivity, Compose UI/state, ScreenshotUserServiceManager, ScreenshotUserService, ScreenshotCaptureEngine, ScreenshotNativeBridge, CaptureReportStore, ReportStorage, CaptureCategoryStore, FloatingOverlayService, FloatingAssistantMenu, DiagnosticEventReader, screenshot_native_bridge.cpp, CMakeLists.txt, build.yml, attach-build-log.yml, and the recursive main tree.

## Confirmed implementation facts

### App and device profile

- Namespace/application ID: com.aman.shizukutest.
- compileSdk 36, targetSdk 35, minSdk 24.
- versionCode/versionName 5/5.
- Java/Kotlin 17.
- Native ABI filter arm64-v8a.
- Owner-supplied target: Android tablet, Android 14, Samsung One UI 6.1. This device profile is a project requirement, not inferred from source.

### Process and connection ownership

- MainActivity hosts the Compose UI and implements MainScreenActions.
- MainScreenStateHolder owns observable UI state, not Shizuku binding.
- ScreenshotUserServiceManager is the process-wide binding owner.
- UserServiceArgs use tag ScreenshotUserService, process suffix screenshot, version 2, daemon(false).
- Bind timeout is 15 seconds; reconnect delay is 750 ms.
- The pending connection-diagnostic queue is process-local and capped at 256.
- FloatingOverlayService is an app-process foreground service and does not own a separate Shizuku binding.
- Overlay capture uses a single-thread executor; ScreenshotCaptureEngine.capture is synchronized.
- Main, overlay, and assistant timer call the same AIDL captureScreenshot operation.

### Screenshot and native pipeline

- ScreenshotCaptureEngine invokes screencap without -p.
- It reads a 16-byte little-endian header and accepts pixel-format value 1 (RGBA_8888).
- The raw frame is passed in a direct ByteBuffer.
- Native code encodes 8-bit RGBA PNG through libpng using the selected compression level and PNG_FILTER_NONE.
- Exiv2 writes and verifies five flat CustomMetadata properties: AppName, PackageName, ActivityName, CaptureDateTime, PackageActivity.
- Screenshot PNG, XMP, and final filename are written/finalized in the Shizuku UserService process.
- The app process does not receive and re-save screenshot bytes.
- XMP verification warning is distinct from PNG encoding failure and can preserve the PNG.

### Reports and diagnostics

- Capture reports use screenshot-capture-report schema 7.
- Diagnostic event records use screenshot-diagnostic-event schema 6.
- The Diagnostics response envelope uses schema 1.
- Individual report and pending journal files are limited to 2 MiB.
- Completed reports use Android AtomicFile with file-descriptor sync.
- UserService creates pending capture journals before capture; valid unresolved journals can recover as INTERRUPTED during UserService store initialization.
- .diagnostics-paused is the authoritative persisted diagnostic logging marker.
- Pause writes DIAGNOSTIC_LOGGING_PAUSED as the final transition event. Resume writes DIAGNOSTIC_LOGGING_RESUMED before removing the marker.
- Pausing suppresses ordinary diagnostic appends but does not stop screenshot capture or report saving.
- Active diagnostic NDJSON has no application size cap or automatic rotation.
- Pending connection diagnostics remain capped at 256 and are process-local.
- Raw event cards use original __rawLine. Raw-file view reads active UTF-8 contents.
- Raw Binder reads are bounded to 48 KiB per chunk and assembled in app-process memory.
- Recent-event callers request 150 records; the store clamps limits to 1–500.

### Storage and categories

- Shared report/diagnostic root: /storage/emulated/0/Pictures/Screenshot Test.
- Screenshot categories affect screenshot destination only. Reports, diagnostics, and exports remain under the shared root.
- Category definitions are app-private SharedPreferences data.
- At most 30 user-created categories; names up to 48 characters; duplicates are case-insensitive rejects.
- Folder picker resolves supported local external-storage DocumentsProvider IDs to filesystem paths; screenshot writing does not use a retained SAF URI.
- ReportStorage tries UserService first and gates app-process direct fallback on Environment.isExternalStorageManager().
- All files access is not a screenshot fallback.

### Build and CI

- Build uses Java 17, Gradle 8.13, Android platform 36, NDK 27.2.12479018, CMake 3.22.1, native API 24, and arm64-v8a.
- Native dependencies: zlib 1.3.1, libpng 1.6.50, Expat 2.7.1, Exiv2 0.28.9.
- App uses Android Gradle Plugin 8.13.2 and Kotlin Android/Compose 2.3.21.
- Actions workflow is manual and separates Build APK, Publish latest GitHub Release, and Trigger build log upload.

## Documentation additions

The existing handbook already covered most implementation subsystems. This audit adds dedicated documentation for:
- personal project scope and target tablet;
- main-only development and Actions workflow;
- app lifecycle, process boundaries, and concurrency;
- troubleshooting by symptom;
- diagnostic event catalog;
- Android 14 / One UI 6.1 device validation;
- cross-component code-change and maintenance rules;
- owner-defined test-build signing inputs and artifact lifecycle.

The test-signing document records that the owner intentionally uses the two public key/certificate URLs for personal development test builds only. The owner plans a separate proper local final build. No workflow or signing behavior was changed.

## CI evidence

Successful Actions run:
- Run ID: 47284147833
- Branch: main
- Built commit: 708a6bdd247ce43fc76d2a4617a17dfd8861cef2
- Overall conclusion: success
- Build APK job: success
- Publish latest GitHub Release job: success
- Trigger build log upload job: success
- Release tag: screenshot-708a6bd
- APK: Screenshot-2026-12-04-708a6bd.apk

The release also contains the checksum and release-build.log. This proves the result for that exact commit and run, not physical-device behavior.

## Remaining validation boundaries

Physical tablet validation is still needed for Shizuku authorization/reconnect on One UI 6.1, Android 14 foreground-service behavior, actual screencap format/dimensions, XMP interoperability, custom folder write access, overlay rotation/placement, timer restoration, and large diagnostic-file handling.

The main tree has no app/src/test or app/src/androidTest test suite. The manual checklist is a plan, not automated test evidence.

## Maintenance findings

1. The diagnostic NDJSON file is intentionally unbounded, but the raw UI viewer assembles it into one in-memory String. Export All Logs is preferable for very large histories.
2. The app has broad Android permissions for its current personal-use functions; this audit records their actual purpose rather than assuming general distribution.
3. MainActivity and ScreenshotUserServiceManager both surface fallback outcomes in their respective flows. Check both when changing fallback messaging.
4. The repository contains a logs directory and a checked-in crash-log file; its contents were not part of this documentation-to-code review.
5. CI success and physical-device validation remain separate evidence categories.

## Change scope

This is a documentation-only audit. It does not change application behavior, permissions, Gradle versions, native dependencies, the build workflow, or the test signing inputs.


## Resulting documentation inventory

After the handbook additions and index updates on main, docs/ contains 27 Markdown files. The repository tree contains 85 entries: 64 tracked files and 21 directories. The documentation inventory was measured from the main tree after the additions; the 19-file / 154,721-byte figures above describe the source baseline before the eight new guides were added.
