package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8754g0 extends AbstractC8801w {
    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: H */
    public final AbstractC8741c mo17945H() {
        return new C8739b0(m18048B());
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: I */
    public final C8784q0 mo17946I() {
        return ((AbstractC8801w) mo17944A()).mo17946I();
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: J */
    public final AbstractC8786r mo17947J() {
        AbstractC8786r[] abstractC8786rArrM18049C = m18049C();
        return new C8748e0(C8748e0.m17964C(abstractC8786rArrM18049C), abstractC8786rArrM18049C);
    }

    @Override // p410qz.AbstractC8801w
    /* JADX INFO: renamed from: K */
    public final AbstractC8804x mo17948K() {
        return new C8760i0(false, this.f36740a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16466I(z9, 48, this.f36740a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        int iMo17942v = z9 ? 4 : 3;
        int length = this.f36740a.length;
        for (int i11 = 0; i11 < length; i11++) {
            iMo17942v += this.f36740a[i11].mo2505f().mo17942v(true);
        }
        return iMo17942v;
    }
}
