package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.animation.ValueAnimator;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightEffect;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3099b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18497a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18498b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18499c;

    public /* synthetic */ C3099b(Object obj, float f11, int i11) {
        this.f18497a = i11;
        this.f18498b = obj;
        this.f18499c = f11;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f18497a) {
            case 0:
                AnimationManager.createLuminanceAnimation$lambda$10((AnimationManager) this.f18498b, this.f18499c, valueAnimator);
                break;
            case 1:
                AnimationManager.createSizeAnimation$lambda$8((AnimationManager) this.f18498b, this.f18499c, valueAnimator);
                break;
            case 2:
                AnimationManager.hideByLuminance$lambda$22((AnimationManager) this.f18498b, this.f18499c, valueAnimator);
                break;
            default:
                ProcessingLightEffect.stopEffectWithAnimation$lambda$0((ProcessingLightEffect) this.f18498b, this.f18499c, valueAnimator);
                break;
        }
    }
}
