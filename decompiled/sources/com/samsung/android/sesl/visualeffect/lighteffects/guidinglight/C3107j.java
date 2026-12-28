package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.graphics.Bitmap;
import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.j */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3107j implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18522a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap f18523b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ GuidingLightRenderEffect f18524c;

    public /* synthetic */ C3107j(Bitmap bitmap, GuidingLightRenderEffect guidingLightRenderEffect, int i11) {
        this.f18522a = i11;
        this.f18523b = bitmap;
        this.f18524c = guidingLightRenderEffect;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18522a) {
            case 0:
                GuidingLightRenderEffect.setTintTexture$lambda$31(this.f18524c, this.f18523b, (RuntimeShader) obj);
                break;
            case 1:
                GuidingLightRenderEffect.setLightmap$lambda$15(this.f18523b, this.f18524c, (RuntimeShader) obj);
                break;
            default:
                GuidingLightRenderEffect.setLightmapGlow$lambda$17(this.f18523b, this.f18524c, (RuntimeShader) obj);
                break;
        }
    }

    public /* synthetic */ C3107j(GuidingLightRenderEffect guidingLightRenderEffect, Bitmap bitmap) {
        this.f18522a = 0;
        this.f18524c = guidingLightRenderEffect;
        this.f18523b = bitmap;
    }
}
