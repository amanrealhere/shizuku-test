package com.samsung.android.app.smartcapture.screenshot.textextraction;

import android.content.Context;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import lu.C6866o;
import mu.AbstractC7329l;
import p014aj.C0263a;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p522w9.AbstractC11248pe;
import p553xj.C12031a;
import p553xj.C12032b;
import tj.RunnableC9803h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/textextraction/ScreenAiDelegate;", "", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiDelegate {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f15107h = 0;

    /* JADX INFO: renamed from: a */
    public final Context f15108a;

    /* JADX INFO: renamed from: b */
    public final String f15109b;

    /* JADX INFO: renamed from: c */
    public final boolean f15110c;

    /* JADX INFO: renamed from: d */
    public final C6866o f15111d;

    /* JADX INFO: renamed from: e */
    public TextExtractionTaskExecutor.TextExtractionTask f15112e;

    /* JADX INFO: renamed from: f */
    public boolean f15113f;

    /* JADX INFO: renamed from: g */
    public final C12031a f15114g;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/textextraction/ScreenAiDelegate$Companion;", "", "<init>", "()V", "TAG", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [xj.a] */
    public ScreenAiDelegate(Context context, String filePath, boolean z9) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        this.f15108a = context;
        this.f15109b = filePath;
        this.f15110c = z9;
        final int i11 = 0;
        this.f15111d = AbstractC11248pe.m20529b(new Function0(this) { // from class: xj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ScreenAiDelegate f45830b;

            {
                this.f45830b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                ScreenAiDelegate screenAiDelegate = this.f45830b;
                switch (i12) {
                    case 0:
                        int i13 = ScreenAiDelegate.f15107h;
                        ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                        Context context2 = screenAiDelegate.f15108a;
                        screenAiEngine.getClass();
                        return ScreenAiEngine.m7818c(context2);
                    default:
                        int i14 = ScreenAiDelegate.f15107h;
                        Log.m6504d("ScreenAiDelegate", "onFinalRelease called");
                        ((ScreenAnalysisImpl) screenAiDelegate.m7440c()).m7829f(AbstractC7329l.m15683Q(new ScreenAiOption[]{new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true), new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION, ScreenAiSubFeature.DEFAULT, true), new ScreenAiOption(ScreenAiFeature.MULTIMODAL_INFERENCE, ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_CAPTURE, true)}));
                        return Unit.f28134a;
                }
            }
        });
        final int i12 = 1;
        this.f15114g = new Function0(this) { // from class: xj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ScreenAiDelegate f45830b;

            {
                this.f45830b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                ScreenAiDelegate screenAiDelegate = this.f45830b;
                switch (i13) {
                    case 0:
                        int i14 = ScreenAiDelegate.f15107h;
                        ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                        Context context2 = screenAiDelegate.f15108a;
                        screenAiEngine.getClass();
                        return ScreenAiEngine.m7818c(context2);
                    default:
                        int i15 = ScreenAiDelegate.f15107h;
                        Log.m6504d("ScreenAiDelegate", "onFinalRelease called");
                        ((ScreenAnalysisImpl) screenAiDelegate.m7440c()).m7829f(AbstractC7329l.m15683Q(new ScreenAiOption[]{new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true), new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION, ScreenAiSubFeature.DEFAULT, true), new ScreenAiOption(ScreenAiFeature.MULTIMODAL_INFERENCE, ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_CAPTURE, true)}));
                        return Unit.f28134a;
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m7438a(Uri uri, RunnableC9803h runnableC9803h, C2157e c2157e, C2157e c2157e2) {
        Log.m6504d("ScreenAiDelegate", "start OcrExtraction");
        this.f15113f = false;
        TextExtractionTaskExecutor.TextExtractionTask textExtractionTask = new TextExtractionTaskExecutor.TextExtractionTask(new ScreenAiDelegate$analyze$ocrExtraction$1(this, uri, runnableC9803h, c2157e, c2157e2, null), this.f15114g);
        synchronized (TextExtractionTaskExecutor.f15175a) {
            try {
                Log.m6504d("TextExtractionTaskExecutor", "executeImmediately");
                TextExtractionTaskExecutor.f15177c.set(textExtractionTask);
                AtomicReference atomicReference = TextExtractionTaskExecutor.f15176b;
                Job job = (Job) atomicReference.getAndSet(null);
                if (job != null) {
                    job.mo2419e(null);
                }
                C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(TextExtractionTaskExecutor.f15178d, null, null, new TextExtractionTaskExecutor$executeImmediately$1(textExtractionTask, null), 3);
                c0915p1M2345C.mo2405J(new C12032b(textExtractionTask, 0));
                atomicReference.set(c0915p1M2345C);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f15112e = textExtractionTask;
    }

    /* JADX INFO: renamed from: b */
    public final void m7439b(OcrData ocrData, C0263a c0263a) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        Log.m6504d("ScreenAiDelegate", "start EntityExtraction");
        this.f15113f = false;
        TextExtractionTaskExecutor.TextExtractionTask textExtractionTask = new TextExtractionTaskExecutor.TextExtractionTask(new ScreenAiDelegate$extractEntity$entityExtraction$1(this, ocrData, c0263a, null), this.f15114g);
        synchronized (TextExtractionTaskExecutor.f15175a) {
            Log.m6504d("TextExtractionTaskExecutor", "executeAfterPrevious");
            AtomicReference atomicReference = TextExtractionTaskExecutor.f15176b;
            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(TextExtractionTaskExecutor.f15178d, null, null, new TextExtractionTaskExecutor$executeAfterPrevious$1(textExtractionTask, (Job) atomicReference.get(), null), 3);
            c0915p1M2345C.mo2405J(new C12032b(textExtractionTask, 1));
            atomicReference.set(c0915p1M2345C);
        }
        this.f15112e = textExtractionTask;
    }

    /* JADX INFO: renamed from: c */
    public final ScreenAnalysis m7440c() {
        return (ScreenAnalysis) this.f15111d.getValue();
    }
}
