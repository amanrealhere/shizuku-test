package com.samsung.android.app.smartcapture.smartselect.clip;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewParent;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollectListener;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollectorParams;
import com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory;
import com.samsung.android.app.smartcapture.smartselect.filelooker.FileLooker;
import com.samsung.android.app.smartcapture.smartselect.filelooker.FileSizeUpdateListner;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewFileSizeUpdateListener;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import java.util.ArrayList;
import p323nk.RunnableC7554a;

/* JADX INFO: loaded from: classes.dex */
public class ClipperRunner {

    /* JADX INFO: renamed from: a */
    public final Context f15749a;

    /* JADX INFO: renamed from: b */
    public final SmartClipMainService f15750b;

    /* JADX INFO: renamed from: c */
    public ClipperFactory f15751c;

    /* JADX INFO: renamed from: d */
    public FileLooker f15752d;

    /* JADX INFO: renamed from: e */
    public ClipDataCollector f15753e;

    /* JADX INFO: renamed from: f */
    public CropView f15754f;

    /* JADX INFO: renamed from: g */
    public Rect f15755g;

    /* JADX INFO: renamed from: h */
    public SemSmartClipDataRepository f15756h;

    /* JADX INFO: renamed from: i */
    public SmartClipDataExtractor.WebData f15757i;

    /* JADX INFO: renamed from: j */
    public String f15758j;

    /* JADX INFO: renamed from: k */
    public String f15759k;

    /* JADX INFO: renamed from: l */
    public ArrayList f15760l;

    /* JADX INFO: renamed from: m */
    public String f15761m;

    /* JADX INFO: renamed from: n */
    public boolean f15762n;

    /* JADX INFO: renamed from: o */
    public boolean f15763o = false;

    /* JADX INFO: renamed from: p */
    public int f15764p = -1;

    /* JADX INFO: renamed from: q */
    public final CropViewSelectListener f15765q = new C25611();

    /* JADX INFO: renamed from: r */
    public final FileSizeUpdateListner f15766r = new FileSizeUpdateListner() { // from class: com.samsung.android.app.smartcapture.smartselect.clip.ClipperRunner.2
        @Override // com.samsung.android.app.smartcapture.smartselect.filelooker.FileSizeUpdateListner
        /* JADX INFO: renamed from: a */
        public final void mo7639a(long j11) {
            ViewParent viewParent = ClipperRunner.this.f15754f;
            if (viewParent instanceof CropViewFileSizeUpdateListener) {
                GifResizableCropView gifResizableCropView = (GifResizableCropView) ((CropViewFileSizeUpdateListener) viewParent);
                if (gifResizableCropView.f16190t3) {
                    float f11 = j11 / 1048576.0f;
                    gifResizableCropView.f16180j3 = f11;
                    gifResizableCropView.f16163S2.setText(String.format("%.2f %s", Float.valueOf(f11), gifResizableCropView.f16189s3));
                    long j12 = gifResizableCropView.f16179i3 + ((long) 500);
                    gifResizableCropView.f16179i3 = j12;
                    int i11 = (int) (j12 / 1000);
                    String str = String.format("%d / %d %s", Integer.valueOf(i11), Integer.valueOf(gifResizableCropView.f16184n3), gifResizableCropView.f16188r3);
                    gifResizableCropView.f16164T2.setText(str);
                    ImageView imageView = gifResizableCropView.f16168X2;
                    imageView.setAlpha(imageView.getAlpha() == 1.0f ? 0.0f : 1.0f);
                    if (gifResizableCropView.f16162R2.getVisibility() != 0) {
                        gifResizableCropView.f16162R2.setVisibility(0);
                    }
                    Log.m6501a("GifResizableCropView", "file Size : " + j11 + " record time : " + str);
                    if (i11 >= gifResizableCropView.f16184n3) {
                        gifResizableCropView.postDelayed(new RunnableC7554a(gifResizableCropView, 2), 100L);
                    }
                }
                Log.m6501a("GifResizableCropView", "onUpdateFileSize() fileSize :" + j11);
            }
        }
    };

