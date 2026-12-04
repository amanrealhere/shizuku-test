# Diagnostic events

## User-controlled diagnostic logging

Diagnostic event logging is enabled by default. The Diagnostics screen has a switch to pause or resume it. Pausing does not delete existing NDJSON history and does not disable screenshot capture or capture-report saving.

The setting is stored as a shared marker file, `.diagnostics-paused`, beside `diagnostic-events.ndjson`. Both the Shizuku UserService and the app-process all-files fallback check this marker before appending an event. When the user pauses logging, the app creates the marker first and then records `DIAGNOSTIC_LOGGING_PAUSED` as the final event; the store allows that one transition event while otherwise suppressing appends. While the marker exists, ordinary diagnostic appends are ignored. When the user resumes logging, the marker is removed and `DIAGNOSTIC_LOGGING_RESUMED` is recorded before normal logging continues.

Changing the setting requires access through the Shizuku UserService or the existing all-files-access fallback. If neither is available, the app reports the failure and keeps the previous switch state.

## Stored format is unchanged

Diagnostic events are stored as newline-delimited JSON (NDJSON). Each line is one independent JSON object. The stored event format is:

- format: screenshot-diagnostic-event;
- schemaVersion: 6.

The app's reader and UI do not rewrite, migrate, or replace the stored NDJSON records. The raw JSON remains available through the export/copy paths. The recent-events response carries the original on-disk line in an in-memory `__rawLine` property, which DiagnosticEventReader uses for the raw-event card action.

Diagnostic events are separate from screenshot capture reports:
- screenshot capture report schema: 7;
- diagnostic event schema: 6.

See [report-format-v7.md](report-format-v7.md) for the schema and [report-lifecycle-and-recovery.md](report-lifecycle-and-recovery.md) for pending capture records, atomic report writes, and interrupted-capture recovery.

## Storage ownership and fallback policy

### Normal path: Shizuku owns the shared files

During normal operation, the app calls the Shizuku UserService over AIDL. The UserService owns the shared CaptureReportStore and writes:
- capture report JSON files;
- diagnostic-events.ndjson;
- report and log export files;
- diagnostic reads used by the UI.

The app process does not write through MediaStore or the Storage Access Framework. The fallback described below uses direct filesystem access only.

### Fallback path: app process + MANAGE_EXTERNAL_STORAGE

When an operation cannot use the UserService (no Binder connection, Shizuku stopped, permission missing, service call throws, or the remote operation returns failure), the app may use ReportStorage's direct store. On Android 11/API 30 and later, that path is gated by Environment.isExternalStorageManager() and the manifest's MANAGE_EXTERNAL_STORAGE permission.

The fallback applies to report/diagnostic storage only:
- writing a diagnostic event;
- saving a capture report;
- listing capture reports;
- reading the diagnostic event list;
- reading the raw NDJSON file;
- exporting reports or logs.

It never applies to screenshot capture, PNG creation, XMP writing, metadata verification, or screenshot filename finalization. Those operations require the Shizuku UserService. There is deliberately no app-process screenshot fallback.

When a fallback is used:
1. The app writes an explicit APP_STORAGE_FALLBACK_USED diagnostic event describing the operation, backend, and Shizuku failure.
2. It writes the requested event/report/read/export using ordinary File APIs under the configured root.
3. The caller displays a toast explaining that all-files access was used instead of Shizuku.
4. A successful fallback is reported distinctly (*_FALLBACK) rather than being presented as a normal Shizuku success.

If MANAGE_EXTERNAL_STORAGE is not granted, the direct store throws a clear storage exception. The app displays a toast and Android log entry. It cannot persist a diagnostic record about that failure because neither permitted writer is available. This is an unavoidable boundary, not a silent-success case. The app must not attempt SAF, document-tree, or MediaStore as another fallback.

### NDJSON file growth and retention

diagnostic-events.ndjson is an append-only file. Each successful event append writes one complete JSON object followed by one newline and calls FileDescriptor.sync().

There is no 5 MiB limit, size-triggered rotation, archive rename, or size-based refusal to append. The active file grows until the device/filesystem itself cannot accept more data. Existing historical diagnostic-events-*.ndjson archives, if present from earlier versions, remain readable by the existing history scanner; new events are appended to the active diagnostic-events.ndjson.

A storage-full condition, permission revocation, I/O failure, or filesystem failure can still prevent a write. The app cannot guarantee a successful write when the operating system refuses it. Such failures are surfaced to Android log/toast where possible; they cannot be written into the same file that failed.

### Reading and raw inspection

The diagnostics screen has three different representations:
- interpreted cards: friendly severity/category/title/description and selected structured details;
- raw event line: the JSON object represented by one card, retained by DiagnosticEventReader and shown without pretty-printing the on-disk line;
- raw file: the exact UTF-8 contents of the active diagnostic-events.ndjson file, read without parsing or re-serialization.

The raw-file operation is exposed through IScreenshotUserService.getDiagnosticEventsRawSize() and readDiagnosticEventsRawChunk(offset, maxBytes), then assembled by ReportStorage.readDiagnosticEventsRaw(). It uses bounded 48 KiB Binder chunks to avoid sending an unbounded String in one Binder transaction. The app-process direct fallback reads the file locally. The UI can copy the entire raw file. Each card's raw-line action copies that individual event object.

