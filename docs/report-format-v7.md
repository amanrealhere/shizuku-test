# Screenshot report and diagnostic log formats

## Capture report files

The app version and report schema version are independent. New capture reports use:

- `format`: `screenshot-capture-report`
- `schemaVersion`: `7`

A schema version describes the JSON file contract, not the APK version.

### Schema 7 fields

| Field | Meaning |
|---|---|
| `format` | Identifies this document as a screenshot capture report |
| `schemaVersion` | Capture report JSON schema version (`7`) |
| `captureId` | Stable capture UUID |
| `createdAtMillis` | Capture start wall-clock time, Unix epoch milliseconds |
| `savedAtMillis` | Report commit wall-clock time, Unix epoch milliseconds |
| `status` | Capture result: `SUCCESS`, `FAILED`, `INTERRUPTED`, or `UNKNOWN` |
| `source` | Capture entry point, such as `Main Activity`, `Floating Overlay`, or `Assistant Timer` |
| `category.id`, `category.name` | Category identity and display label |
| `category.path` | Optional intended category folder; stored when there is no resolved screenshot path |
| `screenshot.path` | Resolved screenshot path, when available |
| `imageEncoding.format` | Encoded image format (`PNG`) |
| `imageEncoding.compressionLevel` | PNG compression level used |
| `imageEncoding.width`, `height` | Captured pixel dimensions, when available |
| `imageEncoding.pixelFormat` | Numeric Android screencap pixel-format value, when available |
| `imageEncoding.rawPixelBytes` | Raw pixel buffer size measured during capture |
| `imageEncoding.encodedBytes` | Encoded PNG byte count before metadata is appended |
| `timingsMs` | Optional measured capture and UI timing values, in milliseconds |
| `foreground.packageName`, `activityName` | Foreground app identity captured for the operation |
| `metadata.format` | Metadata container (`XMP`) |
| `metadata.verificationStatus` | Native metadata verification result |
| `metadata.writeDurationNanos` | Measured metadata write duration, in nanoseconds |
| `timer.durationSeconds`, `elapsedBeforeCaptureMillis` | Present only for assistant-timer captures |

Fields whose values are unavailable may be omitted. Timer information is omitted for captures that were not triggered by the assistant timer. The category path is not duplicated when a resolved screenshot path already identifies the destination folder.

### Timing fields

All values in `timingsMs` are numeric milliseconds. Values may be fractional. The writer can include the measurements that apply to the capture path:

- `capturePreparationDurationMs`
- `rawCaptureDurationMs`
- `pngEncodingDurationMs`
- `userServiceCallTotalMs`
- `floatingCaptureDurationMs`
- `buttonToScheduleMs`
- `buttonToBindMs`
- `buttonToUserServiceConnectedMs`
- `userServiceConnectedToIpcCallMs`
- `ipcCallToUserServiceReturnMs`
- `buttonToCaptureReturnMs`
- `returnToUiUpdateMs`
- `buttonToUiResultMs`

Not every capture path produces every measurement. The UI displays a timing row only when that timing is present. Do not insert zero-valued placeholders for measurements that were not collected.

### Display values and in-memory fields

The persisted schema contains canonical facts. Values that can be derived from those facts or from the current screenshot file are prepared when reports are read for the History UI; they are not written back to the report file.

The app derives or checks:

| UI value | Source or calculation |
|---|---|
| Capture date/time | Localized from `createdAtMillis` |
| File name | Basename of `screenshot.path` |
| File path | `screenshot.path` |
| Save location | Parent directory of `screenshot.path`; if no screenshot path is present, use `category.path` when available |
| File existence | Current filesystem check for `screenshot.path` |
| File size | Current filesystem length of the screenshot file |
| Human-readable file size | Formatted from the current file length |
| Compression level | `imageEncoding.compressionLevel` |
| Resolution | `width × height`; megapixels are `width × height / 1,000,000` |
| Raw pixel data size | Human-readable formatting of `rawPixelBytes` |
| Encoded PNG size | Human-readable formatting of `encodedBytes` |
| Raw-to-PNG ratio | `rawPixelBytes / encodedBytes` |
| Metadata/file overhead | Current screenshot file length minus `encodedBytes`, when both are available and the final file is not smaller than the encoded PNG |
| Metadata write time | `writeDurationNanos` converted to milliseconds |
| Status totals and report counts | Calculated from the loaded report collection |

Byte-size formatting uses binary units (1 KB = 1,024 bytes; 1 MB = 1,024 KB).

The screenshot file's existence and size are live filesystem facts, not historical snapshots. If the file is missing, the UI reports it as missing and does not show a stale saved file size or calculate metadata/file overhead from an old size. The encoded PNG byte count remains the value recorded at capture time.

The History reader adds temporary, in-memory display properties to current report objects (for example, `screenshotName`, `screenshotExists`, `screenshotSizeBytes`, `compressionLevel`, and a temporary `metrics` object). That `metrics` object is assembled from `imageEncoding`, `timingsMs`, and `foreground` so the current UI can display those values. It is not part of the persisted schema 7 JSON and must not be written back into a report or included in a schema 7 archive export.

