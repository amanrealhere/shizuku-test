# Documentation-to-code verification audit — main

## Audit scope

This audit compares the documentation in `docs/` with the source and build files on the repository's default `main` branch.

- Repository: `amanrealhere/shizuku-test`
- Branch inspected: `main`
- Commit inspected at audit start: `708a6bdd247ce43fc76d2a4617a17dfd8861cef2`
- Audit date: 2026-12-04

No other branch was used as a source of truth. Documentation additions and corrections are committed to `main`.

## Repository size and documentation volume

At the inspected commit, the recursive repository tree contained 69 entries (files and directories). The existing `docs/` folder contained 11 Markdown files with a combined listed file size of 94,108 bytes (about 91.9 KiB).

That is a substantial project documentation set for an app of this size. It is more than a minimal README, but it is not a complete developer handbook: several user-facing and operational subsystems were not previously documented in dedicated files.

## Existing documents reviewed

| Existing document | Verification result | Notes |
|---|---|---|
| README.md | Mostly accurate | Good index and invariants; needed links to newly documented subsystems and audit |
| architecture.md | Mostly accurate | Process boundaries and single capture owner match the code |
| build-and-dependencies.md | Accurate core versions; incomplete | Needed Gradle plugin/dependency versions, release steps, and signing-key security finding |
| diagnostics.md | Mostly accurate | NDJSON schema, pause marker, raw file, and reader behavior match; raw-line preservation is confirmed in code |
| native-image-processing.md | Mostly accurate | Direct RGBA buffer, libpng, Exiv2, and flat CustomMetadata properties match the native bridge |
| report-format-v7.md | Mostly accurate | Schema 7 is current; report schema and diagnostic schema are distinct |
| screenshot-pipeline.md | Mostly accurate | Single AIDL capture path and raw screencap/PNG/XMP/finalization stages match |
| shizuku-connection.md | Mostly accurate | Manager singleton, UserService args, state transitions, timeout, and callback model match |
| source-layout.md | Accurate | Listed files and responsibilities match the current tree |
| storage-fallback-and-diagnostics.md | Accurate policy; one wording conflict | A later paragraph described raw event cards as compact re-serialization, but the reader uses the original `__rawLine` value when available |
| testing-checklist.md | Useful but not evidence | It is a manual test plan. Unchecked items must not be described as completed tests |

## Confirmed implementation facts

### Main app and UI

- MainActivity hosts the Compose UI and implements MainScreenActions.
- MainScreenStateHolder owns observable UI state; it does not own the Shizuku binding.
- Main navigation is Capture, History, and More; More links to Save locations and System/Diagnostics.
- History supports report search, refresh, report/log exports, and a report detail view.
- Diagnostics supports event logging pause/resume, recent event cards, raw NDJSON inspection, copy actions, native metadata self-test, and log export.
- Compression defaults to level 1 and is constrained to 0–9.
- Overlay enabled defaults to true.

### Shizuku and capture

- ScreenshotUserServiceManager is a process-wide singleton and the only normal owner of the UserService binding.
- UserServiceArgs use tag ScreenshotUserService, process suffix screenshot, version 2, and daemon(false).
- The manager checks Shizuku availability and app authorization before binding and uses a 15-second bind timeout.
- MainActivity, overlay capture, and assistant timer all call the same AIDL captureScreenshot method.
- ScreenshotCaptureEngine is the single capture implementation and serializes capture requests.
- Screenshot capture and screenshot PNG/XMP/final-name writes happen inside the Shizuku UserService process.
- All files access is not a screenshot fallback.

### Image pipeline

- The engine runs `screencap` without `-p`, reads a 16-byte little-endian header, and accepts pixel format value 1 (RGBA_8888).
- The Java engine builds a direct ByteBuffer containing header and pixel bytes.
- Native code encodes RGBA to PNG with libpng and writes/verifies XMP with Exiv2.
- The current XMP properties are flat values in the CustomMetadata namespace; the implementation does not create a nested Fields struct.
- The engine performs metadata and filename finalization as part of the same captureScreenshot call.

### Reports and diagnostics

