package com.samsung.android.app.smartcapture.baseutil.sep;

import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class SepWrapper$WindowManager$LayoutParams {
    /* JADX INFO: renamed from: a */
    public static void m6677a(WindowManager.LayoutParams layoutParams, int i11) {
        layoutParams.semAddExtensionFlags(i11);
    }

    /* JADX INFO: renamed from: b */
    public static void m6678b(WindowManager.LayoutParams layoutParams) {
        layoutParams.semAddPrivateFlags(64);
    }

    /* JADX INFO: renamed from: c */
    public static void m6679c(WindowManager.LayoutParams layoutParams) {
        layoutParams.semSetReceiveInsetsIgnoringZOrder(true);
    }
}
