package p083d4;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import p385q3.AbstractC8502c;
import p385q3.EnumC8501b;
import p545x9.AbstractC11771j9;
import p545x9.AbstractC11804m6;
import p545x9.AbstractC11818n8;
import p578y9.AbstractC12486kb;

/* JADX INFO: renamed from: d4.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3904q {

    /* JADX INFO: renamed from: a */
    public static final boolean f20478a;

    static {
        f20478a = AbstractC11771j9.m21081a("sesl.debug.blurcompat.blur_force_off") == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m11328a(Context context, int i11, Integer num) {
        if (f20478a) {
            Log.d("SemBlurCompat", "Force blur off");
            return true;
        }
        String strM21123a = AbstractC11818n8.m21123a("SEC_FLOATING_FEATURE_GRAPHICS_SUPPORT_3D_SURFACE_TRANSITION_FLAG");
        if (strM21123a == null) {
            strM21123a = "false";
        }
        EnumC8501b version = EnumC8501b.ONEUI_8_5;
        int i12 = AbstractC8502c.f36017a;
        AbstractC6405j.m14278f(version, "version");
        boolean z9 = AbstractC8502c.f36017a >= version.m17610a();
        String string = Settings.System.getString(context.getContentResolver(), "current_sec_active_themepackage");
        if (string == null || string.length() == 0) {
            Method methodM21105d = AbstractC11804m6.m21105d(Settings.System.class, "hidden_SEM_ACCESSIBILITY_REDUCE_TRANSPARENCY", new Class[0]);
            Object objM21109h = methodM21105d != null ? AbstractC11804m6.m21109h(null, methodM21105d, new Object[0]) : null;
            String str = objM21109h instanceof String ? (String) objM21109h : "not_supported";
            if (str.equals("not_supported") || Settings.System.getInt(context.getContentResolver(), str, 0) != 1) {
                if (i11 != 2) {
                    return !Boolean.parseBoolean(strM21123a);
                }
                if (num.intValue() != 1 || (Boolean.parseBoolean(strM21123a) && z9)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m11329b(View view, int i11, C3902p curveParameter, Integer num, Float f11, Integer num2) {
        Object objM21995b;
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(curveParameter, "curveParameter");
        Context context = view.getContext();
        AbstractC6405j.m14275c(context);
        if (m11328a(context, i11, num2) || (objM21995b = AbstractC12486kb.m21995b(i11)) == null) {
            return false;
        }
        int i12 = curveParameter.f20469a;
        Class cls = Integer.TYPE;
        Method methodM21106e = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "hidden_setRadius", cls);
        if (methodM21106e != null) {
            methodM21106e.setAccessible(true);
            AbstractC11804m6.m21109h(objM21995b, methodM21106e, Integer.valueOf(i12));
        }
        AbstractC12486kb.m21996c(objM21995b, curveParameter.f20470b, curveParameter.f20471c, curveParameter.f20472d, curveParameter.f20473e, curveParameter.f20474f, curveParameter.f20475g);
        if (num != null) {
            int iIntValue = num.intValue();
            Method methodM21106e2 = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "hidden_setBackgroundColor", cls);
            if (methodM21106e2 != null) {
                methodM21106e2.setAccessible(true);
                AbstractC11804m6.m21109h(objM21995b, methodM21106e2, Integer.valueOf(iIntValue));
            }
        }
        if (f11 != null) {
            float fFloatValue = f11.floatValue();
            Method methodM21106e3 = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "hidden_setBackgroundCornerRadius", Float.TYPE);
            if (methodM21106e3 != null) {
                methodM21106e3.setAccessible(true);
                AbstractC11804m6.m21109h(objM21995b, methodM21106e3, Float.valueOf(fFloatValue));
            }
        }
        AbstractC12486kb.m21994a(view, objM21995b);
        return true;
    }
}
