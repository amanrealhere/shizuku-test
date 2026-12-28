package com.samsung.android.app.smartcapture.baseutil.device;

import android.app.ActivityOptions;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Display;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.desktopmode.SemDesktopModeManager;
import com.samsung.android.desktopmode.SemDesktopModeState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class DexUtils {

    /* JADX INFO: renamed from: a */
    public static ActivityOptions f12965a;

    /* JADX INFO: renamed from: b */
    public static final Uri f12966b = Uri.parse("content://com.sec.android.app.launcher.settings");

    /* JADX INFO: renamed from: a */
    public static Context m6352a(Context context, int i11) {
        if (!Rune.f13092v0) {
            Display[] displays = ((DisplayManager) context.getSystemService("display")).getDisplays("com.samsung.android.hardware.display.category.DESKTOP");
            return (displays == null || displays.length <= 0 || displays[0].getDisplayId() != i11) ? context : context.createDisplayContext(displays[0]);
        }
        for (Display display : ((DisplayManager) context.getSystemService("display")).getDisplays()) {
            Log.m6504d("DexUtils", "hasDesktopWindowingOnExternalDisplay display = " + display);
            if (display.getDisplayId() == i11) {
                return context.createDisplayContext(display);
            }
        }
        return context;
    }

    /* JADX INFO: renamed from: b */
    public static Display m6353b(Context context, int i11) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (!Rune.f13092v0) {
            Display[] displays = displayManager.getDisplays("com.samsung.android.hardware.display.category.DESKTOP");
            if (displays == null || displays.length <= 0) {
                return null;
            }
            if (i11 != -1) {
                for (Display display : displays) {
                    if (display.getDisplayId() == i11) {
                        return display;
                    }
                }
            }
            return displays[0];
        }
        if (i11 != -1) {
            Display display2 = displayManager.getDisplay(i11);
            if (m6360i(display2)) {
                return display2;
            }
        }
        for (Display display3 : displayManager.getDisplays()) {
            Log.m6504d("DexUtils", "hasDesktopWindowingOnExternalDisplay display = " + display3);
            if ((display3.getFlags() & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
                return display3;
            }
        }
        return context.getDisplay();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6354c(Context context) {
        for (Display display : ((DisplayManager) context.getSystemService("display")).getDisplays()) {
            if (m6360i(display)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6355d(Context context) {
        SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) context.getSystemService("desktopmode");
        if (semDesktopModeManager == null) {
            Log.m6507g("DexUtils", "desktopModeManager is null");
            return false;
        }
        SemDesktopModeState desktopModeState = semDesktopModeManager.getDesktopModeState();
        if (desktopModeState == null) {
            Log.m6507g("DexUtils", "desktopModeState is null");
            return false;
        }
        Log.m6501a("DexUtils", "isDesktopModeEnabled() desktop mode is enabled.");
        return desktopModeState.enabled == 4;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6356e(Context context) {
        SemDesktopModeState desktopModeState;
        if (context != null) {
            if (Rune.f13004G0) {
                try {
                    Bundle bundleCall = context.getContentResolver().call(f12966b, "get_internal_Dex_status", "internal_dex_status", (Bundle) null);
                    if (bundleCall != null) {
                        return bundleCall.getBoolean("internal_dex_status", false);
                    }
                } catch (IllegalArgumentException | NullPointerException e2) {
                    Log.m6502b("DexUtils", "Exception when query internal dex status : " + e2);
                    return false;
                }
            } else {
                SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) context.getSystemService("desktopmode");
                if (semDesktopModeManager != null && (desktopModeState = semDesktopModeManager.getDesktopModeState()) != null && desktopModeState.enabled == 4 && desktopModeState.getDisplayType() == 101) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6357f(Context context) {
        try {
            SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) context.getSystemService("desktopmode");
            if (semDesktopModeManager == null) {
                return false;
            }
            ReflectionUtils.m6593b(semDesktopModeManager.getDesktopModeState(), null, "getDisplayType", new Object[0]);
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            Log.m6502b("DexUtils", e2.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6358g(Context context, boolean z9) {
        int iIntValue;
        if (Rune.f13092v0) {
            if (m6354c(context) && z9) {
                return true;
            }
        } else if (m6357f(context)) {
            try {
                SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) context.getSystemService("desktopmode");
                iIntValue = semDesktopModeManager != null ? ((Integer) ReflectionUtils.m6593b(semDesktopModeManager.getDesktopModeState(), null, "getDisplayType", new Object[0])).intValue() : 0;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                Log.m6502b("DexUtils", e2.toString());
            }
            return m6362k(context, z9) && iIntValue == 102;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6359h(Context context, int i11) {
        Display display = ((DisplayManager) context.getSystemService("display")).getDisplay(i11);
        if (display == null) {
            return false;
        }
        return m6360i(display);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m6360i(Display display) {
        return (display == null || (display.getFlags() & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6361j(Context context) {
        String string = Settings.System.getString(context.getContentResolver(), "new_dex");
        if ((string == null || !string.equals("1")) && !m6356e(context)) {
            return Rune.f13063h && 1 == context.getResources().getConfiguration().semDesktopModeEnabled;
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m6362k(Context context, boolean z9) {
        if (Rune.f13092v0) {
            return m6354c(context) && z9;
        }
        boolean zM6355d = m6355d(context);
        if (m6357f(context)) {
            return zM6355d && z9;
        }
        return zM6355d;
    }
}
