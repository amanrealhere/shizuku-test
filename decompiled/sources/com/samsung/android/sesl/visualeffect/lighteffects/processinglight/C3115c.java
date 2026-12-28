package com.samsung.android.sesl.visualeffect.lighteffects.processinglight;

import android.graphics.Bitmap;
import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.processinglight.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3115c implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18548a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ProcessingLightRenderEffect f18549b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bitmap f18550c;

    public /* synthetic */ C3115c(ProcessingLightRenderEffect processingLightRenderEffect, Bitmap bitmap, int i11) {
        this.f18548a = i11;
        this.f18549b = processingLightRenderEffect;
        this.f18550c = bitmap;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18548a) {
            case 0:
                ProcessingLightRenderEffect.setLightMap$lambda$8(this.f18549b, this.f18550c, (RuntimeShader) obj);
                break;
            default:
                ProcessingLightRenderEffect.setTintTexture$lambda$4(this.f18549b, this.f18550c, (RuntimeShader) obj);
                break;
        }
    }
}
