package com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3135c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18599a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f18600b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18601c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f18602d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f18603e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f18604f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ View f18605g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f18606h;

    public /* synthetic */ C3135c(View view, float f11, float f12, Object obj, float f13, float f14, float f15, int i11) {
        this.f18599a = i11;
        this.f18605g = view;
        this.f18600b = f11;
        this.f18601c = f12;
        this.f18606h = obj;
        this.f18602d = f13;
        this.f18603e = f14;
        this.f18604f = f15;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f18599a) {
            case 0:
                TurbulenceNoiseView.playEaseIn$lambda$3((TurbulenceNoiseView) this.f18605g, this.f18600b, this.f18601c, (TurbulenceNoiseAnimationConfig) this.f18606h, this.f18602d, this.f18603e, this.f18604f, valueAnimator);
                break;
            default:
                com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView.playEaseIn$lambda$3((com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseView) this.f18605g, this.f18600b, this.f18601c, (com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.TurbulenceNoiseAnimationConfig) this.f18606h, this.f18602d, this.f18603e, this.f18604f, valueAnimator);
                break;
        }
    }
}
