package androidx.core.widget;

import android.animation.ValueAnimator;
import androidx.dynamicanimation.animation.SpringAnimation;

/* JADX INFO: renamed from: androidx.core.widget.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0334u {

    /* JADX INFO: renamed from: a */
    public int f1588a;

    /* JADX INFO: renamed from: b */
    public ValueAnimator f1589b;

    /* JADX INFO: renamed from: c */
    public SpringAnimation f1590c;

    /* JADX INFO: renamed from: d */
    public float f1591d;

    /* JADX INFO: renamed from: e */
    public boolean f1592e;

    /* JADX INFO: renamed from: f */
    public RunnableC0336w f1593f;

    /* JADX INFO: renamed from: a */
    public final void m882a(int i11) {
        if (this.f1588a != i11) {
            this.f1588a = i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m883b(float f11, float f12) {
        this.f1591d = f12;
        this.f1589b.removeAllListeners();
        if (f12 == 0.0f) {
            this.f1589b.addListener(new C0333t(0, this));
        }
        this.f1589b.setFloatValues(f11, f12);
        this.f1589b.start();
    }
}
