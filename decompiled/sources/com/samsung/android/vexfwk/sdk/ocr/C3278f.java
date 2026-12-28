package com.samsung.android.vexfwk.sdk.ocr;

import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkOcrRecognizeOptions;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3278f implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkOcrRecognizeOptions f18758b;

    public /* synthetic */ C3278f(VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, int i11) {
        this.f18757a = i11;
        this.f18758b = vexFwkOcrRecognizeOptions;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18757a;
        VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions = this.f18758b;
        VexFwkMetadataNative vexFwkMetadataNative = (VexFwkMetadataNative) obj;
        switch (i11) {
            case 0:
                return VexFwkImageOcrV2.C32711.AnonymousClass1.C132491.invokeSuspend$lambda$2(vexFwkOcrRecognizeOptions, vexFwkMetadataNative);
            case 1:
                return VexFwkImageOcr.recognizeImpl$lambda$17$lambda$12(vexFwkOcrRecognizeOptions, vexFwkMetadataNative);
            default:
                return VexFwkImageOcr.hasTextImpl$lambda$10$lambda$4(vexFwkOcrRecognizeOptions, vexFwkMetadataNative);
        }
    }
}
