package y00;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import h00.C5231c0;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Arrays;
import q00.AbstractC8471a;
import v30.C10679t;

/* JADX INFO: renamed from: y00.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12209h implements InterfaceC12202a {

    /* JADX INFO: renamed from: a */
    public C12222u f46225a;

    /* JADX INFO: renamed from: b */
    public boolean f46226b;

    /* JADX INFO: renamed from: c */
    public int f46227c;

    /* JADX INFO: renamed from: d */
    public C10679t f46228d;

    /* JADX INFO: renamed from: e */
    public byte[] f46229e;

    /* JADX INFO: renamed from: f */
    public byte[] f46230f;

    /* JADX INFO: renamed from: g */
    public byte[] f46231g;

    /* JADX INFO: renamed from: h */
    public int f46232h;

    /* JADX INFO: renamed from: i */
    public byte[] f46233i;

    /* JADX INFO: renamed from: j */
    public int f46234j;

    /* JADX INFO: renamed from: k */
    public boolean f46235k;

    /* JADX INFO: renamed from: l */
    public byte[] f46236l;

    /* JADX INFO: renamed from: m */
    public byte[] f46237m;

    /* JADX INFO: renamed from: n */
    public byte[] f46238n;

    /* JADX INFO: renamed from: k */
    public static int m21750k(int i11, int i12) {
        if (i11 < 32 || i11 > i12 * 8 || (i11 & 7) != 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid value for MAC size: "));
        }
        return i11 >>> 3;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: a */
    public final void mo21736a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArrM2647h;
        InterfaceC5238g interfaceC5238g2;
        byte[] bArr;
        byte[] bArr2 = this.f46229e;
        C10679t c10679t = this.f46228d;
        int i11 = this.f46227c;
        this.f46226b = z9;
        if (interfaceC5238g instanceof C1330a) {
            C1330a c1330a = (C1330a) interfaceC5238g;
            bArrM2647h = AbstractC1064d.m2647h(c1330a.f5465b);
            this.f46236l = AbstractC1064d.m2647h(c1330a.f5464a);
            this.f46232h = m21750k(c1330a.f5467d, i11);
            interfaceC5238g2 = c1330a.f5466c;
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException("invalid parameters passed to EAX");
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            bArrM2647h = c1344e1.f5515a;
            this.f46236l = null;
            this.f46232h = m21750k((c10679t.f42651f / 2) * 8, i11);
            interfaceC5238g2 = c1344e1.f5516b;
        }
        if (z9 && (bArr = this.f46237m) != null && Arrays.equals(bArr, bArrM2647h)) {
            if (interfaceC5238g2 == null) {
                throw new IllegalArgumentException("cannot reuse nonce for EAX encryption");
            }
            if ((interfaceC5238g2 instanceof C1388t0) && Arrays.equals(this.f46238n, ((C1388t0) interfaceC5238g2).f5653a)) {
                throw new IllegalArgumentException("cannot reuse nonce for EAX encryption");
            }
        }
        this.f46237m = bArrM2647h;
        if (interfaceC5238g2 instanceof C1388t0) {
            this.f46238n = ((C1388t0) interfaceC5238g2).f5653a;
        }
        this.f46233i = new byte[z9 ? i11 : this.f46232h + i11];
        byte[] bArr3 = new byte[i11];
        c10679t.mo307a(interfaceC5238g2);
        bArr3[i11 - 1] = 0;
        c10679t.mo311e(0, i11, bArr3);
        c10679t.mo311e(0, bArrM2647h.length, bArrM2647h);
        c10679t.mo309c(0, bArr2);
        this.f46225a.mo11668a(true, new C1344e1(interfaceC5238g2, bArr2));
        m21753m(true);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: b */
    public final String mo21737b() {
        return this.f46225a.f24430a.mo11669b() + "/EAX";
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: c */
    public final int mo21738c(int i11, byte[] bArr) throws C5265x {
        byte[] bArr2 = this.f46231g;
        C10679t c10679t = this.f46228d;
        C12222u c12222u = this.f46225a;
        m21752l();
        int i12 = this.f46234j;
        byte[] bArr3 = this.f46233i;
        byte[] bArr4 = new byte[bArr3.length];
        this.f46234j = 0;
        if (this.f46226b) {
            int i13 = i11 + i12;
            if (bArr.length < this.f46232h + i13) {
                throw new C5231c0("Output buffer too short");
            }
            c12222u.mo11674q(bArr3, bArr4, 0, 0);
            System.arraycopy(bArr4, 0, bArr, i11, i12);
            c10679t.mo311e(0, i12, bArr4);
            m21751j();
            System.arraycopy(bArr2, 0, bArr, i13, this.f46232h);
            m21753m(false);
            return i12 + this.f46232h;
        }
        int i14 = this.f46232h;
        if (i12 < i14) {
            throw new C5265x("data too short");
        }
        if (bArr.length < (i11 + i12) - i14) {
            throw new C5231c0("Output buffer too short");
        }
        if (i12 > i14) {
            c10679t.mo311e(0, i12 - i14, bArr3);
            c12222u.mo11674q(this.f46233i, bArr4, 0, 0);
            System.arraycopy(bArr4, 0, bArr, i11, i12 - this.f46232h);
        }
        m21751j();
        byte[] bArr5 = this.f46233i;
        int i15 = i12 - this.f46232h;
        int i16 = 0;
        for (int i17 = 0; i17 < this.f46232h; i17++) {
            i16 |= bArr2[i17] ^ bArr5[i15 + i17];
        }
        if (i16 != 0) {
            throw new C5265x("mac check in EAX failed");
        }
        m21753m(false);
        return i12 - this.f46232h;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: d */
    public final int mo21739d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int iMo11674q;
        int i14;
        byte[] bArr3 = bArr;
        int i15 = i11;
        m21752l();
        if (bArr3.length < i15 + i12) {
            throw new C5258q("Input buffer too short");
        }
        if (bArr3 == bArr2 && AbstractC1064d.m2633U(i15, i12, i13, mo21740f(i12))) {
            bArr3 = new byte[i12];
            System.arraycopy(bArr2, i15, bArr3, 0, i12);
            i15 = 0;
        }
        int i16 = 0;
        for (int i17 = 0; i17 != i12; i17++) {
            byte b9 = bArr3[i15 + i17];
            int i18 = i13 + i16;
            C10679t c10679t = this.f46228d;
            C12222u c12222u = this.f46225a;
            int i19 = this.f46227c;
            byte[] bArr4 = this.f46233i;
            int i21 = this.f46234j;
            int i22 = i21 + 1;
            this.f46234j = i22;
            bArr4[i21] = b9;
            if (i22 != bArr4.length) {
                iMo11674q = 0;
            } else {
                if (bArr2.length < i18 + i19) {
                    throw new C5231c0("Output buffer is too short");
                }
                if (this.f46226b) {
                    i14 = 0;
                    iMo11674q = c12222u.mo11674q(bArr4, bArr2, 0, i18);
                    c10679t.mo311e(i18, i19, bArr2);
                } else {
                    i14 = 0;
                    c10679t.mo311e(0, i19, bArr4);
                    iMo11674q = c12222u.mo11674q(this.f46233i, bArr2, 0, i18);
                }
                this.f46234j = i14;
                if (!this.f46226b) {
                    byte[] bArr5 = this.f46233i;
                    System.arraycopy(bArr5, i19, bArr5, i14, this.f46232h);
                    this.f46234j = this.f46232h;
                }
            }
            i16 += iMo11674q;
        }
        return i16;
    }

    @Override // y00.InterfaceC12202a
    /* JADX INFO: renamed from: e */
    public final InterfaceC5232d mo21735e() {
        return this.f46225a.f24430a;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: f */
    public final int mo21740f(int i11) {
        int i12 = i11 + this.f46234j;
        if (!this.f46226b) {
            int i13 = this.f46232h;
            if (i12 < i13) {
                return 0;
            }
            i12 -= i13;
        }
        return i12 - (i12 % this.f46227c);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: g */
    public final int mo21741g(int i11) {
        int i12 = i11 + this.f46234j;
        boolean z9 = this.f46226b;
        int i13 = this.f46232h;
        if (z9) {
            return i12 + i13;
        }
        if (i12 < i13) {
            return 0;
        }
        return i12 - i13;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: h */
    public final void mo21742h(int i11, int i12, byte[] bArr) {
        if (this.f46235k) {
            throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
        }
        this.f46228d.mo311e(i11, i12, bArr);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: i */
    public final byte[] mo21743i() {
        int i11 = this.f46232h;
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f46231g, 0, bArr, 0, i11);
        return bArr;
    }

    /* JADX INFO: renamed from: j */
    public final void m21751j() {
        byte[] bArr = new byte[this.f46227c];
        int i11 = 0;
        this.f46228d.mo309c(0, bArr);
        while (true) {
            byte[] bArr2 = this.f46231g;
            if (i11 >= bArr2.length) {
                return;
            }
            bArr2[i11] = (byte) ((this.f46229e[i11] ^ this.f46230f[i11]) ^ bArr[i11]);
            i11++;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m21752l() {
        C10679t c10679t = this.f46228d;
        if (this.f46235k) {
            return;
        }
        this.f46235k = true;
        c10679t.mo309c(0, this.f46230f);
        int i11 = this.f46227c;
        byte[] bArr = new byte[i11];
        bArr[i11 - 1] = 2;
        c10679t.mo311e(0, i11, bArr);
    }

    /* JADX INFO: renamed from: m */
    public final void m21753m(boolean z9) {
        this.f46225a.reset();
        C10679t c10679t = this.f46228d;
        c10679t.reset();
        this.f46234j = 0;
        Arrays.fill(this.f46233i, (byte) 0);
        if (z9) {
            Arrays.fill(this.f46231g, (byte) 0);
        }
        int i11 = this.f46227c;
        byte[] bArr = new byte[i11];
        bArr[i11 - 1] = 1;
        c10679t.mo311e(0, i11, bArr);
        this.f46235k = false;
        byte[] bArr2 = this.f46236l;
        if (bArr2 != null) {
            mo21742h(0, bArr2.length, bArr2);
        }
    }
}
