package p491v;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;
import p228j.C5944j;

/* JADX INFO: renamed from: v.t3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10595t3 {
    /* JADX INFO: renamed from: a */
    public static OnBackInvokedDispatcher m19898a(View view) {
        return view.findOnBackInvokedDispatcher();
    }

    /* JADX INFO: renamed from: b */
    public static OnBackInvokedCallback m19899b(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new C5944j(0, runnable);
    }

    /* JADX INFO: renamed from: c */
    public static void m19900c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }

    /* JADX INFO: renamed from: d */
    public static void m19901d(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
