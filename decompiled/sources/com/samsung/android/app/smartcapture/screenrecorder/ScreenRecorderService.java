package com.samsung.android.app.smartcapture.screenrecorder;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.provider.Settings;
import android.service.quicksettings.TileService;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.WindowManager;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector;
import com.samsung.android.app.smartcapture.baseutil.device.TentStateManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.MilliWatch;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.systemservices.SystemInputManager;
import com.samsung.android.app.smartcapture.baseutil.systemservices.SystemNotificationManager;
import com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver;
import com.samsung.android.app.smartcapture.baseutil.user.UserSwitchUtils;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialResizableCropView;
import com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionManager;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraAvailabilityMonitor;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview.CircleCameraTextureView;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.RecordingAudioManager;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorder;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.common.ScreenRecorderDefine;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder;
import com.samsung.android.app.smartcapture.screenrecorder.util.AudioUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Booster;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.SamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.screenrecorder.view.AnnotationView;
import com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;
import com.samsung.android.app.smartcapture.screenrecorder.view.RecordedAreaBoundary;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import fi.RunnableC4741b;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p228j.DialogInterfaceC5952n;
import p347oj.RunnableC7882a;
import p436s.C9358a;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderService extends Service {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f13990c = 0;

    /* JADX INFO: renamed from: a */
    public boolean f13991a = false;

    /* JADX INFO: renamed from: b */
    public ScreenRecorderController f13992b = null;

    /* JADX INFO: renamed from: a */
    public final void m7045a(boolean z9) {
        ProcessStateManager.f13872c.getClass();
        ProcessStateManager processStateManager = ProcessStateManager.f13873d;
        if (processStateManager == null) {
            processStateManager = new ProcessStateManager(0);
            ProcessStateManager.f13873d = processStateManager;
        }
        ArrayList arrayList = processStateManager.f13875b;
        Log.m7175a("ProcessStateManager", "setForegroundProcess (" + z9 + ") is requested from ScreenRecorderService");
        if (!z9) {
            arrayList.remove("ScreenRecorderService");
        } else if (!arrayList.contains("ScreenRecorderService")) {
            arrayList.add("ScreenRecorderService");
        }
        boolean z11 = !arrayList.isEmpty();
        Log.m7175a("ProcessStateManager", "Foreground services " + arrayList + ", is important : " + z11);
        Object systemService = getSystemService("activity");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        SepWrapper.ActivityManager.m6638b((ActivityManager) systemService, processStateManager.f13874a, Process.myPid(), z11);
    }

    /* JADX INFO: renamed from: b */
    public final void m7046b(KeyguardManager keyguardManager, Intent intent) {
        Intent intent2 = new Intent(this, (Class<?>) ScreenRecorderService.class);
        intent2.setAction("com.samsung.android.app.screenrecorder.ACTION_START");
        intent2.putExtra("startFromKeyguard", true);
        if (ScreenRecorderUtils.m7200f()) {
            intent2.putExtra("key_from", "from_external_dex_quick_panel");
            intent2.putExtra("external_dex_display_id", RecorderStatusManager.f13877f.f13879b);
        }
        keyguardManager.semSetPendingIntentAfterUnlock(PendingIntent.getService(this, 0, intent2, 201326592), intent);
        Log.m7178d("ScreenRecorderService", "onStartCommand: stopping the service");
        stopSelf();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ScreenRecorderController screenRecorderController = this.f13992b;
        screenRecorderController.getClass();
        if (!ScreenRecorderUtils.m7200f() && (screenRecorderController.f13887D2 != configuration.orientation || screenRecorderController.f13888E2 != configuration.densityDpi || screenRecorderController.f13889F2 != configuration.screenHeightDp || screenRecorderController.f13890G2 != configuration.screenWidthDp)) {
            StringBuilder sb2 = new StringBuilder("configuration changed, orientation = ");
            sb2.append(configuration.orientation == 2 ? "LANDSCAPE" : "PORTRAIT");
            sb2.append(", densityDpi = ");
            sb2.append(configuration.densityDpi);
            sb2.append(", screenHeight = ");
            sb2.append(configuration.screenHeightDp);
            sb2.append(", screenWidth = ");
            sb2.append(configuration.screenWidthDp);
            Log.m7178d("ScreenRecorderController", sb2.toString());
            CountdownView countdownView = screenRecorderController.f13926e;
            Rect rectM6336r = DeviceUtils.m6336r(countdownView.f14467a);
            countdownView.f14478l = rectM6336r != null ? rectM6336r.height() : 0;
            countdownView.f14479m = rectM6336r != null ? rectM6336r.width() : 0;
            if (countdownView.f14480n) {
                countdownView.m7217a();
            }
            screenRecorderController.f13928f.m7237M(false, configuration);
            screenRecorderController.f13928f.m7245i();
            if (ScreenRecorderUtils.m7203i()) {
                PartialRecordingController partialRecordingController = screenRecorderController.f13891H;
                if (partialRecordingController.f14010i) {
                    Rect rectM6336r2 = DeviceUtils.m6336r(partialRecordingController.f14002a);
                    AbstractC6405j.m14277e(rectM6336r2, "getMaximumWindowBounds(...)");
                    partialRecordingController.f14004c = rectM6336r2;
                    WindowManager.LayoutParams layoutParams = partialRecordingController.f14007f;
                    if (layoutParams == null) {
                        AbstractC6405j.m14283k("partialViewParams");
                        throw null;
                    }
                    layoutParams.width = partialRecordingController.m7052a().width();
                    WindowManager.LayoutParams layoutParams2 = partialRecordingController.f14007f;
                    if (layoutParams2 == null) {
                        AbstractC6405j.m14283k("partialViewParams");
                        throw null;
                    }
                    layoutParams2.height = partialRecordingController.m7052a().height();
                    WindowManager windowManager = partialRecordingController.f14005d;
                    if (windowManager == null) {
                        AbstractC6405j.m14283k("windowManager");
                        throw null;
                    }
                    PartialResizableCropView partialResizableCropViewM7053b = partialRecordingController.m7053b();
                    WindowManager.LayoutParams layoutParams3 = partialRecordingController.f14007f;
                    if (layoutParams3 == null) {
                        AbstractC6405j.m14283k("partialViewParams");
                        throw null;
                    }
                    windowManager.updateViewLayout(partialResizableCropViewM7053b, layoutParams3);
                    partialRecordingController.m7059h();
                    partialRecordingController.m7058g();
                }
            }
            if (screenRecorderController.f13903Q) {
                if (screenRecorderController.f13888E2 != configuration.densityDpi) {
                    FloatingCameraView floatingCameraView = screenRecorderController.f13898M;
                    CircleCameraTextureView circleCameraTextureView = floatingCameraView.f14105L;
                    if (circleCameraTextureView != null) {
                        floatingCameraView.f14104H.removeView(circleCameraTextureView);
                        floatingCameraView.f14105L = null;
                    }
                    floatingCameraView.m7077g();
                    screenRecorderController.f13903Q = false;
                    screenRecorderController.f13909V1 = false;
                    screenRecorderController.m7031t();
                } else {
                    screenRecorderController.f13898M.m7081k();
                }
            }
            screenRecorderController.f13887D2 = configuration.orientation;
            screenRecorderController.f13888E2 = configuration.densityDpi;
            screenRecorderController.f13889F2 = configuration.screenHeightDp;
            screenRecorderController.f13890G2 = configuration.screenWidthDp;
        }
        if (screenRecorderController.m7020i()) {
            screenRecorderController.f13886C2.dismiss();
            screenRecorderController.m7033v();
        }
        boolean zM6321j0 = DeviceUtils.m6321j0(screenRecorderController.f13918a);
        if (screenRecorderController.f13892H2 == zM6321j0 || ScreenRecorderUtils.m7200f()) {
            return;
        }
        screenRecorderController.f13892H2 = zM6321j0;
        screenRecorderController.m7014C();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.m7178d("ScreenRecorderService", "onCreate");
        MilliWatch milliWatch = new MilliWatch();
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13071l) {
            TentStateManager.m6373a(this).m6375c();
        }
        this.f13992b = new ScreenRecorderController(this);
        milliWatch.m6519a("[SC_SR_PF_ST][RS_onCreate]");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        DisplayManager displayManager;
        ScreenRecorderController screenRecorderController = this.f13992b;
        if (screenRecorderController.f13923c3) {
            BroadcastReceiver broadcastReceiver = screenRecorderController.f13944n3;
            if (broadcastReceiver != null) {
                try {
                    screenRecorderController.f13918a.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException e2) {
                    Log.m7176b("ScreenRecorderController", e2.toString());
                }
            }
            BroadcastReceiver broadcastReceiver2 = screenRecorderController.f13946o3;
            if (broadcastReceiver2 != null) {
                try {
                    screenRecorderController.f13918a.unregisterReceiver(broadcastReceiver2);
                } catch (IllegalArgumentException e11) {
                    Log.m7176b("ScreenRecorderController", e11.toString());
                }
            }
            CameraAvailabilityMonitor cameraAvailabilityMonitor = screenRecorderController.f13935j2;
            if (cameraAvailabilityMonitor != null) {
                cameraAvailabilityMonitor.f14093f.remove(screenRecorderController.f13955s3);
                CameraAvailabilityMonitor cameraAvailabilityMonitor2 = screenRecorderController.f13935j2;
                cameraAvailabilityMonitor2.f14092e.post(new RunnableC7882a(cameraAvailabilityMonitor2, 1));
            }
            screenRecorderController.f13918a.getContentResolver().unregisterContentObserver(screenRecorderController.f13936j3);
            screenRecorderController.f13918a.getContentResolver().unregisterContentObserver(screenRecorderController.f13934i3);
            screenRecorderController.f13918a.getContentResolver().unregisterContentObserver(screenRecorderController.f13938k3);
            UserSwitchUtils.m6715b(screenRecorderController.f13950q3);
            Log.m7178d("ScreenRecorderController", "unregisterExternalEventDetector");
            screenRecorderController.f13910V2.m6364b(screenRecorderController.f13929f3);
            screenRecorderController.f13918a.getContentResolver().unregisterContentObserver(screenRecorderController.f13942m3);
            SepWrapper.SemActivityTaskManager.m6664b(screenRecorderController.f13930g3);
            synchronized (SystemNotificationManager.class) {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("SystemNotificationManager", "Release NotificationManager");
                SystemNotificationManager systemNotificationManager = SystemNotificationManager.f13420b;
                if (systemNotificationManager != null) {
                    systemNotificationManager.f13421a = null;
                    SystemNotificationManager.f13420b = null;
                }
            }
            synchronized (SystemInputManager.class) {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("SystemInputManager", "Release InputManager");
                SystemInputManager systemInputManager = SystemInputManager.f13418b;
                if (systemInputManager != null) {
                    systemInputManager.f13419a = null;
                    SystemInputManager.f13418b = null;
                }
            }
            screenRecorderController.f13923c3 = false;
            if ((DeviceUtils.m6341t0() || ScreenRecorderUtils.m7200f()) && (displayManager = screenRecorderController.f13884A2) != null) {
                try {
                    displayManager.unregisterDisplayListener(screenRecorderController.f13932h3);
                } catch (IllegalArgumentException e12) {
                    Log.m7176b("ScreenRecorderController", e12.toString());
                }
            }
        }
        TileService.requestListeningState(this, new ComponentName(getApplicationContext(), "com.samsung.android.app.screenrecorder.view.RecordScreenTile"));
        sendBroadcast(new Intent("com.samsung.android.app.screenrecorder.off"));
        stopForeground(true);
        m7045a(false);
        this.f13991a = false;
        this.f13992b.m7029r(0);
        Log.m7178d("ScreenRecorderService", "onDestroy");
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13071l) {
            TentStateManager.m6373a(this).m6376d();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        Context applicationContext;
        SystemNotificationManager systemNotificationManager;
        SystemInputManager systemInputManager;
        Log.m7178d("ScreenRecorderService", "onStartCommand");
        MilliWatch milliWatch = new MilliWatch();
        if (Rune.f13065i) {
            Log.m7178d("ScreenRecorderService", "This is unpack device. stop scroll capture operation");
            Toast.makeText(getBaseContext(), R.string.cannot_record_screen_title, 1).show();
            stopSelf();
            return 2;
        }
        int i13 = 4;
        try {
            Log.m7178d("ScreenRecorderService", " >>>>> App Version : " + getPackageManager().getPackageInfo(getPackageName(), 4).versionName + " <<<<< ");
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m7176b("ScreenRecorderService", e2.getMessage());
        }
        if (!Rune.f13079p) {
            Log.m7178d("ScreenRecorderService", "This model does not support Screen Recorder. Stop service!");
            stopSelf();
            milliWatch.m6519a("[SC_SR_PF_END][RS_onStopCommand]");
            return 2;
        }
        if (intent == null) {
            Log.m7180f("ScreenRecorderService", "onStartCommand : null intent, ignore");
            return 2;
        }
        String action = intent.getAction();
        if ("com.samsung.android.app.screenrecorder.ACTION_START".equals(action) && this.f13991a && getApplicationContext() != null) {
            Log.m7178d("ScreenRecorderService", "onStartCommand : ACTION_START, service is already running");
            milliWatch.m6519a("[SC_SR_PF_ST][RS_onStartCommand]");
            return 2;
        }
        if ("from_external_dex_quick_panel".equals(intent.getStringExtra("key_from"))) {
            RecorderStatusManager recorderStatusManager = RecorderStatusManager.f13877f;
            recorderStatusManager.m7007b(4);
            int intExtra = intent.getIntExtra("external_dex_display_id", -1);
            Log.m7178d("RecorderStatusManager", "setExternalDexDisplayId: " + intExtra);
            recorderStatusManager.f13879b = intExtra;
        } else if (DeviceUtils.m6339s0(this)) {
            RecorderStatusManager.f13877f.m7007b(1);
        } else {
            RecorderStatusManager.f13877f.m7007b(0);
        }
        ScreenRecorderController screenRecorderController = this.f13992b;
        if (!screenRecorderController.f13923c3) {
            screenRecorderController.f13923c3 = true;
            if (ScreenRecorderUtils.m7206l()) {
                screenRecorderController.f13918a = new ContextThemeWrapper(ContextUtil.m7173b(screenRecorderController.f13920b.getApplicationContext()), R.style.AppTheme);
            } else if (ScreenRecorderUtils.m7200f()) {
                Context applicationContext2 = screenRecorderController.f13920b.getApplicationContext();
                Display displayM6353b = DexUtils.m6353b(applicationContext2, RecorderStatusManager.f13877f.f13879b);
                if (displayM6353b != null) {
                    applicationContext2 = applicationContext2.createDisplayContext(displayM6353b);
                }
                screenRecorderController.f13918a = new ContextThemeWrapper(applicationContext2, R.style.AppTheme);
            } else {
                screenRecorderController.f13918a = new ContextThemeWrapper(screenRecorderController.f13920b.getApplicationContext(), R.style.AppTheme);
            }
            CapturePluginManager capturePluginManager = CapturePluginManager.f12885a;
            ContextThemeWrapper contextThemeWrapper = screenRecorderController.f13918a;
            capturePluginManager.getClass();
            screenRecorderController.f13897L2 = CapturePluginManager.m6222b(contextThemeWrapper, "screenRecorderProvideStartButton");
            Log.m7178d("ScreenRecorderController", "ManualStart = " + screenRecorderController.f13897L2);
            screenRecorderController.f13941m2 = new ScreenRecorder(screenRecorderController.f13918a);
            Configuration configuration = ScreenRecorderUtils.m7200f() ? ContextUtil.m7172a(screenRecorderController.f13918a, 2038).getResources().getConfiguration() : screenRecorderController.f13918a.getResources().getConfiguration();
            screenRecorderController.f13887D2 = configuration.orientation;
            screenRecorderController.f13888E2 = configuration.densityDpi;
            screenRecorderController.f13889F2 = configuration.screenHeightDp;
            screenRecorderController.f13890G2 = configuration.screenWidthDp;
            screenRecorderController.f13892H2 = DeviceUtils.m6321j0(screenRecorderController.f13918a);
            screenRecorderController.f13925d3 = configuration.uiMode & 48;
            screenRecorderController.f13894J2 = Settings.System.getInt(screenRecorderController.f13918a.getContentResolver(), "pen_hovering_pointer", 1) == 1;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.samsung.pen.INSERT");
            Intent intentRegisterReceiver = screenRecorderController.f13918a.registerReceiver(null, intentFilter, 4);
            if (intentRegisterReceiver != null) {
                screenRecorderController.f13893I2 = intentRegisterReceiver.getBooleanExtra("penInsert", false);
            }
            screenRecorderController.f13902P2 = DeviceUtils.m6330o(screenRecorderController.f13918a);
            Log.m7178d("ScreenRecorderController", "FocusedUserId = " + screenRecorderController.f13902P2);
            screenRecorderController.f13904Q2 = TentStateManager.m6373a(screenRecorderController.f13918a).f12988g;
            ContextThemeWrapper contextThemeWrapper2 = screenRecorderController.f13918a;
            synchronized (SystemNotificationManager.class) {
                try {
                    if (SystemNotificationManager.f13420b == null) {
                        SystemNotificationManager systemNotificationManager2 = new SystemNotificationManager();
                        com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("SystemNotificationManager", "Initialize NotificationManager");
                        systemNotificationManager2.f13421a = (NotificationManager) contextThemeWrapper2.getSystemService("notification");
                        SystemNotificationManager.f13420b = systemNotificationManager2;
                    }
                    systemNotificationManager = SystemNotificationManager.f13420b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            screenRecorderController.f13962y2 = systemNotificationManager;
            screenRecorderController.f13911W2 = new C9358a();
            ContextThemeWrapper contextThemeWrapper3 = screenRecorderController.f13918a;
            synchronized (SystemInputManager.class) {
                try {
                    if (SystemInputManager.f13418b == null) {
                        SystemInputManager systemInputManager2 = new SystemInputManager();
                        com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("SystemInputManager", "Initialize InputManager");
                        systemInputManager2.f13419a = (InputManager) contextThemeWrapper3.getSystemService("input");
                        SystemInputManager.f13418b = systemInputManager2;
                    }
                    systemInputManager = SystemInputManager.f13418b;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            screenRecorderController.f13913X2 = systemInputManager;
            final ScreenRecorderController screenRecorderController2 = this.f13992b;
            DisplayManager.DisplayListener displayListener = screenRecorderController2.f13932h3;
            if (DeviceUtils.m6341t0() || ScreenRecorderUtils.m7200f()) {
                DisplayManager displayManager = (DisplayManager) screenRecorderController2.f13918a.getSystemService("display");
                screenRecorderController2.f13884A2 = displayManager;
                if (Build.VERSION.SDK_INT >= 36) {
                    displayManager.registerDisplayListener(screenRecorderController2.f13918a.getMainExecutor(), 6L, displayListener);
                } else {
                    displayManager.registerDisplayListener(displayListener, null);
                }
            }
            screenRecorderController2.f13944n3 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.10
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent2) {
                    byte b9;
                    int intExtra2;
                    MP4Recorder mP4Recorder;
                    int iM7167b;
                    String action2 = intent2.getAction();
                    Log.m7178d("ScreenRecorderController", "onReceive, action = " + action2);
                    if (action2 == null) {
                        return;
                    }
                    switch (action2) {
                        case "android.intent.action.SCREEN_OFF":
                            b9 = 0;
                            break;
                        case "android.samsung.media.action.AUDIO_MODE":
                            b9 = 1;
                            break;
                        case "android.media.VOLUME_CHANGED_ACTION":
                            b9 = 2;
                            break;
                        case "android.media.STREAM_DEVICES_CHANGED_ACTION":
                            b9 = 3;
                            break;
                        case "android.intent.action.CLOSE_SYSTEM_DIALOGS":
                            b9 = 4;
                            break;
                        case "com.samsung.pen.INSERT":
                            b9 = 5;
                            break;
                        case "com.samsung.intent.action.EMERGENCY_STATE_CHANGED":
                            b9 = 6;
                            break;
                        case "com.samsung.keyguard.KEYGUARD_STATE_UPDATE":
                            b9 = 7;
                            break;
                        case "android.intent.action.LOCALE_CHANGED":
                            b9 = 8;
                            break;
                        case "com.samsung.sea.rm.DEMO_RESET_STARTED":
                            b9 = 9;
                            break;
                        case "com.samsung.android.server.power.ACTION_INTERNAL_DISPLAY_OFF_BY_POWERKEY":
                            b9 = 10;
                            break;
                        case "android.intent.action.USER_BACKGROUND":
                            b9 = 11;
                            break;
                        case "android.intent.action.ACTION_SHUTDOWN":
                            b9 = 12;
                            break;
                        default:
                            b9 = -1;
                            break;
                    }
                    ScreenRecorderController screenRecorderController3 = ScreenRecorderController.this;
                    switch (b9) {
                        case 0:
                            break;
                        case 1:
                            int intExtra3 = intent2.getIntExtra("android.samsung.media.extra.AUDIO_MODE", 0);
                            screenRecorderController3.f13948p3 = intExtra3;
                            screenRecorderController3.m7028q(intExtra3 == 3);
                            return;
                        case 2:
                            if (intent2.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", 1) != 3 || (intExtra2 = intent2.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0)) == intent2.getIntExtra("android.media.EXTRA_PREV_VOLUME_STREAM_VALUE", 0)) {
                                return;
                            }
                            screenRecorderController3.getClass();
                            Log.m7178d("ScreenRecorderController", "processMusicVolumeChangeEvent");
                            Log.m7178d("ScreenRecorderController", "SEM_VOLUME_CHANGED_ACTION: STREAM_MUSIC changed: " + intExtra2);
                            ScreenRecorder screenRecorder = screenRecorderController3.f13941m2;
                            if (screenRecorder == null || (mP4Recorder = screenRecorder.f14229d) == null) {
                                return;
                            }
                            mP4Recorder.f14319C = ScreenRecorderDefine.f14269a[intExtra2];
                            return;
                        case 3:
                            if (intent2.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 1) {
                                int intExtra4 = intent2.getIntExtra("android.media.EXTRA_VOLUME_STREAM_DEVICES", -1);
                                RecordingAudioManager recordingAudioManager = screenRecorderController3.f13939l2;
                                if (recordingAudioManager == null) {
                                    Log.m7176b("ScreenRecorderController", "mRecordingAudioManager is null");
                                    return;
                                }
                                if (2 == screenRecorderController3.f13948p3 && recordingAudioManager.m7109a() == 0) {
                                    RecordingAudioManager recordingAudioManager2 = screenRecorderController3.f13939l2;
                                    Log.m7178d("RecordingAudioManager", "getInternalType: mInternalType is " + recordingAudioManager2.f14224b);
                                    if (128 == recordingAudioManager2.f14224b && 1 == intExtra4) {
                                        Log.m7178d("ScreenRecorderController", "Skip processAudioOutputDeviceChangeEvent()");
                                        int iM6640a = SepWrapper.AudioManager.m6640a((AudioManager) screenRecorderController3.f13918a.getSystemService("audio"));
                                        RecordingAudioManager recordingAudioManager3 = screenRecorderController3.f13939l2;
                                        recordingAudioManager3.getClass();
                                        Log.m7178d("RecordingAudioManager", "setInternalType: internalType is " + intExtra4);
                                        recordingAudioManager3.f14224b = intExtra4;
                                        RecordingAudioManager recordingAudioManager4 = screenRecorderController3.f13939l2;
                                        int iM7166a = AudioUtil.m7166a(iM6640a, intExtra4);
                                        recordingAudioManager4.getClass();
                                        Log.m7178d("RecordingAudioManager", "setAudioOutputType is " + iM7166a);
                                        recordingAudioManager4.f14223a = iM7166a;
                                        return;
                                    }
                                }
                                try {
                                    AudioDeviceInfo[] devices = ((AudioManager) screenRecorderController3.f13918a.getSystemService("audio")).getDevices(2);
                                    int length = devices.length;
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < length) {
                                            AudioDeviceInfo audioDeviceInfo = devices[i14];
                                            if (SepWrapper.AudioDeviceInfo.m6639a(audioDeviceInfo) == intExtra4) {
                                                int type = audioDeviceInfo.getType();
                                                Log.m7178d("AudioUtil", "matchedAudioDeviceType :" + type + ", internalType:" + intExtra4);
                                                iM7167b = AudioUtil.m7166a(type, intExtra4);
                                            } else {
                                                i14++;
                                            }
                                            iM7167b = AudioUtil.m7167b(intExtra4);
                                        } else {
                                            iM7167b = AudioUtil.m7167b(intExtra4);
                                        }
                                    }
                                } catch (Exception e11) {
                                    Log.m7176b("AudioUtil", e11.getMessage());
                                }
                                if (iM7167b == 0) {
                                    ScreenRecorderController.m7010a(screenRecorderController3, iM7167b, intExtra4, true);
                                    return;
                                } else {
                                    if (iM7167b == 1) {
                                        ScreenRecorderController.m7010a(screenRecorderController3, iM7167b, intExtra4, false);
                                        return;
                                    }
                                    Log.m7176b("ScreenRecorderController", "SEM_STREAM_DEVICES_CHANGED_ACTION exceptional case :" + iM7167b);
                                    return;
                                }
                            }
                            return;
                        case 4:
                            String stringExtra = intent2.getStringExtra("reason");
                            Log.m7178d("ScreenRecorderController", "ACTION_CLOSE_SYSTEM_DIALOGS reason is " + stringExtra);
                            if ("recentapps".equals(stringExtra) || "homekey".equals(stringExtra)) {
                                boolean zM7020i = screenRecorderController3.m7020i();
                                ScreenRecorderService screenRecorderService = screenRecorderController3.f13920b;
                                if (zM7020i) {
                                    screenRecorderController3.f13886C2.dismiss();
                                    screenRecorderService.stopSelf();
                                }
                                DialogInterfaceC5952n dialogInterfaceC5952n = screenRecorderController3.f13885B2;
                                if (dialogInterfaceC5952n == null || !dialogInterfaceC5952n.isShowing()) {
                                    return;
                                }
                                screenRecorderController3.f13885B2.dismiss();
                                screenRecorderService.stopSelf();
                                return;
                            }
                            return;
                        case 5:
                            boolean booleanExtra = intent2.getBooleanExtra("penInsert", false);
                            Log.m7175a("ScreenRecorderController", "onReceive, penInsert : " + booleanExtra);
                            if (isInitialStickyBroadcast() || ScreenRecorderUtils.m7200f() || screenRecorderController3.f13928f == null) {
                                return;
                            }
                            ScreenRecorderController.m7011c(screenRecorderController3, booleanExtra);
                            return;
                        case 6:
                            int intExtra5 = intent2.getIntExtra("reason", 0);
                            Log.m7180f("ScreenRecorderController", "emergency state changed (reason = " + intExtra5 + ")");
                            if (intExtra5 == 2 || intExtra5 == 3) {
                                screenRecorderController3.m7013B(RecordingStopReason.EMERGENCY_STATE_CHANGED);
                                return;
                            }
                            return;
                        case 7:
                            if (intent2.getBooleanExtra("showing", false)) {
                                if (screenRecorderController3.f13914Y || screenRecorderController3.f13908U2.m7006a() == 1) {
                                    screenRecorderController3.m7013B(RecordingStopReason.DEVICE_LOCKED);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 8:
                            screenRecorderController3.m7037z();
                            if (screenRecorderController3.f13914Y) {
                                FloatingButtonView floatingButtonView = screenRecorderController3.f13928f;
                                int layoutDirection = floatingButtonView.f14538a.getResources().getConfiguration().getLayoutDirection();
                                if (floatingButtonView.f14499B2 != layoutDirection) {
                                    Log.m7175a("FloatingButtonView", "Direction is changed. before : " + floatingButtonView.f14499B2 + ", after : " + layoutDirection);
                                    floatingButtonView.f14499B2 = layoutDirection;
                                    floatingButtonView.f14525R2 = true;
                                    floatingButtonView.f14565o2.setRotation(floatingButtonView.m7248l() ? 180.0f : 0.0f);
                                    if (!floatingButtonView.f14547e3) {
                                        floatingButtonView.m7237M(true, null);
                                    }
                                    int dimensionPixelSize = floatingButtonView.f14538a.getResources().getDimensionPixelSize(R.dimen.screen_recorder_floating_button_small_icon_margin_start);
                                    if (!floatingButtonView.m7248l()) {
                                        dimensionPixelSize = -dimensionPixelSize;
                                    }
                                    floatingButtonView.f14512H2 = dimensionPixelSize;
                                    floatingButtonView.f14511H.setTranslationX(dimensionPixelSize);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 9:
                            Log.m7175a("ScreenRecorderController", "onReceive, Demo Reset");
                            screenRecorderController3.m7013B(RecordingStopReason.EVENT_ETC);
                            return;
                        case 10:
                            if (ScreenRecorderUtils.m7200f()) {
                                return;
                            }
                            break;
                        case 11:
                            Log.m7178d("ScreenRecorderController", "user " + intent2.getExtras().getInt("android.intent.extra.user_handle") + " switch to background");
                            screenRecorderController3.m7013B(RecordingStopReason.ACTION_USER_BACKGROUND);
                            return;
                        case 12:
                            screenRecorderController3.m7013B(RecordingStopReason.EVENT_ETC);
                            return;
                        default:
                            return;
                    }
                    if (ScreenRecorderUtils.m7206l() && ((KeyguardManager) context.getSystemService("keyguard")).isKeyguardSecure() && screenRecorderController3.m7020i()) {
                        screenRecorderController3.f13886C2.dismiss();
                        screenRecorderController3.f13920b.stopSelf();
                    } else if (!ScreenRecorderUtils.m7203i() || screenRecorderController3.f13891H.f14012k) {
                        if (screenRecorderController3.f13914Y || screenRecorderController3.f13908U2.m7006a() == 1) {
                            screenRecorderController3.m7013B(RecordingStopReason.SCREEN_OFF);
                        }
                    }
                }
            };
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.SCREEN_OFF");
            intentFilter2.addAction("com.samsung.android.server.power.ACTION_INTERNAL_DISPLAY_OFF_BY_POWERKEY");
            intentFilter2.addAction("android.intent.action.ACTION_SHUTDOWN");
            intentFilter2.addAction("com.samsung.intent.action.EMERGENCY_STATE_CHANGED");
            intentFilter2.addAction("android.intent.action.LOCALE_CHANGED");
            intentFilter2.addAction("android.intent.action.USER_BACKGROUND");
            intentFilter2.addAction("android.samsung.media.action.AUDIO_MODE");
            intentFilter2.addAction("android.media.VOLUME_CHANGED_ACTION");
            intentFilter2.addAction("android.media.STREAM_DEVICES_CHANGED_ACTION");
            intentFilter2.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            intentFilter2.addAction("com.samsung.pen.INSERT");
            intentFilter2.addAction("com.samsung.sea.rm.DEMO_RESET_STARTED");
            intentFilter2.addAction("com.samsung.keyguard.KEYGUARD_STATE_UPDATE");
            intentFilter2.setPriority(999);
            screenRecorderController2.f13918a.registerReceiver(screenRecorderController2.f13944n3, intentFilter2, 2);
            screenRecorderController2.f13946o3 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.11
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent2) {
                    Log.m7178d("ScreenRecorderController", "onReceive, action = " + intent2.getAction());
                    if ("com.samsung.systemui.intent.action.LTW_CAST_CHIP".equals(intent2.getAction()) && "0".equals(intent2.getStringExtra("com.samsung.systemui.intent.extra.LTW_CAST_CHIP_VISIBILITY"))) {
                        ScreenRecorderController.this.m7013B(RecordingStopReason.ACTION_STOP);
                    }
                }
            };
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction("com.samsung.systemui.intent.action.LTW_CAST_CHIP");
            screenRecorderController2.f13918a.registerReceiver(screenRecorderController2.f13946o3, intentFilter3, "com.samsung.systemui.permission.LTW_CAST_CHIP", null, 2);
            ContentResolver contentResolver = screenRecorderController2.f13918a.getContentResolver();
            Uri uri = Uri.parse("content://settings/system/pen_hovering_pointer");
            ContentObserver contentObserver = screenRecorderController2.f13936j3;
            contentResolver.registerContentObserver(uri, false, contentObserver);
            screenRecorderController2.f13918a.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/pen_digitizer_enabled"), false, contentObserver);
            screenRecorderController2.f13918a.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("mirror_built_in_display"), false, screenRecorderController2.f13934i3);
            if (ScreenRecorderUtils.m7206l()) {
                screenRecorderController2.f13918a.getContentResolver().registerContentObserver(Uri.parse("content://settings/secure/flashlight_enabled"), false, screenRecorderController2.f13938k3);
            }
            Object objM6712m = UserSwitchObserver.m6712m(screenRecorderController2);
            screenRecorderController2.f13950q3 = objM6712m;
            UserSwitchUtils.m6714a(objM6712m);
            Log.m7178d("ScreenRecorderController", "registerExternalEventDetector");
            ExternalEventDetector externalEventDetector = new ExternalEventDetector(screenRecorderController2.f13918a);
            screenRecorderController2.f13910V2 = externalEventDetector;
            externalEventDetector.m6363a(screenRecorderController2.f13929f3);
            screenRecorderController2.f13918a.getContentResolver().registerContentObserver(Settings.System.getUriFor("current_sec_active_themepackage"), false, screenRecorderController2.f13942m3);
            SepWrapper.SemActivityTaskManager.m6663a(screenRecorderController2.f13930g3);
            ScreenRecorderController screenRecorderController3 = this.f13992b;
            FloatingButtonView floatingButtonView = new FloatingButtonView(screenRecorderController3.f13918a);
            screenRecorderController3.f13928f = floatingButtonView;
            floatingButtonView.f14533X2 = screenRecorderController3;
            CountdownView countdownView = new CountdownView(screenRecorderController3.f13918a);
            screenRecorderController3.f13926e = countdownView;
            countdownView.f14477k = screenRecorderController3;
            AnnotationView annotationView = new AnnotationView(screenRecorderController3.f13918a);
            screenRecorderController3.f13924d = annotationView;
            annotationView.f14456h = screenRecorderController3;
            screenRecorderController3.f13953s = new RecordedAreaBoundary(screenRecorderController3.f13918a);
            PartialRecordingController partialRecordingController = new PartialRecordingController(screenRecorderController3.f13918a);
            screenRecorderController3.f13891H = partialRecordingController;
            PartialRecordingController.PartialAreaButtonClickListener partialAreaButtonClickListener = screenRecorderController3.f13940l3;
            AbstractC6405j.m14278f(partialAreaButtonClickListener, "<set-?>");
            partialRecordingController.f14003b = partialAreaButtonClickListener;
            screenRecorderController3.f13937k2 = ScreenRecorderSharePreference.f14444c;
            screenRecorderController3.f13959v2 = new Booster(screenRecorderController3.f13918a);
            screenRecorderController3.m7029r(0);
        }
        if (ScreenRecorderUtils.m7200f()) {
            applicationContext = getApplicationContext();
            Display displayM6353b2 = DexUtils.m6353b(applicationContext, RecorderStatusManager.f13877f.f13879b);
            if (displayM6353b2 != null) {
                applicationContext = applicationContext.createDisplayContext(displayM6353b2);
            }
        } else {
            applicationContext = getApplicationContext();
        }
        if (intent.getBooleanExtra("EXTRA_START_FROM_GAMETOOLS", false)) {
            this.f13992b.f13907T2 = true;
        }
        KeyguardManager keyguardManager = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (ScreenRecorderUtils.m7206l() && "com.samsung.android.app.screenrecorder.ACTION_START".equals(action) && !PermissionManager.m7066b(applicationContext)) {
            Intent intent2 = new Intent();
            intent2.putExtra("showCoverToast", true);
            intent2.putExtra("ignoreKeyguardState", true);
            m7046b(keyguardManager, intent2);
            return 2;
        }
        boolean booleanExtra = intent.getBooleanExtra("startFromKeyguard", false);
        boolean booleanExtra2 = intent.getBooleanExtra("isDeviceUnlocked", false);
        if (keyguardManager.isKeyguardLocked() && !booleanExtra2 && "com.samsung.android.app.screenrecorder.ACTION_START".equals(action) && !booleanExtra) {
            if (keyguardManager.isKeyguardSecure()) {
                Intent intent3 = new Intent();
                intent3.putExtra("afterKeyguardGone", true);
                if (DeviceUtils.m6339s0(applicationContext)) {
                    intent3.putExtra("runOnCover", true);
                    intent3.putExtra("bouncerTimeout", 10000);
                }
                m7046b(keyguardManager, intent3);
                return 2;
            }
            HashMap map = DeviceUtils.f12964a;
            com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("DeviceUtils", "unlockLockScreen");
            new Handler().postDelayed(new RunnableC4741b(applicationContext, i13), 10L);
        }
        C3058g c3058g = new C3058g(this, action, applicationContext, i13);
        if ("com.samsung.android.app.screenrecorder.ACTION_START".equals(action)) {
            Log.m7178d("ScreenRecorderService", "onStartCommand : ACTION_START");
            applicationContext.sendBroadcast(new Intent("com.samsung.android.app.screenrecorder.on.tile"));
            m7045a(true);
            PermissionManager.m7068d(applicationContext, c3058g, false);
            milliWatch.m6519a("[SC_SR_PF_ST][RS_onStartCommand]");
        } else if ("com.samsung.android.app.screenrecorder.ACTION_STOP".equals(action)) {
            Log.m7178d("ScreenRecorderService", "onStartCommand : ACTION_STOP");
            this.f13992b.m7024m(action);
            String stringExtra = intent.getStringExtra("Way to stop");
            if (stringExtra != null) {
                SamsungAnalyticsUtil.m7187c(stringExtra);
            }
            milliWatch.m6519a("[SC_SR_PF_END][RS_onStopCommand]");
        } else if ("com.samsung.android.app.screenrecorder.ACTION_PIP".equals(action)) {
            Log.m7178d("ScreenRecorderService", "onStartCommand : ACTION_PIP");
            this.f13992b.m7024m(action);
            milliWatch.m6519a("[SC_SR_PF_ST][RS_onStartCommand]");
        } else {
            Log.m7176b("ScreenRecorderService", "onStartCommand : Invalid action, stop service");
            stopSelf();
            milliWatch.m6519a("[SC_SR_PF_END][RS_onStopService]");
        }
        this.f13991a = true;
        return 2;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        Log.m7178d("ScreenRecorderService", "onTrimMemory : " + i11);
        super.onTrimMemory(i11);
    }
}
