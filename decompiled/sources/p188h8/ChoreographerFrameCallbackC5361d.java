package p188h8;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p498v7.AbstractC10693d;
import p498v7.C10703i;
import p498v7.EnumC10687a;

/* JADX INFO: renamed from: h8.d */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC5361d extends ValueAnimator implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: X */
    public C10703i f24824X;

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArraySet f24827a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArraySet f24828b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArraySet f24829c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d */
    public float f24830d = 1.0f;

    /* JADX INFO: renamed from: e */
    public boolean f24831e = false;

    /* JADX INFO: renamed from: f */
    public long f24832f = 0;

    /* JADX INFO: renamed from: s */
    public float f24833s = 0.0f;

    /* JADX INFO: renamed from: H */
    public float f24820H = 0.0f;

    /* JADX INFO: renamed from: L */
    public int f24821L = 0;

    /* JADX INFO: renamed from: M */
    public float f24822M = -2.14748365E9f;

    /* JADX INFO: renamed from: Q */
    public float f24823Q = 2.14748365E9f;

    /* JADX INFO: renamed from: Y */
    public boolean f24825Y = false;

    /* JADX INFO: renamed from: Z */
    public boolean f24826Z = false;

    /* JADX INFO: renamed from: a */
    public final float m12839a() {
        C10703i c10703i = this.f24824X;
        if (c10703i == null) {
            return 0.0f;
        }
        float f11 = this.f24820H;
        float f12 = c10703i.f42708l;
        return (f11 - f12) / (c10703i.f42709m - f12);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f24828b.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f24829c.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f24827a.add(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: b */
    public final float m12840b() {
        C10703i c10703i = this.f24824X;
        if (c10703i == null) {
            return 0.0f;
        }
        float f11 = this.f24823Q;
        return f11 == 2.14748365E9f ? c10703i.f42709m : f11;
    }

    /* JADX INFO: renamed from: c */
    public final float m12841c() {
        C10703i c10703i = this.f24824X;
        if (c10703i == null) {
            return 0.0f;
        }
        float f11 = this.f24822M;
        return f11 == -2.14748365E9f ? c10703i.f42708l : f11;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f24828b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        m12843e(m12842d());
        m12845g(true);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12842d() {
        return this.f24830d < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        boolean z9 = false;
        if (this.f24825Y) {
            m12845g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        C10703i c10703i = this.f24824X;
        if (c10703i == null || !this.f24825Y) {
            return;
        }
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        long j12 = this.f24832f;
        float fAbs = (j12 != 0 ? j11 - j12 : 0L) / ((1.0E9f / c10703i.f42710n) / Math.abs(this.f24830d));
        float f11 = this.f24833s;
        if (m12842d()) {
            fAbs = -fAbs;
        }
        float f12 = f11 + fAbs;
        float fM12841c = m12841c();
        float fM12840b = m12840b();
        PointF pointF = AbstractC5363f.f24835a;
        if (f12 >= fM12841c && f12 <= fM12840b) {
            z9 = true;
        }
        float f13 = this.f24833s;
        float fM12849b = AbstractC5363f.m12849b(f12, m12841c(), m12840b());
        this.f24833s = fM12849b;
        if (this.f24826Z) {
            fM12849b = (float) Math.floor(fM12849b);
        }
        this.f24820H = fM12849b;
        this.f24832f = j11;
        if (!this.f24826Z || this.f24833s != f13) {
            m12844f();
        }
        if (!z9) {
            if (getRepeatCount() == -1 || this.f24821L < getRepeatCount()) {
                Iterator it = this.f24828b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.f24821L++;
                if (getRepeatMode() == 2) {
                    this.f24831e = !this.f24831e;
                    this.f24830d = -this.f24830d;
                } else {
                    float fM12840b2 = m12842d() ? m12840b() : m12841c();
                    this.f24833s = fM12840b2;
                    this.f24820H = fM12840b2;
                }
                this.f24832f = j11;
            } else {
                float fM12841c2 = this.f24830d < 0.0f ? m12841c() : m12840b();
                this.f24833s = fM12841c2;
                this.f24820H = fM12841c2;
                m12845g(true);
                m12843e(m12842d());
            }
        }
        if (this.f24824X != null) {
            float f14 = this.f24820H;
            if (f14 < this.f24822M || f14 > this.f24823Q) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f24822M), Float.valueOf(this.f24823Q), Float.valueOf(this.f24820H)));
            }
        }
        EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
    }

    /* JADX INFO: renamed from: e */
    public final void m12843e(boolean z9) {
        Iterator it = this.f24828b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z9);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12844f() {
        Iterator it = this.f24827a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12845g(boolean z9) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z9) {
            this.f24825Y = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fM12841c;
        float fM12840b;
        float fM12841c2;
        if (this.f24824X == null) {
            return 0.0f;
        }
        if (m12842d()) {
            fM12841c = m12840b() - this.f24820H;
            fM12840b = m12840b();
            fM12841c2 = m12841c();
        } else {
            fM12841c = this.f24820H - m12841c();
            fM12840b = m12840b();
            fM12841c2 = m12841c();
        }
        return fM12841c / (fM12840b - fM12841c2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(m12839a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        C10703i c10703i = this.f24824X;
        if (c10703i == null) {
            return 0L;
        }
        return (long) c10703i.m20027b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    /* JADX INFO: renamed from: i */
    public final void m12846i(float f11) {
        if (this.f24833s == f11) {
            return;
        }
        float fM12849b = AbstractC5363f.m12849b(f11, m12841c(), m12840b());
        this.f24833s = fM12849b;
        if (this.f24826Z) {
            fM12849b = (float) Math.floor(fM12849b);
        }
        this.f24820H = fM12849b;
        this.f24832f = 0L;
        m12844f();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f24825Y;
    }

    /* JADX INFO: renamed from: k */
    public final void m12847k(float f11, float f12) {
        if (f11 > f12) {
            throw new IllegalArgumentException("minFrame (" + f11 + ") must be <= maxFrame (" + f12 + ")");
        }
        C10703i c10703i = this.f24824X;
        float f13 = c10703i == null ? -3.4028235E38f : c10703i.f42708l;
        float f14 = c10703i == null ? Float.MAX_VALUE : c10703i.f42709m;
        float fM12849b = AbstractC5363f.m12849b(f11, f13, f14);
        float fM12849b2 = AbstractC5363f.m12849b(f12, f13, f14);
        if (fM12849b == this.f24822M && fM12849b2 == this.f24823Q) {
            return;
        }
        this.f24822M = fM12849b;
        this.f24823Q = fM12849b2;
        m12846i((int) AbstractC5363f.m12849b(this.f24820H, fM12849b, fM12849b2));
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.f24828b.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.f24827a.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f24828b.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f24829c.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f24827a.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j11) {
        setDuration(j11);
        throw null;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i11) {
        super.setRepeatMode(i11);
        if (i11 == 2 || !this.f24831e) {
            return;
        }
        this.f24831e = false;
        this.f24830d = -this.f24830d;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j11) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j11) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
