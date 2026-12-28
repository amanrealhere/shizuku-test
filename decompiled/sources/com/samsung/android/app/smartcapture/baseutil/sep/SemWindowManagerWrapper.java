package com.samsung.android.app.smartcapture.baseutil.sep;

import android.graphics.Point;
import com.samsung.android.view.SemWindowManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class SemWindowManagerWrapper {
    /* JADX INFO: renamed from: a */
    public static void m6635a(Point point) {
        m6636b().getInitialDisplaySize(point);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized SemWindowManager m6636b() {
        return SemWindowManager.getInstance();
    }
}
