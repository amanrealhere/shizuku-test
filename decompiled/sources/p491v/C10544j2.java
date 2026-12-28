package p491v;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: v.j2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10544j2 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42088a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10549k2 f42089b;

    public /* synthetic */ C10544j2(C10549k2 c10549k2, int i11) {
        this.f42088a = i11;
        this.f42089b = c10549k2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f42088a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C10549k2 c10549k2 = this.f42089b;
                c10549k2.f42100a.setStrokeWidth(fFloatValue);
                c10549k2.f42101b = fFloatValue / 2.0f;
                c10549k2.invalidateSelf();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C10549k2 c10549k3 = this.f42089b;
                c10549k3.f42100a.setStrokeWidth(fFloatValue2);
                c10549k3.f42101b = fFloatValue2 / 2.0f;
                c10549k3.invalidateSelf();
                break;
        }
    }
}
