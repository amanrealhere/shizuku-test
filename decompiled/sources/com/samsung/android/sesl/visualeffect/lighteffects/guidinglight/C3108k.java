package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.graphics.PointF;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightRenderEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightRenderEffect;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.k */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3108k implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18525a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Shader f18526b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PointF f18527c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ VibeRenderEffectBase f18528d;

    public /* synthetic */ C3108k(VibeRenderEffectBase vibeRenderEffectBase, Shader shader, PointF pointF, int i11) {
        this.f18525a = i11;
        this.f18528d = vibeRenderEffectBase;
        this.f18526b = shader;
        this.f18527c = pointF;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18525a) {
            case 0:
                GuidingLightRenderEffect.setTintShader$lambda$33((GuidingLightRenderEffect) this.f18528d, this.f18526b, this.f18527c, (RuntimeShader) obj);
                break;
            case 1:
                ProcessingLightRenderEffect.setTintShader$lambda$6((ProcessingLightRenderEffect) this.f18528d, this.f18526b, this.f18527c, (RuntimeShader) obj);
                break;
            default:
                TransitionLightRenderEffect.setTintShader$lambda$12((TransitionLightRenderEffect) this.f18528d, this.f18526b, this.f18527c, (RuntimeShader) obj);
                break;
        }
    }
}
