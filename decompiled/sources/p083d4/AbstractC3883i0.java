package p083d4;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: d4.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3883i0 {
    /* JADX INFO: renamed from: a */
    public static C3896m1 m11290a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C3896m1 c3896m1M11308f = C3896m1.m11308f(null, rootWindowInsets);
        C3890k1 c3890k1 = c3896m1M11308f.f20458a;
        c3890k1.mo11256o(c3896m1M11308f);
        c3890k1.mo11282d(view.getRootView());
        return c3896m1M11308f;
    }

    /* JADX INFO: renamed from: b */
    public static void m11291b(View view, int i11, int i12) {
        view.setScrollIndicators(i11, i12);
    }
}
