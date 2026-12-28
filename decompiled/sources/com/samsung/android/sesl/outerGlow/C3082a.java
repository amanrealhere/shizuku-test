package com.samsung.android.sesl.outerGlow;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.samsung.android.sesl.outerGlow.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3082a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AGSLShaderBase f18475b;

    public /* synthetic */ C3082a(AGSLShaderBase aGSLShaderBase, int i11) {
        this.f18474a = i11;
        this.f18475b = aGSLShaderBase;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f18474a;
        AGSLShaderBase aGSLShaderBase = this.f18475b;
        switch (i11) {
            case 0:
                AGSLShaderBase.startInitAnimation$lambda$9$lambda$6(aGSLShaderBase, valueAnimator);
                break;
            default:
                AGSLShaderBase.startSlowDownAnimation$lambda$12$lambda$10(aGSLShaderBase, valueAnimator);
                break;
        }
    }
}
