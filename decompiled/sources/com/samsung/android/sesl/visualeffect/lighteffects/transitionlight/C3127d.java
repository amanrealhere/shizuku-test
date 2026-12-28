package com.samsung.android.sesl.visualeffect.lighteffects.transitionlight;

import android.graphics.Bitmap;
import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3127d implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18587a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TransitionLightRenderEffect f18588b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bitmap f18589c;

    public /* synthetic */ C3127d(TransitionLightRenderEffect transitionLightRenderEffect, Bitmap bitmap, int i11) {
        this.f18587a = i11;
        this.f18588b = transitionLightRenderEffect;
        this.f18589c = bitmap;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18587a) {
            case 0:
                TransitionLightRenderEffect.setTintTexture$lambda$10(this.f18588b, this.f18589c, (RuntimeShader) obj);
                break;
            case 1:
                TransitionLightRenderEffect.setTransMap$lambda$14(this.f18588b, this.f18589c, (RuntimeShader) obj);
                break;
            default:
                TransitionLightRenderEffect.setBitmap$lambda$6(this.f18588b, this.f18589c, (RuntimeShader) obj);
                break;
        }
    }
}
