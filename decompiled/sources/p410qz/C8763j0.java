package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8763j0 extends AbstractC8808z {
    @Override // p410qz.AbstractC8808z
    /* JADX INFO: renamed from: H */
    public final AbstractC8801w mo17961H(AbstractC8792t abstractC8792t) {
        return new C8754g0(abstractC8792t);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        AbstractC8792t abstractC8792tMo2505f = this.f36751d.mo2505f();
        boolean zM18060G = m18060G();
        if (z9) {
            int i11 = this.f36749b;
            if (zM18060G || abstractC8792tMo2505f.mo17941s()) {
                i11 |= 32;
            }
            c7783n.m16467J(i11, this.f36750c);
        }
        if (!zM18060G) {
            abstractC8792tMo2505f.mo17940r(c7783n, false);
            return;
        }
        c7783n.m16461D(128);
        abstractC8792tMo2505f.mo17940r(c7783n, true);
        c7783n.m16461D(0);
        c7783n.m16461D(0);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return m18060G() || this.f36751d.mo2505f().mo17941s();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        AbstractC8792t abstractC8792tMo2505f = this.f36751d.mo2505f();
        boolean zM18060G = m18060G();
        int iMo17942v = abstractC8792tMo2505f.mo17942v(zM18060G);
        if (zM18060G) {
            iMo17942v += 3;
        }
        return iMo17942v + (z9 ? C7783n.m16458v(this.f36750c) : 0);
    }
}
