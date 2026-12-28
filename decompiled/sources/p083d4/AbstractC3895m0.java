package p083d4;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: d4.m0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3895m0 {
    /* JADX INFO: renamed from: a */
    public static WindowInsets m11305a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m11306b(View view) {
        return view.getStateDescription();
    }

    /* JADX INFO: renamed from: c */
    public static void m11307c(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
