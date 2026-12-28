package p083d4;

import android.view.WindowInsets;
import p301m3.C7141d;

/* JADX INFO: renamed from: d4.y0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3921y0 extends AbstractC3866c1 {

    /* JADX INFO: renamed from: b */
    public final WindowInsets.Builder f20508b;

    public AbstractC3921y0() {
        this.f20508b = new WindowInsets.Builder();
    }

    @Override // p083d4.AbstractC3866c1
    /* JADX INFO: renamed from: b */
    public C3896m1 mo11247b() {
        m11246a();
        C3896m1 c3896m1M11308f = C3896m1.m11308f(null, this.f20508b.build());
        c3896m1M11308f.f20458a.mo11255n(null);
        return c3896m1M11308f;
    }

    @Override // p083d4.AbstractC3866c1
    /* JADX INFO: renamed from: c */
    public void mo11248c(C7141d c7141d) {
        this.f20508b.setMandatorySystemGestureInsets(c7141d.m15479d());
    }

    @Override // p083d4.AbstractC3866c1
    /* JADX INFO: renamed from: d */
    public void mo11249d(C7141d c7141d) {
        this.f20508b.setSystemGestureInsets(c7141d.m15479d());
    }

    @Override // p083d4.AbstractC3866c1
    /* JADX INFO: renamed from: e */
    public void mo11250e(C7141d c7141d) {
        this.f20508b.setSystemWindowInsets(c7141d.m15479d());
    }

    @Override // p083d4.AbstractC3866c1
    /* JADX INFO: renamed from: f */
    public void mo11251f(C7141d c7141d) {
        this.f20508b.setTappableElementInsets(c7141d.m15479d());
    }

    public AbstractC3921y0(C3896m1 c3896m1) {
        WindowInsets.Builder builder;
        super(c3896m1);
        WindowInsets windowInsetsM11313e = c3896m1.m11313e();
        if (windowInsetsM11313e != null) {
            builder = new WindowInsets.Builder(windowInsetsM11313e);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.f20508b = builder;
    }
}
