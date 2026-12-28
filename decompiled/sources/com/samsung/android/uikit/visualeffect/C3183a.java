package com.samsung.android.uikit.visualeffect;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.samsung.android.uikit.visualeffect.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3183a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18644a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RevealImageEffectView f18645b;

    public /* synthetic */ C3183a(RevealImageEffectView revealImageEffectView, int i11) {
        this.f18644a = i11;
        this.f18645b = revealImageEffectView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f18644a;
        RevealImageEffectView revealImageEffectView = this.f18645b;
        switch (i11) {
            case 0:
                RevealImageEffectView.startRoundRectAnimation$lambda$5$lambda$4(revealImageEffectView, valueAnimator);
                break;
            default:
                RevealImageEffectView.startCircularAnimation$lambda$2$lambda$1(revealImageEffectView, valueAnimator);
                break;
        }
    }
}
