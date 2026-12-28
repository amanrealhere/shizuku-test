package p083d4;

import android.view.WindowInsets;
import p301m3.C7141d;

/* JADX INFO: renamed from: d4.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3887j1 extends AbstractC3884i1 {

    /* JADX INFO: renamed from: g */
    public static final C3896m1 f20452g = C3896m1.m11308f(null, WindowInsets.CONSUMED);

    public C3887j1(C3896m1 c3896m1, WindowInsets windowInsets) {
        super(c3896m1, windowInsets);
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: f */
    public C7141d mo11294f(int i11) {
        return C7141d.m15478c(this.f20436c.getInsets(AbstractC3893l1.m11304a(i11)));
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: g */
    public C7141d mo11295g(int i11) {
        return C7141d.m15478c(this.f20436c.getInsetsIgnoringVisibility(AbstractC3893l1.m11304a(i11)));
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: m */
    public boolean mo11296m(int i11) {
        return this.f20436c.isVisible(AbstractC3893l1.m11304a(i11));
    }
}
