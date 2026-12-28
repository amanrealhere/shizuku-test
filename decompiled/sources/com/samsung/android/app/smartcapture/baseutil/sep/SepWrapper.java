package com.samsung.android.app.smartcapture.baseutil.sep;

import android.app.SemTaskChangeCallback;
import android.content.ServiceConnection;
import android.media.projection.MediaProjection;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class SepWrapper {

    /* JADX INFO: renamed from: a */
    public static final LoggerBase f13386a;

    public static class ActivityManager {
        /* JADX INFO: renamed from: a */
        public static int m6637a() {
            return android.app.ActivityManager.semGetCurrentUser();
        }

        /* JADX INFO: renamed from: b */
        public static void m6638b(android.app.ActivityManager activityManager, IBinder iBinder, int i11, boolean z9) {
            activityManager.semSetProcessImportant(iBinder, i11, z9);
        }
    }

    public static class AudioDeviceInfo {
        /* JADX INFO: renamed from: a */
        public static int m6639a(android.media.AudioDeviceInfo audioDeviceInfo) {
            return audioDeviceInfo.semGetInternalType();
        }
    }

    public static class AudioManager {
        /* JADX INFO: renamed from: a */
        public static int m6640a(android.media.AudioManager audioManager) {
            return audioManager.semGetCurrentDeviceType();
        }

        /* JADX INFO: renamed from: b */
        public static int m6641b(int i11) {
            return android.media.AudioManager.semGetDeviceOut(i11);
        }

        /* JADX INFO: renamed from: c */
        public static int m6642c() {
            return android.media.AudioManager.semGetStreamType(5);
        }

        /* JADX INFO: renamed from: d */
        public static boolean m6643d(android.media.AudioManager audioManager) {
            return audioManager.semIsRecordActive(1);
        }
    }

    public static class Configuration {
        /* JADX INFO: renamed from: a */
        public static int m6646a(android.content.res.Configuration configuration) {
            return configuration.semDisplayDeviceType;
        }
    }

    public static class Context {
        /* JADX INFO: renamed from: a */
        public static void m6647a(android.content.Context context, android.content.Intent intent, ServiceConnection serviceConnection, android.os.UserHandle userHandle) {
            context.semBindServiceAsUser(intent, serviceConnection, 0, userHandle);
        }

        /* JADX INFO: renamed from: b */
        public static void m6648b(android.content.Context context, android.content.Intent intent, android.os.UserHandle userHandle) {
            context.semStartServiceAsUser(intent, userHandle);
        }
    }

    public static class InputManager {
        /* JADX INFO: renamed from: a */
        public static int m6649a(android.hardware.input.InputManager inputManager) {
            return inputManager.semGetLidState();
        }

        /* JADX INFO: renamed from: b */
        public static void m6650b(android.hardware.input.InputManager inputManager, android.hardware.input.InputManager.SemOnPointerIconChangedListener semOnPointerIconChangedListener) {
            inputManager.semRegisterOnPointerIconChangedListener(semOnPointerIconChangedListener, null);
        }

        /* JADX INFO: renamed from: c */
        public static void m6651c(android.hardware.input.InputManager inputManager, android.hardware.input.InputManager.SemOnPointerIconChangedListener semOnPointerIconChangedListener) {
            inputManager.semUnregisterOnPointerIconChangedListener(semOnPointerIconChangedListener);
        }
    }

    public static class InputMethodManager {
        /* JADX INFO: renamed from: a */
        public static void m6652a(android.view.inputmethod.InputMethodManager inputMethodManager) {
            inputMethodManager.semForceHideSoftInput();
        }
    }

    public static class Intent {
        /* JADX INFO: renamed from: a */
        public static void m6653a(int i11, android.content.Intent intent) {
            intent.semSetLaunchOverTargetTask(i11, true);
        }
    }

    public static class KeyguardManager {
        /* JADX INFO: renamed from: a */
        public static void m6654a(android.app.KeyguardManager keyguardManager) {
            keyguardManager.semDismissKeyguard();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m6655b(android.app.KeyguardManager keyguardManager) {
            return keyguardManager.semIsKeyguardShowingAndNotOccluded();
        }
    }

    public static class LinearLayout {
        /* JADX INFO: renamed from: a */
        public static void m6656a(android.widget.LinearLayout linearLayout, int i11) {
            linearLayout.semSetRoundedCornerColor(15, i11);
        }

        /* JADX INFO: renamed from: b */
        public static void m6657b(android.widget.LinearLayout linearLayout) {
            linearLayout.semSetRoundedCorners(15);
        }
    }

    public static class MediaProjectionManager {
        /* JADX INFO: renamed from: a */
        public static MediaProjection m6658a(android.media.projection.MediaProjectionManager mediaProjectionManager, int i11) {
            try {
                return (MediaProjection) ReflectionUtils.m6593b(mediaProjectionManager, null, "semGetMediaProjection", Integer.valueOf(i11));
            } catch (Exception e2) {
                SepWrapper.f13386a.mo6510b("SepWrapper.MediaProjectionManager", AbstractC10177l0.m19440f(e2, "semGetMediaProjection : e = "));
                return mediaProjectionManager.semGetMediaProjection();
            }
        }
    }

    public static class MediaRecorder {
        /* JADX INFO: renamed from: a */
        public static int m6659a() {
            return android.media.MediaRecorder.semGetInputSource(12);
        }
    }

    public static class PackageManager {
        /* JADX INFO: renamed from: a */
        public static int m6660a(android.content.pm.PackageManager packageManager) {
            return packageManager.semGetSystemFeatureLevel("com.sec.feature.spen_usp");
        }
    }

    public static class PointerIcon {
        /* JADX INFO: renamed from: a */
        public static android.view.PointerIcon m6661a() {
            try {
                Method declaredMethod = android.view.PointerIcon.class.getDeclaredMethod("getInputManagerService", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                if (objInvoke != null) {
                    Object objInvoke2 = objInvoke.getClass().getDeclaredMethod("getForcedDefaultPointerIcon", null).invoke(objInvoke, null);
                    if (objInvoke2 instanceof android.view.PointerIcon) {
                        return (android.view.PointerIcon) objInvoke2;
                    }
                }
                return null;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                SepWrapper.f13386a.mo6510b("SepWrapper.PointerIcon", "getForcedDefaultPointerIcon : " + e2);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m6662b(android.view.PointerIcon pointerIcon) {
            try {
                ReflectionUtils.m6592a(null, "android.view.PointerIcon", "setDefaultPointerIconInternal", new Class[]{Integer.TYPE, PointerIcon.class, Boolean.TYPE}, 2, pointerIcon, Boolean.TRUE);
            } catch (Exception e2) {
                SepWrapper.f13386a.mo6510b("SepWrapper.PointerIcon", AbstractC10177l0.m19440f(e2, "setDefaultPointerIcon: "));
            }
        }
    }

    public static class SemActivityTaskManager {
        /* JADX INFO: renamed from: a */
        public static void m6663a(SemTaskChangeCallback semTaskChangeCallback) {
            android.app.SemActivityTaskManager.getInstance().registerTaskChangeCallback(semTaskChangeCallback);
        }

        /* JADX INFO: renamed from: b */
        public static void m6664b(SemTaskChangeCallback semTaskChangeCallback) {
            android.app.SemActivityTaskManager.getInstance().unregisterTaskChangeCallback(semTaskChangeCallback);
        }
    }

    public static class SoundPool {
        /* JADX INFO: renamed from: a */
        public static void m6666a(android.media.SoundPool soundPool, int i11, String str) {
            soundPool.semSetSituationType(i11, str);
        }

        /* JADX INFO: renamed from: b */
        public static void m6667b(android.media.SoundPool soundPool, int i11) {
            soundPool.semSetStreamType(i11);
        }
    }

    public static class TelephonyManager {
        /* JADX INFO: renamed from: a */
        public static boolean m6668a(android.telephony.TelephonyManager telephonyManager) {
            return telephonyManager.semIsVideoCall();
        }
    }

    public static class TextView {
        /* JADX INFO: renamed from: a */
        public static void m6669a(android.widget.TextView textView, int i11) {
            textView.semSetButtonShapeEnabled(true, i11);
        }

        /* JADX INFO: renamed from: b */
        public static void m6670b(android.widget.TextView textView) {
            textView.semSetMultiSelectionEnabled(false);
        }
    }

    public static class Toast {
        /* JADX INFO: renamed from: a */
        public static void m6671a(android.widget.Toast toast) {
            toast.semSetPreferredDisplayType(0);
        }
    }

    public static class UserHandle {
        /* JADX INFO: renamed from: a */
        public static int m6672a() {
            return android.os.UserHandle.semGetMyUserId();
        }

        /* JADX INFO: renamed from: b */
        public static android.os.UserHandle m6673b(int i11) {
            return android.os.UserHandle.semOf(i11);
        }
    }

    public static class View {
        /* JADX INFO: renamed from: a */
        public static void m6674a(android.view.View view) {
            view.semSetHoverPopupType(1);
        }

        /* JADX INFO: renamed from: b */
        public static void m6675b(android.view.View view, int i11) {
            view.semSetRoundedCornerColor(12, i11);
        }

        /* JADX INFO: renamed from: c */
        public static void m6676c(android.view.View view) {
            view.semSetRoundedCorners(12);
        }
    }

    static {
        Logger.f13199a.getClass();
        f13386a = Logger.Companion.m6513b("SepWrapper");
    }
}
