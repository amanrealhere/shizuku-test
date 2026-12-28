package com.samsung.android.sesl.visualeffect;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3091a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18479a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RevealImageEffectView f18480b;

    public /* synthetic */ C3091a(RevealImageEffectView revealImageEffectView, int i11) {
        this.f18479a = i11;
        this.f18480b = revealImageEffectView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f18479a;
        RevealImageEffectView revealImageEffectView = this.f18480b;
        switch (i11) {
            case 0:
                RevealImageEffectView.startCircularAnimation$lambda$4$lambda$1(revealImageEffectView, valueAnimator);
                break;
            default:
                RevealImageEffectView.startRoundRectAnimation$lambda$9$lambda$6(revealImageEffectView, valueAnimator);
                break;
        }
    }
}
