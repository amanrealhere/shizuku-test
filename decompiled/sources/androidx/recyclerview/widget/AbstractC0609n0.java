package androidx.recyclerview.widget;

import android.view.View;
import p367p5.AbstractC8130d0;
import p367p5.C8154p0;
import p416r6.C8911q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.n0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0609n0 extends AbstractC8130d0 {

    /* JADX INFO: renamed from: a */
    public C8911q f3024a;

    /* JADX INFO: renamed from: b */
    public final C8154p0 f3025b = new C8154p0(this);

    /* JADX INFO: renamed from: a */
    public abstract int[] mo2013a(AbstractC0589d0 abstractC0589d0, View view);

    /* JADX INFO: renamed from: b */
    public abstract View mo2014b(AbstractC0589d0 abstractC0589d0);

    /* JADX INFO: renamed from: c */
    public final void m2015c() {
        AbstractC0589d0 layoutManager;
        View viewMo2014b;
        C8911q c8911q = this.f3024a;
        if (c8911q == null || (layoutManager = c8911q.getLayoutManager()) == null || (viewMo2014b = mo2014b(layoutManager)) == null) {
            return;
        }
        int[] iArrMo2013a = mo2013a(layoutManager, viewMo2014b);
        int i11 = iArrMo2013a[0];
        if (i11 == 0 && iArrMo2013a[1] == 0) {
            return;
        }
        this.f3024a.m1788K0(i11, iArrMo2013a[1], false);
    }
}
