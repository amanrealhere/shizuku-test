package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8748e0 extends AbstractC8786r {

    /* JADX INFO: renamed from: d */
    public final int f36636d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8786r[] f36637e;

    static {
        new C8748e0(AbstractC8786r.f36713c, null);
    }

    public C8748e0(byte[] bArr, AbstractC8786r[] abstractC8786rArr) {
        super(bArr);
        this.f36637e = abstractC8786rArr;
        this.f36636d = 1000;
    }

    /* JADX INFO: renamed from: C */
    public static byte[] m17964C(AbstractC8786r[] abstractC8786rArr) {
        int length = abstractC8786rArr.length;
        if (length == 0) {
            return AbstractC8786r.f36713c;
        }
        if (length == 1) {
            return abstractC8786rArr[0].f36714a;
        }
        int length2 = 0;
        for (AbstractC8786r abstractC8786r : abstractC8786rArr) {
            length2 += abstractC8786r.f36714a.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (AbstractC8786r abstractC8786r2 : abstractC8786rArr) {
            byte[] bArr2 = abstractC8786r2.f36714a;
            System.arraycopy(bArr2, 0, bArr, length3, bArr2.length);
            length3 += bArr2.length;
        }
        return bArr;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16468L(36, z9);
        c7783n.m16461D(128);
        AbstractC8786r[] abstractC8786rArr = this.f36637e;
        if (abstractC8786rArr == null) {
            int i11 = 0;
            while (true) {
                byte[] bArr = this.f36714a;
                if (i11 >= bArr.length) {
                    break;
                }
                int iMin = Math.min(bArr.length - i11, this.f36636d);
                C8805x0 c8805x0 = C8805x0.f36747d;
                c7783n.m16468L(4, true);
                c7783n.m16463F(iMin);
                c7783n.m16462E(bArr, i11, iMin);
                i11 += iMin;
            }
        } else {
            c7783n.mo16470O(abstractC8786rArr);
        }
        c7783n.m16461D(0);
        c7783n.m16461D(0);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return true;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        int iMo17942v = z9 ? 4 : 3;
        AbstractC8786r[] abstractC8786rArr = this.f36637e;
        if (abstractC8786rArr != null) {
            for (AbstractC8786r abstractC8786r : abstractC8786rArr) {
                iMo17942v += abstractC8786r.mo17942v(true);
            }
            return iMo17942v;
        }
        byte[] bArr = this.f36714a;
        int length = bArr.length;
        int i11 = this.f36636d;
        int i12 = length / i11;
        C8805x0 c8805x0 = C8805x0.f36747d;
        int iM16457t = (C7783n.m16457t(i11, true) * i12) + iMo17942v;
        int length2 = bArr.length - (i12 * i11);
        return length2 > 0 ? C7783n.m16457t(length2, true) + iM16457t : iM16457t;
    }
}
