package p083d4;

import android.view.View;

/* JADX INFO: renamed from: d4.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3889k0 {
    /* JADX INFO: renamed from: a */
    public static CharSequence m11297a(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m11298b(View view) {
        return view.isAccessibilityHeading();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11299c(View view) {
        return view.isScreenReaderFocusable();
    }

    /* JADX INFO: renamed from: d */
    public static void m11300d(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }
}
