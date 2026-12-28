package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3120e implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18565a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RadialGradRenderEffect f18566b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f18567c;

    public /* synthetic */ C3120e(int i11, RadialGradRenderEffect radialGradRenderEffect) {
        this.f18567c = i11;
        this.f18566b = radialGradRenderEffect;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18565a) {
            case 0:
                RadialGradRenderEffect.setBackgroundColor$lambda$6(this.f18567c, this.f18566b, (RuntimeShader) obj);
                break;
            default:
                RadialGradRenderEffect.setSpotCount$lambda$7(this.f18566b, this.f18567c, (RuntimeShader) obj);
                break;
        }
    }

    public /* synthetic */ C3120e(RadialGradRenderEffect radialGradRenderEffect, int i11) {
        this.f18566b = radialGradRenderEffect;
        this.f18567c = i11;
    }
}
