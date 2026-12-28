package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3103f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18509a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnimationManager f18510b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18511c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f18512d;

    public /* synthetic */ C3103f(AnimationManager animationManager, float f11, float f12, int i11) {
        this.f18509a = i11;
        this.f18510b = animationManager;
        this.f18511c = f11;
        this.f18512d = f12;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f18509a) {
            case 0:
                AnimationManager.createNowBarAnimation$lambda$13(this.f18510b, this.f18511c, this.f18512d, valueAnimator);
                break;
            case 1:
                AnimationManager.createNowBarAnimation$lambda$16(this.f18510b, this.f18511c, this.f18512d, valueAnimator);
                break;
            case 2:
                AnimationManager.createNowBarAnimation$lambda$19(this.f18510b, this.f18511c, this.f18512d, valueAnimator);
                break;
            case 3:
                AnimationManager.createSizeAnimation$lambda$2(this.f18510b, this.f18511c, this.f18512d, valueAnimator);
                break;
            default:
                AnimationManager.createSizeAnimation$lambda$5(this.f18510b, this.f18511c, this.f18512d, valueAnimator);
                break;
        }
    }
}
