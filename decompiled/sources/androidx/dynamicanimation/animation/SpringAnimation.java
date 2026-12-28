package androidx.dynamicanimation.animation;

import android.animation.ValueAnimator;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ChoreographerFrameCallbackC3094b;
import java.util.ArrayList;
import p023b0.C0962f;
import p163g0.C4946c;
import p271kx.C6455o;
import p315n4.C7471b;
import p315n4.C7472c;
import p315n4.C7476g;
import p522w9.AbstractC11042eg;

/* JADX INFO: loaded from: classes.dex */
public final class SpringAnimation extends DynamicAnimation {

    /* JADX INFO: renamed from: u */
    public C7476g f1774u;

    /* JADX INFO: renamed from: v */
    public float f1775v;

    /* JADX INFO: renamed from: w */
    public boolean f1776w;

    public SpringAnimation(C4946c c4946c) {
        super(c4946c);
        this.f1774u = null;
        this.f1775v = Float.MAX_VALUE;
        this.f1776w = false;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: c */
    public final void mo1236c() {
        super.mo1236c();
        float f11 = this.f1775v;
        if (f11 != Float.MAX_VALUE) {
            C7476g c7476g = this.f1774u;
            if (c7476g == null) {
                this.f1774u = new C7476g(f11);
            } else {
                c7476g.f31288i = f11;
            }
            this.f1775v = Float.MAX_VALUE;
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: i */
    public final boolean mo1241i(long j11) {
        if (this.f1776w) {
            float f11 = this.f1775v;
            if (f11 != Float.MAX_VALUE) {
                this.f1774u.f31288i = f11;
                this.f1775v = Float.MAX_VALUE;
            }
            this.f1763b = (float) this.f1774u.f31288i;
            this.f1762a = 0.0f;
            this.f1776w = false;
            return true;
        }
        if (this.f1775v != Float.MAX_VALUE) {
            long j12 = j11 / 2;
            C0962f c0962fM16003c = this.f1774u.m16003c(this.f1763b, this.f1762a, j12);
            C7476g c7476g = this.f1774u;
            c7476g.f31288i = this.f1775v;
            this.f1775v = Float.MAX_VALUE;
            C0962f c0962fM16003c2 = c7476g.m16003c(c0962fM16003c.f4039a, c0962fM16003c.f4040b, j12);
            this.f1763b = c0962fM16003c2.f4039a;
            this.f1762a = c0962fM16003c2.f4040b;
        } else {
            C0962f c0962fM16003c3 = this.f1774u.m16003c(this.f1763b, this.f1762a, j11);
            this.f1763b = c0962fM16003c3.f4039a;
            this.f1762a = c0962fM16003c3.f4040b;
        }
        float fMax = Math.max(this.f1763b, this.f1769h);
        this.f1763b = fMax;
        float fMin = Math.min(fMax, this.f1768g);
        this.f1763b = fMin;
        float f12 = this.f1762a;
        C7476g c7476g2 = this.f1774u;
        c7476g2.getClass();
        if (Math.abs(f12) >= c7476g2.f31284e || Math.abs(fMin - ((float) c7476g2.f31288i)) >= c7476g2.f31283d) {
            return false;
        }
        this.f1763b = (float) this.f1774u.f31288i;
        this.f1762a = 0.0f;
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m1242j(float f11) {
        if (this.f1767f) {
            this.f1775v = f11;
            return;
        }
        if (this.f1774u == null) {
            this.f1774u = new C7476g(f11);
        }
        this.f1774u.f31288i = f11;
        m1243k();
    }

    /* JADX INFO: renamed from: k */
    public final void m1243k() {
        C7476g c7476g = this.f1774u;
        if (c7476g == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d11 = (float) c7476g.f31288i;
        if (d11 > this.f1768g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d11 < this.f1769h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f1771j * 0.75f);
        c7476g.f31283d = dAbs;
        c7476g.f31284e = dAbs * 62.5d;
        if (!DynamicAnimation.m1233e().m16000a()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        boolean z9 = this.f1767f;
        if (z9 || z9) {
            return;
        }
        this.f1767f = true;
        if (!this.f1764c) {
            this.f1763b = this.f1766e.mo7268a(this.f1765d);
        }
        float f11 = this.f1763b;
        if (f11 > this.f1768g || f11 < this.f1769h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        C7472c c7472cM1233e = DynamicAnimation.m1233e();
        ArrayList arrayList = c7472cM1233e.f31271b;
        if (arrayList.size() == 0) {
            ((Choreographer) c7472cM1233e.f31274e.f28242b).postFrameCallback(new ChoreographerFrameCallbackC3094b(1, c7472cM1233e.f31273d));
            c7472cM1233e.f31276g = ValueAnimator.getDurationScale();
            if (c7472cM1233e.f31277h == null) {
                c7472cM1233e.f31277h = new C6455o(c7472cM1233e);
            }
            final C6455o c6455o = c7472cM1233e.f31277h;
            if (((C7471b) c6455o.f28242b) == null) {
                ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: n4.b
                    @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                    public final void onChanged(float f12) {
                        ((C7472c) c6455o.f28243c).f31276g = f12;
                    }
                };
                c6455o.f28242b = durationScaleChangeListener;
                ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
            }
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public SpringAnimation(Object obj, AbstractC11042eg abstractC11042eg) {
        super(obj, abstractC11042eg);
        this.f1774u = null;
        this.f1775v = Float.MAX_VALUE;
        this.f1776w = false;
    }
}
