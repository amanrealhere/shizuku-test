package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.graphics.RuntimeShader;
import android.view.View;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightControl;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightRenderEffect;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.l */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3109l implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18529a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f18530b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18531c;

    public /* synthetic */ C3109l(Object obj, boolean z9, int i11) {
        this.f18529a = i11;
        this.f18531c = obj;
        this.f18530b = z9;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18529a) {
            case 0:
                GuidingLightRenderEffect.setTintFlipX$lambda$35((GuidingLightRenderEffect) this.f18531c, this.f18530b, (RuntimeShader) obj);
                break;
            case 1:
                ProcessingLightControl.buildAnimation$lambda$7((ProcessingLightControl) this.f18531c, this.f18530b, (View) obj);
                break;
            default:
                ProcessingLightRenderEffect.setLightPositionStretch$lambda$12((ProcessingLightRenderEffect) this.f18531c, this.f18530b, (RuntimeShader) obj);
                break;
        }
    }
}
