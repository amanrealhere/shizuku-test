package com.samsung.android.app.smartcapture.smartselect.collector;

import android.content.Context;
import android.graphics.Rect;
import android.os.AsyncTask;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;

/* JADX INFO: loaded from: classes.dex */
public class ShapeClipDataCollector extends ClipDataCollector {

    /* JADX INFO: renamed from: a */
    public Context f15817a;

    /* JADX INFO: renamed from: b */
    public Rect f15818b;

    /* JADX INFO: renamed from: c */
    public SmartSelectEnv f15819c;

    /* JADX INFO: renamed from: d */
    public ClipDataCollectListener f15820d;

    /* JADX INFO: renamed from: e */
    public ExtractSmartClipDataAsyncTaskParams f15821e;

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: a */
    public final void mo7641a() {
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: b */
    public final void mo7642b(ClipDataCollectorParams clipDataCollectorParams) {
        Log.m6501a("ShapeClipDataCollector", "start() rect :" + clipDataCollectorParams.f15771a + "  file :" + clipDataCollectorParams.f15772b + " scaleRae : " + clipDataCollectorParams.f15773c);
        this.f15821e = new ExtractSmartClipDataAsyncTaskParams(this.f15817a, this.f15818b, clipDataCollectorParams.f15772b, this.f15819c, this.f15820d);
        new ExtractSmartClipDataAsyncTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f15821e);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: c */
    public final void mo7643c() {
    }
}
