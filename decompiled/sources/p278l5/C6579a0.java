package p278l5;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslNumberPicker;

/* JADX INFO: renamed from: l5.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6579a0 implements DynamicAnimation.OnAnimationUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0581a f28752a;

    public C6579a0(C0581a c0581a) {
        this.f28752a = c0581a;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    /* JADX INFO: renamed from: e */
    public final void mo464e(DynamicAnimation dynamicAnimation, float f11, float f12) {
        if (f12 <= 0.0f) {
            f12 = -f12;
        }
        C0581a c0581a = this.f28752a;
        c0581a.f2462Y0 = f12;
        float f13 = f11 - c0581a.f2433K;
        if (!c0581a.f2460X0 && Math.round(f13) == 0) {
            dynamicAnimation.mo1236c();
            if (c0581a.m1593D(0)) {
                return;
            }
            c0581a.m1616c0();
            return;
        }
        if (Math.round(f13) == 0) {
            c0581a.f2460X0 = false;
        }
        c0581a.m1608U(Math.round(f13));
        c0581a.f2433K = f11;
        ((SeslNumberPicker) c0581a.f19914b).invalidate();
    }
}
