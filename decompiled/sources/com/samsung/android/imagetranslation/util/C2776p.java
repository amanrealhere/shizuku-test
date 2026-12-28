package com.samsung.android.imagetranslation.util;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RuntimeShader;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.RadialGradRenderEffect;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2776p implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17858a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f17859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17860c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f17861d;

    public /* synthetic */ C2776p(Object obj, int i11, Object obj2, int i12) {
        this.f17858a = i12;
        this.f17860c = obj;
        this.f17859b = i11;
        this.f17861d = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17858a) {
            case 0:
                ((OcrDataToSceneTextConverter) this.f17860c).lambda$convert$1(this.f17859b, (Context) this.f17861d, (LttOcrResult.BlockInfo) obj);
                break;
            default:
                RadialGradRenderEffect.setSpotPosition$lambda$11((RadialGradRenderEffect) this.f17860c, this.f17859b, (PointF) this.f17861d, (RuntimeShader) obj);
                break;
        }
    }
}
