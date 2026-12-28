package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.o1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8779o1 extends AbstractC8808z {
    @Override // p410qz.AbstractC8808z, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        return this;
    }

    @Override // p410qz.AbstractC8808z
    /* JADX INFO: renamed from: H */
    public final AbstractC8801w mo17961H(AbstractC8792t abstractC8792t) {
        C8773m1 c8773m1 = new C8773m1(abstractC8792t);
        c8773m1.f36688c = -1;
        return c8773m1;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        AbstractC8792t abstractC8792tMo17944A = this.f36751d.mo2505f().mo17944A();
        boolean zM18060G = m18060G();
        if (z9) {
            int i11 = this.f36749b;
            if (zM18060G || abstractC8792tMo17944A.mo17941s()) {
                i11 |= 32;
            }
            c7783n.m16467J(i11, this.f36750c);
        }
        if (zM18060G) {
            c7783n.m16463F(abstractC8792tMo17944A.mo17942v(true));
        }
        abstractC8792tMo17944A.mo17940r(c7783n.mo16480q(), zM18060G);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return m18060G() || this.f36751d.mo2505f().mo17944A().mo17941s();
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        AbstractC8792t abstractC8792tMo17944A = this.f36751d.mo2505f().mo17944A();
        boolean zM18060G = m18060G();
        int iMo17942v = abstractC8792tMo17944A.mo17942v(zM18060G);
        if (zM18060G) {
            iMo17942v += C7783n.m16456r(iMo17942v);
        }
        return iMo17942v + (z9 ? C7783n.m16458v(this.f36750c) : 0);
    }
}
