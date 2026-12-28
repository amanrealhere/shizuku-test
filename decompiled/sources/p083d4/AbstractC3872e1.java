package p083d4;

import android.view.WindowInsets;
import p301m3.C7141d;

/* JADX INFO: renamed from: d4.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3872e1 extends AbstractC3869d1 {

    /* JADX INFO: renamed from: f */
    public C7141d f20444f;

    public AbstractC3872e1(C3896m1 c3896m1, WindowInsets windowInsets) {
        super(c3896m1, windowInsets);
        this.f20444f = null;
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: b */
    public C3896m1 mo11262b() {
        return C3896m1.m11308f(null, this.f20436c.consumeStableInsets());
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: c */
    public C3896m1 mo11263c() {
        return C3896m1.m11308f(null, this.f20436c.consumeSystemWindowInsets());
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: h */
    public final C7141d mo11264h() {
        if (this.f20444f == null) {
            WindowInsets windowInsets = this.f20436c;
            this.f20444f = C7141d.m15477b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f20444f;
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: k */
    public boolean mo11265k() {
        return this.f20436c.isConsumed();
    }
}
