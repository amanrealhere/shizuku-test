package com.samsung.android.app.settings;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.TentStateManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/settings/SideButtonStarterService;", "Landroid/app/Service;", "<init>", "()V", "Companion", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SideButtonStarterService extends Service {

    /* JADX INFO: renamed from: a */
    public static final LoggerBase f10046a;

    /* JADX INFO: renamed from: b */
    public static final Intent f10047b;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/app/settings/SideButtonStarterService$Companion;", "", "<init>", "()V", "", "INTENT_ACTION", "Ljava/lang/String;", "KEY_SELECTED_ACTION", "SELECTED_ACTION_TAKE_SCREENSHOT", "SELECTED_ACTION_RECORD_SCREEN", "SELECTED_ACTION_SMART_SELECT", "SCREENSHOT_EXECUTOR_INTENT_ACTION", "SCREENSHOT_EXECUTOR_INTENT_PACKAGE", "SCREENSHOT_EXECUTOR_INTENT_EXTRA_KEY_CAPTURED_ORIGIN", "SCREENSHOT_EXECUTOR_INTENT_EXTRA_KEY_CALLING_PACKAGE_NAME", "SCREENSHOT_EXECUTOR_INTENT_EXTRA_KEY_DISPLAY_ID", "SCREENSHOT_EXECUTOR_INTENT_EXTRA_KEY_TYPE", "SCREENSHOT_EXECUTOR_INTENT_PERMISSION", "PACKAGE_NAME", "SIDE_BUTTON_BUNDLE_KEY_OPERATION_METHOD", "AI_SELECT_CALLER_APP_NAME", "AI_SELECT_CALLER_METHOD_BY_POWER_KEY", "Landroid/content/Intent;", "TAKE_SCREENSHOT_INTENT", "Landroid/content/Intent;", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        Logger.f13199a.getClass();
        f10046a = Logger.Companion.m6513b("SideButtonStarterService");
        Intent intent = new Intent("com.samsung.android.capture.ScreenshotExecutor");
        intent.putExtra("capturedOrigin", 100);
        intent.setPackage("android");
        intent.putExtra("callingPackageName", "com.samsung.android.app.smartcapture");
        intent.putExtra("displayId", "0");
        intent.putExtra("type", "Fullscreen");
        f10047b = intent;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        f10046a.mo6511c("onCreate", new Object[0]);
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13071l) {
            TentStateManager.m6373a(this).m6375c();
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        f10046a.mo6511c("onDestroy", new Object[0]);
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13071l) {
            TentStateManager.m6373a(this).m6376d();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        LoggerBase loggerBase = f10046a;
        loggerBase.m6514d("Started", new Object[0]);
        if (intent == null) {
            return 2;
        }
        String stringExtra = intent.getStringExtra("selected_action");
        if (stringExtra != null) {
            loggerBase.m6514d("action: ".concat(stringExtra), new Object[0]);
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != -981662694) {
                if (iHashCode != -302893006) {
                    if (iHashCode == 777739294 && stringExtra.equals("take_screenshot")) {
                        HashMap map = DeviceUtils.f12964a;
                        boolean z9 = Rune.f13071l;
                        Intent intent2 = f10047b;
                        if (z9) {
                            intent2.putExtra("displayId", String.valueOf(DeviceUtils.m6339s0(this) ? 1 : 0));
                        }
                        sendBroadcast(intent2, "com.samsung.permission.CAPTURE");
                    }
                } else if (stringExtra.equals("smart_select")) {
                    String stringExtra2 = intent.getStringExtra("smart_select_operation_method");
                    Intent intent3 = new Intent();
                    String strMo14266i = AbstractC6416u.f28156a.mo14287b(AiAssistSmartSelectActivity.class).mo14266i();
                    AbstractC6405j.m14275c(strMo14266i);
                    intent3.setComponent(new ComponentName("com.samsung.android.app.smartcapture", strMo14266i));
                    if (stringExtra2 != null) {
                        intent3.putExtra("AI_SELECT_CALLER_APP_NAME", "POWER_KEY");
                    }
                    intent3.putExtra("camera_preview_mode", DeviceUtils.m6288M());
                    intent3.setFlags(268697600);
                    startActivity(intent3);
                }
            } else if (stringExtra.equals("record_screen")) {
                if (DeviceUtils.m6339s0(this) && !Rune.f13094w0.contains("LARGESCREEN")) {
                    loggerBase.mo6511c("small cover display, do not launch recording", new Object[0]);
                } else if (DeviceUtils.m6333p0(this, ScreenRecorderService.class.getName())) {
                    loggerBase.mo6511c("side button, stop record", new Object[0]);
                    ScreenRecorderUtils.m7212r(this);
                } else {
                    loggerBase.mo6511c("side button, start service", new Object[0]);
                    ScreenRecorderUtils.m7210p(this, false, false);
                }
            }
        }
        stopSelf();
        return 2;
    }
}
