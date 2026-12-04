# App screens, UI state, and preferences

## Scope

This document describes the user-facing screens and the app-side state model as implemented on `main`. The UI is primarily Jetpack Compose, hosted by the Android `MainActivity`.

The principal files are:

- `MainActivity.java` — Android lifecycle, permission requests, app actions, asynchronous work, and connection observation.
- `MainScreen.kt` — Compose destinations and visual presentation.
- `MainScreenState.kt` — observable state and the `MainScreenActions` interface.
- `AppTheme.kt` — shared Compose theme.
- `FloatingAssistantMenu.kt` — the separate Compose menu shown in the overlay window.

## Navigation

The main screen has three primary destinations:

1. **Capture** — screenshot action, connection/setup information, floating-overlay switch, active save location, PNG compression, and latest report.
2. **History** — saved capture reports, search, report details, and export actions.
3. **More** — links to Save locations and System.

On narrower layouts, primary navigation appears along the bottom. At a screen width of at least 720 dp, the app uses a navigation rail. The History destination switches to a two-pane list/detail layout at a width of at least 900 dp; on narrower layouts, selecting a report opens its detail view with a back action.

The Save locations and System destinations are reached through More. The System destination is the Diagnostics screen.

## Capture destination

The capture button is enabled only when the shared Shizuku UserService is connected and a capture is not already in progress. The button does not attempt to perform a screenshot through the app-process storage fallback.

The screen also shows:

- Shizuku connection/setup status and, when present, the detailed connection error;
- a link to authorize Screenshot in Shizuku when authorization is missing;
- a retry action when the manager is not connected and is not already connecting;
- overlay permission guidance;
- the floating overlay on/off switch;
- the active save-location name and path;
- PNG compression level from 0 through 9;
- the latest loaded capture report.

The compression default is level 1. The slider stores an integer value and the app clamps it to the supported range.

## History destination

History displays the number of loaded reports, status totals, a search field, refresh, Export reports, and Export logs.

Search is a case-insensitive substring match across the report status, source, category name, screenshot path, and original report JSON text.

Selecting a report displays:

- status, category, source, and capture time;
- screenshot filename, current file size, file-existence state, path, and save location;
- compression level and capture ID;
- foreground package and activity, when recorded;
- assistant-timer details, when the report represents a timer capture;
- XMP verification and metadata-write duration, when present;
- measured performance values and image dimensions/byte counts, when available;
- the original persisted report JSON and a Copy JSON action.

The screenshot's current existence and file size are checked when reports are read. They are not immutable historical facts. A screenshot may have been moved or deleted since its report was written.

## System / Diagnostics destination

The Diagnostics screen contains:

- the current Shizuku/UserService status panel;
- runtime information (Android build display string, available CPU cores, and app heap usage);
- the diagnostic logging pause/resume switch;
- recent interpreted diagnostic events;
- a refresh action;
- an explanation of the optional All files access fallback;
- a raw active NDJSON file viewer and Copy full file action;
- a native metadata self-test action;
- Export logs.

The recent-event response is limited to 150 events by the current callers. The storage reader supports a bounded maximum of 500. The raw-file viewer is different: it requests the complete active `diagnostic-events.ndjson` file and assembles it in the app process. Large files can consume substantial memory when displayed or copied.

Each diagnostic card can show the event's severity, category, timestamp, friendly title/description, selected structured details, and a raw event-line inspection/copy action.

The native metadata self-test creates a small PNG in the app's private files directory and calls the native XMP self-test. It is not a screenshot capture and does not test the Shizuku screenshot pipeline.

## UI state model

`MainScreenStateHolder` owns one Compose-observable `MainScreenState`. It updates the state by copying the immutable data class. Compose observes that state and redraws affected UI.

The state includes:

- overlay permission and All files access status;
- overlay enabled state;
- Shizuku availability, authorization, connection state, user-readable message, and error;
- capture message and in-progress state;
- PNG compression level;
- saved categories and active category ID;
- loaded reports and loading state;
- interpreted diagnostic events and raw response JSON;
- diagnostic read errors/loading state;
- diagnostic logging enabled/loading state;
- raw diagnostic file contents/loading/error;
- a one-shot folder-picker result;
- a dismissible notice.

The state holder does not own the Android Activity lifecycle or the Shizuku binding. Those remain in `MainActivity` and `ScreenshotUserServiceManager`.

## Persisted app preferences

The app uses the SharedPreferences file named `floating_overlay` for several settings.

| Preference | Default / behavior | Owner |
|---|---|---|
| `compression_level` | Defaults to 1; clamped to 0–9 | MainActivity and FloatingOverlayService |
| `overlay_enabled` | Defaults to true | MainActivity and FloatingOverlayService |
| `diagnostic_logging_enabled` | UI cache; defaults to true and is refreshed from the shared marker through Shizuku or permitted fallback | MainActivity and ScreenshotUserServiceManager |
| `button_x`, `button_y` | Saved floating-button coordinates | FloatingOverlayService |
| `assistant_timer_*` | Timer end/start/duration and selected category snapshot | FloatingOverlayService |
| `notification_permission_requested` | Prevents repeatedly requesting notification permission | MainActivity |

Category definitions and active category selection are stored separately in SharedPreferences file `capture_categories`, under `categories_json` and `active_category_id`.

The authoritative diagnostic pause state is not the SharedPreferences cache. It is the shared `.diagnostics-paused` marker beside the NDJSON file. This lets the UserService and permitted app-process fallback consult the same setting.

## Asynchronous work

MainActivity performs capture, report reads/writes, diagnostic reads/writes, raw-file reads, and exports away from the main UI thread, then posts UI updates through its main-thread Handler.

The UserService manager serializes its diagnostic persistence work through a single-thread executor. The overlay has its own single-thread capture executor. ScreenshotCaptureEngine itself is synchronized, so its capture pipeline does not execute two captures concurrently.

## What the UI does not imply

- A visible overlay does not mean Shizuku is connected.
- All files access does not enable screenshot capture.
- A report's existence does not prove the screenshot file still exists.
- A successful native metadata self-test does not prove a full real-device screenshot capture has been tested.
- A GitHub Actions APK build does not prove runtime behavior on a physical Android device.
