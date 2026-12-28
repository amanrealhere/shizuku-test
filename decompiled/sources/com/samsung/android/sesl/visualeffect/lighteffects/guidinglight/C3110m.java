package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.graphics.PointF;
import android.graphics.RuntimeShader;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.m */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3110m implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18532a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GuidingLightRenderEffect f18533b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PointF f18534c;

    public /* synthetic */ C3110m(GuidingLightRenderEffect guidingLightRenderEffect, PointF pointF, int i11) {
        this.f18532a = i11;
        this.f18533b = guidingLightRenderEffect;
        this.f18534c = pointF;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18532a) {
            case 0:
                GuidingLightRenderEffect.setViewCenter$lambda$10(this.f18533b, this.f18534c, (RuntimeShader) obj);
                break;
            case 1:
                GuidingLightRenderEffect.setRoundRectDirection$lambda$12(this.f18533b, this.f18534c, (RuntimeShader) obj);
                break;
            default:
                GuidingLightRenderEffect.setLightPos$lambda$18(this.f18533b, this.f18534c, (RuntimeShader) obj);
                break;
        }
    }
}
