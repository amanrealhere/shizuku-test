package com.samsung.android.sesl.visualeffect.lighteffects.transitionlight;

import android.graphics.RuntimeShader;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3126c implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18584a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18585b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18586c;

    public /* synthetic */ C3126c(Object obj, float f11, int i11) {
        this.f18584a = i11;
        this.f18585b = obj;
        this.f18586c = f11;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18584a) {
            case 0:
                TransitionLightRenderEffect.setTransAlpha$lambda$17((TransitionLightRenderEffect) this.f18585b, this.f18586c, (RuntimeShader) obj);
                break;
            case 1:
                TransitionLightRenderEffect.setStretch$lambda$18((TransitionLightRenderEffect) this.f18585b, this.f18586c, (RuntimeShader) obj);
                break;
            case 2:
                TransitionLightRenderEffect.setTransScale$lambda$16((TransitionLightRenderEffect) this.f18585b, this.f18586c, (RuntimeShader) obj);
                break;
            case 3:
                TransitionLightRenderEffect.setTintIntensity$lambda$7((TransitionLightRenderEffect) this.f18585b, this.f18586c, (RuntimeShader) obj);
                break;
            case 4:
                TransitionLightRenderEffect.setProgress$lambda$1((TransitionLightRenderEffect) this.f18585b, this.f18586c, (RuntimeShader) obj);
                break;
            case 5:
                TransitionLightRenderEffect.setTintSaturation$lambda$8((TransitionLightRenderEffect) this.f18585b, this.f18586c, (RuntimeShader) obj);
                break;
            default:
                AspectRatioTextController.m6211a((AspectRatioTextController) this.f18585b, this.f18586c, (Map.Entry) obj);
                break;
        }
    }
}
