package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2153a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MaskedImageView f9906b;

    public /* synthetic */ C2153a(MaskedImageView maskedImageView, int i11) {
        this.f9905a = i11;
        this.f9906b = maskedImageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f9905a;
        MaskedImageView maskedImageView = this.f9906b;
        switch (i11) {
            case 0:
                MaskedImageView.getInnerCircleAnimator$lambda$8$lambda$7(maskedImageView, valueAnimator);
                break;
            case 1:
                MaskedImageView.getOuterCircleAnimator$lambda$6$lambda$5(maskedImageView, valueAnimator);
                break;
            default:
                MaskedImageView.initViewUpdateAnimator$lambda$3(maskedImageView, valueAnimator);
                break;
        }
    }
}
