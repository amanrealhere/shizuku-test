package com.samsung.android.app.smartcapture.smartselect.preview.textextraction;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.C2599d;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lk.C6746a;
import lu.C6866o;
import mu.AbstractC7329l;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.C5518c;
import p233j4.C6078q0;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/smartselect/preview/textextraction/ShapePreviewTextExtractionDelegate;", "", "Companion", "smartselect_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ShapePreviewTextExtractionDelegate {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f16116f = 0;

    /* JADX INFO: renamed from: a */
    public final Context f16117a;

    /* JADX INFO: renamed from: b */
    public final C5518c f16118b;

    /* JADX INFO: renamed from: c */
    public C0915p1 f16119c;

    /* JADX INFO: renamed from: d */
    public final C6866o f16120d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f16121e;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/smartselect/preview/textextraction/ShapePreviewTextExtractionDelegate$Companion;", "", "<init>", "()V", "TAG", "", "smartselect_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ShapePreviewTextExtractionDelegate(Context context, String filePath) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        this.f16117a = context;
        this.f16118b = AbstractC0878d0.m2361c(AbstractC0899k0.f3948a);
        this.f16120d = AbstractC11248pe.m20529b(new C6078q0(4, this));
        this.f16121e = ImageUtils.m6472i(filePath);
    }

    /* JADX INFO: renamed from: a */
    public final void m7742a() {
        Log.m6504d("ShapePreviewTextExtractionDelegate", "Cancel");
        AbstractC0878d0.m2345C(this.f16118b, null, null, new ShapePreviewTextExtractionDelegate$cancel$1(this, null), 3).mo2405J(new C6746a(this, 1));
    }

    /* JADX INFO: renamed from: b */
    public final void m7743b(C2599d c2599d) {
        Log.m6504d("ShapePreviewTextExtractionDelegate", "start FullExtraction");
        C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(this.f16118b, null, null, new ShapePreviewTextExtractionDelegate$extract$1(this, new ScreenAiOption(ScreenAiFeature.NAMED_TEXT_EXTRACTION), new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true), new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION, ScreenAiSubFeature.DEFAULT, true), c2599d, null), 3);
        c0915p1M2345C.mo2405J(new C6746a(this, 0));
        this.f16119c = c0915p1M2345C;
    }

    /* JADX INFO: renamed from: c */
    public final void m7744c() {
        ((ScreenAnalysisImpl) ((ScreenAnalysis) this.f16120d.getValue())).m7829f(AbstractC7329l.m15683Q(new ScreenAiOption[]{new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true), new ScreenAiOption(ScreenAiFeature.NAMED_TEXT_EXTRACTION), new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION, ScreenAiSubFeature.DEFAULT, true)}));
        Bitmap bitmap = this.f16121e;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }
}
