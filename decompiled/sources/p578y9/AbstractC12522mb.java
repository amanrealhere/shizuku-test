package p578y9;

import android.graphics.Rect;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p491v.AbstractC10564n2;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.mb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12522mb {
    /* JADX INFO: renamed from: a */
    public static boolean m22030a(ViewGroup viewGroup) {
        Field fieldM21104c = AbstractC11804m6.m21104c("mSemScrollingByScrollbar", View.class);
        if (fieldM21104c == null) {
            return false;
        }
        Object objM21102a = AbstractC11804m6.m21102a(viewGroup, fieldM21104c);
        if (objM21102a instanceof Boolean) {
            return ((Boolean) objM21102a).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m22031b(View view) {
        Method method = null;
        try {
            method = View.class.getMethod("semIsHighContrastTextEnabled", null);
        } catch (NoSuchMethodException unused) {
        }
        if (method != null) {
            Object objM21109h = AbstractC11804m6.m21109h(view, method, new Object[0]);
            if (objM21109h instanceof Boolean) {
                return ((Boolean) objM21109h).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m22032c(Rect rect, View view) {
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "isVisibleToUser", Rect.class);
        if (methodM21105d == null) {
            return false;
        }
        Object objM21109h = AbstractC11804m6.m21109h(view, methodM21105d, rect);
        if (objM21109h instanceof Boolean) {
            return ((Boolean) objM21109h).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static Object m22033d(AbstractC10564n2 abstractC10564n2) {
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "hidden_semGetHoverPopup", Boolean.TYPE);
        if (methodM21105d != null) {
            return AbstractC11804m6.m21109h(abstractC10564n2, methodM21105d, Boolean.TRUE);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static void m22034e(View view, Object obj) {
        try {
            Method methodM21105d = AbstractC11804m6.m21105d(View.class, "hidden_semSetBlurInfo", Class.forName("android.view.SemBlurInfo"));
            if (methodM21105d != null) {
                AbstractC11804m6.m21109h(view, methodM21105d, obj);
            }
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m22035f(View view, int i11) {
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "hidden_semSetHoverPopupType", Integer.TYPE);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(view, methodM21105d, Integer.valueOf(i11));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m22036g(View view, int i11, PointerIcon pointerIcon) {
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "hidden_semSetPointerIcon", Integer.TYPE, PointerIcon.class);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(view, methodM21105d, Integer.valueOf(i11), pointerIcon);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m22037h(View view, Boolean bool) {
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "semEnableExpandedCanvasBlur", Boolean.TYPE);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(view, methodM21105d, bool);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m22038i(View view, float f11) {
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "setFrameContentVelocity", Float.TYPE);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(view, methodM21105d, Float.valueOf(f11));
        }
    }
}
