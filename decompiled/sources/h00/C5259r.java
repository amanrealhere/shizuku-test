package h00;

/* JADX INFO: renamed from: h00.r */
/* JADX INFO: loaded from: classes2.dex */
public class C5259r extends C5234e {

    /* JADX INFO: renamed from: h */
    public byte[] f24437h;

    /* JADX INFO: renamed from: i */
    public int f24438i;

    /* JADX INFO: renamed from: j */
    public boolean f24439j;

    /* JADX INFO: renamed from: k */
    public InterfaceC5232d f24440k;

    /* JADX INFO: renamed from: l */
    public final AbstractC5260s f24441l;

    /* JADX INFO: renamed from: m */
    public final boolean f24442m;

    /* JADX INFO: renamed from: n */
    public final boolean f24443n;

    public C5259r(InterfaceC5232d interfaceC5232d) {
        this.f24440k = interfaceC5232d;
        if (interfaceC5232d instanceof AbstractC5260s) {
            AbstractC5260s abstractC5260s = (AbstractC5260s) interfaceC5232d;
            this.f24441l = abstractC5260s;
            this.f24437h = new byte[abstractC5260s.mo11673p()];
        } else {
            this.f24441l = null;
            this.f24437h = new byte[interfaceC5232d.mo11673p()];
        }
        boolean z9 = false;
        this.f24438i = 0;
        String strMo11669b = interfaceC5232d.mo11669b();
        int iIndexOf = strMo11669b.indexOf(47) + 1;
        boolean z11 = iIndexOf > 0 && strMo11669b.startsWith("PGP", iIndexOf);
        this.f24443n = z11;
        if (z11 || (interfaceC5232d instanceof InterfaceC5253n0)) {
            this.f24442m = true;
            return;
        }
        if (iIndexOf > 0 && strMo11669b.startsWith("OpenPGP", iIndexOf)) {
            z9 = true;
        }
        this.f24442m = z9;
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: a */
    public int mo2527a(int i11, byte[] bArr) {
        int i12;
        byte[] bArr2;
        int iM12731c;
        int iMo11673p;
        try {
            int i13 = this.f24438i;
            if (i11 + i13 > bArr.length) {
                throw new C5231c0("output buffer too short for doFinal()");
            }
            int i14 = 0;
            if (i13 != 0) {
                AbstractC5260s abstractC5260s = this.f24441l;
                if (abstractC5260s != null) {
                    int iMo11673p2 = i13 / abstractC5260s.mo11673p();
                    i12 = i11;
                    bArr2 = bArr;
                    iM12731c = abstractC5260s.m12731c(this.f24437h, 0, iMo11673p2, bArr2, i12);
                    iMo11673p = iMo11673p2 * abstractC5260s.mo11673p();
                } else {
                    i12 = i11;
                    bArr2 = bArr;
                    iM12731c = 0;
                    iMo11673p = 0;
                }
                if (this.f24438i == iMo11673p) {
                    i14 = iM12731c;
                } else {
                    if (!this.f24442m) {
                        throw new C5258q("data not block size aligned");
                    }
                    InterfaceC5232d interfaceC5232d = this.f24440k;
                    byte[] bArr3 = this.f24437h;
                    interfaceC5232d.mo11674q(bArr3, bArr3, iMo11673p, iMo11673p);
                    System.arraycopy(this.f24437h, iMo11673p, bArr2, i12 + iM12731c, this.f24438i - iMo11673p);
                    int i15 = (this.f24438i - iMo11673p) + iM12731c;
                    this.f24438i = 0;
                    i14 = i15;
                }
            }
            mo12709i();
            return i14;
        } catch (Throwable th2) {
            mo12709i();
            throw th2;
        }
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: b */
    public final int mo12706b() {
        return this.f24440k.mo11673p();
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: c */
    public int mo2528c(int i11) {
        if (!this.f24443n || !this.f24439j) {
            return i11 + this.f24438i;
        }
        return this.f24440k.mo11673p() + 2 + i11 + this.f24438i;
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: d */
    public final InterfaceC5232d mo12707d() {
        return this.f24440k;
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: e */
    public int mo2529e(int i11) {
        int length;
        int i12 = i11 + this.f24438i;
        if (this.f24443n && this.f24439j) {
            length = (i12 % this.f24437h.length) - (this.f24440k.mo11673p() + 2);
        } else {
            int length2 = this.f24437h.length;
            length = i12 % length2;
        }
        return i12 - length;
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: f */
    public void mo2530f(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f24439j = z9;
        mo12709i();
        this.f24440k.mo11668a(z9, interfaceC5238g);
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: h */
    public int mo2531h(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        byte[] bArr3;
        int i14;
        int i15;
        int i16;
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iMo11673p = this.f24440k.mo11673p();
        int iMo2529e = mo2529e(i12);
        if (iMo2529e > 0 && iMo2529e + i13 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        byte[] bArr4 = this.f24437h;
        int length = bArr4.length;
        int i17 = this.f24438i;
        int i18 = length - i17;
        int iM12730j = 0;
        if (i12 > i18) {
            if (i17 != 0) {
                System.arraycopy(bArr, i11, bArr4, i17, i18);
                i16 = i11 + i18;
                i15 = i12 - i18;
            } else {
                i16 = i11;
                i15 = i12;
            }
            if (bArr == bArr2) {
                byte[] bArr5 = new byte[i15];
                System.arraycopy(bArr2, i16, bArr5, 0, i15);
                bArr3 = bArr5;
                i14 = 0;
            } else {
                i14 = i16;
                bArr3 = bArr;
            }
            iM12730j = this.f24438i != 0 ? m12730j(i13, bArr2) : 0;
            AbstractC5260s abstractC5260s = this.f24441l;
            if (abstractC5260s != null) {
                int iMo11673p2 = (i15 / abstractC5260s.mo11673p()) * (abstractC5260s.mo11673p() / iMo11673p);
                if (iMo11673p2 > 0) {
                    iM12730j += abstractC5260s.m12731c(bArr3, i14, iMo11673p2, bArr2, i13 + iM12730j);
                    int i19 = iMo11673p2 * iMo11673p;
                    i15 -= i19;
                    i14 += i19;
                }
            } else {
                while (i15 > this.f24437h.length) {
                    iM12730j += this.f24440k.mo11674q(bArr3, bArr2, i14, i13 + iM12730j);
                    i15 -= iMo11673p;
                    i14 += iMo11673p;
                }
            }
        } else {
            bArr3 = bArr;
            i14 = i11;
            i15 = i12;
        }
        System.arraycopy(bArr3, i14, this.f24437h, this.f24438i, i15);
        int i21 = this.f24438i + i15;
        this.f24438i = i21;
        return i21 == this.f24437h.length ? m12730j(i13 + iM12730j, bArr2) + iM12730j : iM12730j;
    }

    @Override // h00.C5234e
    /* JADX INFO: renamed from: i */
    public final void mo12709i() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f24437h;
            if (i11 >= bArr.length) {
                this.f24438i = 0;
                this.f24440k.reset();
                return;
            } else {
                bArr[i11] = 0;
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m12730j(int i11, byte[] bArr) {
        this.f24438i = 0;
        AbstractC5260s abstractC5260s = this.f24441l;
        if (abstractC5260s == null) {
            return this.f24440k.mo11674q(this.f24437h, bArr, 0, i11);
        }
        byte[] bArr2 = this.f24437h;
        return abstractC5260s.m12731c(bArr2, 0, bArr2.length / abstractC5260s.mo11673p(), bArr, i11);
    }
}
