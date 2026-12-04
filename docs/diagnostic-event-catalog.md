# Diagnostic event catalog

## Stored contract

The active file diagnostic-events.ndjson contains one JSON object per line. Stored records use format screenshot-diagnostic-event and schemaVersion 6. Capture reports use schema 7; the Diagnostics response envelope uses schema 1. These are separate contracts.

Common fields include eventId, timestampMillis, elapsedRealtimeMillis, severity, category, event, processId, threadName, app version, Android API level, device manufacturer/model, optional captureId, and structured details.

## Categories and severity

CaptureReportStore infers categories from event names: SERVICE_CONNECTION, CAPTURE, AUTOMATION, REPORT_STORAGE, RECOVERY, DIAGNOSTICS, or SYSTEM. An explicitly stored category is authoritative.

Severity inference defaults to ERROR for failed/failure/error/exception/missing/invalid/corrupt/incomplete/unavailable/timeout/denied/skipped/rejected; WARNING for warning/fallback/interrupt/disconnect/degraded/retry/rebound/connection-lost/binder-died/invalidated/blocked; otherwise INFO.

## Connection events

| Event | Meaning |
|---|---|
| USER_SERVICE_INITIALIZED | Remote service initialized its report store |
| USER_SERVICE_BIND_BLOCKED | Shizuku or app authorization prevented binding |
| USER_SERVICE_BIND_REQUESTED | Binding attempt began |
| USER_SERVICE_BIND_FAILED | Bind call failed |
| USER_SERVICE_BIND_TIMEOUT | No connected callback arrived within 15 seconds |
| USER_SERVICE_BIND_SUCCEEDED | A live UserService Binder arrived |
| USER_SERVICE_CONNECTION_LOST | Android reported disconnection |
| USER_SERVICE_BINDING_INVALIDATED | Binding was invalidated or null |
| USER_SERVICE_BINDER_UNUSABLE | Previously held Binder was no longer alive |
| SHIZUKU_BINDER_DIED | Shizuku server Binder died/restarted |

Availability checks, permission checks, and stale-binding cleanup also have dedicated failure events.

## Capture events

Representative ScreenshotCaptureEngine events:

- CAPTURE_STARTED;
- CAPTURE_DIRECTORY_READY / CAPTURE_DIRECTORY_FAILED;
- CAPTURE_FOREGROUND_RESOLVED / CAPTURE_FOREGROUND_LOOKUP_INCOMPLETE;
- CAPTURE_SCREENCAP_STARTED / CAPTURE_SCREENCAP_HEADER_READ / CAPTURE_SCREENCAP_FAILED;
- CAPTURE_PNG_ENCODING_STARTED / CAPTURE_PNG_ENCODING_SUCCEEDED / CAPTURE_PNG_ENCODING_FAILED;
- CAPTURE_APP_LABEL_LOOKUP_FAILED / CAPTURE_APP_LABEL_UNAVAILABLE;
- CAPTURE_FINALIZATION_SUCCEEDED / CAPTURE_FINALIZATION_XMP_WARNING / CAPTURE_FINALIZATION_WARNING;
- CAPTURE_INTERRUPTED / CAPTURE_MEMORY_FAILURE / CAPTURE_UNEXPECTED_FAILURE.

Use captureId to correlate stage events with a report.

## Overlay and app capture events

Representative caller events include OVERLAY_CAPTURE_STARTED, OVERLAY_CAPTURE_IPC_RETURNED, OVERLAY_CAPTURE_PIPELINE_COMPLETED, OVERLAY_CAPTURE_BLOCKED, OVERLAY_CAPTURE_EXCEPTION, APP_CAPTURE_BLOCKED, APP_CAPTURE_IPC_STARTED, APP_CAPTURE_IPC_RETURNED, and APP_CAPTURE_PIPELINE_COMPLETED.

Timer-specific metadata is included in the request/report when the source is Assistant Timer; not every timer state transition is a diagnostic event.

## Storage and recovery events

Representative events include APP_STORAGE_FALLBACK_USED, REPORT_STORAGE_FALLBACK, REPORT_LIST_STORAGE_FALLBACK, REPORT_SAVE_FAILED, REPORT_RECORDS_SKIPPED, PENDING_CAPTURE_RECORDS_SKIPPED, INTERRUPTION_RECOVERY, REPORT_EXPORT_STARTED, REPORT_EXPORT_SUCCEEDED, and REPORT_EXPORT_FAILED.

Fallback details identify the operation, backend, and Shizuku failure where available.

## Pause/resume transitions

The shared marker .diagnostics-paused is the persisted setting.

- Pause: create the marker, append DIAGNOSTIC_LOGGING_PAUSED as the final transition event, then suppress ordinary appends.
- Resume: append DIAGNOSTIC_LOGGING_RESUMED while ordinary appends remain blocked, then remove the marker and resume ordinary events.

Pause does not disable screenshot capture or report saving.

## Reader and raw inspection

The UserService's recent-events response is a JSON envelope, not the raw NDJSON file. Current callers request 150 events; the store clamps limits to 1–500. Each parsed event carries the original on-disk line as in-memory __rawLine. DiagnosticEventReader uses it for the raw event-card view.

The raw-file viewer reads the active file as UTF-8 without parsing or reformatting. Binder reads are limited to 48 KiB per chunk and assembled in app-process memory. Export All Logs scans the active file and historical diagnostic-events-*.ndjson archives, includes recognized schema 6 events, and preserves malformed lines in unparsedLines.

## Adding an event

Use a stable uppercase event name, include captureId for capture-scoped events, and put structured key/value information in details. Include exception type/message for failures. Never add passwords, tokens, or private screen content. Add a reader title/description when useful and update diagnostics.md and this catalog when adding a new event family.

A new event name or optional details field does not alone require a schema bump. Bump the stored schema only when the record contract changes.
