# Screenshot report and diagnostic log formats

## Capture report files

The app version and report schema version are independent. New capture reports use:

- `format`: `screenshot-capture-report`
- `schemaVersion`: `7`

A schema version describes the JSON file contract, not the APK version.

### Schema 7 fields

| Field | Meaning |
|---|---|
| `captureId` | Stable capture UUID |
| `createdAtMillis` | Capture start wall-clock time, Unix epoch milliseconds |
| `savedAtMillis` | Report commit wall-clock time, Unix epoch milliseconds |
| `status` | `SUCCESS`, `FAILED`, or `INTERRUPTED` |
| `source` | Capture entry point |
| `category.id`, `category.name` | Category identity and label |
| `category.path` | Optional intended folder, retained when there is no resolved screenshot path |
| `screenshot.path` | Resolved screenshot path, when available |
| `imageEncoding.format` | Encoded image format (`PNG`) |
| `imageEncoding.compressionLevel` | PNG compression level used |
| `imageEncoding.width`, `height` | Captured pixel dimensions, when available |
| `imageEncoding.pixelFormat` | Android screencap pixel format, when available |
| `imageEncoding.rawPixelBytes` | Raw pixel buffer size measured during capture |
| `imageEncoding.encodedBytes` | Encoded PNG byte count before metadata is appended |
| `timingsMs` | Measured capture and UI timing values, in milliseconds |
| `foreground.packageName`, `activityName` | Foreground app identity captured for the operation |
| `metadata.format` | Metadata container (`XMP`) |
| `metadata.verificationStatus` | Native metadata verification result |
| `metadata.writeDurationNanos` | Measured metadata write duration, in nanoseconds |
| `timer.durationSeconds`, `elapsedBeforeCaptureMillis` | Present only for assistant-timer captures |

### Display-only values

Do not persist values that can be derived reliably from stored facts or current file state. The app calculates:

- Localized capture and save timestamps from the millisecond timestamps.
- Screenshot filename, existence, current size, and parent folder from `screenshot.path`.
- Human-readable byte units, resolution in megapixels, raw-to-PNG ratio, and metadata/file overhead.
- Status totals and report counts.

A missing screenshot file is displayed as missing; its old size is not invented or retained as a stale file stat.

## Legacy compatibility

- A report is current only when both the format identifier and schema version match the current writer.
- Schema 1–6 and unversioned records are treated as old format.
- Future schema versions are treated as unsupported.
- The reader must not normalize, migrate, or rewrite old report files.
- The History screen labels old records and displays/copies the original JSON text read from the file.
- The report archive export retains the original legacy object shape. It removes only temporary, in-memory UI fields.
- The one-time private-history import copies the original JSON string supplied by the reader instead of rebuilding it with the current writer.

## Diagnostic events

New NDJSON events use:

- `format`: `screenshot-diagnostic-event`
- `schemaVersion`: `5`
- `eventId`, `timestampMillis`, `elapsedRealtimeMillis`
- Optional `captureId`
- `severity`, `category`, `event`
- `processId`, `threadName`
- Optional structured `details`

The wall-clock timestamp identifies when the event occurred. The monotonic elapsed-realtime value is for ordering and elapsed-time context within a boot; it is not a calendar timestamp. ISO timestamp strings, timezone duplicates, process uptime duplicates, heap snapshots, CPU counts, and thread priority are not written into each new event.

Existing NDJSON segments remain readable and are not rewritten. The all-logs export keeps parsed legacy event objects intact and carries malformed lines separately in `unparsedLines`.

## Compatibility rule for future changes

Bump the report or event schema version when a field is renamed, changes type, changes units, or changes meaning. Additive optional fields may retain the version only when old readers can safely ignore them. Do not change legacy files during read or export.
