# Storage fallback and diagnostic persistence policy

## 1. Purpose

This document defines who is allowed to write each kind of file, what happens when Shizuku is unavailable, and how the app reports storage failures. It is an implementation contract for the personal Screenshot app.

The policy is intentionally asymmetric:

- Screenshot capture and screenshot-file creation are Shizuku-only.
- Reports, diagnostic events, history reads, raw diagnostic reads, and exports are Shizuku-first with an app-process fallback.
- The app-process fallback is permitted only when Android's All files access permission is granted.
- There is no Storage Access Framework (SAF), document-tree, or MediaStore fallback for these operations.

## 2. Storage ownership

The shared root directory is:

`/storage/emulated/0/Pictures/Screenshot Test`

| Data | Normal writer | Fallback writer | Fallback allowed? |
|---|---|---|---|
| Screenshot PNG | Shizuku UserService / native JNI encoder | None | No |
| Screenshot XMP metadata | Shizuku UserService / Exiv2 | None | No |
| Screenshot final filename | Shizuku UserService | None | No |
| Capture report JSON | Shizuku UserService / CaptureReportStore | App process / ReportStorage | Yes |
| diagnostic-events.ndjson | Shizuku UserService / CaptureReportStore | App process / ReportStorage | Yes |
| Report history reads | Shizuku UserService | App process / ReportStorage | Yes |
| Diagnostic history reads | Shizuku UserService | App process / ReportStorage | Yes |
| Raw NDJSON reads | Shizuku UserService | App process / ReportStorage | Yes |
| Export files | Shizuku UserService | App process / ReportStorage | Yes |

The native bridge is packaged with the app, but the capture engine and native screenshot-writing call are invoked inside the Shizuku UserService process. The app-process fallback must never attempt to run the screenshot pipeline.

## 3. Shizuku-first operation flow

For a report or diagnostic operation:

1. The app obtains the current IScreenshotUserService Binder reference.
2. If it is non-null, the app invokes the matching AIDL operation.
3. A positive, operation-specific success response completes the operation.
4. A null response, failure response, RemoteException, or absent Binder is treated as a Shizuku failure.
5. ReportStorage checks Environment.isExternalStorageManager() through hasDirectStorageAccess().
6. If permission is available, ReportStorage opens CaptureReportStore using ordinary filesystem APIs.
7. It records APP_STORAGE_FALLBACK_USED and the requested operation's fallback event where possible.
8. It performs the requested operation.
9. The caller shows a toast that explicitly says all-files access was used instead of Shizuku.

The app must not silently reinterpret a failed Shizuku write as a normal Shizuku success. Fallback result strings are deliberately distinguishable, including REPORT_SAVE_SUCCESS_FALLBACK, EVENT_LOG_SUCCESS_FALLBACK, and EXPORT_SUCCESS_FALLBACK.

## 4. All files access gate

The manifest declares android.permission.MANAGE_EXTERNAL_STORAGE. On Android API 30+, ReportStorage.hasDirectStorageAccess() checks Environment.isExternalStorageManager(). The permission is requested through Android's app-specific Manage all files access settings screen.

The direct store is private to ReportStorage and calls the permission gate before constructing CaptureReportStore. New fallback code must use this gate; it must not instantiate CaptureReportStore directly in the app process.

On Android versions below API 30, this implementation does not treat ordinary legacy external-storage access as an equivalent permission. The direct fallback remains unavailable unless the platform-specific implementation is deliberately revised and documented.

All files access is optional. It is not needed when Shizuku is healthy and the UserService can complete the operation.

## 5. What happens when neither writer is available

If Shizuku is unavailable and All files access is not granted:

- Screenshot capture fails immediately because Shizuku is mandatory.
- A report/diagnostic/history/export operation cannot use the app-process direct store.
- The app shows a toast explaining that Shizuku and all-files access are unavailable.
- The failure is also sent to Android's log where possible.
- The app does not claim the event/report/export was persisted.
- The app does not try SAF, a document picker, MediaStore, or another storage route.

There is a hard physical limitation: the app cannot durably record the failure of its own only remaining writer. If Shizuku cannot write and Android denies the app-process file write, no permitted writer exists. The toast and Android log are the only available immediate signals. The connection manager may retain a failed connection event in memory and retry it after reconnection, but memory is not durable across process death.

## 6. Toast contract

The user must be told whenever an operation actually uses the app-process all-files fallback. This applies to:
- diagnostic event writes;
- report writes;
- report history reads;
- diagnostic history reads;
- raw NDJSON file reads;
- report exports;
- log exports.

The toast should identify that Shizuku storage was unavailable and all-files access was used. It should not suggest that screenshot capture itself used a fallback.

If neither Shizuku nor all-files access can perform the operation, show an error toast. Toasts are not stored as diagnostic events because that would require the unavailable writer.

## 7. Diagnostic NDJSON format and growth

The active diagnostic file is diagnostic-events.ndjson. Each line is one complete JSON object followed by a newline. The stored event schema remains version 6; the JSON envelope returned to the UI has its own response schema.

