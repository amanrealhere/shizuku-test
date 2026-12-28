package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.n1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8776n1 extends AbstractC8804x {

    /* JADX INFO: renamed from: d */
    public int f36691d;

    public C8776n1(InterfaceC8753g[] interfaceC8753gArr) {
        super(false, interfaceC8753gArr);
        this.f36691d = -1;
    }

    @Override // p410qz.AbstractC8804x, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        return this;
    }

    /* JADX INFO: renamed from: F */
    public final int m18009F() {
        if (this.f36691d < 0) {
            int iMo17942v = 0;
            for (InterfaceC8753g interfaceC8753g : this.f36745a) {
                iMo17942v += interfaceC8753g.mo2505f().mo17944A().mo17942v(true);
            }
            this.f36691d = iMo17942v;
        }
        return this.f36691d;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16468L(49, z9);
        C8770l1 c8770l1Mo16480q = c7783n.mo16480q();
        InterfaceC8753g[] interfaceC8753gArr = this.f36745a;
        int length = interfaceC8753gArr.length;
        int i11 = 0;
        if (this.f36691d >= 0 || length > 16) {
            c7783n.m16463F(m18009F());
            while (i11 < length) {
                c8770l1Mo16480q.mo16469N(interfaceC8753gArr[i11].mo2505f());
                i11++;
            }
            return;
        }
        AbstractC8792t[] abstractC8792tArr = new AbstractC8792t[length];
        int iMo17942v = 0;
        for (int i12 = 0; i12 < length; i12++) {
            AbstractC8792t abstractC8792tMo17944A = interfaceC8753gArr[i12].mo2505f().mo17944A();
            abstractC8792tArr[i12] = abstractC8792tMo17944A;
            iMo17942v += abstractC8792tMo17944A.mo17942v(true);
        }
        this.f36691d = iMo17942v;
        c7783n.m16463F(iMo17942v);
        while (i11 < length) {
            c8770l1Mo16480q.mo16469N(abstractC8792tArr[i11]);
            i11++;
        }
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(m18009F(), z9);
    }
}
