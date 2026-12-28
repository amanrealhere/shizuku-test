package p083d4;

import android.view.WindowInsets;
import p301m3.C7141d;

/* JADX INFO: renamed from: d4.d1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3869d1 extends C3890k1 {

    /* JADX INFO: renamed from: c */
    public final WindowInsets f20436c;

    /* JADX INFO: renamed from: d */
    public C7141d f20437d;

    /* JADX INFO: renamed from: e */
    public int f20438e;

    public AbstractC3869d1(C3896m1 c3896m1, WindowInsets windowInsets) {
        super(c3896m1);
        this.f20437d = null;
        this.f20436c = windowInsets;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m11252q(int i11, int i12) {
        return (i11 & 6) == (i12 & 6);
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: i */
    public final C7141d mo11253i() {
        if (this.f20437d == null) {
            WindowInsets windowInsets = this.f20436c;
            this.f20437d = C7141d.m15477b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f20437d;
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: l */
    public boolean mo11254l() {
        return this.f20436c.isRound();
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: n */
    public void mo11255n(C7141d[] c7141dArr) {
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: o */
    public void mo11256o(C3896m1 c3896m1) {
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: p */
    public void mo11257p(int i11) {
        this.f20438e = i11;
    }
}
