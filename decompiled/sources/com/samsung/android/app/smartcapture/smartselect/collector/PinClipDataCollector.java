package com.samsung.android.app.smartcapture.smartselect.collector;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.AsyncTask;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;

/* JADX INFO: loaded from: classes.dex */
public class PinClipDataCollector extends ClipDataCollector {

    /* JADX INFO: renamed from: a */
    public Context f15811a;

    /* JADX INFO: renamed from: b */
    public Rect f15812b;

    /* JADX INFO: renamed from: c */
    public String f15813c;

    /* JADX INFO: renamed from: d */
    public SmartSelectEnv f15814d;

    /* JADX INFO: renamed from: e */
    public ClipDataCollectListener f15815e;

    /* JADX INFO: renamed from: f */
    public ExtractSmartClipDataAsyncTaskParams f15816f;

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: a */
    public final void mo7641a() {
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: b */
    public final void mo7642b(ClipDataCollectorParams clipDataCollectorParams) {
        StringBuilder sb2 = new StringBuilder("start() rect :");
        Rect rect = clipDataCollectorParams.f15771a;
        sb2.append(rect);
        sb2.append("  file :");
        String str = clipDataCollectorParams.f15772b;
        sb2.append(str);
        sb2.append(" scaleRae : ");
        sb2.append(clipDataCollectorParams.f15773c);
        Log.m6501a("PinClipDataCollector", sb2.toString());
        this.f15812b = rect;
        this.f15813c = str;
        Context context = this.f15811a;
        Bitmap bitmapCreateBitmap = null;
        if (rect != null) {
            Point pointM6332p = DeviceUtils.m6332p(context, null);
            int iM6324l = 0;
            Rect rect2 = new Rect(0, 0, pointM6332p.x, pointM6332p.y);
            boolean z9 = Rune.f13075n && DeviceUtils.m6295T(context);
            if (z9) {
                Log.m6504d("PinClipDataCollector", "Edge Device and Edge is Activated");
                iM6324l = DeviceUtils.m6324l(context);
                DeviceUtils.m6347w0(context, 100);
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Log.m6502b("PinClipDataCollector", "InterruptedException occurred");
                }
            }
            Bitmap bitmapM6719d = CaptureUtils.m6719d(context, rect2);
            if (z9) {
                Log.m6504d("PinClipDataCollector", "Reset edge to previous value : " + iM6324l);
                DeviceUtils.m6347w0(context, iM6324l);
            }
            if (bitmapM6719d != null) {
                Rect rect3 = this.f15812b;
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapM6719d, rect3.left, rect3.top, rect3.width(), this.f15812b.height());
            }
        }
        if (bitmapCreateBitmap != null) {
            Log.m6501a("PinClipDataCollector", "saveFile :" + this.f15813c);
            ImageUtils.m6471h(bitmapCreateBitmap, this.f15813c, Bitmap.CompressFormat.JPEG);
        }
        this.f15816f = new ExtractSmartClipDataAsyncTaskParams(this.f15811a, this.f15812b, clipDataCollectorParams.f15772b, this.f15814d, this.f15815e);
        new ExtractSmartClipDataAsyncTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f15816f);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector
    /* JADX INFO: renamed from: c */
    public final void mo7643c() {
    }
}
