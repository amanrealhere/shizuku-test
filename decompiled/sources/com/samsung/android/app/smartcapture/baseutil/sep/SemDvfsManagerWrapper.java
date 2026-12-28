package com.samsung.android.app.smartcapture.baseutil.sep;

import android.content.Context;
import com.samsung.android.os.SemDvfsManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class SemDvfsManagerWrapper {
    /* JADX INFO: renamed from: a */
    public static SemDvfsManager m6626a(Context context) {
        return SemDvfsManager.createInstance(context);
    }
}
