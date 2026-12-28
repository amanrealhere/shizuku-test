package com.samsung.android.sesl.visualeffect.lighteffects.processinglight;

import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.processinglight.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3113a implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18542a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ProcessingLightRenderEffect f18543b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18544c;

    public /* synthetic */ C3113a(ProcessingLightRenderEffect processingLightRenderEffect, float f11, int i11) {
        this.f18542a = i11;
        this.f18543b = processingLightRenderEffect;
        this.f18544c = f11;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18542a) {
            case 0:
                ProcessingLightRenderEffect.setLightIntensity$lambda$15(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
            case 1:
                ProcessingLightRenderEffect.setLightSaturation$lambda$16(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
            case 2:
                ProcessingLightRenderEffect.setStretch$lambda$14(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
            case 3:
                ProcessingLightRenderEffect.setDomainDeltaRatio$lambda$18(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
            case 4:
                ProcessingLightRenderEffect.setLightRotation$lambda$10(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
            case 5:
                ProcessingLightRenderEffect.setDomainStrength$lambda$19(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
            case 6:
                ProcessingLightRenderEffect.setDitherVariation$lambda$20(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
            default:
                ProcessingLightRenderEffect.setLightScale$lambda$13(this.f18543b, this.f18544c, (RuntimeShader) obj);
                break;
        }
    }
}
