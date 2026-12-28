package p363p0;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;
import p104dv.AbstractC4040a;
import p134f0.C4464k;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;

/* JADX INFO: renamed from: p0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C8088n extends View {

    /* JADX INFO: renamed from: f */
    public static final int[] f34194f = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: s */
    public static final int[] f34195s = new int[0];

    /* JADX INFO: renamed from: a */
    public C8097w f34196a;

    /* JADX INFO: renamed from: b */
    public Boolean f34197b;

    /* JADX INFO: renamed from: c */
    public Long f34198c;

    /* JADX INFO: renamed from: d */
    public RunnableC7272e f34199d;

    /* JADX INFO: renamed from: e */
    public Function0 f34200e;

    private final void setRippleState(boolean z9) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f34199d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l11 = this.f34198c;
        long jLongValue = jCurrentAnimationTimeMillis - (l11 != null ? l11.longValue() : 0L);
        if (z9 || jLongValue >= 5) {
            int[] iArr = z9 ? f34194f : f34195s;
            C8097w c8097w = this.f34196a;
            if (c8097w != null) {
                c8097w.setState(iArr);
            }
        } else {
            RunnableC7272e runnableC7272e = new RunnableC7272e(9, this);
            this.f34199d = runnableC7272e;
            postDelayed(runnableC7272e, 50L);
        }
        this.f34198c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(C8088n c8088n) {
        C8097w c8097w = c8088n.f34196a;
        if (c8097w != null) {
            c8097w.setState(f34195s);
        }
        c8088n.f34199d = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m17173b(C4464k c4464k, boolean z9, long j11, int i11, long j12, float f11, Function0 function0) {
        if (this.f34196a == null || !Boolean.valueOf(z9).equals(this.f34197b)) {
            C8097w c8097w = new C8097w(z9);
            setBackground(c8097w);
            this.f34196a = c8097w;
            this.f34197b = Boolean.valueOf(z9);
        }
        C8097w c8097w2 = this.f34196a;
        AbstractC6405j.m14275c(c8097w2);
        this.f34200e = function0;
        Integer num = c8097w2.f34224c;
        if (num == null || num.intValue() != i11) {
            c8097w2.f34224c = Integer.valueOf(i11);
            C8096v.f34221a.m17180a(c8097w2, i11);
        }
        m17176e(j11, j12, f11);
        if (z9) {
            c8097w2.setHotspot(C6518c.m14522d(c4464k.f21989a), C6518c.m14523e(c4464k.f21989a));
        } else {
            c8097w2.setHotspot(c8097w2.getBounds().centerX(), c8097w2.getBounds().centerY());
        }
        setRippleState(true);
    }

    /* JADX INFO: renamed from: c */
    public final void m17174c() {
        this.f34200e = null;
        RunnableC7272e runnableC7272e = this.f34199d;
        if (runnableC7272e != null) {
            removeCallbacks(runnableC7272e);
            RunnableC7272e runnableC7272e2 = this.f34199d;
            AbstractC6405j.m14275c(runnableC7272e2);
            runnableC7272e2.run();
        } else {
            C8097w c8097w = this.f34196a;
            if (c8097w != null) {
                c8097w.setState(f34195s);
            }
        }
        C8097w c8097w2 = this.f34196a;
        if (c8097w2 == null) {
            return;
        }
        c8097w2.setVisible(false, false);
        unscheduleDrawable(c8097w2);
    }

    /* JADX INFO: renamed from: d */
    public final void m17175d() {
        setRippleState(false);
    }

    /* JADX INFO: renamed from: e */
    public final void m17176e(long j11, long j12, float f11) {
        C8097w c8097w = this.f34196a;
        if (c8097w == null) {
            return;
        }
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        long jM15306b = C7064p.m15306b(j12, f11);
        C7064p c7064p = c8097w.f34223b;
        if (!(c7064p == null ? false : C7064p.m15307c(c7064p.f30212a, jM15306b))) {
            c8097w.f34223b = new C7064p(jM15306b);
            c8097w.setColor(ColorStateList.valueOf(AbstractC7044d0.m15280t(jM15306b)));
        }
        Rect rect = new Rect(0, 0, AbstractC4040a.m11465b(C6521f.m14539d(j11)), AbstractC4040a.m11465b(C6521f.m14537b(j11)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        c8097w.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Function0 function0 = this.f34200e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
