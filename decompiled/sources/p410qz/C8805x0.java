package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8805x0 extends AbstractC8786r {

    /* JADX INFO: renamed from: d */
    public static final C8805x0 f36747d = new C8805x0(AbstractC8786r.f36713c);

    /* JADX INFO: renamed from: C */
    public static C8805x0 m18054C(byte[] bArr) {
        return bArr.length < 1 ? f36747d : new C8805x0(bArr);
    }

    @Override // p410qz.AbstractC8786r, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        return this;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(4, z9, this.f36714a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36714a.length, z9);
    }

    @Override // p410qz.AbstractC8786r, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        return this;
    }
}
