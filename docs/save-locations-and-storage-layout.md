# Save locations, categories, and filesystem layout

## Default locations

The default screenshot destination and shared report/diagnostic root are:

`/storage/emulated/0/Pictures/Screenshot Test`

The shared report store creates:

- `reports/` — capture report JSON and pending-capture records;
- `diagnostic-events.ndjson` — active diagnostic event history;
- `.diagnostics-paused` — present only while diagnostic logging is paused;
- export files such as `All_Reports_*.json` and `All_Logs_*.json`.

Screenshots are written directly into the selected screenshot destination folder. A user-created category can point to a different absolute folder. Reports, diagnostic history, and exports continue to use the shared default root; selecting a different screenshot category does not relocate the report or diagnostic store.

The app-process ReportStorage fallback also uses the fixed shared root. It does not follow the currently selected screenshot category.

## Category data model

`CaptureCategoryStore.java` stores category configuration in app-private SharedPreferences file `capture_categories`.

Each category contains:

- a UUID-like ID;
- a display name;
- an absolute filesystem path.

The active category ID is stored separately. If the ID is missing or no longer resolves, the active destination falls back to Default.

The Default category is not stored as a user-created category. Its path is the constant `/storage/emulated/0/Pictures/Screenshot Test`.

## Validation and limits

The current implementation:

- allows at most 30 user-created categories;
- requires a non-empty name;
- limits names to 48 characters;
- rejects duplicate names without regard to letter case;
- requires an absolute path beginning with `/`;
- rejects path components equal to `..`;
- rejects the filesystem root as a destination;
- removes trailing slashes during normalization.

The store validates the path string; it does not prove that the path exists or that the Shizuku UserService can write to it. A capture can still fail if the destination is unavailable or not writable by the UserService identity.

Deleting a category removes only its saved configuration entry. It does not move, delete, or clean up screenshots already saved in that folder. Renaming a category changes its label/path configuration; it does not move files.

## Folder picker behavior

The UI's Browse folders action launches `Intent.ACTION_OPEN_DOCUMENT_TREE`. The returned URI is passed to `CaptureCategoryStore.resolveDocumentsTreePath()`.

That resolver accepts only the Android external-storage DocumentsProvider authority, `com.android.externalstorage.documents`. It reads the tree document ID and maps the `primary` volume to `/storage/emulated/0`, or another named volume to `/storage/<volume>`.

If the URI does not represent a supported local external-storage folder, the UI rejects it and asks the user to choose a device-storage folder or enter an absolute path.

Important distinction: the picker is used to help identify a local filesystem path. The screenshot pipeline does not retain a document URI and write through the Storage Access Framework. ScreenshotCaptureEngine receives a path string and the Shizuku UserService writes to that path. The storage fallback policy does not use SAF, document-tree, or MediaStore as an alternate writer.

The UI also permits manually entering an absolute path. The app does not persist a document-tree URI permission as the screenshot write mechanism.

## When a destination is selected

MainActivity snapshots the active category ID, name, and path for a main-screen capture. FloatingOverlayService does the same for an overlay capture. Assistant Timer captures retain the category snapshot from the moment the timer is started.

The selected directory is passed to the UserService's unified `captureScreenshot(...)` method. ScreenshotCaptureEngine canonicalizes the directory, creates it if necessary, and runs `mkdir -p` under the UserService identity before capture.

## Storage ownership summary

| Artifact | Directory | Normal writer | App-process fallback |
|---|---|---|---|
| Screenshot PNG | Selected category path | UserService/native encoder | No |
| XMP metadata | Inside screenshot PNG | UserService/Exiv2 | No |
| Final screenshot filename | Selected category path | UserService | No |
| Capture reports | Default root `reports/` | UserService/CaptureReportStore | Yes, gated by All files access |
| Pending capture record | Default root `reports/` | UserService/CaptureReportStore | Not created by the screenshot pipeline fallback |
| Active diagnostic NDJSON | Default root | UserService/CaptureReportStore | Yes, gated by All files access |
| Pause marker | Default root | UserService/CaptureReportStore | Yes, gated by All files access |
| Report/log exports | Default root | UserService/CaptureReportStore | Yes, gated by All files access |
| Native self-test PNG | App-private files directory | MainActivity | Not applicable |

The fallback root is fixed. If a user changes the screenshot destination to another folder, that does not change where reports and diagnostics are stored.
