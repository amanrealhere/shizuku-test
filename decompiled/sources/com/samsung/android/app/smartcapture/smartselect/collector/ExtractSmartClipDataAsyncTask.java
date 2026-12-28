package com.samsung.android.app.smartcapture.smartselect.collector;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.AsyncTask;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.content.smartclip.SemRemoteAppDataExtractionManager;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import com.samsung.android.content.smartclip.SemSmartClipMetaTagArray;

/* JADX INFO: loaded from: classes.dex */
public class ExtractSmartClipDataAsyncTask extends AsyncTask<ExtractSmartClipDataAsyncTaskParams, Void, Boolean> {

    /* JADX INFO: renamed from: a */
    public Context f15774a;

    /* JADX INFO: renamed from: b */
    public SmartSelectEnv f15775b;

    /* JADX INFO: renamed from: c */
    public ClipDataCollectListener f15776c;

    /* JADX INFO: renamed from: d */
    public Rect f15777d;

    /* JADX INFO: renamed from: e */
    public String f15778e;

    /* JADX INFO: renamed from: f */
    public long f15779f = 0;

    /* JADX INFO: renamed from: g */
    public SemSmartClipDataRepository f15780g;

    /* JADX INFO: renamed from: h */
    public SmartClipDataExtractor.WebData f15781h;

    @Override // android.os.AsyncTask
    public final Boolean doInBackground(ExtractSmartClipDataAsyncTaskParams[] extractSmartClipDataAsyncTaskParamsArr) {
        int iM6324l;
        this.f15779f = System.currentTimeMillis();
        Log.m6501a("ExtractSmartClipDataAsyncTask", "doInBackground");
        ExtractSmartClipDataAsyncTaskParams extractSmartClipDataAsyncTaskParams = extractSmartClipDataAsyncTaskParamsArr[0];
        Context context = extractSmartClipDataAsyncTaskParams.f15782a;
        this.f15774a = context;
        this.f15775b = extractSmartClipDataAsyncTaskParams.f15783b;
        this.f15777d = extractSmartClipDataAsyncTaskParams.f15784c;
        this.f15778e = extractSmartClipDataAsyncTaskParams.f15785d;
        this.f15776c = extractSmartClipDataAsyncTaskParams.f15786e;
        SemSmartClipDataRepository semSmartClipDataRepository = null;
        Point pointM6332p = DeviceUtils.m6332p(context, null);
        Rect rect = new Rect(0, 0, pointM6332p.x, pointM6332p.y);
        Rect rect2 = this.f15777d;
        if (rect2 == null || rect2.width() == 0 || rect2.height() == 0) {
            Log.m6502b("ExtractSmartClipDataAsyncTask", "doInBackground : incorrect target rect - " + rect2);
            rect2 = new Rect(this.f15777d);
        } else {
            rect2.intersect(rect);
        }
        if (((SmartClipMainService) this.f15775b).f15716c != SmartClipUtils.SelectMode.PIN_MODE) {
            boolean z9 = Rune.f13075n && DeviceUtils.m6295T(this.f15774a);
            if (z9) {
                Log.m6504d("ExtractSmartClipDataAsyncTask", "Edge Device and Edge is Activated");
                iM6324l = DeviceUtils.m6324l(this.f15774a);
                DeviceUtils.m6347w0(this.f15774a, 100);
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Log.m6502b("ExtractSmartClipDataAsyncTask", "InterruptedException occurred");
                }
            } else {
                iM6324l = 0;
            }
            Bitmap bitmapM6719d = CaptureUtils.m6719d(this.f15774a, rect);
            if (z9) {
                Log.m6504d("ExtractSmartClipDataAsyncTask", "Reset edge to previous value : " + iM6324l);
                DeviceUtils.m6347w0(this.f15774a, iM6324l);
            }
            if (bitmapM6719d != null) {
                String str = this.f15778e;
                Log.m6501a("ExtractSmartClipDataAsyncTask", "saveFile :" + str);
                ImageUtils.m6471h(bitmapM6719d, str, Bitmap.CompressFormat.JPEG);
            }
        }
        if (FeatureUtils.m6381e(this.f15774a)) {
            this.f15781h = SmartClipDataExtractor.m6260b(this.f15774a, rect2, ((SmartClipMainService) this.f15775b).m7619l().getDecorView().getWindowToken());
        } else {
            try {
                semSmartClipDataRepository = new SemRemoteAppDataExtractionManager(this.f15774a).getSmartClipDataByScreenRect(this.f15777d, ((SmartClipMainService) this.f15775b).m7619l().getDecorView().getWindowToken(), 0);
            } catch (RuntimeException e2) {
                Log.m6502b("ExtractSmartClipDataAsyncTask", "extractSmartClipData : Exception thrown - " + e2.toString());
            }
            if (semSmartClipDataRepository == null) {
                Log.m6502b("ExtractSmartClipDataAsyncTask", "extractSmartClipData : repository is null! Creating empty repository...");
                semSmartClipDataRepository = new SemSmartClipDataRepository();
                semSmartClipDataRepository.setContentType("image");
            } else {
                Log.m6501a("ExtractSmartClipDataAsyncTask", "extractSmartClipData : content rect from repository : " + semSmartClipDataRepository.getContentRect());
            }
            if ("flipboard.app".equals(semSmartClipDataRepository.getAppPackageName())) {
                Log.m6501a("ExtractSmartClipDataAsyncTask", "extractSmartClipData : Target app is flipboard. discarding meta tags...");
                SemSmartClipMetaTagArray allMetaTags = semSmartClipDataRepository.getAllMetaTags();
                allMetaTags.removeMetaTags("plain_text");
                allMetaTags.removeMetaTags("html");
                allMetaTags.removeMetaTags("file_path_html");
                allMetaTags.removeMetaTags("url");
                allMetaTags.removeMetaTags("title");
            }
            this.f15780g = semSmartClipDataRepository;
            this.f15781h = SmartClipDataExtractor.m6261c(semSmartClipDataRepository);
        }
        return Boolean.TRUE;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Boolean bool) {
        Boolean bool2 = bool;
        Log.m6501a("ExtractSmartClipDataAsyncTask", "onPostExecute : result = " + bool2);
        Assert.m6494b(null, this.f15776c != null);
        ClipDataCollectListener clipDataCollectListener = this.f15776c;
        if (clipDataCollectListener != null) {
            SemSmartClipDataRepository semSmartClipDataRepository = this.f15780g;
            SmartClipDataExtractor.WebData webData = this.f15781h;
            String str = this.f15778e;
            clipDataCollectListener.mo7640a(semSmartClipDataRepository, webData, str, str);
        }
        Log.m6501a("ExtractSmartClipDataAsyncTask", "onPostExecute : elapsed = " + (System.currentTimeMillis() - this.f15779f));
        super.onPostExecute(bool2);
    }
}