The raw file viewer may contain a large amount of text because the file is intentionally unbounded. Loading and rendering a very large file consumes memory; this is a UI/device resource constraint, not a storage size cap. Export All Logs remains the preferred way to preserve or transfer a long history.

### Toast requirements

A toast is required whenever an operation actually uses the app-process all-files fallback. This includes report writes, report reads, diagnostic writes, diagnostic reads, raw-file reads, and exports. A toast is also shown when a requested persistence/read operation cannot proceed because Shizuku and all-files access are both unavailable. Toasts are user feedback; they are not themselves durable records.

## Event structure

An event contains common context such as:
- format and schemaVersion;
- timestampMillis;
- severity;
- category;
- event name;
- optional captureId;
- elapsedRealtimeMillis;
- processId;
- threadName;
- appVersionName and appVersionCode;
- androidApiLevel;
- deviceManufacturer and deviceModel;
- structured details.

The details object carries event-specific information, such as bind reason, exception class/message, connection generation, foreground package/activity, image dimensions, PNG compression level, file path, or timing information.

The exact event details depend on the operation and failure stage.

## Severity and category

CaptureReportStore infers severity from event names:
- ERROR is used for failed, failure, error, exception, missing, invalid, corrupt, incomplete, unavailable, timeout, denied, skipped, and rejected events.
- WARNING is used for warning, fallback, interrupt, disconnect, degraded, retry, rebound, connection-lost, binder-died, invalidated, and blocked events.
- other events default to INFO.

Categories group events by subsystem:
- SERVICE_CONNECTION — Shizuku, UserService, or Binder lifecycle;
- CAPTURE — screencap, PNG encoding, and capture pipeline;
- AUTOMATION — overlay and timer activity;
- REPORT_STORAGE — reports, exports, and storage;
- RECOVERY — pending records and recovery;
- DIAGNOSTICS — diagnostic subsystem;
- SYSTEM — other events.

These are inferred defaults. An event's explicit stored severity/category is authoritative when present.

## Connection diagnostics

The connection manager records events such as:
- USER_SERVICE_BIND_BLOCKED;
- USER_SERVICE_BIND_REQUESTED;
- USER_SERVICE_BIND_FAILED;
- USER_SERVICE_BIND_TIMEOUT;
- USER_SERVICE_BIND_SUCCEEDED;
- USER_SERVICE_CONNECTION_LOST;
- USER_SERVICE_BINDING_INVALIDATED;
- SHIZUKU_BINDER_DIED.

Events include the reason or error when known. Bind failures include the exception type, message, and stack trace; bind timeouts record the configured wait interval. When the service is unavailable, connection and overlay diagnostics first attempt the ReportStorage all-files fallback. If that also fails because permission is absent or the filesystem rejects the write, the event is held in a process-local pending queue and retried after reconnection. The pending queue is not durable and is lost on process death.

## Screenshot diagnostics

The capture engine records stage-specific events, including:
- CAPTURE_FOREGROUND_RESOLVED;
- CAPTURE_SCREENCAP_STARTED;
- CAPTURE_SCREENCAP_HEADER_READ;
- CAPTURE_SCREENCAP_FAILED;
- CAPTURE_PNG_ENCODING_STARTED;
- CAPTURE_PNG_ENCODING_SUCCEEDED;
- CAPTURE_PNG_ENCODING_FAILED;
- CAPTURE_FINALIZATION_WARNING;
- CAPTURE_APP_LABEL_LOOKUP_FAILED;
- OVERLAY_CAPTURE_BLOCKED and APP_CAPTURE_BLOCKED when a screenshot is requested without a connected service.

These make it possible to distinguish an Android capture failure from an invalid raw header, a PNG encoder failure, a metadata warning, or a filename-finalization failure.

## JSON response for the UI

The UserService exposes listDiagnosticEventsJson() through AIDL. It returns a JSON envelope with:
- format: screenshot-diagnostic-events;
- schemaVersion: 1 for the response envelope;
- eventSchemaVersion: 6 for the stored event records;
- events: recent valid diagnostic-event objects;
- malformedLineCount and a bounded sample of malformed lines;
- counts describing the response.

This response envelope is not the on-disk file format. It is a read-only view over the existing event files.

## DiagnosticEventReader

DiagnosticEventReader.kt converts the JSON response into DiagnosticEventUiModel objects. It:
- parses the timestamp, severity, category, event name, and capture ID;
- converts event names into readable titles;
- provides short descriptions for important connection and capture events;
- exposes structured detail fields for the diagnostics screen;
- retains each event's raw JSON for technical inspection/copy.

The Diagnostics screen displays interpreted, severity-coloured event cards. Each card can show/copy its raw event JSON line. A separate control opens/copies the exact active NDJSON file. Export All Logs continues to export the stored diagnostic archive.

## Adding a new event

When adding an event:
1. Use a stable uppercase event name.
2. Include a capture ID when the event belongs to one capture.
3. Put structured key/value data in the details argument.
4. Include the full exception class and message for failures.
5. Avoid secrets, access tokens, or user content in diagnostics.
6. Add a friendly title/description mapping to DiagnosticEventReader when the event deserves a specific explanation.
7. Update this document if the event represents a new subsystem or lifecycle transition.

Do not bump the diagnostic schema merely because a new event name or optional details key is added. Bump it only when the stored event structure or interpretation contract changes.