The UI's **Raw report JSON** section and **Copy JSON** action use the original report JSON text read from disk, not the in-memory display-enriched object.

## Supported report version

- The reader accepts only `format: screenshot-capture-report` with `schemaVersion: 7`.
- Older, unversioned, and future-version report files are ignored. They do not appear in History and are not included in report exports.
- No report conversion, legacy reader, or private-history migration is implemented.
- Malformed or oversized report files are skipped and recorded in the current diagnostic event log.
- Unsupported report and pending-capture files are left untouched; the app does not delete them as part of format handling.
- Android `AtomicFile` backup sidecars are storage-recovery artifacts, not report formats. They remain eligible for the platform helper's normal recovery process.

## Shared UserService connection

The app owns one process-wide `ScreenshotUserServiceManager` and one Shizuku UserService binding:

- `MainActivity` starts the connection attempt as early as possible in `onCreate`, as soon as the app opens.
- `FloatingOverlayService` and assistant-timer captures use the same manager and the same AIDL binder as the app's screenshot button.
- The single binding uses the stable `ScreenshotUserService` tag and `screenshot` process suffix. The former separate Activity and floating-overlay UserService tags/processes are no longer used by current code.
- A screenshot reuses the already-connected binder. It does not bind or unbind for each capture.
- If Shizuku or the UserService connection is lost, the manager marks the connection unavailable. A new bind is attempted only when Shizuku becomes available again or a capture path needs the service.
- Destroying or recreating the Activity or overlay component removes only that component's listener; it does not unbind or destroy the shared UserService. The non-daemon UserService lifetime follows the app process.
- Every actual bind attempt shows a toast, and a successful connection shows a second toast.

## Single screenshot pipeline

Every capture source calls the same AIDL operation: `IScreenshotUserService.captureScreenshot()`. The implementation lives in `ScreenshotUserService.java` and owns the complete screenshot pipeline:

1. Resolve the foreground package and activity.
2. Run Android `screencap` and read the raw RGBA frame.
3. Encode the frame as PNG using the selected compression level.
4. Write and verify the XMP metadata through the Exiv2 native bridge, including the foreground package ID.
5. Finalize the screenshot filename and return the final path and metadata status.

The app button, floating overlay button, and assistant timer do not call separate capture or metadata operations. They submit capture details to the same service method and use its final result to save the capture report. The old standalone `takeScreenshot()` and `renameScreenshot()` Binder operations have been removed. Finalization is internal to `captureScreenshot()`, so a caller cannot accidentally omit XMP metadata or forget the final filename step.

The UserService runs under Shizuku's shell identity and does not have the app process's `PackageManager`. Therefore the filename suffix and XMP application-name value use the foreground package ID; the XMP package-ID field also receives that exact package ID. The raw pre-finalization path is retained in the returned result for diagnostics, while `CAPTURE_PATH` always identifies the final screenshot path when finalization succeeds.

## Diagnostic events

New NDJSON events use:

- `format`: `screenshot-diagnostic-event`
- `schemaVersion`: `6`
- `eventId`, `timestampMillis`, `elapsedRealtimeMillis`
- Optional `captureId`
- `severity`, `category`, `event`
- `processId`, `threadName`
- `appVersionName`, `appVersionCode`, `androidApiLevel`
- `deviceManufacturer`, `deviceModel`
- Optional structured `details`

The event classifier assigns explicit categories for service connections, captures, automation (overlay and timer), diagnostics, report storage, recovery, and general system activity. Severity distinguishes errors from warnings and informational events. The recent diagnostic view displays the app/build and Android/device context recorded with each event.

The shared UserService manager records `USER_SERVICE_INITIALIZED`, `USER_SERVICE_BIND_BLOCKED`, `USER_SERVICE_BIND_REQUESTED`, `USER_SERVICE_BIND_FAILED`, `USER_SERVICE_BIND_SUCCEEDED`, `USER_SERVICE_CONNECTION_LOST`, `USER_SERVICE_BINDING_INVALIDATED`, and `SHIZUKU_BINDER_DIED` events. Connection events include the stable service tag, process suffix, connection generation, and bind duration where available. Capture events continue to include the capture ID and operation-specific timings or structured details.

The wall-clock timestamp identifies when the event occurred. The monotonic elapsed-realtime value is for ordering and elapsed-time context within a boot; it is not a calendar timestamp. ISO timestamp strings, timezone duplicates, process uptime duplicates, heap snapshots, CPU counts, and thread priority are not written into each new event.

Only events with `format: screenshot-diagnostic-event` and `schemaVersion: 6` are included in diagnostic views and exports. Events from other schema versions, including the previous schema 5, are ignored and are not deleted. Malformed NDJSON lines are kept separately in the all-logs export's `unparsedLines` array; they are not interpreted as events. Current rotated NDJSON segments are included, while the former `diagnostic-events.previous.ndjson` compatibility file is not read.

## Schema evolution

Bump the report or event schema version when a field is renamed, changes type, changes units, or changes meaning. This app intentionally reads only the exact report and diagnostic schema versions it currently writes. If a future change requires a different schema, update the reader and writer together; no automatic compatibility or migration is provided.
