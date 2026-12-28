package p410qz;

import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8739b0 extends AbstractC8741c {

    /* JADX INFO: renamed from: e */
    public final int f36620e;

    /* JADX INFO: renamed from: f */
    public final AbstractC8741c[] f36621f;

    public C8739b0(byte[] bArr, int i11) {
        super(bArr, i11);
        this.f36621f = null;
        this.f36620e = 1000;
    }

    /* JADX INFO: renamed from: G */
    public static byte[] m17950G(AbstractC8741c[] abstractC8741cArr) {
        int length = abstractC8741cArr.length;
        if (length == 0) {
            return AbstractC8741c.f36624c;
        }
        if (length == 1) {
            return abstractC8741cArr[0].f36626a;
        }
        int i11 = length - 1;
        int length2 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr = abstractC8741cArr[i12].f36626a;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            length2 += bArr.length - 1;
        }
        byte[] bArr2 = abstractC8741cArr[i11].f36626a;
        byte b9 = bArr2[0];
        byte[] bArr3 = new byte[length2 + bArr2.length];
        bArr3[0] = b9;
        int i13 = 1;
        for (AbstractC8741c abstractC8741c : abstractC8741cArr) {
            byte[] bArr4 = abstractC8741c.f36626a;
            int length3 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i13, length3);
            i13 += length3;
        }
        return bArr3;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        boolean zMo17941s = mo17941s();
        byte[] bArr = this.f36626a;
        if (!zMo17941s) {
            int length = bArr.length;
            c7783n.m16468L(3, z9);
            c7783n.m16463F(length);
            c7783n.m16462E(bArr, 0, length);
            return;
        }
        c7783n.m16468L(35, z9);
        c7783n.m16461D(128);
        AbstractC8741c[] abstractC8741cArr = this.f36621f;
        if (abstractC8741cArr != null) {
            c7783n.mo16470O(abstractC8741cArr);
        } else if (bArr.length >= 2) {
            byte b9 = bArr[0];
            int length2 = bArr.length;
            int i11 = length2 - 1;
            int i12 = this.f36620e;
            int i13 = i12 - 1;
            while (i11 > i13) {
                c7783n.m16461D(3);
                c7783n.m16463F(i12);
                c7783n.m16461D(0);
                c7783n.m16462E(bArr, length2 - i11, i13);
                i11 -= i13;
            }
            c7783n.m16461D(3);
            c7783n.m16463F(i11 + 1);
            c7783n.m16461D(b9);
            c7783n.m16462E(bArr, length2 - i11, i11);
        }
        c7783n.m16461D(0);
        c7783n.m16461D(0);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return this.f36621f != null || this.f36626a.length > this.f36620e;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        boolean zMo17941s = mo17941s();
        byte[] bArr = this.f36626a;
        if (!zMo17941s) {
            return C7783n.m16457t(bArr.length, z9);
        }
        int iMo17942v = z9 ? 4 : 3;
        AbstractC8741c[] abstractC8741cArr = this.f36621f;
        if (abstractC8741cArr != null) {
            for (AbstractC8741c abstractC8741c : abstractC8741cArr) {
                iMo17942v += abstractC8741c.mo17942v(true);
            }
            return iMo17942v;
        }
        if (bArr.length < 2) {
            return iMo17942v;
        }
        int length = bArr.length - 2;
        int i11 = this.f36620e;
        int i12 = i11 - 1;
        int i13 = length / i12;
        return C7783n.m16457t(bArr.length - (i12 * i13), true) + (C7783n.m16457t(i11, true) * i13) + iMo17942v;
    }

    public C8739b0(AbstractC8741c[] abstractC8741cArr) {
        super(m17950G(abstractC8741cArr));
        this.f36621f = abstractC8741cArr;
        this.f36620e = 1000;
    }
}
