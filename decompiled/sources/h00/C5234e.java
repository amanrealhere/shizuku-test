package h00;

/* JADX INFO: renamed from: h00.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5234e {

    /* JADX INFO: renamed from: a */
    public final byte[] f24415a;

    /* JADX INFO: renamed from: b */
    public int f24416b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f24417c;

    /* JADX INFO: renamed from: d */
    public final AbstractC5251m0 f24418d;

    /* JADX INFO: renamed from: e */
    public final AbstractC5251m0 f24419e;

    /* JADX INFO: renamed from: f */
    public final boolean f24420f;

    /* JADX INFO: renamed from: g */
    public final boolean f24421g;

    public C5234e(AbstractC5251m0 abstractC5251m0) {
        this.f24418d = abstractC5251m0;
        this.f24419e = abstractC5251m0;
        this.f24415a = new byte[abstractC5251m0.mo11673p()];
        boolean z9 = false;
        String strMo11669b = abstractC5251m0.mo11669b();
        int iIndexOf = strMo11669b.indexOf(47) + 1;
        if (iIndexOf > 0 && strMo11669b.startsWith("PGP", iIndexOf)) {
            z9 = true;
        }
        this.f24421g = z9;
        this.f24420f = true;
    }

    /* JADX INFO: renamed from: a */
    public int mo2527a(int i11, byte[] bArr) {
        int i12;
        byte[] bArr2;
        int iM12731c;
        int iMo11673p;
        byte[] bArr3 = this.f24415a;
        try {
            int i13 = this.f24416b;
            if (i11 + i13 > bArr.length) {
                throw new C5231c0("output buffer too short for doFinal()");
            }
            int i14 = 0;
            if (i13 != 0) {
                AbstractC5251m0 abstractC5251m0 = this.f24419e;
                if (abstractC5251m0 != null) {
                    int iMo11673p2 = i13 / abstractC5251m0.mo11673p();
                    i12 = i11;
                    bArr2 = bArr;
                    iM12731c = abstractC5251m0.m12731c(this.f24415a, 0, iMo11673p2, bArr2, i12);
                    iMo11673p = iMo11673p2 * abstractC5251m0.mo11673p();
                } else {
                    i12 = i11;
                    bArr2 = bArr;
                    iM12731c = 0;
                    iMo11673p = 0;
                }
                if (this.f24416b == iMo11673p) {
                    i14 = iM12731c;
                } else {
                    if (!this.f24420f) {
                        throw new C5258q("data not block size aligned");
                    }
                    this.f24418d.mo11674q(bArr3, bArr3, iMo11673p, iMo11673p);
                    System.arraycopy(bArr3, iMo11673p, bArr2, i12 + iM12731c, this.f24416b - iMo11673p);
                    int i15 = (this.f24416b - iMo11673p) + iM12731c;
                    this.f24416b = 0;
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

    /* JADX INFO: renamed from: b */
    public int mo12706b() {
        return this.f24418d.mo11673p();
    }

    /* JADX INFO: renamed from: c */
    public int mo2528c(int i11) {
        if (!this.f24421g || !this.f24417c) {
            return i11 + this.f24416b;
        }
        return this.f24418d.mo11673p() + 2 + i11 + this.f24416b;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC5232d mo12707d() {
        return this.f24418d;
    }

    /* JADX INFO: renamed from: e */
    public int mo2529e(int i11) {
        int i12 = i11 + this.f24416b;
        boolean z9 = this.f24421g;
        byte[] bArr = this.f24415a;
        return i12 - ((z9 && this.f24417c) ? (i12 % bArr.length) - (this.f24418d.mo11673p() + 2) : i12 % bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public void mo2530f(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f24417c = z9;
        mo12709i();
        this.f24418d.mo11668a(z9, interfaceC5238g);
    }

    /* JADX INFO: renamed from: g */
    public final int m12708g(int i11, byte[] bArr) {
        this.f24416b = 0;
        byte[] bArr2 = this.f24415a;
        AbstractC5251m0 abstractC5251m0 = this.f24419e;
        return abstractC5251m0 != null ? abstractC5251m0.m12731c(bArr2, 0, bArr2.length / abstractC5251m0.mo11673p(), bArr, i11) : this.f24418d.mo11674q(bArr2, bArr, 0, i11);
    }

    /* JADX INFO: renamed from: h */
    public int mo2531h(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iMo12706b = mo12706b();
        int iMo2529e = mo2529e(i12);
        if (iMo2529e > 0 && iMo2529e + i13 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        byte[] bArr3 = this.f24415a;
        int length = bArr3.length;
        int i14 = this.f24416b;
        int i15 = length - i14;
        int iMo11674q = 0;
        if (i12 > i15) {
            if (i14 != 0) {
                System.arraycopy(bArr, i11, bArr3, i14, i15);
                i11 += i15;
                i12 -= i15;
            }
            if (bArr == bArr2) {
                bArr = new byte[i12];
                System.arraycopy(bArr2, i11, bArr, 0, i12);
                i11 = 0;
            }
            byte[] bArr4 = bArr;
            int iM12708g = this.f24416b != 0 ? m12708g(i13, bArr2) : 0;
            AbstractC5251m0 abstractC5251m0 = this.f24419e;
            if (abstractC5251m0 != null) {
                int iMo11673p = (abstractC5251m0.mo11673p() / iMo12706b) * (i12 / abstractC5251m0.mo11673p());
                if (iMo11673p > 0) {
                    int i16 = i11;
                    iM12708g += abstractC5251m0.m12731c(bArr4, i16, iMo11673p, bArr2, i13 + iM12708g);
                    int i17 = iMo11673p * iMo12706b;
                    i12 -= i17;
                    i11 = i16 + i17;
                }
                iMo11674q = iM12708g;
            } else {
                iMo11674q = iM12708g;
                while (i12 > bArr3.length) {
                    iMo11674q += this.f24418d.mo11674q(bArr4, bArr2, i11, i13 + iMo11674q);
                    i12 -= iMo12706b;
                    i11 += iMo12706b;
                }
            }
            bArr = bArr4;
        }
        System.arraycopy(bArr, i11, bArr3, this.f24416b, i12);
        int i18 = this.f24416b + i12;
        this.f24416b = i18;
        return i18 == bArr3.length ? m12708g(i13 + iMo11674q, bArr2) + iMo11674q : iMo11674q;
    }

    /* JADX INFO: renamed from: i */
    public void mo12709i() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f24415a;
            if (i11 >= bArr.length) {
                this.f24416b = 0;
                this.f24418d.reset();
                return;
            } else {
                bArr[i11] = 0;
                i11++;
            }
        }
    }
}
