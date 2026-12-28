package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8760i0 extends AbstractC8804x {
    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16466I(z9, 49, this.f36745a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        int iMo17942v = z9 ? 4 : 3;
        for (InterfaceC8753g interfaceC8753g : this.f36745a) {
            iMo17942v += interfaceC8753g.mo2505f().mo17942v(true);
        }
        return iMo17942v;
    }
}
