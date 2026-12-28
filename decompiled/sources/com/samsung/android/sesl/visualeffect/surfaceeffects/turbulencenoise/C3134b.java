package com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3134b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18593a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TurbulenceNoiseView f18594b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18595c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TurbulenceNoiseAnimationConfig f18596d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f18597e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f18598f;

    public /* synthetic */ C3134b(TurbulenceNoiseView turbulenceNoiseView, float f11, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, float f12, float f13, int i11) {
        this.f18593a = i11;
        this.f18594b = turbulenceNoiseView;
        this.f18595c = f11;
        this.f18596d = turbulenceNoiseAnimationConfig;
        this.f18597e = f12;
        this.f18598f = f13;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f18593a) {
            case 0:
                TurbulenceNoiseView.play$lambda$2(this.f18594b, this.f18595c, this.f18596d, this.f18597e, this.f18598f, valueAnimator);
                break;
            default:
                TurbulenceNoiseView.playEaseOut$lambda$4(this.f18594b, this.f18595c, this.f18596d, this.f18597e, this.f18598f, valueAnimator);
                break;
        }
    }
}
