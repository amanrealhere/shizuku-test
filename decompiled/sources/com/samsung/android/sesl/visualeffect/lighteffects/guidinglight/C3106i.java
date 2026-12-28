package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.i */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3106i implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18519a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GuidingLightRenderEffect f18520b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18521c;

    public /* synthetic */ C3106i(GuidingLightRenderEffect guidingLightRenderEffect, float f11, int i11) {
        this.f18519a = i11;
        this.f18520b = guidingLightRenderEffect;
        this.f18521c = f11;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18519a) {
            case 0:
                GuidingLightRenderEffect.setReflLightIntensity$lambda$26(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 1:
                GuidingLightRenderEffect.setReflAlbedo$lambda$27(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 2:
                GuidingLightRenderEffect.setGlobalLuminance$lambda$8(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 3:
                GuidingLightRenderEffect.setStretch$lambda$5(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 4:
                GuidingLightRenderEffect.setProgress$lambda$3(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 5:
                GuidingLightRenderEffect.setViewCornerRadius$lambda$13(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 6:
                GuidingLightRenderEffect.setReflLightRadius$lambda$25(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 7:
                GuidingLightRenderEffect.setOutlineThickness$lambda$36(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 8:
                GuidingLightRenderEffect.setLightIntensity$lambda$20(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 9:
                GuidingLightRenderEffect.setGlowIntensity$lambda$22(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 10:
                GuidingLightRenderEffect.setGlowRadius$lambda$23(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 11:
                GuidingLightRenderEffect.setLightRadius$lambda$19(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 12:
                GuidingLightRenderEffect.setStretchDirLit$lambda$6(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 13:
                GuidingLightRenderEffect.setDitherVariation$lambda$28(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 14:
                GuidingLightRenderEffect.setSaturation$lambda$7(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 15:
                GuidingLightRenderEffect.setViewAlpha$lambda$4(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 16:
                GuidingLightRenderEffect.setGlowSharpness$lambda$24(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 17:
                GuidingLightRenderEffect.setCircleRadius$lambda$29(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            case 18:
                GuidingLightRenderEffect.setBoundarySmoothWidth$lambda$37(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
            default:
                GuidingLightRenderEffect.setOuterSaturation$lambda$9(this.f18520b, this.f18521c, (RuntimeShader) obj);
                break;
        }
    }
}
