package com.samsung.android.vexfwk.sdk.ocr;

import com.samsung.android.vexfwk.param.VexFwkOcrRecognizeOptions;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3274b implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18744a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkImageOcr f18745b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ VexFwkOcrRecognizeOptions f18746c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18747d;

    public /* synthetic */ C3274b(VexFwkImageOcr vexFwkImageOcr, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Object obj, int i11) {
        this.f18744a = i11;
        this.f18745b = vexFwkImageOcr;
        this.f18746c = vexFwkOcrRecognizeOptions;
        this.f18747d = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18744a) {
            case 0:
                return VexFwkImageOcr.recognizeImpl$lambda$17(this.f18745b, this.f18746c, this.f18747d);
            default:
                return VexFwkImageOcr.hasTextImpl$lambda$10(this.f18745b, this.f18746c, this.f18747d);
        }
    }
}
