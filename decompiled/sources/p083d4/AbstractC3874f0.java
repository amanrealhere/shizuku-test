package p083d4;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: d4.f0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3874f0 {
    /* JADX INFO: renamed from: a */
    public static WindowInsets m11266a(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: b */
    public static void m11267b(View view) {
        view.requestApplyInsets();
    }
}