    /* JADX INFO: renamed from: s */
    public final ClipDataCollectListener f15767s = new ClipDataCollectListener() { // from class: com.samsung.android.app.smartcapture.smartselect.clip.ClipperRunner.3
        @Override // com.samsung.android.app.smartcapture.smartselect.collector.ClipDataCollectListener
        /* JADX INFO: renamed from: a */
        public final void mo7640a(SemSmartClipDataRepository semSmartClipDataRepository, SmartClipDataExtractor.WebData webData, String str, String str2) {
            ClipperRunner clipperRunner = ClipperRunner.this;
            SmartClipMainService smartClipMainService = clipperRunner.f15750b;
            Context context = clipperRunner.f15749a;
            clipperRunner.f15756h = semSmartClipDataRepository;
            clipperRunner.f15757i = webData;
            clipperRunner.f15758j = str;
            clipperRunner.f15759k = str2;
            if (clipperRunner.f15764p != -1) {
                if (clipperRunner.f15764p != DeviceUtils.m6334q(context)) {
                    FileUtils.m6404f(str);
                    smartClipMainService.m7628u();
                    return;
                }
            }
            ClipperFactory clipperFactory = clipperRunner.f15751c;
            if (clipperFactory == null) {
                return;
            }
            IntentBuilder intentBuilderMo7650c = clipperFactory.mo7650c(context);
            if (new MultiWindowManagerReflection().m6590t() || DexUtils.m6360i(context.getDisplay()) || DexUtils.m6361j(context)) {
                intentBuilderMo7650c.f15837b = false;
            }
            intentBuilderMo7650c.f15836a = clipperRunner.f15755g;
            intentBuilderMo7650c.f15839d = clipperRunner.f15758j;
            intentBuilderMo7650c.f15842g = clipperRunner.f15759k;
            intentBuilderMo7650c.f15838c = clipperRunner.f15756h;
            intentBuilderMo7650c.f15840e = clipperRunner.f15760l;
            intentBuilderMo7650c.f15841f = clipperRunner.f15761m;
            intentBuilderMo7650c.f15843h = clipperRunner.f15757i;
            intentBuilderMo7650c.mo7658b(context, smartClipMainService);
        }
    };

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.clip.ClipperRunner$1 */
    public class C25611 implements CropViewSelectListener {
        public C25611() {
        }

        @Override // com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener
        /* JADX INFO: renamed from: a */
        public final void mo7636a(Rect rect, ArrayList arrayList, int i11) {
            ClipperRunner clipperRunner = ClipperRunner.this;
            Context context = clipperRunner.f15749a;
            if (clipperRunner.f15763o) {
                Log.m6502b("ClipperRunner", "mCropViewSelectListener::onSelectComplete() : Selection is cancelled");
                return;
            }
            if (clipperRunner.f15751c == null) {
                return;
            }
            Log.m6501a("ClipperRunner", "onSelectComplete() cropRect : " + rect);
            clipperRunner.f15755g = rect;
            clipperRunner.f15752d = clipperRunner.f15751c.mo7648a(context);
            clipperRunner.f15760l = arrayList;
            clipperRunner.f15762n = true;
            clipperRunner.f15764p = DeviceUtils.m6334q(context);
            String strM6280E = DeviceUtils.m6280E(context);
            clipperRunner.f15761m = strM6280E;
            String strMo7653a = clipperRunner.f15752d.mo7653a(strM6280E);
            if (strMo7653a == null) {
                Log.m6502b("ClipperRunner", "mCropViewSelectListener::onSelectComplete() filePathName is null.");
                return;
            }
            ClipDataCollectorParams clipDataCollectorParams = new ClipDataCollectorParams();
            clipDataCollectorParams.f15771a = rect;
            clipDataCollectorParams.f15772b = strMo7653a;
            clipDataCollectorParams.f15773c = i11;
            ClipperFactory clipperFactory = clipperRunner.f15751c;
            if (clipperFactory != null) {
                clipperRunner.f15753e = clipperFactory.mo7649b(context, clipperRunner.f15750b, rect, clipperRunner.f15767s);
            }
            clipperRunner.f15753e.mo7642b(clipDataCollectorParams);
            clipperRunner.f15752d.mo7655c(clipperRunner.f15766r);
        }

        @Override // com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener
        /* JADX INFO: renamed from: b */
        public final void mo7637b() {
            ClipperRunner clipperRunner = ClipperRunner.this;
            clipperRunner.f15753e.mo7643c();
            clipperRunner.f15752d.mo7654b();
        }

        @Override // com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener
        /* JADX INFO: renamed from: c */
        public final void mo7638c() {
            ClipperRunner clipperRunner = ClipperRunner.this;
            ClipDataCollector clipDataCollector = clipperRunner.f15753e;
            if (clipDataCollector != null) {
                clipDataCollector.mo7641a();
            }
            FileLooker fileLooker = clipperRunner.f15752d;
            if (fileLooker != null) {
                fileLooker.mo7654b();
            }
        }
    }

    public ClipperRunner(SmartClipMainService smartClipMainService) {
        this.f15749a = smartClipMainService.getContext();
        this.f15750b = smartClipMainService;
    }

    /* JADX INFO: renamed from: a */
    public final void m7634a(boolean z9) {
        if (!z9) {
            this.f15763o = true;
        }
        ClipDataCollector clipDataCollector = this.f15753e;
        if (clipDataCollector != null) {
            clipDataCollector.mo7641a();
        }
        FileLooker fileLooker = this.f15752d;
        if (fileLooker != null) {
            fileLooker.mo7654b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7635b() {
        CropView cropView = this.f15754f;
        if (cropView == null || !(cropView instanceof GifResizableCropView)) {
            return;
        }
        GifResizableCropView gifResizableCropView = (GifResizableCropView) cropView;
        gifResizableCropView.setWindowNotFocusableFlag(false);
        if (gifResizableCropView.f16190t3) {
            Log.m6504d("ClipperRunner", "onRecordCancel() called");
            ((C25611) this.f15765q).mo7638c();
        }
    }
}
