# Android permissions and platform integration

## App configuration

The current app module uses:

| Setting | Value |
|---|---|
| Namespace / application ID | `com.aman.shizukutest` |
| compileSdk | 36 |
| targetSdk | 35 |
| minSdk | 24 |
| versionCode / versionName | 5 / `5` |
| Java source/target | 17 |
| Kotlin JVM target | 17 |
| Native ABI filter | `arm64-v8a` |

The manifest declares the launcher Activity, the Shizuku provider, and the floating overlay foreground service.

## Permissions declared in AndroidManifest.xml

### MANAGE_EXTERNAL_STORAGE

Purpose: optional app-process fallback for report, diagnostic, history, raw-file, and export operations when the Shizuku UserService cannot complete the operation.

The app checks `Environment.isExternalStorageManager()` on Android API 30 and later. The fallback is not the normal writer and is not used for screenshot PNG creation, XMP writing, or screenshot filename finalization.

This is a highly sensitive Android permission and distribution through Google Play may require a qualifying core use case and policy review. The app currently exposes a link to the app-specific All files access settings screen from Diagnostics when the permission is not granted.

### SYSTEM_ALERT_WINDOW

Purpose: display the floating screenshot button and its assistant menu above other apps.

This is special app access granted through Android Settings, not a normal runtime permission dialog. The app checks `Settings.canDrawOverlays()` before starting the overlay.

### FOREGROUND_SERVICE and FOREGROUND_SERVICE_SPECIAL_USE

Purpose: run the floating overlay service as a foreground service.

The manifest declares the overlay service as `foregroundServiceType=specialUse` and includes the `PROPERTY_SPECIAL_USE_FGS_SUBTYPE` description: persistent floating screenshot control for user-initiated screen captures.

### POST_NOTIFICATIONS

Purpose: show the foreground-service notification normally on Android 13 and later.

MainActivity requests notification permission once, using a SharedPreferences flag. The code comments note that the foreground service can still run if notification permission is denied, although notification visibility may be limited by Android.

### QUERY_ALL_PACKAGES

Purpose: resolve a human-readable label for the foreground package discovered by the Shizuku UserService.

The UserService does not use the app process's normal PackageManager context. It calls back through IScreenshotAppBridge; the app process uses PackageManager.getApplicationInfo() and getApplicationLabel().

This is broad package visibility and may require policy justification for distribution through Google Play.

## Shizuku authorization

Shizuku authorization is checked separately from Android manifest permissions.

ScreenshotUserServiceManager checks:

1. whether Shizuku's server Binder responds to `Shizuku.pingBinder()`;
2. whether this app has Shizuku permission through `Shizuku.checkSelfPermission()`;
3. whether the UserService Binder connection can be established.

The user may need to authorize Screenshot inside Shizuku. This authorization is required for screenshot capture and the normal UserService storage path.

## Shizuku provider and UserService

The manifest declares `rikka.shizuku.ShizukuProvider` with authority `${applicationId}.shizuku`, exported true, and protected by `INTERACT_ACROSS_USERS_FULL`.

ScreenshotUserService is launched through Shizuku's UserService API. It is not declared as an ordinary exported Android service in the manifest. The manager supplies the component, service tag, process suffix, version, and daemon setting through UserServiceArgs.

The app process and UserService communicate through AIDL/Binder. The app-side callback interface is IScreenshotAppBridge.

## Foreground service declaration

FloatingOverlayService is:

- non-exported;
- configured with `stopWithTask=false`;
- declared as a special-use foreground service;
- started only when the saved overlay switch is enabled and overlay access is available.

The service's foreground notification is low importance. On Android 14 and later, the service calls the overload that specifies `FOREGROUND_SERVICE_TYPE_SPECIAL_USE`.

## Backup and package visibility

The application declares `android:allowBackup=false`. It does not declare READ_EXTERNAL_STORAGE or WRITE_EXTERNAL_STORAGE in the current manifest.

The absence of those legacy storage permissions does not mean the app has no shared-storage access: screenshot writes use the Shizuku UserService identity, and the optional app-process fallback uses MANAGE_EXTERNAL_STORAGE.

## Permission combinations

| Shizuku server | Shizuku app authorization | All files access | Expected result |
|---|---|---|---|
| Running | Granted | Either | UserService can connect; normal capture/storage path |
| Stopped | N/A | Granted | No screenshot capture; eligible report/diagnostic operations may use app fallback |
| Stopped | N/A | Not granted | No screenshot capture; app fallback unavailable |
| Running | Missing | Granted | No UserService capture; eligible report/diagnostic operations may use app fallback |
| Running | Granted | Revoked | Normal Shizuku path remains usable; fallback is unavailable if remote storage fails |

Overlay access is independent of Shizuku and All files access. The floating control may remain available while screenshot capture is unavailable.

## Platform behavior is not an absolute guarantee

A foreground service, sticky restart request, notification, or Shizuku binding does not guarantee that Android will keep the app process alive indefinitely. Force stop, process termination, reboot, Shizuku shutdown, permission changes, and OEM policies can interrupt the app.

## Policy-sensitive permissions

Before distributing broadly, review the intended distribution channel's policies for:

- MANAGE_EXTERNAL_STORAGE;
- QUERY_ALL_PACKAGES;
- SYSTEM_ALERT_WINDOW;
- special-use foreground service declarations.

The fact that a permission is technically declared and works on a test device does not establish that a distribution platform will approve its use.
