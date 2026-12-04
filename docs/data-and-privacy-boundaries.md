# Data and privacy boundaries

## Purpose

This document describes what the current app stores locally and what information may appear in screenshots, capture reports, diagnostic events, and exports. It is based on the implementation on `main`, not a promise about every future version.

## Screenshot contents and metadata

A screenshot is a capture of the display. It can contain whatever was visible on screen at the time, including personal messages, account details, notifications, documents, or other sensitive content. The app does not redact or classify that screen content in the capture pipeline.

The app also writes XMP metadata into the PNG. Current custom properties include:

- the foreground app's human-readable label;
- the foreground package ID;
- the fully qualified foreground activity class;
- the capture date/time;
- a combined package/activity value.

The foreground package and activity are obtained by the UserService. The app process resolves the human-readable label through its PackageManager callback.

## Capture reports

Capture reports may contain:

- capture UUID and timestamps;
- capture source (Main Activity, Floating Overlay, or Assistant Timer);
- selected category name/path;
- screenshot path and filename;
- image dimensions, pixel format, compression level, and byte counts;
- foreground package and activity;
- timer duration and elapsed-before-capture values;
- capture and UI timing measurements;
- XMP verification status and metadata write duration;
- success, failure, or interruption status;
- the original textual result and failure information embedded in the report text.

Report files are stored locally below the shared default root in `reports/`. They are not the screenshot image itself.

## Diagnostic events

Diagnostic NDJSON records include common environment fields such as:

- event name, severity, category, timestamps, process ID, and thread name;
- app version and Android API level;
- device manufacturer and model;
- optional capture ID;
- structured event-specific details.

Depending on the event, details can include package/activity identifiers, filesystem paths, connection state, exception class/message, stack traces, timing measurements, or native error results.

Do not add passwords, access tokens, authentication secrets, private message content, or screenshot pixel content to diagnostic details. Avoid adding personal data unless it is necessary to diagnose a specific failure and the user has been informed.

Diagnostic logging is enabled by default and can be paused from Diagnostics. Pausing prevents new ordinary diagnostic appends but does not delete earlier records or stop screenshot capture/report saving.

## Local storage and exports

The current shared root is:

`/storage/emulated/0/Pictures/Screenshot Test`

It contains the active diagnostic NDJSON file, reports subdirectory, optional pause marker, and generated exports. User-created categories change the screenshot destination only; they do not move reports or diagnostics.

Export All Reports creates an archive of supported report JSON. Export All Logs creates an archive of diagnostic events and malformed lines. These exports can contain the same identifiers, device details, paths, and failure information described above. Treat exported files as potentially sensitive.

The raw diagnostic viewer reads the active NDJSON file. It can display a large amount of device and failure information. Use Copy and Export actions deliberately, especially before sharing data publicly.

## Process boundaries

Screenshot capture and normal report/diagnostic persistence are performed by the Shizuku UserService process. When the UserService cannot complete a report/diagnostic storage operation, ReportStorage may use app-process filesystem access if All files access is granted.

The app does not declare the Android INTERNET permission in its current manifest. This is a source-level manifest observation, not a claim that the GitHub Actions build environment is offline: the build workflow downloads dependencies and signing material.

## Broad Android permissions

The manifest declares permissions with significant access implications:

- MANAGE_EXTERNAL_STORAGE — broad shared-file access for the optional app-process fallback;
- QUERY_ALL_PACKAGES — broad package visibility for foreground app labels;
- SYSTEM_ALERT_WINDOW — draw the floating overlay above other apps;
- special-use foreground service permissions — keep the overlay service running as a foreground service.

These permissions should be reviewed against the intended distribution channel and the actual user-facing core functionality.

## Repository and release security observations

The current release workflow downloads an unencrypted APK signing private key from a public GitHub repository. Treat that key as compromised. See [Build, signing, and release workflow](release-and-ci.md).

The repository tree also contains `logs/crash-log-3dec26.txt`. This audit did not inspect the contents of that file. Before keeping it in a public repository, review it for personal data, package identifiers, filesystem paths, device identifiers, stack traces, tokens, or other information that should not be public.

## User-facing guidance

Before asking a user to share reports or logs:

1. explain that they may include device/app identifiers, paths, timestamps, and exception details;
2. ask them to inspect or redact the export where appropriate;
3. avoid requesting screenshots or logs that contain unrelated personal content;
4. never ask the user to publish signing keys, credentials, or tokens.
