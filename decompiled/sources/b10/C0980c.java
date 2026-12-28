package b10;

import b50.AbstractC1064d;
import c10.C1347f1;
import h00.C5231c0;
import h00.C5258q;
import h00.C5259r;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import p321nd.C7539a;
import y00.C12204c;

/* JADX INFO: renamed from: b10.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0980c extends C5259r {

    /* JADX INFO: renamed from: o */
    public final InterfaceC0978a f4114o;

    public C0980c(InterfaceC5232d interfaceC5232d, InterfaceC0978a interfaceC0978a) {
        this.f24440k = interfaceC5232d;
        this.f4114o = interfaceC0978a;
        this.f24437h = new byte[interfaceC5232d.mo11673p()];
        this.f24438i = 0;
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: a */
    public final int mo2527a(int i11, byte[] bArr) {
        int iMo11674q;
        int iMo11673p = this.f24440k.mo11673p();
        boolean z9 = this.f24439j;
        InterfaceC0978a interfaceC0978a = this.f4114o;
        if (z9) {
            if (this.f24438i != iMo11673p) {
                iMo11674q = 0;
            } else {
                if ((iMo11673p * 2) + i11 > bArr.length) {
                    mo12709i();
                    throw new C5231c0("output buffer too short");
                }
                iMo11674q = this.f24440k.mo11674q(this.f24437h, bArr, 0, i11);
                this.f24438i = 0;
            }
            interfaceC0978a.mo2522l(this.f24438i, this.f24437h);
            int iMo11674q2 = this.f24440k.mo11674q(this.f24437h, bArr, 0, i11 + iMo11674q) + iMo11674q;
            mo12709i();
            return iMo11674q2;
        }
        if (this.f24438i != iMo11673p) {
            mo12709i();
            throw new C5258q("last block incomplete in decryption");
        }
        InterfaceC5232d interfaceC5232d = this.f24440k;
        byte[] bArr2 = this.f24437h;
        int iMo11674q3 = interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
        this.f24438i = 0;
        try {
            int iMo2523n = iMo11674q3 - interfaceC0978a.mo2523n(this.f24437h);
            System.arraycopy(this.f24437h, 0, bArr, i11, iMo2523n);
            return iMo2523n;
        } finally {
            mo12709i();
        }
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: c */
    public final int mo2528c(int i11) {
        int i12 = i11 + this.f24438i;
        byte[] bArr = this.f24437h;
        int length = i12 % bArr.length;
        if (length != 0) {
            i12 -= length;
        } else if (!this.f24439j) {
            return i12;
        }
        return i12 + bArr.length;
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: e */
    public final int mo2529e(int i11) {
        int i12 = i11 + this.f24438i;
        byte[] bArr = this.f24437h;
        int length = i12 % bArr.length;
        return length == 0 ? Math.max(0, i12 - bArr.length) : i12 - length;
    }

    @Override // h00.C5259r, h00.C5234e
    /* JADX INFO: renamed from: f */
    public final void mo2530f(boolean z9, InterfaceC5238g interfaceC5238g) {
        InterfaceC5232d interfaceC5232d;
        this.f24439j = z9;
        mo12709i();
        boolean z11 = interfaceC5238g instanceof C1347f1;
        InterfaceC0978a interfaceC0978a = this.f4114o;
        if (z11) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            interfaceC0978a.mo2524s(c1347f1.f5521a);
            interfaceC5232d = this.f24440k;
            interfaceC5238g = c1347f1.f5522b;
        } else {
            interfaceC0978a.mo2524s(null);
            interfaceC5232d = this.f24440k;
        }
        interfaceC5232d.mo11668a(z9, interfaceC5238g);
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
        int iMo11674q = 0;
        if (i12 > i15) {
            System.arraycopy(bArr, i11, bArr3, i14, i15);
            i11 += i15;
            i12 -= i15;
            if (bArr == bArr2 && AbstractC1064d.m2633U(i11, i12, i13, iMo2529e)) {
                bArr = new byte[i12];
                System.arraycopy(bArr2, i11, bArr, 0, i12);
                i11 = 0;
            }
            int iMo11674q2 = this.f24440k.mo11674q(this.f24437h, bArr2, 0, i13);
            this.f24438i = 0;
            iMo11674q = iMo11674q2;
            while (i12 > this.f24437h.length) {
                iMo11674q += this.f24440k.mo11674q(bArr, bArr2, i11, i13 + iMo11674q);
                i12 -= iMo11673p;
                i11 += iMo11673p;
            }
        }
        System.arraycopy(bArr, i11, this.f24437h, this.f24438i, i12);
        this.f24438i += i12;
        return iMo11674q;
    }

    public C0980c(C12204c c12204c) {
        this(c12204c, new C7539a(2));
    }
}
