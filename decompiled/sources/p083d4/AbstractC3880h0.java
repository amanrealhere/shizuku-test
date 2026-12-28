package p083d4;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: d4.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3880h0 {
    /* JADX INFO: renamed from: a */
    public static C3896m1 m11271a(View view, C3896m1 c3896m1, Rect rect) {
        WindowInsets windowInsetsM11313e = c3896m1.m11313e();
        if (windowInsetsM11313e != null) {
            return C3896m1.m11308f(view, view.computeSystemWindowInsets(windowInsetsM11313e, rect));
        }
        rect.setEmpty();
        return c3896m1;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m11272b(View view) {
        return view.getBackgroundTintList();
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m11273c(View view) {
        return view.getBackgroundTintMode();
    }

    /* JADX INFO: renamed from: d */
    public static String m11274d(View view) {
        return view.getTransitionName();
    }

    /* JADX INFO: renamed from: e */
    public static float m11275e(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: f */
    public static void m11276f(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* JADX INFO: renamed from: g */
    public static void m11277g(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* JADX INFO: renamed from: h */
    public static void m11278h(View view, float f11) {
        view.setElevation(f11);
    }

    /* JADX INFO: renamed from: i */
    public static void m11279i(View view, InterfaceC3894m interfaceC3894m) {
        ViewOnApplyWindowInsetsListenerC3877g0 viewOnApplyWindowInsetsListenerC3877g0 = interfaceC3894m != null ? new ViewOnApplyWindowInsetsListenerC3877g0(view, interfaceC3894m) : null;
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (viewOnApplyWindowInsetsListenerC3877g0 != null) {
            view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC3877g0);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m11280j(View view, String str) {
        view.setTransitionName(str);
    }

    /* JADX INFO: renamed from: k */
    public static void m11281k(View view) {
        view.stopNestedScroll();
    }
}
