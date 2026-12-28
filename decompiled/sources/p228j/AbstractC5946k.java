package p228j;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: renamed from: j.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5946k {
    /* JADX INFO: renamed from: a */
    public static OnBackInvokedDispatcher m13616a(DialogInterfaceC5952n dialogInterfaceC5952n) {
        return dialogInterfaceC5952n.getOnBackInvokedDispatcher();
    }

    /* JADX INFO: renamed from: b */
    public static OnBackInvokedCallback m13617b(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new C5944j(0, runnable);
    }

    /* JADX INFO: renamed from: c */
    public static void m13618c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(0, (OnBackInvokedCallback) obj2);
    }

    /* JADX INFO: renamed from: d */
    public static void m13619d(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
