package com.samsung.android.app.smartcapture.screenrecorder.util;

import android.app.ActivityOptions;
import android.app.SemStatusBarManager;
import android.app.Service;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Point;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.Uri;
import android.os.UserHandle;
import android.view.ContextThemeWrapper;
import android.view.Display;
import au.C0784d;
import au.EnumC0781a;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.screenrecorder.view.RecordScreenTile;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.reflections.IWindowManager;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.ServiceManager;
import com.samsung.android.app.smartcapture.baseutil.sep.SemWindowManagerWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.screenrecorder.RecorderStatusManager;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderStarterActivity;
import cu.C3563b;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p037bu.AbstractC1204b;
import p103du.RunnableC4038a;
import p103du.RunnableC4039b;
import p115e8.C4208e;
import p234j5.C6099a;
import p248ju.AbstractC6197f;
import p312n1.C7441d;
import p522w9.AbstractC10980bb;
import p530wt.AbstractC11520f;
import p530wt.InterfaceC11515a;
import p562xt.InterfaceC12092a;
import p578y9.AbstractC12471je;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScreenRecorderUtils {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SoundType {
        private static final /* synthetic */ SoundType[] $VALUES;
        public static final SoundType RECORDING_START;
        public static final SoundType RECORDING_STOP;

        static {
            SoundType soundType = new SoundType("RECORDING_START", 0);
            RECORDING_START = soundType;
            SoundType soundType2 = new SoundType("RECORDING_STOP", 1);
            RECORDING_STOP = soundType2;
            $VALUES = new SoundType[]{soundType, soundType2};
        }

        public static SoundType valueOf(String str) {
            return (SoundType) Enum.valueOf(SoundType.class, str);
        }

        public static SoundType[] values() {
            return (SoundType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7195a(final Context context, SoundType soundType) {
        Log.m7178d("ScreenRecorderUtils", "playRecordingSound, type is " + soundType);
        int i11 = soundType == SoundType.RECORDING_START ? R.raw.cam_start : R.raw.cam_stop;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setUsage(5);
        usage.setContentType(4);
        if (m7201g(context)) {
            usage.setLegacyStreamType(SepWrapper.AudioManager.m6642c());
        } else {
            usage.setLegacyStreamType(1);
        }
        usage.semAddAudioTag("CAMERA");
        SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(usage.build()).build();
        if (soundPoolBuild == null) {
            Log.m7176b("ScreenRecorderUtils", "soundPool is null");
            return;
        }
        try {
            soundPoolBuild.load(context, i11, 1);
            soundPoolBuild.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils.1
                @Override // android.media.SoundPool.OnLoadCompleteListener
                public final void onLoadComplete(SoundPool soundPool, int i12, int i13) {
                    float f11;
                    if (i12 != -1) {
                        Context context2 = context;
                        try {
                            f11 = ScreenRecorderUtils.m7201g(context2) ? Float.parseFloat(((AudioManager) context2.getSystemService("audio")).getParameters("g_volume_situation_key;type=5;device=0")) : 0.8f;
                        } catch (NumberFormatException e2) {
                            Log.m7176b("ScreenRecorderUtils", e2.toString());
                            f11 = 1.0f;
                        }
                        float f12 = f11;
                        SepWrapper.SoundPool.m6666a(soundPool, i12, "stv_camcording_start");
                        soundPool.play(i12, f12, f12, 0, 0, 1.0f);
                    }
                }
            });
        } catch (Exception e2) {
            Log.m7176b("ScreenRecorderUtils", "playRecordingSound, Exception occurred : " + e2);
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC11520f abstractC11520f = AbstractC6197f.f27539a;
        AbstractC1204b.m2909a(timeUnit, "unit is null");
        AbstractC1204b.m2909a(abstractC11520f, "scheduler is null");
        C3563b c3563b = new C3563b(new C6099a(12, soundPoolBuild));
        try {
            RunnableC4039b runnableC4039b = new RunnableC4039b((InterfaceC11515a) c3563b);
            EnumC0781a.m2311c(c3563b, runnableC4039b);
            EnumC0781a.m2310b(runnableC4039b, abstractC11520f.mo12634c(runnableC4039b, 1200L, timeUnit));
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            AbstractC10980bb.m20340b(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7196b(RecordScreenTile recordScreenTile) {
        SemStatusBarManager semStatusBarManager = (SemStatusBarManager) recordScreenTile.getSystemService("sem_statusbar");
        if (semStatusBarManager != null) {
            semStatusBarManager.collapsePanels();
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m7197c(int i11) {
        int i12 = i11 / 60;
        int i13 = i12 / 60;
        int i14 = i12 % 60;
        int i15 = i11 % 60;
        return i13 > 0 ? String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)) : String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15));
    }

    /* JADX INFO: renamed from: d */
    public static int m7198d(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(Constant.f14442a, null, null, null, null);
        String string = null;
        while (cursorQuery != null && cursorQuery.moveToNext()) {
            try {
                string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("value"));
            } catch (IllegalArgumentException unused) {
                cursorQuery.close();
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (string != null) {
            Log.m7178d("ScreenRecorderUtils", "getProfileSizePrefValue: ".concat(string));
            return Integer.parseInt(string);
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", "profile_size");
            contentValues.put("value", "2");
            context.getContentResolver().insert(Constant.f14442a, contentValues);
            Log.m7178d("ScreenRecorderUtils", "insertProfileSizePrefValue: 2");
        } catch (IllegalArgumentException e2) {
            Log.m7177c("ScreenRecorderUtils", "Failed to insert profile size pref value", e2);
        }
        return 2;
    }

    /* JADX INFO: renamed from: e */
    public static int m7199e(Context context, int i11) {
        Point point;
        if (!m7200f() || context == null) {
            HashMap map = DeviceUtils.f12964a;
            point = new Point();
            SemWindowManagerWrapper.m6635a(point);
        } else {
            Display.Mode mode = DexUtils.m6353b(context, -1).getMode();
            point = new Point(mode.getPhysicalWidth(), mode.getPhysicalHeight());
        }
        int i12 = point.y;
        int i13 = point.x;
        int iRound = Math.round(i12 > i13 ? ((i12 * i11) * 1.0f) / i13 : ((i13 * i11) * 1.0f) / i12);
        return iRound % 2 != 0 ? iRound + 1 : iRound;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m7200f() {
        return RecorderStatusManager.f13877f.f13878a == 4;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m7201g(Context context) {
        boolean zM6288M = DeviceUtils.m6288M();
        boolean zM6380d = FeatureUtils.m6380d(context);
        Log.m7175a("ScreenRecorderUtils", "cameraPreviewMode : " + zM6288M + ", alwaysPlayRecordingSoundOnCameraMode : " + zM6380d);
        return zM6288M && zM6380d;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m7202h() {
        return RecorderStatusManager.f13877f.f13880c == RecorderStatusManager.RecordingType.TYPE_FULLSCREEN;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m7203i() {
        return RecorderStatusManager.f13877f.f13880c == RecorderStatusManager.RecordingType.TYPE_PARTIAL;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m7204j() {
        String str = Rune.f13099z;
        if (str == null || "".equals(str)) {
            return true;
        }
        return !"-pip".equals(str);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m7205k(RecordScreenTile recordScreenTile) {
        boolean z9 = true;
        try {
            Cursor cursorQuery = recordScreenTile.getContentResolver().query(Uri.parse("content://com.sec.knox.provider/RestrictionPolicy3"), null, "isSettingsChangesAllowed", new String[]{String.valueOf(true)}, null);
            try {
                if (cursorQuery == null) {
                    Log.m7175a("ScreenRecorderUtils", "isSettingsChangesAllowed : Cursor is null");
                } else if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst() && !"true".equals(cursorQuery.getString(cursorQuery.getColumnIndex("isSettingsChangesAllowed")))) {
                    z9 = false;
                    Log.m7175a("ScreenRecorderUtils", "isSettingsChangesAllowed false");
                }
                if (cursorQuery == null) {
                    return z9;
                }
                cursorQuery.close();
                return z9;
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            Log.m7177c("ScreenRecorderUtils", "isSettingsChangesAllowed", e2);
            return z9;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m7206l() {
        return RecorderStatusManager.f13877f.f13878a == 1;
    }

    /* JADX INFO: renamed from: m */
    public static void m7207m(Context context) {
        Intent intent = new Intent(context, (Class<?>) ScreenRecorderService.class);
        intent.setAction("com.samsung.android.app.screenrecorder.ACTION_STOP");
        intent.putExtra("Way to stop", "Stop button");
        if (m7200f()) {
            intent.putExtra("key_from", "from_external_dex_quick_panel");
        }
        context.startService(intent);
    }

    /* JADX INFO: renamed from: n */
    public static void m7208n(ContextThemeWrapper contextThemeWrapper, SoundType soundType) {
        C4208e c4208e = new C4208e(8, new C2115b(8, contextThemeWrapper, soundType));
        AbstractC11520f abstractC11520f = AbstractC6197f.f27540b;
        AbstractC1204b.m2909a(abstractC11520f, "scheduler is null");
        C3563b c3563b = new C3563b(new C7441d(12), new C7441d(11));
        try {
            RunnableC4038a runnableC4038a = new RunnableC4038a(c3563b, c4208e);
            c3563b.mo10785b(runnableC4038a);
            InterfaceC12092a interfaceC12092aM20732b = abstractC11520f.m20732b(runnableC4038a);
            C0784d c0784d = runnableC4038a.f20895b;
            c0784d.getClass();
            EnumC0781a.m2310b(c0784d, interfaceC12092aM20732b);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            AbstractC10980bb.m20340b(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m7209o(Context context, int i11) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", "profile_size");
        contentValues.put("value", "" + i11);
        context.getContentResolver().update(Constant.f14442a, contentValues, null, null);
        Log.m7178d("ScreenRecorderUtils", "setProfileSizePrefValue: " + i11);
    }

    /* JADX INFO: renamed from: p */
    public static void m7210p(Context context, boolean z9, boolean z11) {
        int iM6330o = DeviceUtils.m6330o(context);
        Log.m7178d("ScreenRecorderUtils", "startService : focusedUserId = " + iM6330o);
        UserHandle userHandleM6673b = SepWrapper.UserHandle.m6673b(iM6330o);
        if (DexUtils.m6354c(context) && !z9) {
            m7211q(context, "com.samsung.android.app.screenrecorder.ACTION_START", userHandleM6673b);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ScreenRecorderService.class);
        intent.setAction("com.samsung.android.app.screenrecorder.ACTION_START");
        if (z9) {
            Object objM6572a = IWindowManager.Stub.m6575a(ServiceManager.m6595a()).m6572a("getTopFocusedDisplayId", new Class[0], new Object[0]);
            int iIntValue = objM6572a instanceof Number ? ((Number) objM6572a).intValue() : context.getDisplay().getDisplayId();
            boolean zM6359h = DexUtils.m6359h(context, iIntValue);
            intent.putExtra("key_from", zM6359h ? "from_external_dex_quick_panel" : "from_quick_panel");
            if (zM6359h) {
                intent.putExtra("external_dex_display_id", iIntValue);
            }
        }
        intent.putExtra("isDeviceUnlocked", z11);
        SepWrapper.Context.m6648b(context, intent, userHandleM6673b);
    }

    /* JADX INFO: renamed from: q */
    public static void m7211q(Context context, String str, UserHandle userHandle) {
        Log.m7178d("ScreenRecorderUtils", "dex mode, start recording through activity to focus on main display");
        Intent intent = new Intent(context, (Class<?>) ScreenRecorderStarterActivity.class);
        intent.setAction(str);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchDisplayId(0);
        if (userHandle == null) {
            intent.setFlags(276824064);
            context.startActivity(intent, activityOptionsMakeBasic.toBundle());
        } else {
            try {
                ReflectionUtils.m6593b(context, null, "startActivityAsUser", intent, activityOptionsMakeBasic.toBundle(), userHandle);
            } catch (Exception e2) {
                Log.m7176b("ScreenRecorderUtils", e2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m7212r(Service service) {
        int iM6330o = DeviceUtils.m6330o(service);
        Log.m7178d("ScreenRecorderUtils", "stopService : focusedUserId = " + iM6330o);
        UserHandle userHandleM6673b = SepWrapper.UserHandle.m6673b(iM6330o);
        if (DexUtils.m6355d(service)) {
            m7211q(service, "com.samsung.android.app.screenrecorder.ACTION_STOP", userHandleM6673b);
            return;
        }
        Intent intent = new Intent(service, (Class<?>) ScreenRecorderService.class);
        intent.setAction("com.samsung.android.app.screenrecorder.ACTION_STOP");
        intent.putExtra("Way to stop", "Quick panel");
        SepWrapper.Context.m6648b(service, intent, userHandleM6673b);
    }
}
