package androidx.core.widget;

import android.animation.ValueAnimator;
import androidx.dynamicanimation.animation.SpringAnimation;

/* JADX INFO: renamed from: androidx.core.widget.w */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0336w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1605a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0310d0 f1606b;

    public /* synthetic */ RunnableC0336w(C0310d0 c0310d0, int i11) {
        this.f1605a = i11;
        this.f1606b = c0310d0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1605a) {
            case 0:
                C0310d0 c0310d0 = this.f1606b;
                C0334u c0334u = c0310d0.f1547n;
                C0318h0 c0318h0 = c0310d0.f1543j;
                ValueAnimator valueAnimator = c0334u.f1589b;
                if (valueAnimator != null && c0334u.f1590c != null) {
                    if (valueAnimator.isRunning()) {
                        float f11 = c0334u.f1591d;
                        if (f11 == 1.0f || f11 == 0.96f) {
                        }
                    }
                    if (c0334u.f1589b.isRunning() && c0334u.f1591d == 0.0f) {
                        c0334u.f1589b.cancel();
                    }
                    SpringAnimation springAnimation = c0334u.f1590c;
                    if (springAnimation.f1767f) {
                        springAnimation.mo1236c();
                    }
                    c0334u.f1590c.m1242j(10000.0f);
                    c0334u.m883b(c0318h0.getAlpha(), c0334u.f1592e ? 1.0f : 0.96f);
                    break;
                }
                break;
            case 1:
                C0310d0 c0310d1 = this.f1606b;
                C0334u c0334u2 = c0310d1.f1547n;
                C0318h0 c0318h1 = c0310d1.f1543j;
                ValueAnimator valueAnimator2 = c0334u2.f1589b;
                if (valueAnimator2 != null && c0334u2.f1590c != null) {
                    if (!valueAnimator2.isRunning() || c0334u2.f1591d != 0.0f) {
                        if (c0334u2.f1589b.isRunning()) {
                            float f12 = c0334u2.f1591d;
                            if (f12 == 1.0f || f12 == 0.96f) {
                                c0334u2.f1589b.cancel();
                            }
                        }
                        SpringAnimation springAnimation2 = c0334u2.f1590c;
                        if (springAnimation2.f1767f) {
                            springAnimation2.mo1236c();
                        }
                        c0334u2.f1590c.m1242j(9400.0f);
                        c0334u2.m883b(c0318h1.getAlpha(), 0.0f);
                    }
                    break;
                }
                break;
            default:
                this.f1606b.m861b(EnumC0306b0.NONE);
                break;
        }
    }
}
