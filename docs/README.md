# Screenshot App — Engineering Documentation

This folder is the maintained engineering reference for the Android application. Start here, then follow the document that matches the part of the app you are changing.

## Architecture and lifecycle

- [Main-screen UI and preferences](ui-and-settings.md) — destinations, state model, settings, History, and Diagnostics UI.
- [Floating overlay and assistant timer](floating-overlay-and-assistant-timer.md) — gestures, foreground-service lifecycle, menu, timer persistence, and disconnected behavior.
- [Save locations and filesystem layout](save-locations-and-storage-layout.md) — category rules, folder picker, screenshot destinations, and shared storage paths.
- [Android permissions and platform integration](permissions-and-platform-integration.md) — manifest permissions, Shizuku authorization, package visibility, and platform limitations.

- [Architecture overview](architecture.md) — components, process boundaries, Binder/AIDL calls, and ownership.
- [Shizuku connection and process lifetime](shizuku-connection.md) — how the shared UserService connection works, what keeps it alive, and what Android can still terminate.
- [Source layout and naming](source-layout.md) — where responsibilities live and the naming conventions used in the codebase.

## Screenshot and native image processing

- [Screenshot capture pipeline](screenshot-pipeline.md) — foreground-app detection, screencap, the raw header, RGBA buffer, PNG output, metadata, and filename finalization.
- [Native image processing](native-image-processing.md) — libpng, Exiv2, XMP fields, native JNI bridge, and exact build dependencies.

## Data, diagnostics, and development

- [Data and privacy boundaries](data-and-privacy-boundaries.md) — screenshot metadata, report/log contents, local storage, exports, and repository security considerations.

- [Capture report lifecycle and recovery](report-lifecycle-and-recovery.md) — pending capture journal, AtomicFile writes, interrupted recovery, History reads, and exports.
- [Build, signing, and release workflow](release-and-ci.md) — Actions dispatch inputs, native build, signing, publishing, log attachment, and security findings.
- [Main-branch implementation audit](implementation-audit-main.md) — documentation-to-source verification and findings for the audited main commit.

- [Diagnostic events](diagnostics.md) — NDJSON format/schema, Shizuku-first storage, all-files fallback rules, raw-file inspection, and the UI reader.
- [Storage fallback policy](storage-fallback-and-diagnostics.md) — detailed ownership, permission gates, failure matrix, and implementation guide.
- [Build and native dependencies](build-and-dependencies.md) — SDK, NDK, Gradle, CMake, dependency versions, and GitHub Actions.
- [Manual verification checklist](testing-checklist.md) — repeatable checks for connection, capture, overlay, timer, metadata, and failure handling.
- [Screenshot report format v7](report-format-v7.md) — persisted capture-report structure, canonical facts, derived values, and compatibility policy.

## Architectural invariants

1. ScreenshotUserServiceManager is the sole owner of the app process's Shizuku UserService binding.
2. The Activity and overlay observe the manager; they do not independently bind or unbind the UserService.
3. The main-screen capture action is enabled only while the UserService Binder is connected.
4. The floating overlay is not disabled by Shizuku connection state. A screenshot request made while disconnected fails immediately with a clear error; the overlay remains available for unrelated future features.
5. Every screenshot source calls the same AIDL captureScreenshot() method.
6. ScreenshotCaptureEngine owns the complete screenshot pipeline.
7. The native bridge is responsible for RGBA-to-PNG encoding and XMP metadata operations; Java owns orchestration and result handling.
8. Diagnostic event files remain newline-delimited JSON. UI interpretation must not rewrite the stored event records.
9. Screenshot reports remain schema version 7; diagnostic events remain schema version 6. These are separate schemas.
10. Screenshot capture and screenshot-file writing both run in the Shizuku UserService; the app process does not re-save screenshot buffers.
11. All files access is optional and is used only by the app-process fallback for report/history/diagnostic/export storage when the UserService operation is unavailable or fails; it never enables screenshot capture or screenshot-file writing.
12. If neither Shizuku nor MANAGE_EXTERNAL_STORAGE is available, the app must show a toast and must not claim that a diagnostic/report write succeeded.
13. Diagnostic NDJSON appends are not size-capped or automatically rotated; successful appends remain in the active file.
14. App version remains 5 unless a release/version change is explicitly requested.

## Documentation maintenance

The documentation set is an engineering reference, not proof that every listed manual test has passed. The main-branch audit records source-verified behavior separately from device-only checks and open security/policy findings.


When changing a component, update its owning document and the source-layout or architecture overview if responsibilities or process boundaries change. Record actual implementation behavior separately from Android platform guarantees. Do not describe a build or device test as successful unless the corresponding result has been observed.
