package g10;

import c10.C1368m1;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import o00.C7761z;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: g10.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5023h implements InterfaceC5249l0 {

    /* JADX INFO: renamed from: H */
    public byte[] f23686H;

    /* JADX INFO: renamed from: a */
    public Object f23687a;

    /* JADX INFO: renamed from: b */
    public C7761z f23688b;

    /* JADX INFO: renamed from: c */
    public int f23689c;

    /* JADX INFO: renamed from: d */
    public int f23690d;

    /* JADX INFO: renamed from: e */
    public byte[] f23691e;

    /* JADX INFO: renamed from: f */
    public byte[] f23692f;

    /* JADX INFO: renamed from: s */
    public int f23693s;

    /* JADX INFO: renamed from: b */
    public static void m12465b(byte[] bArr) {
        for (int i11 = 0; i11 != bArr.length; i11++) {
            bArr[i11] = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public final void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        ?? r1 = this.f23687a;
        C1368m1 c1368m1 = (C1368m1) interfaceC5238g;
        this.f23688b.mo3107a(z9, c1368m1);
        int iBitLength = c1368m1.f5571b.bitLength();
        this.f23690d = iBitLength;
        int i11 = (iBitLength + 7) / 8;
        this.f23691e = new byte[i11];
        if (this.f23689c == 188) {
            this.f23692f = new byte[(i11 - r1.mo11228i()) - 2];
        } else {
            this.f23692f = new byte[(i11 - r1.mo11228i()) - 3];
        }
        r1.reset();
        this.f23693s = 0;
        m12465b(this.f23692f);
        byte[] bArr = this.f23686H;
        if (bArr != null) {
            m12465b(bArr);
        }
        this.f23686H = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m12466c(byte[] bArr) {
        this.f23693s = 0;
        m12465b(this.f23692f);
        m12465b(bArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public final void mo1366d(byte b9) {
        this.f23687a.mo11226d(b9);
        int i11 = this.f23693s;
        byte[] bArr = this.f23692f;
        if (i11 < bArr.length) {
            bArr[i11] = b9;
        }
        this.f23693s = i11 + 1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public final void mo1367e(int i11, int i12, byte[] bArr) {
        while (i12 > 0 && this.f23693s < this.f23692f.length) {
            mo1366d(bArr[i11]);
            i11++;
            i12--;
        }
        this.f23687a.mo11227e(i11, i12, bArr);
        this.f23693s += i12;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public final boolean mo1371i(byte[] bArr) {
        int i11;
        boolean z9;
        ?? r1 = this.f23687a;
        try {
            byte[] bArrMo3111e = this.f23688b.mo3111e(0, bArr.length, bArr);
            if (((bArrMo3111e[0] & 192) ^ 64) != 0) {
                m12466c(bArrMo3111e);
                return false;
            }
            if (((bArrMo3111e[bArrMo3111e.length - 1] & 15) ^ 12) != 0) {
                m12466c(bArrMo3111e);
                return false;
            }
            if (((bArrMo3111e[bArrMo3111e.length - 1] & 255) ^ 188) == 0) {
                i11 = 1;
            } else {
                i11 = 2;
                int i12 = ((bArrMo3111e[bArrMo3111e.length - 2] & 255) << 8) | (bArrMo3111e[bArrMo3111e.length - 1] & 255);
                Integer num = (Integer) AbstractC5024i.f23694a.get(r1.mo11224b());
                if (num == null) {
                    throw new IllegalArgumentException("unrecognised hash in signature");
                }
                int iIntValue = num.intValue();
                if (i12 != iIntValue && (iIntValue != 15052 || i12 != 16588)) {
                    throw new IllegalStateException(AbstractC8471a.m17545f(i12, "signer initialised with wrong digest for trailer "));
                }
            }
            int i13 = 0;
            while (i13 != bArrMo3111e.length && ((bArrMo3111e[i13] & 15) ^ 10) != 0) {
                i13++;
            }
            int i14 = i13 + 1;
            int iMo11228i = r1.mo11228i();
            byte[] bArr2 = new byte[iMo11228i];
            int length = (bArrMo3111e.length - i11) - iMo11228i;
            int i15 = length - i14;
            if (i15 <= 0) {
                m12466c(bArrMo3111e);
                return false;
            }
            if ((bArrMo3111e[0] & 32) != 0) {
                r1.mo11225c(0, bArr2);
                boolean z11 = true;
                for (int i16 = 0; i16 != iMo11228i; i16++) {
                    int i17 = length + i16;
                    byte b9 = (byte) (bArrMo3111e[i17] ^ bArr2[i16]);
                    bArrMo3111e[i17] = b9;
                    if (b9 != 0) {
                        z11 = false;
                    }
                }
                if (!z11) {
                    m12466c(bArrMo3111e);
                    return false;
                }
                byte[] bArr3 = new byte[i15];
                this.f23686H = bArr3;
                System.arraycopy(bArrMo3111e, i14, bArr3, 0, i15);
            } else {
                if (this.f23693s > i15) {
                    m12466c(bArrMo3111e);
                    return false;
                }
                r1.reset();
                r1.mo11227e(i14, i15, bArrMo3111e);
                r1.mo11225c(0, bArr2);
                boolean z12 = true;
                for (int i18 = 0; i18 != iMo11228i; i18++) {
                    int i19 = length + i18;
                    byte b11 = (byte) (bArrMo3111e[i19] ^ bArr2[i18]);
                    bArrMo3111e[i19] = b11;
                    if (b11 != 0) {
                        z12 = false;
                    }
                }
                if (!z12) {
                    m12466c(bArrMo3111e);
                    return false;
                }
                byte[] bArr4 = new byte[i15];
                this.f23686H = bArr4;
                System.arraycopy(bArrMo3111e, i14, bArr4, 0, i15);
            }
            int i21 = this.f23693s;
            if (i21 != 0) {
                byte[] bArr5 = this.f23692f;
                byte[] bArr6 = this.f23686H;
                if (i21 > bArr5.length) {
                    z9 = bArr5.length <= bArr6.length;
                    for (int i22 = 0; i22 != this.f23692f.length; i22++) {
                        if (bArr5[i22] != bArr6[i22]) {
                            z9 = false;
                        }
                    }
                } else {
                    z9 = i21 == bArr6.length;
                    for (int i23 = 0; i23 != bArr6.length; i23++) {
                        if (bArr5[i23] != bArr6[i23]) {
                            z9 = false;
                        }
                    }
                }
                if (!z9) {
                    m12466c(bArrMo3111e);
                    return false;
                }
            }
            m12465b(this.f23692f);
            m12465b(bArrMo3111e);
            this.f23693s = 0;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public final byte[] mo1373k() {
        int i11;
        int length;
        int i12;
        int i13;
        ?? r1 = this.f23687a;
        int iMo11228i = r1.mo11228i();
        int i14 = this.f23689c;
        if (i14 == 188) {
            byte[] bArr = this.f23691e;
            length = (bArr.length - iMo11228i) - 1;
            r1.mo11225c(length, bArr);
            byte[] bArr2 = this.f23691e;
            bArr2[bArr2.length - 1] = -68;
            i11 = 8;
        } else {
            byte[] bArr3 = this.f23691e;
            int length2 = (bArr3.length - iMo11228i) - 2;
            r1.mo11225c(length2, bArr3);
            byte[] bArr4 = this.f23691e;
            bArr4[bArr4.length - 2] = (byte) (i14 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i14;
            i11 = 16;
            length = length2;
        }
        int i15 = this.f23693s;
        int i16 = ((((iMo11228i + i15) * 8) + i11) + 4) - this.f23690d;
        if (i16 > 0) {
            int i17 = i15 - ((i16 + 7) / 8);
            i12 = length - i17;
            System.arraycopy(this.f23692f, 0, this.f23691e, i12, i17);
            this.f23686H = new byte[i17];
            i13 = 96;
        } else {
            i12 = length - i15;
            System.arraycopy(this.f23692f, 0, this.f23691e, i12, i15);
            this.f23686H = new byte[this.f23693s];
            i13 = 64;
        }
        int i18 = i12 - 1;
        if (i18 > 0) {
            for (int i19 = i18; i19 != 0; i19--) {
                this.f23691e[i19] = -69;
            }
            byte[] bArr5 = this.f23691e;
            bArr5[i18] = (byte) (bArr5[i18] ^ 1);
            bArr5[0] = 11;
            bArr5[0] = (byte) (i13 | 11);
        } else {
            byte[] bArr6 = this.f23691e;
            bArr6[0] = 10;
            bArr6[0] = (byte) (i13 | 10);
        }
        C7761z c7761z = this.f23688b;
        byte[] bArr7 = this.f23691e;
        byte[] bArrMo3111e = c7761z.mo3111e(0, bArr7.length, bArr7);
        byte[] bArr8 = this.f23692f;
        byte[] bArr9 = this.f23686H;
        System.arraycopy(bArr8, 0, bArr9, 0, bArr9.length);
        this.f23693s = 0;
        m12465b(this.f23692f);
        m12465b(this.f23691e);
        return bArrMo3111e;
    }
}
