package com.samsung.android.sesl.visualeffect.lighteffects.processinglight;

import android.graphics.RuntimeShader;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.livetranslation.util.OcrDataToSceneTextConverter;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.processinglight.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3114b implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18545a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f18546b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18547c;

    public /* synthetic */ C3114b(int i11, ProcessingLightRenderEffect processingLightRenderEffect, int i12) {
        this.f18545a = i12;
        this.f18546b = i11;
        this.f18547c = processingLightRenderEffect;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18545a) {
            case 0:
                ProcessingLightRenderEffect.setDomainColor$lambda$17(this.f18546b, (ProcessingLightRenderEffect) this.f18547c, (RuntimeShader) obj);
                break;
            case 1:
                ProcessingLightRenderEffect.setLightColor$lambda$9(this.f18546b, (ProcessingLightRenderEffect) this.f18547c, (RuntimeShader) obj);
                break;
            default:
                ((OcrDataToSceneTextConverter) this.f18547c).lambda$convert$1(this.f18546b, (LttOcrResult.BlockInfo) obj);
                break;
        }
    }

    public /* synthetic */ C3114b(OcrDataToSceneTextConverter ocrDataToSceneTextConverter, int i11) {
        this.f18545a = 2;
        this.f18547c = ocrDataToSceneTextConverter;
        this.f18546b = i11;
    }
}
