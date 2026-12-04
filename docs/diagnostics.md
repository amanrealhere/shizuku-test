# Diagnostic events

## Stored format is unchanged

Diagnostic events are stored as newline-delimited JSON (NDJSON). Each line is one independent JSON object. The stored event format is:

- format: screenshot-diagnostic-event;
- schemaVersion: 6.

The app's reader and UI do not rewrite, migrate, or replace the stored NDJSON records. The raw JSON remains available through the export/copy paths.

Diagnostic events are separate from screenshot capture reports:
- screenshot capture report schema: 7;
- diagnostic event schema: 6.

See [report-format-v7.md](report-format-v7.md) for capture-report storage.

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

Events include the reason or error when known. Bind failures include the exception type, message, and stack trace; bind timeouts record the configured wait interval. When the service is unavailable, connection events are held in a bounded in-memory queue and flushed after reconnection. A process death also destroys that in-memory queue; the app cannot persist a Binder diagnostic through a service that no longer exists.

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

The Diagnostics screen displays interpreted event cards instead of dumping a large JSON/text block by default. The user can still copy the raw event data, and Export All Logs continues to export the stored diagnostic archive.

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
