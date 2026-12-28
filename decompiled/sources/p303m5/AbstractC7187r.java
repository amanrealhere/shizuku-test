package p303m5;

import android.view.Window;
import android.view.WindowInsets;

/* JADX INFO: renamed from: m5.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7187r {
    /* JADX INFO: renamed from: a */
    public static void m15510a(Window window) {
        window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
    }
}
