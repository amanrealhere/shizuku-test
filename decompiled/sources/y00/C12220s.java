package y00;

import a10.C0009b;
import a10.InterfaceC0008a;
import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import g10.C5019d;
import h00.C5231c0;
import h00.C5234e;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.IOException;
import java.util.Arrays;
import p115e8.C4208e;
import p403qr.C8642l;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y00.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C12220s implements InterfaceC12202a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5232d f46343a;

    /* JADX INFO: renamed from: b */
    public final C5234e f46344b;

    /* JADX INFO: renamed from: d */
    public boolean f46346d;

    /* JADX INFO: renamed from: e */
    public byte[] f46347e;

    /* JADX INFO: renamed from: f */
    public byte[] f46348f;

    /* JADX INFO: renamed from: g */
    public final byte[] f46349g;

    /* JADX INFO: renamed from: h */
    public byte[] f46350h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC0008a f46351i;

    /* JADX INFO: renamed from: j */
    public final long[] f46352j;

    /* JADX INFO: renamed from: k */
    public final int f46353k;

    /* JADX INFO: renamed from: l */
    public final C5019d f46354l = new C5019d((byte) 0, 7);

    /* JADX INFO: renamed from: m */
    public final C5019d f46355m = new C5019d((byte) 0, 7);

    /* JADX INFO: renamed from: c */
    public int f46345c = -1;

    public C12220s(InterfaceC5232d interfaceC5232d) {
        InterfaceC0008a c0009b;
        this.f46343a = interfaceC5232d;
        this.f46344b = new C5234e(new C12219r(interfaceC5232d));
        int iMo11673p = interfaceC5232d.mo11673p();
        this.f46353k = iMo11673p;
        this.f46347e = new byte[iMo11673p];
        this.f46349g = new byte[iMo11673p];
        if (iMo11673p == 16) {
            c0009b = new C0009b(0, false);
        } else if (iMo11673p == 32) {
            c0009b = new C8642l((char) 0, 1);
        } else {
            if (iMo11673p != 64) {
                throw new IllegalArgumentException("Only 128, 256, and 512 -bit block sizes supported");
            }
            c0009b = new C4208e(1, false);
        }
        this.f46351i = c0009b;
        this.f46352j = new long[iMo11673p >>> 3];
        this.f46348f = null;
    }

    /* JADX INFO: renamed from: l */
    public static void m21776l(int i11, byte[] bArr, long[] jArr) {
        for (int i12 = 0; i12 < jArr.length; i12++) {
            jArr[i12] = jArr[i12] ^ AbstractC1064d.m2625M(i11, bArr);
            i11 += 8;
        }
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: a */
    public final void mo21736a(boolean z9, InterfaceC5238g interfaceC5238g) {
        C1388t0 c1388t0;
        byte[] bArrM2647h;
        this.f46346d = z9;
        boolean z11 = interfaceC5238g instanceof C1330a;
        C5019d c5019d = this.f46354l;
        int i11 = this.f46353k;
        if (z11) {
            C1330a c1330a = (C1330a) interfaceC5238g;
            int i12 = c1330a.f5467d;
            if (i12 < 64 || i12 > (i11 << 3) || (i12 & 7) != 0) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "Invalid value for MAC size: "));
            }
            bArrM2647h = AbstractC1064d.m2647h(c1330a.f5465b);
            this.f46347e = AbstractC1064d.m2647h(c1330a.f5464a);
            c5019d.reset();
            this.f46345c = i12 / 8;
            c1388t0 = c1330a.f5466c;
            byte[] bArr = this.f46347e;
            if (bArr != null) {
                mo21742h(0, bArr.length, bArr);
            }
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException("invalid parameters passed to KGCM");
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            byte[] bArr2 = c1344e1.f5515a;
            this.f46347e = null;
            c5019d.reset();
            this.f46345c = i11;
            InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
            if (interfaceC5238g2 == null) {
                c1388t0 = null;
            } else {
                if (!(interfaceC5238g2 instanceof C1388t0)) {
                    throw new IllegalArgumentException("invalid parameters passed to KGCM");
                }
                c1388t0 = (C1388t0) interfaceC5238g2;
            }
            bArrM2647h = bArr2;
        }
        if (bArrM2647h.length < i11) {
            byte[] bArr3 = new byte[i11];
            System.arraycopy(bArrM2647h, 0, bArr3, i11 - bArrM2647h.length, bArrM2647h.length);
            bArrM2647h = bArr3;
        }
        byte[] bArr4 = this.f46349g;
        if (z9 && bArr4 != null && Arrays.equals(bArr4, bArrM2647h)) {
            if (c1388t0 == null) {
                throw new IllegalArgumentException("cannot reuse nonce for KGCM encryption");
            }
            byte[] bArr5 = this.f46350h;
            if (bArr5 != null && AbstractC1064d.m2657r(bArr5, c1388t0.f5653a)) {
                throw new IllegalArgumentException("cannot reuse nonce for KGCM encryption");
            }
        }
        System.arraycopy(bArrM2647h, 0, bArr4, 0, i11);
        if (c1388t0 != null) {
            this.f46350h = c1388t0.f5653a;
        }
        this.f46348f = new byte[i11];
        this.f46344b.mo2530f(true, new C1344e1(c1388t0, bArr4));
        this.f46343a.mo11668a(true, c1388t0);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: b */
    public final String mo21737b() {
        return this.f46343a.mo11669b() + "/KGCM";
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: c */
    public final int mo21738c(int i11, byte[] bArr) throws C5265x {
        int i12;
        long[] jArr;
        C5019d c5019d = this.f46355m;
        int size = c5019d.size();
        if (!this.f46346d && size < this.f46345c) {
            throw new C5265x("data too short");
        }
        int i13 = this.f46353k;
        byte[] bArr2 = new byte[i13];
        this.f46343a.mo11674q(bArr2, bArr2, 0, 0);
        long[] jArr2 = new long[i13 >>> 3];
        AbstractC1064d.m2626N(0, bArr2, jArr2);
        InterfaceC0008a interfaceC0008a = this.f46351i;
        interfaceC0008a.mo15u(jArr2);
        Arrays.fill(bArr2, (byte) 0);
        Arrays.fill(jArr2, 0L);
        C5019d c5019d2 = this.f46354l;
        int size2 = c5019d2.size();
        if (size2 > 0) {
            byte[] bArrM12445j = c5019d2.m12445j();
            int i14 = 0;
            while (true) {
                i12 = size2 - i14;
                jArr = this.f46352j;
                if (i12 < i13) {
                    break;
                }
                m21776l(i14, bArrM12445j, jArr);
                interfaceC0008a.mo14g(jArr);
                i14 += i13;
            }
            if (i14 < size2) {
                byte[] bArr3 = new byte[i13];
                System.arraycopy(bArrM12445j, i14, bArr3, 0, i12);
                m21776l(0, bArr3, jArr);
                interfaceC0008a.mo14g(jArr);
            }
        }
        boolean z9 = this.f46346d;
        C5234e c5234e = this.f46344b;
        if (z9) {
            if ((bArr.length - i11) - this.f46345c < size) {
                throw new C5231c0("Output buffer too short");
            }
            int iMo2531h = c5234e.mo2531h(c5019d.m12445j(), 0, size, bArr, i11);
            int iMo2527a = c5234e.mo2527a(i11 + iMo2531h, bArr) + iMo2531h;
            m21777j(bArr, i11, size, size2);
            byte[] bArr4 = this.f46348f;
            if (bArr4 == null) {
                throw new IllegalStateException("mac is not calculated");
            }
            System.arraycopy(bArr4, 0, bArr, i11 + iMo2527a, this.f46345c);
            m21778k();
            return iMo2527a + this.f46345c;
        }
        int i15 = size - this.f46345c;
        if (bArr.length - i11 < i15) {
            throw new C5231c0("Output buffer too short");
        }
        m21777j(c5019d.m12445j(), 0, i15, size2);
        if (this.f46348f == null) {
            throw new IllegalStateException("mac is not calculated");
        }
        byte[] bArr5 = new byte[this.f46345c];
        byte[] bArrM12445j2 = c5019d.m12445j();
        int i16 = this.f46345c;
        System.arraycopy(bArrM12445j2, size - i16, bArr5, 0, i16);
        int i17 = this.f46345c;
        byte[] bArr6 = new byte[i17];
        System.arraycopy(this.f46348f, 0, bArr6, 0, i17);
        if (!AbstractC1064d.m2657r(bArr5, bArr6)) {
            throw new C5265x("mac verification failed");
        }
        int iMo2531h2 = c5234e.mo2531h(c5019d.m12445j(), 0, i15, bArr, i11);
        int iMo2527a2 = c5234e.mo2527a(i11 + iMo2531h2, bArr) + iMo2531h2;
        m21778k();
        return iMo2527a2;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: d */
    public final int mo21739d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        if (bArr.length < i11 + i12) {
            throw new C5258q("input buffer too short");
        }
        this.f46355m.write(bArr, i11, i12);
        return 0;
    }

    @Override // y00.InterfaceC12202a
    /* JADX INFO: renamed from: e */
    public final InterfaceC5232d mo21735e() {
        return this.f46343a;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: f */
    public final int mo21740f(int i11) {
        return 0;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: g */
    public final int mo21741g(int i11) {
        int size = this.f46355m.size() + i11;
        boolean z9 = this.f46346d;
        int i12 = this.f46345c;
        if (z9) {
            return size + i12;
        }
        if (size < i12) {
            return 0;
        }
        return size - i12;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: h */
    public final void mo21742h(int i11, int i12, byte[] bArr) {
        this.f46354l.write(bArr, i11, i12);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: i */
    public final byte[] mo21743i() {
        int i11 = this.f46345c;
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f46348f, 0, bArr, 0, i11);
        return bArr;
    }

    /* JADX INFO: renamed from: j */
    public final void m21777j(byte[] bArr, int i11, int i12, int i13) {
        int i14;
        InterfaceC0008a interfaceC0008a;
        int i15;
        long[] jArr;
        int i16 = i11 + i12;
        while (true) {
            i14 = i16 - i11;
            interfaceC0008a = this.f46351i;
            i15 = this.f46353k;
            jArr = this.f46352j;
            if (i14 < i15) {
                break;
            }
            m21776l(i11, bArr, jArr);
            interfaceC0008a.mo14g(jArr);
            i11 += i15;
        }
        if (i11 < i16) {
            byte[] bArr2 = new byte[i15];
            System.arraycopy(bArr, i11, bArr2, 0, i14);
            m21776l(0, bArr2, jArr);
            interfaceC0008a.mo14g(jArr);
        }
        long j11 = (((long) i13) & SeslTokenColorPrimitives.basic_token_gray_white) << 3;
        long j12 = (SeslTokenColorPrimitives.basic_token_gray_white & ((long) i12)) << 3;
        jArr[0] = j11 ^ jArr[0];
        int i17 = i15 >>> 4;
        jArr[i17] = jArr[i17] ^ j12;
        byte[] bArr3 = new byte[jArr.length * 8];
        AbstractC1064d.m2630R(0, bArr3, jArr);
        this.f46348f = bArr3;
        this.f46343a.mo11674q(bArr3, bArr3, 0, 0);
    }

    /* JADX INFO: renamed from: k */
    public final void m21778k() {
        Arrays.fill(this.f46352j, 0L);
        this.f46343a.reset();
        this.f46355m.reset();
        this.f46354l.reset();
        byte[] bArr = this.f46347e;
        if (bArr != null) {
            mo21742h(0, bArr.length, bArr);
        }
    }
}
