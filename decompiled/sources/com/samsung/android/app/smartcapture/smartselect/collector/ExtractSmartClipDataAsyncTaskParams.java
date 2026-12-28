package com.samsung.android.app.smartcapture.smartselect.collector;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;

/* JADX INFO: loaded from: classes.dex */
public class ExtractSmartClipDataAsyncTaskParams {

    /* JADX INFO: renamed from: a */
    public final Context f15782a;

    /* JADX INFO: renamed from: b */
    public final SmartSelectEnv f15783b;

    /* JADX INFO: renamed from: c */
    public final Rect f15784c;

    /* JADX INFO: renamed from: d */
    public final String f15785d;

    /* JADX INFO: renamed from: e */
    public final ClipDataCollectListener f15786e;

    public ExtractSmartClipDataAsyncTaskParams(Context context, Rect rect, String str, SmartSelectEnv smartSelectEnv, ClipDataCollectListener clipDataCollectListener) {
        this.f15782a = context;
        this.f15784c = rect;
        this.f15785d = str;
        this.f15783b = smartSelectEnv;
        this.f15786e = clipDataCollectListener;
    }
}
