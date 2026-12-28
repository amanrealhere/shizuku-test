package com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3191b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18651a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TurbulenceNoiseView f18652b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18653c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TurbulenceNoiseAnimationConfig f18654d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f18655e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f18656f;

    public /* synthetic */ C3191b(TurbulenceNoiseView turbulenceNoiseView, float f11, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, float f12, float f13, int i11) {
        this.f18651a = i11;
        this.f18652b = turbulenceNoiseView;
        this.f18653c = f11;
        this.f18654d = turbulenceNoiseAnimationConfig;
        this.f18655e = f12;
        this.f18656f = f13;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f18651a) {
            case 0:
                TurbulenceNoiseView.play$lambda$2(this.f18652b, this.f18653c, this.f18654d, this.f18655e, this.f18656f, valueAnimator);
                break;
            default:
                TurbulenceNoiseView.playEaseOut$lambda$4(this.f18652b, this.f18653c, this.f18654d, this.f18655e, this.f18656f, valueAnimator);
                break;
        }
    }
}
