package y00;

import b50.AbstractC1064d;
import h00.AbstractC5251m0;
import h00.C5231c0;
import h00.C5258q;
import h00.C5259r;
import h00.InterfaceC5232d;

/* JADX INFO: renamed from: y00.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C12207f extends C5259r {
    public C12207f(InterfaceC5232d interfaceC5232d) {
        if (interfaceC5232d instanceof AbstractC5251m0) {
            throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
        }
        this.f24440k = interfaceC5232d;
        this.f24437h = new byte[interfaceC5232d.mo11673p() * 2];
        this.f24438i = 0;
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: a */
    public final int mo2527a(int i11, byte[] bArr) {
        if (this.f24438i + i11 > bArr.length) {
            throw new C5231c0("output buffer to small in doFinal");
        }
        int iMo11673p = this.f24440k.mo11673p();
        int i12 = this.f24438i;
        int i13 = i12 - iMo11673p;
        byte[] bArr2 = new byte[iMo11673p];
        if (this.f24439j) {
            if (i12 < iMo11673p) {
                throw new C5258q("need at least one block of input for CTS");
            }
            this.f24440k.mo11674q(this.f24437h, bArr2, 0, 0);
            int i14 = this.f24438i;
            if (i14 > iMo11673p) {
                while (true) {
                    byte[] bArr3 = this.f24437h;
                    if (i14 == bArr3.length) {
                        break;
                    }
                    bArr3[i14] = bArr2[i14 - iMo11673p];
                    i14++;
                }
                for (int i15 = iMo11673p; i15 != this.f24438i; i15++) {
                    byte[] bArr4 = this.f24437h;
                    bArr4[i15] = (byte) (bArr4[i15] ^ bArr2[i15 - iMo11673p]);
                }
                InterfaceC5232d interfaceC5232d = this.f24440k;
                if (interfaceC5232d instanceof C12204c) {
                    ((C12204c) interfaceC5232d).f46191e.mo11674q(this.f24437h, bArr, iMo11673p, i11);
                } else {
                    interfaceC5232d.mo11674q(this.f24437h, bArr, iMo11673p, i11);
                }
                System.arraycopy(bArr2, 0, bArr, i11 + iMo11673p, i13);
            } else {
                System.arraycopy(bArr2, 0, bArr, i11, iMo11673p);
            }
        } else {
            if (i12 < iMo11673p) {
                throw new C5258q("need at least one block of input for CTS");
            }
            byte[] bArr5 = new byte[iMo11673p];
            if (i12 > iMo11673p) {
                InterfaceC5232d interfaceC5232d2 = this.f24440k;
                if (interfaceC5232d2 instanceof C12204c) {
                    ((C12204c) interfaceC5232d2).f46191e.mo11674q(this.f24437h, bArr2, 0, 0);
                } else {
                    interfaceC5232d2.mo11674q(this.f24437h, bArr2, 0, 0);
                }
                for (int i16 = iMo11673p; i16 != this.f24438i; i16++) {
                    int i17 = i16 - iMo11673p;
                    bArr5[i17] = (byte) (bArr2[i17] ^ this.f24437h[i16]);
                }
                System.arraycopy(this.f24437h, iMo11673p, bArr2, 0, i13);
                this.f24440k.mo11674q(bArr2, bArr, 0, i11);
                System.arraycopy(bArr5, 0, bArr, i11 + iMo11673p, i13);
            } else {
                this.f24440k.mo11674q(this.f24437h, bArr2, 0, 0);
                System.arraycopy(bArr2, 0, bArr, i11, iMo11673p);
            }
        }
        int i18 = this.f24438i;
        mo12709i();
        return i18;
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: c */
    public final int mo2528c(int i11) {
        return i11 + this.f24438i;
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: e */
    public final int mo2529e(int i11) {
        int i12 = i11 + this.f24438i;
        byte[] bArr = this.f24437h;
        int length = i12 % bArr.length;
        return length == 0 ? i12 - bArr.length : i12 - length;
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: h */
    public final int mo2531h(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iMo11673p = this.f24440k.mo11673p();
        int iMo2529e = mo2529e(i12);
        if (iMo2529e > 0 && i13 + iMo2529e > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        byte[] bArr3 = this.f24437h;
        int length = bArr3.length;
        int i14 = this.f24438i;
        int i15 = length - i14;
        int i16 = 0;
        if (i12 > i15) {
            System.arraycopy(bArr, i11, bArr3, i14, i15);
            i11 += i15;
            i12 -= i15;
            if (bArr == bArr2 && AbstractC1064d.m2633U(i11, i12, i13, iMo2529e)) {
                bArr = new byte[i12];
                System.arraycopy(bArr2, i11, bArr, 0, i12);
                i11 = 0;
            }
            int iMo11674q = this.f24440k.mo11674q(this.f24437h, bArr2, 0, i13);
            byte[] bArr4 = this.f24437h;
            System.arraycopy(bArr4, iMo11673p, bArr4, 0, iMo11673p);
            this.f24438i = iMo11673p;
            while (i12 > iMo11673p) {
                System.arraycopy(bArr, i11, this.f24437h, this.f24438i, iMo11673p);
                iMo11674q += this.f24440k.mo11674q(this.f24437h, bArr2, 0, i13 + iMo11674q);
                byte[] bArr5 = this.f24437h;
                System.arraycopy(bArr5, iMo11673p, bArr5, 0, iMo11673p);
                i12 -= iMo11673p;
                i11 += iMo11673p;
            }
            i16 = iMo11674q;
        }
        System.arraycopy(bArr, i11, this.f24437h, this.f24438i, i12);
        this.f24438i += i12;
        return i16;
    }
}
