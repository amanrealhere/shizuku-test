package com.samsung.android.app.smartcapture.screenshot;

import android.content.Context;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import p234j5.C6099a;

/* JADX INFO: loaded from: classes.dex */
public class ExtractWebDataAsyncTask extends AsyncTask<Void, Void, Void> {

    /* JADX INFO: renamed from: a */
    public final Context f14693a;

    /* JADX INFO: renamed from: b */
    public final Rect f14694b;

    /* JADX INFO: renamed from: c */
    public final IBinder f14695c;

    /* JADX INFO: renamed from: d */
    public C6099a f14696d;

    /* JADX INFO: renamed from: e */
    public SmartClipDataExtractor.WebData f14697e;

    public ExtractWebDataAsyncTask(Context context, Rect rect, IBinder iBinder) {
        this.f14693a = context;
        this.f14694b = rect;
        this.f14695c = iBinder;
    }

    @Override // android.os.AsyncTask
    public final Void doInBackground(Void[] voidArr) {
        Log.m6504d("ExtractWebDataAsyncTask", "doInBackground : getWebdata");
        this.f14697e = SmartClipDataExtractor.m6260b(this.f14693a, this.f14694b, this.f14695c);
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Void r5) {
        Void r11 = r5;
        C6099a c6099a = this.f14696d;
        if (c6099a != null) {
            ((ScrollCaptureAbstractMainUiView) c6099a.f27184b).f14783L = this.f14697e;
        }
        super.onPostExecute(r11);
    }
}