- Capture reports use format screenshot-capture-report schema version 7.
- Diagnostic event lines use screenshot-diagnostic-event schema version 6.
- Capture reports are stored below the shared root in reports/ and written with AtomicFile.
- The report reader accepts only the current report schema and caps an individual report file at 2 MiB.
- Pending capture records are created before capture and are converted to INTERRUPTED reports during UserService store initialization when valid and no completed report exists.
- Diagnostic events are append-only NDJSON. The active file is not size-capped or automatically rotated.
- The `.diagnostics-paused` marker is the shared authoritative logging switch.
- Raw event cards use the original stored line carried in `__rawLine`; the separate raw-file view reads the active file's exact UTF-8 contents.
- The raw-file Binder transfer uses chunks up to 48 KiB and assembles the result in app-process memory.
- The pending connection-diagnostic queue is bounded at 256 items and is process-local.

### Save locations

- Category configuration is app-private SharedPreferences data, not report-store data.
- At most 30 user-created categories are accepted; names are limited to 48 characters and duplicates are case-insensitive.
- The folder picker accepts only local external-storage DocumentsProvider paths and maps the URI to a filesystem path.
- The picker does not make the screenshot writer a SAF document writer.
- Reports, diagnostics, and exports remain under the shared default root even when screenshots use a custom category path.

### Build and release

- The app uses compileSdk 36, targetSdk 35, minSdk 24, Java/Kotlin 17, and arm64-v8a only.
- The workflow builds with Java 17, Gradle 8.13, NDK 27.2.12479018, CMake 3.22.1, zlib 1.3.1, libpng 1.6.50, Expat 2.7.1, and Exiv2 0.28.9.
- The release workflow is manual and separates APK build/signing from publishing.
- The release workflow fetches an unencrypted private signing key from a public GitHub repository. This is a critical security issue; see release-and-ci.md.

## Documentation corrections and additions

This audit adds dedicated documentation for:

- app screens, UI state, and preferences;
- floating overlay and assistant timer lifecycle;
- save locations, categories, and filesystem layout;
- report lifecycle and interrupted-capture recovery;
- Android permissions and platform integration;
- GitHub Actions build, signing, and release process.

It also records the public signing-key exposure so it is not hidden in workflow implementation details.

## Important distinction: verified source vs runtime behavior

This audit verifies what the checked-in source and workflow define. It does not establish that every behavior has been tested on a physical Android device.

The successful GitHub Actions run establishes the result of that specific CI run. It does not establish that:

- Shizuku permission flows work on every Android/OEM version;
- the foreground service survives every device's background policies;
- screencap output is compatible with every device;
- Exiv2 writes metadata accepted by every third-party viewer;
- custom folder paths are writable on every device;
- very large diagnostic files remain practical to display in Compose.

Use the manual verification checklist on a real device for those claims.

## Findings requiring a future code/security decision

1. **Critical — public signing key.** The release workflow downloads its private APK signing key from a public repository. Treat the key as compromised. Move signing material to protected secrets or a signing service and plan key rotation carefully.
2. **Policy review — broad Android permissions.** MANAGE_EXTERNAL_STORAGE, QUERY_ALL_PACKAGES, SYSTEM_ALERT_WINDOW, and special-use foreground service use can require policy justification for app distribution.
3. **Resource limit — raw diagnostic viewer.** The file is intentionally unbounded, but the UI reads it into one String. Very large histories can create memory and rendering pressure. Export All Logs is preferable for large histories.
4. **Runtime coverage — manual checklist.** The checklist is not automated evidence. Device tests remain necessary for Android/Shizuku/native behavior.
5. **Maintainability — duplicated user-facing storage fallback feedback.** MainActivity and ScreenshotUserServiceManager each surface fallback outcomes; changes to the fallback contract should be checked in both call paths.
6. **Repository hygiene — crash log in public tree.** The recursive tree includes `logs/crash-log-3dec26.txt` (about 83 KB). Its contents were not inspected in this audit; review it for device identifiers, package names, paths, stack traces, tokens, or personal data before keeping it public.
7. **Automated test coverage — no test source set in the inspected tree.** The recursive tree did not show an `app/src/test` or `app/src/androidTest` test suite. The current documented verification is primarily a manual device checklist.

No application behavior was changed as part of this documentation audit. The signing workflow was documented, not modified.
