# Capture report lifecycle and recovery

## Two related but separate outputs

A screenshot capture produces two different kinds of files:

1. The screenshot image, written by ScreenshotCaptureEngine inside the Shizuku UserService.
2. A structured capture report, written to the shared report store after the capture result is returned to the app.

The report records what happened. It is not the screenshot itself and it does not guarantee that the screenshot file will continue to exist.

## Report store location

CaptureReportStore is rooted at:

`/storage/emulated/0/Pictures/Screenshot Test`

It creates a `reports/` subdirectory. A completed report is named:

`reports/capture_<captureId>.json`

The capture ID is a UUID. A report is stored as pretty-printed UTF-8 JSON.

The active report schema is:

- format: `screenshot-capture-report`;
- schemaVersion: `7`.

The APK version and report schema version are independent.

## Capture attempt journal

Before the screenshot process begins, ScreenshotCaptureEngine asks CaptureReportStore to create a pending capture record with `beginCapture()`.

The pending record stores the capture ID, creation time, compression level, source, category snapshot, and timer information when applicable. It is written to a temporary file, synced, then renamed to:

`reports/pending_<captureId>.json`

The attempt journal is intended to preserve enough context to explain an operation that did not reach the normal report-save step.

A failure to write the attempt journal is recorded as a warning in the capture result where possible. It does not automatically prevent an otherwise valid screenshot from being captured.

## Completed report write

After the UserService returns, MainActivity or FloatingOverlayService builds the report text and asks ReportStorage to persist it.

ReportStorage tries the UserService first. If the remote call is unavailable or fails, it may use the app-process CaptureReportStore only when All files access is granted.

CaptureReportStore validates the capture ID and status, extracts canonical measurements from the returned report text, and writes schema 7 JSON. The completed file is written using Android AtomicFile:

1. start an atomic write;
2. write the complete JSON bytes;
3. sync the file descriptor;
4. finish the atomic write.

The pending record is deleted after the completed report has been committed.

The store refuses to overwrite an existing completed report with the same capture ID. The app-process fallback checks for an existing report and preserves it rather than creating a duplicate.

## Interrupted-capture recovery

When ScreenshotUserService first opens its CaptureReportStore, it calls `recoverInterruptedCaptures()`.

For each `pending_*.json` file, recovery:

- rejects empty or over-2-MiB records;
- parses the JSON and requires pending schema version 7;
- checks the capture ID and the original capture metadata;
- removes the pending record if the corresponding completed report already exists;
- otherwise writes an `INTERRUPTED` report explaining that the application restarted before the final result could be saved.

Unsupported, malformed, incomplete, or oversized pending records are skipped and counted in a diagnostic event. The current code does not treat an unsupported pending file as a completed report.

This recovery runs when the Shizuku UserService initializes its store. Merely constructing ReportStorage's app-process fallback store does not run the UserService startup recovery routine.

## Supported report reading

History reads files named `capture_*.json` and their AtomicFile backup sidecars. The reader:

- limits each report file to 2 MiB;
- opens files through AtomicFile recovery behavior;
- requires the exact current format and schema version 7;
- preserves the original JSON text in an in-memory `__rawJson` field;
- adds temporary display fields for the History UI;
- sorts reports newest-first by `createdAtMillis`, with capture ID as a tie-breaker.

Malformed, oversized, or unsupported reports are skipped. The store records a diagnostic event when the set of skipped files changes.

The temporary UI fields are not part of the persisted schema. The raw report JSON shown/copied in History is the original file content.

## What a report contains

The canonical persisted fields include:

- capture ID and creation/save timestamps;
- status and capture source;
- category ID/name and, when needed, category path;
- screenshot path when a path was resolved;
- image format, compression level, dimensions, pixel format, raw bytes, and encoded PNG bytes when available;
- measured timings when collected;
- foreground package and activity when available;
- XMP metadata verification and write duration when available;
- assistant timer duration and elapsed-before-capture values for timer captures.

Unavailable values are omitted rather than filled with invented zeroes. Timer details are not added to non-timer reports.

## Derived display values

The History reader calculates temporary values from the canonical report and the current filesystem:

- screenshot basename;
- current screenshot existence;
- current screenshot file length and formatted size;
- parent directory/save location;
- resolution and megapixels;
- raw-to-PNG ratio;
- metadata/file overhead when the current file size is at least the recorded encoded PNG size;
- status counts across the loaded report collection.

Current file existence and size can change after the report was written. They are not historical snapshots.

## Exports

Export All Reports creates a JSON archive containing the original supported schema 7 report objects. It does not export the UI-enriched temporary objects.

Export All Logs creates a diagnostics archive from recognized diagnostic events across the active NDJSON file and older `diagnostic-events-*.ndjson` archives. Malformed lines are retained in the archive's unparsed-lines collection.

Exports are written as new files in the shared default root, not inside the selected screenshot category.

## Limits and compatibility

- Capture report schema: version 7 only.
- Maximum individual report/pending file size: 2 MiB.
- Diagnostic event schema: version 6, separately documented.
- No report migration or legacy schema reader is implemented.
- Unsupported report files are skipped rather than silently converted or deleted.
- AtomicFile backup files are recovery artifacts, not a separate report schema.
