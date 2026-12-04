# Shizuku connection and process lifetime

## What the connection actually is

The app does not keep a raw shell session or a network socket open. It binds to a Shizuku UserService and communicates with that service through Android's Binder IPC mechanism.

The UserService is a separate process. With Shizuku started through ADB it normally runs with Linux UID 2000 (shell); with a root backend it may run as UID 0 or another root-provided identity. It is not the app's ordinary Android application process, even though it is launched for the app.

- Shizuku provides the service-launching and permission mechanism.
- UserService is a service process started through Shizuku.
- Binder is Android's cross-process communication mechanism.
- AIDL describes the methods that the app process can call in the UserService process.
- ServiceConnection delivers connection and disconnection callbacks to the client.

The app's remote interface is IScreenshotUserService.aidl. Its main capture method is captureScreenshot(...). The package-label callback is IScreenshotAppBridge.aidl.

Official references:
- [Shizuku project and API](https://github.com/RikkaApps/Shizuku-API)
- [Android bound services](https://developer.android.com/develop/background-work/services/bound-services)
- [Android Binder overview](https://developer.android.com/develop/background-work/services/bound-services#Binder)
- [Android ServiceConnection](https://developer.android.com/reference/android/content/ServiceConnection)

## The configured UserService identity and lifetime

The manager creates one stable Shizuku.UserServiceArgs:

- component: com.aman.shizukutest/.ScreenshotUserService;
- tag: ScreenshotUserService;
- process suffix: screenshot;
- UserService version: 2;
- daemon(false).

The explicit UserService version is separate from the Android app's versionCode/versionName. It is used by Shizuku to distinguish UserService implementations. Increment it when a service implementation change must force Shizuku to recreate the remote process; the Android app version remains 5.

The important lifetime setting is daemon(false). In Shizuku's UserService API, a non-daemon UserService is tied to the client app process. When the client process dies, Shizuku can stop the UserService as well. The app intentionally uses this mode because the connection should live with the app process rather than outlive it as an independent daemon.

The manager does not persist a Binder object to disk. Binder references are live, process-local objects; they cannot be meaningfully restored after process death. When the app process starts again, the manager creates/binds a new connection.

## Why removing the app from Recents is different from killing the process

The app's floating overlay is implemented by FloatingOverlayService, an Android foreground service in the app process.

The manifest configures it with:

- android:foregroundServiceType="specialUse";
- android:stopWithTask="false";
- a persistent foreground notification;
- START_STICKY from the service when the overlay is enabled.

This means removing the Activity task from Recents does not by itself request that the foreground service stop. The overlay service can continue running in the same app process. Since the Shizuku manager is a process-wide singleton and the UserService uses daemon(false), the existing Binder connection can continue to be reused while that process remains alive.

Important limitations:

- A foreground service is not a separate process. It is a service component running inside the app process unless an explicit process is configured.
- A notification is not a process and does not guarantee permanent execution.
- Android can still terminate a process under system pressure or after user/system action.
- Force stop, the Android active-apps Stop action, reboot, Shizuku shutdown/restart, permission revocation, or a crash can break the connection.
- OEM background-management policies can impose additional restrictions.

Therefore the app promises process-lifetime ownership and reconnection handling, not an immortal connection.

Official references:
- [Android foreground services](https://developer.android.com/develop/background-work/services/foreground-services)
- [Android process lifecycle](https://developer.android.com/guide/components/activities/process-lifecycle)
- [Android service manifest element](https://developer.android.com/guide/topics/manifest/service-element)

## Connection manager ownership

ScreenshotUserServiceManager is the only class that calls Shizuku's UserService bind/unbind APIs during normal operation.

The manager:
1. creates the stable UserService arguments (including tag, process suffix, and UserService version) and one ServiceConnection;
2. subscribes through Shizuku.addBinderReceivedListenerSticky() and Shizuku.addBinderDeadListener();
3. checks Shizuku.pingBinder() and Shizuku.checkSelfPermission() before binding;
4. starts one binding attempt at a time through Shizuku.bindUserService();
5. handles ServiceConnection.onServiceConnected(), onServiceDisconnected(), onBindingDied(), and onNullBinding();
6. converts the returned Binder with IScreenshotUserService.Stub.asInterface();
7. stores the live interface in a process-wide singleton;
8. publishes state changes to listeners;
9. records connection diagnostics and shows connection toasts;
10. retries after a lost/invalidated UserService connection;
11. keeps diagnostic events in a bounded in-memory queue while the UserService is unavailable, then flushes them after reconnection.

The Activity and overlay register/unregister listeners only. They do not own the remote binding and must not unbind it when their own lifecycle ends.

## Connection state machine

| State | Meaning | Main-screen behavior |
|---|---|---|
| CHECKING | Manager is performing its initial availability check | Capture disabled |
| SHIZUKU_UNAVAILABLE | Shizuku binder is not available | Capture disabled; explain that Shizuku must be started |
| PERMISSION_REQUIRED | Shizuku is running but app authorization is missing | Capture disabled; offer authorization |
| CONNECTING | A bind request has been issued | Capture disabled; show connecting state |
| CONNECTED | UserService Binder is alive and usable | Capture enabled |
| RECONNECTING | Existing Binder was lost or invalidated and a retry is being attempted | Capture disabled; explain reconnection |
| FAILED | Availability, permission, or bind operation failed | Capture disabled; show the full error and allow retry |

The manager publishes a snapshot containing the state, user-readable message, full error text, Shizuku availability, permission state, connection state, binding state, and connection generation.

## Toast and diagnostic behavior

A real bind attempt produces a connecting toast and a USER_SERVICE_BIND_REQUESTED diagnostic event. If Android does not deliver onServiceConnected within 15 seconds, the manager enters FAILED, shows a timeout toast, and records USER_SERVICE_BIND_TIMEOUT. A successful callback produces a connected toast and USER_SERVICE_BIND_SUCCEEDED. Failures and connection loss have their own diagnostic events, with exception type and message included where available.

The home screen receives state updates through the manager listener. It does not poll Shizuku continuously.

## Capture behavior while disconnected

- Main screen: capture button is disabled until the manager reports CONNECTED.
- Overlay: the overlay itself stays visible and usable. It is not greyed out because it may gain non-screenshot functions later.
- Overlay screenshot request: if no live UserService Binder exists, the request fails immediately. The app shows a toast, updates the foreground notification, saves a failed capture report when storage permits, queues a diagnostic event, and asks the manager to reconnect in the background. It does not leave the user's capture request waiting for a future connection.

The failed report may be saved by ReportStorage in the ordinary app process if All files access is granted. This is a report-only fallback: it does not capture, receive, or write a screenshot. Normal screenshot creation—including raw-frame handling, PNG encoding, XMP metadata, and final file writing—takes place inside ScreenshotCaptureEngine in the Shizuku UserService. All files access cannot substitute for the Shizuku connection.

## Package-label callback

The Shizuku UserService is not the normal app process and does not have the app's regular PackageManager context. The manager therefore exposes an app-side IScreenshotAppBridge Binder callback.

After the UserService identifies the foreground package ID, it calls getApplicationLabel(packageName) on the app process. The app process uses:

~~~java
PackageManager pm = appContext.getPackageManager();
ApplicationInfo info = pm.getApplicationInfo(packageName, 0);
CharSequence label = pm.getApplicationLabel(info);
~~~

The manifest declares android.permission.QUERY_ALL_PACKAGES so package visibility does not hide arbitrary foreground packages from this lookup. This permission is subject to Google Play's package-visibility policy if the app is distributed through Play. If lookup fails, the package ID is used as a safe fallback and a diagnostic event records the failure.

See [Android package visibility](https://developer.android.com/training/package-visibility) and [PackageManager.getApplicationLabel](https://developer.android.com/reference/android/content/pm/PackageManager#getApplicationLabel(android.content.pm.ApplicationInfo)).
