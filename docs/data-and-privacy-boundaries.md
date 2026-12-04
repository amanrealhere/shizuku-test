# Data and privacy boundaries

## Scope

This document describes data stored locally and information that may appear in screenshots, reports, diagnostic events, and exports. The app is currently intended for the owner's personal use on an Android tablet running Android 14 / Samsung One UI 6.1. No general distribution is planned.

## Screenshot contents and metadata

A screenshot captures the display and can contain anything visible at capture time, including messages, account details, notifications, and documents. The app does not redact screen content.

The PNG receives five custom XMP properties: AppName, PackageName, ActivityName, CaptureDateTime, and PackageActivity. The UserService obtains package/activity identity; the app process resolves the friendly app label through its PackageManager callback.

## Capture reports

Reports may contain capture UUID/timestamps, source, category name/path, screenshot path/name, image dimensions, pixel format, compression level, byte counts, foreground package/activity, timer values, performance measurements, XMP status, and success/failure/interruption details.

Reports are stored below the shared default root in reports/. A report is not the screenshot itself and does not guarantee that the image still exists.

## Diagnostic events

Diagnostic NDJSON records include event name, severity, category, timestamps, process/thread identifiers, app version, Android API level, device manufacturer/model, optional capture ID, and event-specific details. Depending on the event, details can include paths, package/activity identifiers, connection state, exception messages/stack traces, and timing measurements.

Do not add passwords, access tokens, authentication secrets, private message content, or screenshot pixel content to diagnostic details.

Logging is enabled by default and can be paused. Pausing suppresses ordinary new diagnostic appends but does not delete history or stop screenshot/report operations.

## Local storage and exports

The shared root is:

/storage/emulated/0/Pictures/Screenshot Test

It contains diagnostic-events.ndjson, reports/, the optional .diagnostics-paused marker, and export files. User-created categories change the screenshot destination only; reports and diagnostics remain under the shared root.

Export All Reports and Export All Logs can contain identifiers, paths, device details, timestamps, and failure information. The raw diagnostic viewer may display a large amount of such information.

## Process boundaries and permissions

Normal report/diagnostic persistence uses the Shizuku UserService. ReportStorage may use app-process filesystem access if All files access is granted. This fallback does not write screenshots.

The manifest does not declare Android INTERNET permission. This source-level observation does not imply that the GitHub Actions runner is offline; the workflow downloads build dependencies and test signing inputs.

The manifest declares MANAGE_EXTERNAL_STORAGE, QUERY_ALL_PACKAGES, SYSTEM_ALERT_WINDOW, and special-use foreground-service permissions for the functions documented in permissions-and-platform-integration.md.

## Test-build signing arrangement

The Actions workflow intentionally uses the owner's public test signing key and matching certificate for development/test APKs. The owner selected this temporary arrangement for the personal-use development phase. A proper final build is planned as a separate local process.

See [Test-build signing inputs and artifact lifecycle](test-signing-and-build-artifacts.md). This description records the project's intended use and does not change the workflow.

## Repository artifacts

The repository contains a logs directory and a checked-in crash-log file. Its contents were not part of this documentation-to-code review. Diagnostic exports and crash logs can contain device identifiers, package names, paths, timestamps, and exception details.
