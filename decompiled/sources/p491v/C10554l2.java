package p491v;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: v.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10554l2 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42162a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10559m2 f42163b;

    public /* synthetic */ C10554l2(C10559m2 c10559m2, int i11) {
        this.f42162a = i11;
        this.f42163b = c10559m2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f42162a) {
            case 0:
                int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C10559m2 c10559m2 = this.f42163b;
                c10559m2.f42168e = iFloatValue;
                c10559m2.invalidateSelf();
                break;
            default:
                int iFloatValue2 = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C10559m2 c10559m3 = this.f42163b;
                c10559m3.f42168e = iFloatValue2;
                c10559m3.invalidateSelf();
                break;
        }
    }
}
