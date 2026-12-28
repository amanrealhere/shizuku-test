package com.samsung.android.vexfwk.param;

import com.samsung.android.vexfwk.ocr.VexFwkImageOcrOptionCapabilities;
import java.nio.IntBuffer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.param.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3200a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IntBuffer f18667b;

    public /* synthetic */ C3200a(IntBuffer intBuffer, int i11) {
        this.f18666a = i11;
        this.f18667b = intBuffer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18666a;
        int iIntValue = ((Integer) obj).intValue();
        IntBuffer intBuffer = this.f18667b;
        switch (i11) {
            case 0:
                return VexFwkBokehEffectSupportedFeatures.Companion.fromBuffer$lambda$1(intBuffer, iIntValue);
            case 1:
                return VexFwkDocumentDetectionSupportedTypes.Companion.fromBuffer$lambda$1(intBuffer, iIntValue);
            case 2:
                return VexFwkDocumentRefinerSupportedModes.Companion.fromBuffer$lambda$1(intBuffer, iIntValue);
            case 3:
                return VexFwkObjectRemoverSupportedModes.Companion.fromBuffer$lambda$1(intBuffer, iIntValue);
            case 4:
                return Integer.valueOf(VexFwkUnifiedDetectorSupportedModes.Companion.fromBuffer$lambda$0(intBuffer, iIntValue));
            default:
                return VexFwkImageOcrOptionCapabilities.Companion.fromBuffer$lambda$1(intBuffer, iIntValue);
        }
    }
}
