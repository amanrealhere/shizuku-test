# Screenshot App — Engineering Documentation

This directory is the maintained engineering handbook for the Android Screenshot App. It describes the implementation on the default main branch and separates source-verified behavior from device-only validation.

## Project scope and working process

- [Project scope and device profile](project-scope-and-device-profile.md) — personal-use intent, target tablet, Android 14, One UI 6.1, and build-versus-device configuration.
- [Development workflow — main branch](development-workflow-main.md) — main-only source of truth, Termux/Git/GitHub CLI workflow, Actions dispatch, and run verification.
- [Code-change and maintenance guide](code-change-maintenance-guide.md) — file ownership, cross-process changes, AIDL IDs, schemas, native changes, and review rules.
- [Android 14 / One UI 6.1 device validation](android14-oneui61-device-validation.md) — target-device manual checklist.

## Architecture and lifecycle

- [Architecture overview](architecture.md) — components, process boundaries, Binder/AIDL calls, and ownership.
- [App lifecycle and concurrency](app-lifecycle-and-concurrency.md) — process lifetimes, executor ownership, timer clocks, and pending queues.
- [Shizuku connection and process lifetime](shizuku-connection.md) — shared UserService connection, binding, reconnection, and Android lifecycle limits.
- [Main-screen UI and preferences](ui-and-settings.md) — destinations, state model, settings, History, and Diagnostics UI.
- [Floating overlay and assistant timer](floating-overlay-and-assistant-timer.md) — gestures, foreground-service lifecycle, menu, timer persistence, and disconnected behavior.
- [Save locations and filesystem layout](save-locations-and-storage-layout.md) — category rules, folder picker, screenshot destinations, and shared storage paths.
- [Android permissions and platform integration](permissions-and-platform-integration.md) — manifest permissions, Shizuku authorization, package visibility, and platform integration.

## Screenshot and native image processing

- [Screenshot capture pipeline](screenshot-pipeline.md) — foreground-app detection, raw screencap header, RGBA buffer, PNG output, metadata, and filename finalization.
- [Native image processing](native-image-processing.md) — libpng, Exiv2, XMP fields, JNI bridge, and native build dependencies.

## Reports, diagnostics, and storage

- [Capture report lifecycle and recovery](report-lifecycle-and-recovery.md) — pending capture journal, AtomicFile writes, interrupted recovery, History reads, and exports.
- [Screenshot report format v7](report-format-v7.md) — persisted report structure, canonical facts, derived values, and compatibility policy.
- [Diagnostic events](diagnostics.md) — NDJSON schema, pause/resume behavior, Shizuku-first storage, raw-file inspection, and UI reader.
- [Diagnostic event catalog](diagnostic-event-catalog.md) — representative event names grouped by connection, capture, automation, storage, and recovery.
- [Storage fallback policy](storage-fallback-and-diagnostics.md) — storage ownership, All files access gate, failure matrix, and developer contract.
- [Data and privacy boundaries](data-and-privacy-boundaries.md) — screenshot metadata, report/log contents, local storage, and exports.
- [Troubleshooting guide](troubleshooting.md) — symptoms, likely subsystem, diagnostic events, and recovery steps.

## Build, test, and release

- [Build and native dependencies](build-and-dependencies.md) — SDK, NDK, Gradle, CMake, dependency versions, and Actions build.
- [Build, signing, and release workflow](release-and-ci.md) — dispatch inputs, native build, signing, publishing, and build-log attachment.
- [Test-build signing inputs and artifact lifecycle](test-signing-and-build-artifacts.md) — owner-defined public test signing inputs, test-only intent, and future local final-build separation.
- [Manual verification checklist](testing-checklist.md) — repeatable checks for connection, capture, overlay, timer, metadata, and failure handling.
- [Main-branch implementation audit](implementation-audit-main.md) — source verification, documentation findings, and CI evidence.
- [Source layout and naming](source-layout.md) — responsibilities and naming conventions.

## Architectural invariants

1. ScreenshotUserServiceManager is the sole owner of the app process's Shizuku UserService binding.
2. The Activity and overlay observe the manager; they do not independently bind or unbind the UserService.
3. The main-screen capture action is enabled only while the UserService Binder is connected.
4. The floating overlay is independent of Shizuku connection state; a screenshot request while disconnected fails clearly.
5. Every screenshot source calls the same AIDL captureScreenshot() method.
6. ScreenshotCaptureEngine owns the complete screenshot pipeline.
7. The native bridge owns RGBA-to-PNG encoding and XMP operations; Java owns orchestration and result handling.
8. Diagnostic event files remain NDJSON. UI interpretation does not rewrite stored event records.
9. Capture reports use schema version 7; diagnostic events use schema version 6.
10. Screenshot capture and screenshot-file writing run in the Shizuku UserService; the app process does not re-save screenshot buffers.
11. All files access is an optional fallback for report/diagnostic/history/export operations only. It never enables screenshot capture or screenshot-file writing.
12. If neither permitted storage writer is available, the app must not claim that a report or diagnostic event was persisted.
13. Diagnostic NDJSON appends are not size-capped or automatically rotated.
14. The Android app version remains 5 unless an explicit version change is requested.
15. The current test-build workflow is distinct from the owner's future local final-build process.

## Documentation maintenance

The handbook describes the current source on main. When behavior changes, update the owning document, this index, and the architecture/source map when boundaries or responsibilities change.

The manual checklists are plans until actually performed. A successful Actions run proves the result of its exact source commit and workflow jobs; it does not prove physical-device runtime behavior.
