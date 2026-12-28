package com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader;

import android.graphics.RuntimeShader;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.RadialGradRenderEffect;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3095c implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18487a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f18488b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f18489c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ VibeRenderEffectBase f18490d;

    public /* synthetic */ C3095c(VibeRenderEffectBase vibeRenderEffectBase, int i11, int i12) {
        this.f18490d = vibeRenderEffectBase;
        this.f18488b = i11;
        this.f18489c = i12;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18487a) {
            case 0:
                VibeRenderEffectBase.setSize$lambda$10(this.f18490d, this.f18488b, this.f18489c, (RuntimeShader) obj);
                break;
            default:
                RadialGradRenderEffect.setSpotColor$lambda$10(this.f18488b, (RadialGradRenderEffect) this.f18490d, this.f18489c, (RuntimeShader) obj);
                break;
        }
    }

    public /* synthetic */ C3095c(RadialGradRenderEffect radialGradRenderEffect, int i11, int i12) {
        this.f18488b = i11;
        this.f18490d = radialGradRenderEffect;
        this.f18489c = i12;
    }
}
