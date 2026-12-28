package p228j;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: renamed from: j.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5927a0 {
    /* JADX INFO: renamed from: a */
    public static OnBackInvokedDispatcher m13570a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    /* JADX INFO: renamed from: b */
    public static OnBackInvokedCallback m13571b(Object obj, LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0) {
        Objects.requireNonNull(layoutInflaterFactory2C5937f0);
        C5944j c5944j = new C5944j(1, layoutInflaterFactory2C5937f0);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, c5944j);
        return c5944j;
    }

    /* JADX INFO: renamed from: c */
    public static void m13572c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
