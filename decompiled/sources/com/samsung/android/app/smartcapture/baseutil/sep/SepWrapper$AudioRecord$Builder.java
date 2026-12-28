package com.samsung.android.app.smartcapture.baseutil.sep;

import android.media.AudioRecord;

/* JADX INFO: loaded from: classes.dex */
public abstract class SepWrapper$AudioRecord$Builder {
    /* JADX INFO: renamed from: a */
    public static void m6644a(AudioRecord.Builder builder) {
        builder.semAllowConcurrentCapture(true);
    }
}
