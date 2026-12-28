package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8740b1 extends AbstractC8804x {

    /* JADX INFO: renamed from: d */
    public int f36622d;

    public C8740b1() {
        this.f36622d = -1;
    }

    @Override // p410qz.AbstractC8804x, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        return this;
    }

    /* JADX INFO: renamed from: F */
    public final int m17951F() {
        if (this.f36622d < 0) {
            int iMo17942v = 0;
            for (InterfaceC8753g interfaceC8753g : this.f36745a) {
                iMo17942v += interfaceC8753g.mo2505f().mo17943z().mo17942v(true);
            }
            this.f36622d = iMo17942v;
        }
        return this.f36622d;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16468L(49, z9);
        C8807y0 c8807y0Mo16479p = c7783n.mo16479p();
        InterfaceC8753g[] interfaceC8753gArr = this.f36745a;
        int length = interfaceC8753gArr.length;
        int i11 = 0;
        if (this.f36622d >= 0 || length > 16) {
            c7783n.m16463F(m17951F());
            while (i11 < length) {
                interfaceC8753gArr[i11].mo2505f().mo17943z().mo17940r(c8807y0Mo16479p, true);
                i11++;
            }
            return;
        }
        AbstractC8792t[] abstractC8792tArr = new AbstractC8792t[length];
        int iMo17942v = 0;
        for (int i12 = 0; i12 < length; i12++) {
            AbstractC8792t abstractC8792tMo17943z = interfaceC8753gArr[i12].mo2505f().mo17943z();
            abstractC8792tArr[i12] = abstractC8792tMo17943z;
            iMo17942v += abstractC8792tMo17943z.mo17942v(true);
        }
        this.f36622d = iMo17942v;
        c7783n.m16463F(iMo17942v);
        while (i11 < length) {
            abstractC8792tArr[i11].mo17940r(c8807y0Mo16479p, true);
            i11++;
        }
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(m17951F(), z9);
    }

    @Override // p410qz.AbstractC8804x, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        return this.f36746b != null ? this : super.mo17943z();
    }

    public C8740b1(InterfaceC8753g interfaceC8753g) {
        super(interfaceC8753g);
        this.f36622d = -1;
    }

    public C8740b1(InterfaceC8753g[] interfaceC8753gArr) {
        super(interfaceC8753gArr);
        this.f36622d = -1;
    }
}
