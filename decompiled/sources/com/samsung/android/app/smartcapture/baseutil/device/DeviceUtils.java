package com.samsung.android.app.smartcapture.baseutil.device;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.SemStatusBarManager;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.SemDualAppManager;
import com.samsung.android.app.SemMultiWindowManager;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SemPersonaManagerWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Settings$System;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.knox.SemPersonaManager;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.os.SemTemperatureManager;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.cover.ScoverManager;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.visualeffect.utils.DeviceSettingsUtil;
import com.samsung.android.settings.external.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.stream.Collectors;
import p004a3.AbstractC0073a;
import p014aj.C0265c;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceUtils {

    /* JADX INFO: renamed from: a */
    public static final HashMap f12964a = new HashMap();

    /* JADX INFO: renamed from: A */
    public static Float m6276A() {
        SemTemperatureManager.Thermistor thermistor = SemTemperatureManager.getThermistor(9);
        return thermistor != null ? Float.valueOf(thermistor.getTemperature() / 10.0f) : Float.valueOf(99999.0f);
    }

    /* JADX INFO: renamed from: B */
    public static ComponentName m6277B(Context context) {
        List listM6346w = m6346w(context, 1);
        if (listM6346w == null || listM6346w.isEmpty()) {
            return new ComponentName("", "");
        }
        ComponentName componentName = ((ActivityManager.RunningTaskInfo) listM6346w.get(0)).topActivity;
        if (componentName != null) {
            return componentName;
        }
        Log.m6502b("DeviceUtils", "getTopMostActivity : Failed to get topmost activity information");
        return new ComponentName("", "");
    }

    /* JADX INFO: renamed from: C */
    public static ComponentName m6278C(Context context) {
        List listM6346w;
        ComponentName componentName = null;
        if (context != null && (listM6346w = m6346w(context, 2)) != null && !listM6346w.isEmpty()) {
            Iterator it = listM6346w.iterator();
            while (it.hasNext()) {
                ComponentName componentName2 = ((ActivityManager.RunningTaskInfo) it.next()).topActivity;
                if (componentName2 != null) {
                    String packageName = componentName2.getPackageName();
                    if (packageName != null && !packageName.equals(context.getPackageName())) {
                        return componentName2;
                    }
                    componentName = componentName2;
                }
            }
        }
        return componentName;
    }

    /* JADX INFO: renamed from: D */
    public static List m6279D(Context context) {
        List listM6346w = m6346w(context, 5);
        if (listM6346w == null || listM6346w.isEmpty()) {
            return null;
        }
        List list = (List) listM6346w.stream().filter(new C2740a(22, context)).map(new C2824b(24)).collect(Collectors.toList());
        return list.isEmpty() ? (List) listM6346w.stream().filter(new C0265c(6)).limit(1L).map(new C2824b(25)).collect(Collectors.toList()) : list;
    }

    /* JADX INFO: renamed from: E */
    public static String m6280E(Context context) {
        return m6281F(context, m6282G(context));
    }

    /* JADX INFO: renamed from: F */
    public static String m6281F(Context context, String str) {
        String string;
        if (str != null) {
            HashMap map = f12964a;
            if (map.containsKey(str)) {
                string = (String) map.get(str);
            } else {
                PackageManager packageManager = context.getPackageManager();
                try {
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
                    Configuration configuration = new Configuration();
                    configuration.setLocale(new Locale("en"));
                    string = packageManager.getResourcesForApplication(applicationInfo, configuration).getString(applicationInfo.labelRes);
                } catch (Exception e2) {
                    Log.m6502b("DeviceUtils", e2.toString());
                    string = "";
                }
                map.put(str, string);
            }
            if (string != null) {
                String strReplaceAll = string.replaceAll("[^\\p{ASCII}]", "").replaceAll(System.lineSeparator(), " ").replaceAll("[\\\\/?%*:|\"<>.]", "");
                AbstractC0073a.m148D("getTopMostApplicationName() : ", strReplaceAll, "DeviceUtils");
                return strReplaceAll;
            }
        }
        Log.m6504d("DeviceUtils", "getTopMostApplicationName() appName : null");
        return null;
    }

    /* JADX INFO: renamed from: G */
    public static String m6282G(Context context) {
        List listM6346w;
        String packageName;
        if (context == null || (listM6346w = m6346w(context, 2)) == null || listM6346w.isEmpty()) {
            return null;
        }
        for (int i11 = 0; i11 < listM6346w.size(); i11++) {
            ComponentName componentName = ((ActivityManager.RunningTaskInfo) listM6346w.get(i11)).topActivity;
            if (componentName != null && (packageName = componentName.getPackageName()) != null) {
                return packageName;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public static Rect m6283H(Context context) {
        int iM6735a;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return new Rect();
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.statusBars());
        int i11 = insetsIgnoringVisibility.left + insetsIgnoringVisibility.right;
        int i12 = insetsIgnoringVisibility.top;
        int i13 = insetsIgnoringVisibility.bottom;
        int i14 = i12 + i13;
        if (i13 == 0 && TaskBarUtils.m6753d(context)) {
            if (NavigationBarUtils.m6738d(context)) {
                iM6735a = TaskBarUtils.m6750a(context) + NavigationBarUtils.m6735a(context);
            } else {
                iM6735a = NavigationBarUtils.m6735a(context);
            }
            i14 += iM6735a;
        }
        return new Rect(0, 0, currentWindowMetrics.getBounds().width() - i11, currentWindowMetrics.getBounds().height() - i14);
    }

    /* JADX INFO: renamed from: I */
    public static Insets m6284I(Context context, int i11, boolean z9) {
        WindowInsets windowInsets = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getWindowInsets();
        return z9 ? windowInsets.getInsetsIgnoringVisibility(i11) : windowInsets.getInsets(i11);
    }

    /* JADX INFO: renamed from: J */
    public static Rect m6285J(Context context, boolean z9) {
        Rect rectM6348x;
        if (context == null) {
            Log.m6502b("DeviceUtils", "getWindowRect : context is NULL!!!");
            return new Rect();
        }
        if (z9) {
            Point pointM6342u = m6342u(context);
            rectM6348x = (TaskBarUtils.m6753d(context) && NavigationBarUtils.m6738d(context)) ? new Rect(0, 0, pointM6342u.x, pointM6342u.y - TaskBarUtils.m6750a(context)) : new Rect(0, 0, pointM6342u.x, pointM6342u.y);
        } else {
            rectM6348x = m6348x(context);
        }
        Log.m6504d("DeviceUtils", "getWindowRect : size : " + rectM6348x);
        return rectM6348x;
    }

    /* JADX INFO: renamed from: K */
    public static int m6286K(String str) {
        try {
            return ((Integer) WindowManager.LayoutParams.class.getField(str).get(null)).intValue();
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            Log.m6502b("DeviceUtils", e2.toString());
            return 2005;
        }
    }

    /* JADX INFO: renamed from: L */
    public static boolean m6287L(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "panel_mode", 0) == 1;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m6288M() {
        boolean zEquals = SemSystemPropertiesWrapper.m6633b("service.camera.running", "0").equals("1");
        boolean zEquals2 = SemSystemPropertiesWrapper.m6633b("service.camera.sfs.running", "0").equals("0");
        boolean zEquals3 = SemSystemPropertiesWrapper.m6633b("service.camera.rec.running", "0").equals("0");
        StringBuilder sb2 = new StringBuilder("isCameraPreviewMode : CamSvc=");
        sb2.append(zEquals);
        sb2.append(", FaceSvc=");
        sb2.append(!zEquals2);
        sb2.append(", isCamcorderRecording : ");
        sb2.append(!zEquals3);
        Log.m6501a("DeviceUtils", sb2.toString());
        return zEquals && zEquals2 && zEquals3;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m6289N(Context context) {
        ScoverState coverState = new ScoverManager(context).getCoverState();
        if (coverState == null || !coverState.getAttachState()) {
            return false;
        }
        int type = coverState.getType();
        return type == 8 || type == 17;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m6290O() {
        return "eng".equals(SemSystemPropertiesWrapper.m6632a("ro.build.type")) || "userdebug".equals(SemSystemPropertiesWrapper.m6632a("ro.build.type"));
    }

    /* JADX INFO: renamed from: P */
    public static boolean m6291P() {
        String strM6632a = SemSystemPropertiesWrapper.m6632a("ro.build.characteristics");
        return strM6632a != null && strM6632a.contains("desktop");
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m6292Q() {
        String strM6632a = SemSystemPropertiesWrapper.m6632a("ro.build.scafe.version");
        return (strM6632a == null || strM6632a.isEmpty() || (!"2016B".equals(strM6632a.subSequence(0, 5).toString()) && Integer.parseInt(strM6632a.subSequence(0, 4).toString()) < 2017)) ? false : true;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m6293R(Context context) {
        boolean z9 = false;
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", TextConst.KEY_PARAM_STRING, "android");
            int identifier2 = resources.getIdentifier("config_mainBuiltInDisplayCutoutForUDC", TextConst.KEY_PARAM_STRING, "android");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            String string2 = identifier2 > 0 ? resources.getString(identifier2) : null;
            if ((string != null && !TextUtils.isEmpty(string)) || (string2 != null && !TextUtils.isEmpty(string2))) {
                z9 = true;
            }
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "isDisplayCutOutFeatureEnabled Can not update mSupportDisplayCut. ", "DeviceUtils");
        }
        Log.m6504d("DeviceUtils", "isDisplayCutOutFeatureEnabled mSupportDisplayCut : " + z9);
        return z9;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m6294S(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "active_edge_area", 1) == 1;
    }

    /* JADX INFO: renamed from: T */
    public static boolean m6295T(Context context) {
        if (context == null) {
            return false;
        }
        if (SepWrapper$Build$VERSION.m6645a() >= 140500) {
            return Settings.Secure.getInt(context.getContentResolver(), "edge_enable", 0) == 1;
        }
        return Settings.Global.getInt(context.getContentResolver(), "edge_enable", 0) == 1;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m6296U(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        return SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP") && (m6334q(aiAssistSmartSelectActivity) == 1);
    }

    /* JADX INFO: renamed from: V */
    public static boolean m6297V(Context context) {
        return Settings.System.semGetIntForUser(context.getContentResolver(), "air_cmd_use_minimized", 0, -2) != 0;
    }

    /* JADX INFO: renamed from: W */
    public static boolean m6298W(Context context) {
        return Rune.f13067j && m6351z(context) >= 500;
    }

    /* JADX INFO: renamed from: X */
    public static boolean m6299X(Context context) {
        try {
            return SepWrapper$Settings$System.m6665a(context.getContentResolver(), "exclude_systemui_screenshots", 0) == 1;
        } catch (Exception e2) {
            Log.m6501a("DeviceUtils", "SettingNotFoundException " + e2.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m6300Y(Context context) {
        return ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getWindowInsets().isVisible(WindowInsets.Type.ime());
    }

    /* JADX INFO: renamed from: Z */
    public static boolean m6301Z(Context context) {
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (keyguardManager.isKeyguardLocked()) {
            if (SepWrapper.KeyguardManager.m6655b(keyguardManager)) {
                return true;
            }
            Log.m6504d("DeviceUtils", "isKeyguardLocked : true, isKeyguardShowingAndNotOccluded : false");
        }
        if (!keyguardManager.isDeviceLocked()) {
            return false;
        }
        Log.m6504d("DeviceUtils", "isDeviceLocked : true");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6302a(Context context, String[] strArr) {
        ComponentName componentNameM6277B = m6277B(context);
        if (componentNameM6277B.getPackageName().equals(context.getPackageName())) {
            for (String str : strArr) {
                if (componentNameM6277B.getClassName().contains(str)) {
                    Log.m6504d("DeviceUtils", "Activity running: " + componentNameM6277B.getClassName());
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m6303a0(Context context) {
        if (context == null) {
            return false;
        }
        Bundle bundleM6631a = SemPersonaManagerWrapper.m6631a(context);
        if (bundleM6631a != null && "2.0".equals(bundleM6631a.getString("version"))) {
            return UserHandle.semGetMyUserId() >= 100;
        }
        if (bundleM6631a == null || !BuildConfig.VERSION_NAME.equals(bundleM6631a.getString("version"))) {
            return false;
        }
        return context.getPackageName().contains("sec_container_1");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6304b(Context context) {
        ComponentName componentName;
        try {
            ActivityManager.AppTask appTaskOrElse = ((ActivityManager) context.getSystemService("activity")).getAppTasks().stream().filter(new C0265c(5)).findFirst().orElse(null);
            if (appTaskOrElse == null || (componentName = appTaskOrElse.getTaskInfo().baseActivity) == null || componentName.getClassName().equals("com.samsung.android.aidrawing.application.DrawingActivity") || componentName.getClassName().equals("com.samsung.android.app.smartcapture.MainActivity")) {
                return false;
            }
            Log.m6501a("DeviceUtils", "Task is invisible, baseActivity = " + componentName);
            return true;
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "checkSmartCaptureServiceInvisible", "DeviceUtils");
            return false;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m6305b0(int i11) {
        return SemPersonaManager.isKnoxId(i11);
    }

    /* JADX INFO: renamed from: c */
    public static void m6306c(Context context) {
        SemStatusBarManager semStatusBarManager = (SemStatusBarManager) context.getSystemService("sem_statusbar");
        if (semStatusBarManager == null || !semStatusBarManager.isPanelExpanded()) {
            return;
        }
        Log.m6501a("DeviceUtils", "collapseQuickPanel : Quick panel expanded. Collapsing the panel..");
        semStatusBarManager.collapsePanels();
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m6307c0(Context context) {
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: d */
    public static PackageInfo m6308d(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        try {
            return packageManager.getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m6502b("DeviceUtils", "getAppPackageInfo : e=" + e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m6309d0(Context context) {
        if (context == null) {
            return false;
        }
        return m6343u0() || m6351z(context) >= 500;
    }

    /* JADX INFO: renamed from: e */
    public static String m6310e(ScreenshotUiService screenshotUiService) {
        PackageInfo packageInfoM6308d = m6308d(screenshotUiService);
        if (packageInfoM6308d == null) {
            return "N/A";
        }
        if (packageInfoM6308d.versionName == null) {
            return Integer.toString(packageInfoM6308d.versionCode);
        }
        return packageInfoM6308d.versionName + " / " + packageInfoM6308d.versionCode;
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m6311e0(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: f */
    public static String m6312f(Context context, int i11) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str = null;
        if (context != null && (runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == i11) {
                    str = runningAppProcessInfo.processName;
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: f0 */
    public static void m6313f0() {
        UserHandle.semGetCallingUserId();
    }

    /* JADX INFO: renamed from: g */
    public static Rect m6314g(Context context) {
        DisplayCutout displayCutout = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getWindowInsets().getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        List<Rect> boundingRects = displayCutout.getBoundingRects();
        return new Rect(boundingRects.get(0).left, boundingRects.get(0).top, boundingRects.get(0).right, boundingRects.get(0).bottom);
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m6315g0(Context context) {
        return ((UserManager) context.getSystemService("user")).isManagedProfile();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
    /* JADX INFO: renamed from: h */
    public static int m6316h(Context context) {
        if (!DexUtils.m6358g(context, false)) {
            int i11 = context.getResources().getConfiguration().orientation;
            int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
            Log.m6501a("DeviceUtils", "Orientation = " + i11 + ", Current Rotation : " + rotation);
            if ((i11 == 1 && (rotation == 0 || rotation == 2)) || (i11 == 2 && (rotation == 1 || rotation == 3))) {
                Log.m6501a("DeviceUtils", "Screen orientation default : Portrait");
                if (rotation != 1) {
                    if (rotation == 2) {
                        return 9;
                    }
                    if (rotation != 3) {
                        return 1;
                    }
                    return 8;
                }
            } else {
                Log.m6501a("DeviceUtils", "Screen orientation default : Landscape");
                if (rotation == 1) {
                    return 9;
                }
                if (rotation == 2) {
                    return 8;
                }
                if (rotation == 3) {
                    return 1;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m6317h0(Context context) {
        return (m6343u0() || m6341t0()) && m6351z(context) >= 600;
    }

    /* JADX INFO: renamed from: i */
    public static int m6318i(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m6319i0(Context context) {
        int mode = new SemMultiWindowManager().getMode();
        Log.m6504d("DeviceUtils", "isMultiWindowStyleAppExist : mode = " + mode);
        if (mode != 2 && mode != 3) {
            boolean z9 = false;
            if (mode != 1) {
                return false;
            }
            if (DexUtils.m6356e(context)) {
                for (Rect rect : new MultiWindowManagerReflection().m6584k(context.getDisplay().getDisplayId())) {
                    Rect rectM6336r = m6336r(context);
                    Rect rectM6328n = m6328n(context, rectM6336r.width(), rectM6336r.height(), true, false);
                    if (!rectM6336r.equals(rect) && !rectM6328n.equals(rect)) {
                        return !z9;
                    }
                }
                z9 = true;
                return !z9;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static Rect m6320j(Context context) {
        return ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getBounds();
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m6321j0(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: k */
    public static Context m6322k(Context context, int i11) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager.getDisplay(i11);
        if (display == null) {
            display = displayManager.getDisplay(0);
        }
        return context.createDisplayContext(display);
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m6323k0(Context context) {
        return SmartCaptureSettingsUtils.m6695a(context, 0, "any_screen_running") > 0;
    }

    /* JADX INFO: renamed from: l */
    public static int m6324l(Context context) {
        int i11 = 0;
        if (context == null) {
            Log.m6502b("DeviceUtils", "getEdgeTransparencyValue : context is NULL!!!");
            return 0;
        }
        Cursor cursorQuery = context.getContentResolver().query(SmartCaptureConstants.f13411c, null, null, null, null);
        if (cursorQuery == null) {
            return 0;
        }
        try {
            if (cursorQuery.getCount() != 0 && cursorQuery.moveToFirst()) {
                i11 = cursorQuery.getInt(0);
            }
            return i11;
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m6325l0(Context context) {
        return Settings.System.getInt(context.getContentResolver(), DeviceSettingsUtil.REDUCE_ANIMATION, 0) == 1;
    }

    /* JADX INFO: renamed from: m */
    public static Rect m6326m(Context context, Boolean bool) {
        Rect rectM6336r = m6336r(context);
        return m6328n(context, rectM6336r.width(), rectM6336r.height(), false, bool.booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037 A[PHI: r0
      0x0037: PHI (r0v10 boolean) = (r0v6 boolean), (r0v14 boolean) binds: [B:25:0x005c, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0039 A[PHI: r0
      0x0039: PHI (r0v8 boolean) = (r0v6 boolean), (r0v14 boolean) binds: [B:25:0x005c, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: m0 */
    public static boolean m6327m0(Context context) {
        boolean z9;
        boolean z11;
        String str = Rune.f12997D;
        if (str.contains("downloadable_spowerplanning") && str.contains("powerplanning") && str.contains("reserve")) {
            z11 = Settings.Secure.getInt(context.getContentResolver(), "reserve_battery_on", 0) != 0;
            if (Settings.Secure.getInt(context.getContentResolver(), "enable_reserve_max_mode", 0) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else if (str.contains("powerplanning") && str.contains("reserve")) {
            z11 = Settings.System.getInt(context.getContentResolver(), "reserve_battery_on", 0) != 0;
            if (Settings.System.getInt(context.getContentResolver(), "enable_reserve_max_mode", 0) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
            z11 = false;
        }
        return z11 && z9;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX INFO: renamed from: n */
    public static Rect m6328n(Context context, int i11, int i12, boolean z9, boolean z11) {
        int i13 = 0;
        if (context == null) {
            return new Rect(0, 0, i11, i12);
        }
        int iM6748a = (z9 && StatusBarUtils.m6749b()) ? StatusBarUtils.m6748a(context) : 0;
        Insets insetsM6284I = m6284I(context, WindowInsets.Type.navigationBars(), z11);
        int iMax = Math.max(insetsM6284I.bottom, Math.max(insetsM6284I.left, insetsM6284I.right));
        if (TaskBarUtils.m6751b(context) != 0) {
            iMax = Settings.Global.getInt(context.getContentResolver(), "task_bar_current_size", 0);
        }
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        int iM6736b = NavigationBarUtils.m6736b(context);
        StringBuilder sbM8502s = AbstractC2834b.m8502s("statusBarHeight=", ", navigationBarHeight=", ", rotation= ", iM6748a, iMax);
        sbM8502s.append(rotation);
        sbM8502s.append(", navigationBarLocation=");
        sbM8502s.append(iM6736b);
        Log.m6504d("DeviceUtils", sbM8502s.toString());
        if (rotation == 0) {
            i12 -= iMax;
        } else if (rotation != 1) {
            if (rotation == 2) {
                i12 -= iMax;
            } else if (rotation == 3) {
                if (iM6736b == 0) {
                    i12 -= iMax;
                } else {
                    i13 = iMax;
                }
            }
        } else if (iM6736b == 0) {
            i12 -= iMax;
        } else {
            i11 -= iMax;
        }
        return new Rect(i13, iM6748a, i11, i12);
    }

    /* JADX INFO: renamed from: n0 */
    public static boolean m6329n0(Context context, String str) {
        Uri uri = Uri.parse("content://com.sec.knox.provider/RestrictionPolicy3");
        if (context == null) {
            return false;
        }
        Cursor cursorQuery = context.getContentResolver().query(uri, null, str, new String[]{"true"}, null);
        if (cursorQuery == null) {
            return false;
        }
        try {
            cursorQuery.moveToFirst();
            if (!cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(str)).equals("false")) {
                cursorQuery.close();
                return false;
            }
            cursorQuery.close();
            cursorQuery.close();
            return true;
        } catch (Throwable th2) {
            try {
                cursorQuery.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m6330o(Context context) {
        int iIntValue;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        int iM6637a = SepWrapper.ActivityManager.m6637a();
        if (iM6637a != 0) {
            return iM6637a;
        }
        try {
            iIntValue = ((Integer) ActivityManager.RunningTaskInfo.class.getField("userId").get(activityManager.getRunningTasks(1).get(0))).intValue();
        } catch (Exception e2) {
            Log.m6502b("DeviceUtils", "getFocusedUserId: " + e2.getMessage());
            iIntValue = 0;
        }
        if (iIntValue != 0) {
            Log.m6501a("DeviceUtils", "getFocusedUserId : id = " + iIntValue);
        }
        if (!SemDualAppManager.isDualAppId(iIntValue)) {
            return iIntValue;
        }
        Log.m6501a("DeviceUtils", "getFocusedUserId : isDualAppId is true. so set owner mode");
        return 0;
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m6331o0(int i11) {
        return SemPersonaManager.isSecureFolderId(i11);
    }

    /* JADX INFO: renamed from: p */
    public static Point m6332p(Context context, Display display) {
        if (context == null) {
            Log.m6502b("DeviceUtils", "getFullScreenSize : context is NULL!!!");
            return new Point();
        }
        if (display == null) {
            display = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        }
        Point point = new Point();
        display.getRealSize(point);
        Log.m6504d("DeviceUtils", "getFullScreenSize : size : " + point);
        return point;
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m6333p0(Context context, String str) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        boolean z9;
        try {
            runningServices = ((ActivityManager) context.getSystemService("activity")).getRunningServices(EnumC1814f0.EDITION_MAX_VALUE);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "isServiceRunning : ", "DeviceUtils");
            runningServices = null;
        }
        if (runningServices != null && !runningServices.isEmpty()) {
            Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                if (it.next().service.getClassName().equals(str)) {
                    z9 = true;
                    break;
                }
            }
        } else {
            z9 = false;
            break;
        }
        Log.m6504d("DeviceUtils", "Service is ".concat(z9 ? "running" : "not running"));
        return z9;
    }

    /* JADX INFO: renamed from: q */
    public static int m6334q(Context context) {
        if (context == null) {
            Log.m6504d("DeviceUtils", "lid state unknown");
            return -1;
        }
        int iM6649a = SepWrapper.InputManager.m6649a((InputManager) context.getSystemService("input"));
        Log.m6504d("DeviceUtils", "getLidState : state = " + iM6649a);
        return iM6649a;
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m6335q0(Context context, int i11) {
        if (i11 != 0) {
            try {
                if (Settings.Secure.getInt(context.semCreatePackageContextAsUser(context.getPackageName(), 0, UserHandle.semOf(UserHandle.semGetMyUserId())).getContentResolver(), "user_setup_complete", 0) != 0) {
                    return true;
                }
            } catch (Exception e2) {
                Log.m6502b("DeviceUtils", "isSetupWizardCompleted: " + e2.getMessage());
                return false;
            }
        } else if (Settings.Global.getInt(context.getContentResolver(), "device_provisioned", 0) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static Rect m6336r(Context context) {
        return ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics().getBounds();
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m6337r0() {
        return (new SemMultiWindowManager().getMode() & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0046  */
    /* JADX INFO: renamed from: s */
    public static float[] m6338s(Context context) {
        float f11;
        int i11;
        int i12;
        String string = Settings.System.getString(context.getContentResolver(), "reduce_screen_running_info");
        Log.m6501a("DeviceUtils", "getOneHandModeInfo() reduce_screen_running_info :" + string);
        if (string != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, ";");
            if (stringTokenizer.hasMoreTokens()) {
                i11 = Integer.parseInt(stringTokenizer.nextToken());
                i12 = Integer.parseInt(stringTokenizer.nextToken());
                f11 = Float.parseFloat(stringTokenizer.nextToken());
            } else {
                f11 = 0.0f;
                i11 = 0;
                i12 = 0;
            }
        } else {
            f11 = 0.0f;
            i11 = 0;
            i12 = 0;
        }
        return new float[]{i11, i12, f11};
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m6339s0(Context context) {
        if (context == null || !Rune.f13071l) {
            return false;
        }
        int displayId = context.getDisplay().getDisplayId();
        int iM6334q = m6334q(context);
        boolean z9 = TentStateManager.m6373a(context).f12988g;
        int i11 = TentStateManager.m6373a(context).f12989h;
        Log.m6501a("DeviceUtils", "isSubDisplayOn lidState : " + iM6334q + ", tent mode : " + z9 + ", tent mode val : " + i11 + "display id : " + displayId);
        return iM6334q == 1 || z9 || (i11 == 0 && displayId >= 1);
    }

    /* JADX INFO: renamed from: t */
    public static int m6340t(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "pinned_edge_width", 0);
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m6341t0() {
        return Rune.f13067j || Rune.f13071l;
    }

    /* JADX INFO: renamed from: u */
    public static Point m6342u(Context context) {
        if (context == null) {
            Log.m6502b("DeviceUtils", "getRealScreenSize : context is NULL!!!");
            return new Point();
        }
        Point point = new Point();
        Rect rectM6336r = m6336r(context);
        point.x = rectM6336r.width();
        point.y = rectM6336r.height();
        int iM6736b = NavigationBarUtils.m6736b(context);
        if (iM6736b == 0) {
            point.y -= NavigationBarUtils.m6735a(context);
        } else {
            point.x -= NavigationBarUtils.m6735a(context);
        }
        Log.m6501a("DeviceUtils", "getRealScreenSize : size : " + point + " currentOrientation : " + iM6736b);
        return point;
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m6343u0() {
        String strM6632a = SemSystemPropertiesWrapper.m6632a("ro.build.characteristics");
        return strM6632a != null && strM6632a.contains(EternalContract.DEVICE_TYPE_TABLET);
    }

    /* JADX INFO: renamed from: v */
    public static String m6344v(Context context, int i11) {
        if (i11 < 0) {
            return "NO_NAME";
        }
        Resources resources = context.getResources();
        try {
            return resources.getResourceTypeName(i11) + "/" + resources.getResourceEntryName(i11);
        } catch (Resources.NotFoundException e2) {
            Log.m6502b("DeviceUtils", e2.toString());
            return "NO_NAME";
        }
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m6345v0(Context context) {
        return ((AccessibilityManager) context.getSystemService("accessibility")).semIsScreenReaderEnabled();
    }

    /* JADX INFO: renamed from: w */
    public static List m6346w(Context context, int i11) {
        try {
            return ((ActivityManager) context.getSystemService("activity")).getRunningTasks(i11);
        } catch (Exception e2) {
            Log.m6502b("DeviceUtils", e2.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public static void m6347w0(Context context, int i11) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("handler_transparency", Integer.valueOf(i11));
            context.getContentResolver().insert(SmartCaptureConstants.f13411c, contentValues);
        } catch (IllegalArgumentException unused) {
            Log.m6501a("DeviceUtils", "resetEdgeTransparency, exception occurred");
        }
    }

    /* JADX INFO: renamed from: x */
    public static Rect m6348x(Context context) {
        Point pointM6350y = m6350y(context);
        return new Rect(0, 0, pointM6350y.x, pointM6350y.y);
    }

    /* JADX INFO: renamed from: x0 */
    public static void m6349x0(Context context, String str) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(16384);
            accessibilityEvent.getText().clear();
            accessibilityEvent.getText().add(str);
            accessibilityEvent.setPackageName(context.getPackageName());
            accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: y */
    public static Point m6350y(Context context) {
        if (context == null) {
            Log.m6502b("DeviceUtils", "getScreenSize : context is NULL!!!");
            return new Point();
        }
        Rect rectM6320j = m6320j(context);
        Point point = new Point(rectM6320j.width(), rectM6320j.height());
        Log.m6501a("DeviceUtils", "getScreenSize : size : " + point);
        return point;
    }

    /* JADX INFO: renamed from: z */
    public static int m6351z(Context context) {
        Point pointM6332p = m6332p(context, null);
        return (int) (Math.min(pointM6332p.x, pointM6332p.y) / context.getResources().getDisplayMetrics().density);
    }
}
