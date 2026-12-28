package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;

/* JADX INFO: renamed from: qz.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8807y0 extends C8770l1 {
    @Override // p410qz.C8770l1, p334o2.C7783n
    /* JADX INFO: renamed from: G */
    public final void mo16464G(InterfaceC8753g[] interfaceC8753gArr) throws IOException {
        for (InterfaceC8753g interfaceC8753g : interfaceC8753gArr) {
            try {
                interfaceC8753g.mo2505f().mo17943z().mo17940r(this, true);
            } catch (C8781p0 e2) {
                throw AbstractC1064d.m2620H(e2, e2.getMessage());
            }
        }
    }

    @Override // p410qz.C8770l1, p334o2.C7783n
    /* JADX INFO: renamed from: N */
    public final void mo16469N(AbstractC8792t abstractC8792t) throws IOException {
        try {
            abstractC8792t.mo17943z().mo17940r(this, true);
        } catch (C8781p0 e2) {
            throw AbstractC1064d.m2620H(e2, e2.getMessage());
        }
    }

    @Override // p410qz.C8770l1, p334o2.C7783n
    /* JADX INFO: renamed from: O */
    public final void mo16470O(AbstractC8792t[] abstractC8792tArr) throws IOException {
        for (AbstractC8792t abstractC8792t : abstractC8792tArr) {
            try {
                abstractC8792t.mo17943z().mo17940r(this, true);
            } catch (C8781p0 e2) {
                throw AbstractC1064d.m2620H(e2, e2.getMessage());
            }
        }
    }

    @Override // p334o2.C7783n
    /* JADX INFO: renamed from: p */
    public final C8807y0 mo16479p() {
        return this;
    }
}
