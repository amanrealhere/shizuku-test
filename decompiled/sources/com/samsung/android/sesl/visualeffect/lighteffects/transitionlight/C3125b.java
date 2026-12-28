package com.samsung.android.sesl.visualeffect.lighteffects.transitionlight;

import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3125b implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18582a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TransitionLightRenderEffect f18583b;

    public /* synthetic */ C3125b(TransitionLightRenderEffect transitionLightRenderEffect, int i11) {
        this.f18582a = i11;
        this.f18583b = transitionLightRenderEffect;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f18582a;
        TransitionLightRenderEffect transitionLightRenderEffect = this.f18583b;
        RuntimeShader runtimeShader = (RuntimeShader) obj;
        switch (i11) {
            case 0:
                TransitionLightRenderEffect.setBitmap$lambda$5(transitionLightRenderEffect, runtimeShader);
                break;
            default:
                TransitionLightRenderEffect.setTransMap$lambda$13(transitionLightRenderEffect, runtimeShader);
                break;
        }
    }
}