Each successful append:
- constructs a diagnostic JSON object;
- serializes it as compact JSON;
- appends exactly one newline;
- writes with FileOutputStream in append mode;
- calls FileDescriptor.sync() before returning success.

There is no 5 MiB threshold. There is no size-based rotation. There is no refusal to append because the file crossed a configured size. The current active NDJSON file continues to grow.

This does not override real filesystem limits. Writes can still fail due to storage exhaustion, read-only/remounted storage, permission revocation, hardware/filesystem errors, or process termination. Such an error must be surfaced honestly; it must not be reported as a successful append.

Existing diagnostic-events-*.ndjson archive files created by older app versions remain discoverable by the reader/exporter. New appends go to the active diagnostic-events.ndjson file. No new archives are generated by size.

## 8. Diagnostic UI

The Diagnostics destination presents:
- severity-coloured cards (ERROR, WARNING, INFO);
- category and timestamp;
- a readable title and description;
- selected structured detail fields;
- View raw event line / Copy raw line actions;
- View raw NDJSON file / Copy full file actions;
- Refresh and Export All Logs controls.

A raw event line is the individual event JSON object represented by a card. The UserService reader adds the original on-disk line to the response as the in-memory `__rawLine` field. DiagnosticEventReader uses that exact line for the card's raw JSON view when it is present; it falls back to serializing the parsed object only if the field is absent. The raw-file viewer is different: it returns the exact active file contents without parsing, pretty-printing, or re-serializing them.

The raw-file AIDL interface is read-only and transfers the file in bounded 48 KiB chunks to stay below Binder transaction limits. It does not change the on-disk file. A large NDJSON file can consume substantial memory when loaded into a String and rendered in Compose. This is a presentation/runtime resource consideration, not a file-size cap. For very large histories, Export All Logs is the better way to inspect the data externally.

Folder selection is a separate concern: the Save locations UI uses `ACTION_OPEN_DOCUMENT_TREE` to resolve a local external-storage path. It does not use the selected document URI as a SAF writer and does not change the no-SAF-fallback rule in this storage policy. See [Save locations and filesystem layout](save-locations-and-storage-layout.md).

## 9. Connection lifecycle diagnostics

ScreenshotUserServiceManager owns connection diagnostics. While connected, it records through the UserService. When disconnected, it attempts ReportStorage's all-files fallback. If that fails because all-files access is unavailable, it keeps the event in an in-memory pending queue and retries after reconnection.

The pending queue is not a replacement for disk persistence and cannot survive app-process death. It exists only to preserve connection details during a temporary outage when no durable writer is available. It must not cause screenshot capture to continue without Shizuku.

See [Capture report lifecycle and recovery](report-lifecycle-and-recovery.md) for the pending capture journal, AtomicFile report writes, interrupted-capture recovery, and report exports.

## 10. Developer rules

When adding storage code:

1. Decide whether the data is a screenshot artifact or a report/diagnostic artifact.
2. Screenshot artifacts must stay entirely in the UserService.
3. Report/diagnostic artifacts must use ReportStorage from the app process or CaptureReportStore from the UserService.
4. App-process writes must pass through ReportStorage.directStore(), which enforces All files access.
5. Do not add SAF, document-tree, MediaStore, or ContentResolver fallback paths.
6. Every successful direct fallback must be visible in diagnostics and through a toast.
7. If no writer is available, return/show a real failure. Never fabricate a persisted event.
8. Do not reintroduce a diagnostic file-size cap or size-triggered rotation.
9. Preserve NDJSON line boundaries and existing event records.
10. Update docs/diagnostics.md, this document, and the manual verification checklist when the policy changes.

## 11. Failure matrix

| Shizuku operation | All files access | Expected behavior |
|---|---|---|
| Succeeds | Either | Use Shizuku; no fallback toast |
| Unavailable/fails | Granted | Use direct app-process file access; write fallback marker; show fallback toast |
| Unavailable/fails | Not granted | Do not write through another API; show failure toast; log to Android log; report persistence failure |
| Screenshot capture | Granted | Still fail if Shizuku is unavailable |
| Screenshot capture | Not granted | Still fail if Shizuku is unavailable |

## 12. Verification checklist

- Stop Shizuku while All files access is granted; trigger a diagnostic event and confirm both the fallback marker and requested event appear in diagnostic-events.ndjson.
- Confirm a toast identifies the direct-storage fallback.
- Repeat with All files access revoked; confirm a failure toast and no claim of persistence.
- Re-enable Shizuku and confirm writes return to the UserService.
- Capture with Shizuku disconnected and All files access granted; confirm no screenshot or XMP fallback is attempted.
- Confirm report save/list/export use the direct fallback when Shizuku is unavailable.
- Confirm raw event line view contains one JSON object.
- Confirm raw file view matches the active NDJSON bytes and does not pretty-print them.
- Append enough events to exceed 5 MiB; confirm the active file remains in place and new lines are appended rather than rotated.
- Confirm old archive files remain readable.
- Build and install the app, then perform these tests on a real device. Source changes alone do not establish runtime success.
