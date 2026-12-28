package y00;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import g10.C5019d;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.IOException;
import java.util.Arrays;
import t00.C9699a;

/* JADX INFO: renamed from: y00.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C12216o implements InterfaceC12202a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5232d f46300a;

    /* JADX INFO: renamed from: b */
    public final C9699a f46301b;

    /* JADX INFO: renamed from: c */
    public final byte[] f46302c;

    /* JADX INFO: renamed from: d */
    public final byte[] f46303d;

    /* JADX INFO: renamed from: e */
    public final C12215n f46304e;

    /* JADX INFO: renamed from: f */
    public final C12215n f46305f;

    /* JADX INFO: renamed from: g */
    public C5019d f46306g;

    /* JADX INFO: renamed from: h */
    public C5019d f46307h;

    /* JADX INFO: renamed from: i */
    public boolean f46308i;

    /* JADX INFO: renamed from: j */
    public byte[] f46309j;

    /* JADX INFO: renamed from: k */
    public byte[] f46310k;

    /* JADX INFO: renamed from: l */
    public int f46311l;

    /* JADX INFO: renamed from: m */
    public final byte[] f46312m;

    public C12216o(InterfaceC5232d interfaceC5232d) {
        C9699a c9699a = new C9699a((char) 0, 24);
        this.f46302c = new byte[16];
        this.f46303d = new byte[16];
        this.f46312m = new byte[16];
        if (interfaceC5232d.mo11673p() != 16) {
            throw new IllegalArgumentException("Cipher required with a block size of 16.");
        }
        this.f46300a = interfaceC5232d;
        this.f46301b = c9699a;
        this.f46304e = new C12215n(this);
        this.f46305f = new C12215n(this);
    }

    /* JADX INFO: renamed from: k */
    public static void m21764k(byte[] bArr, int i11, int i12, boolean z9) {
        int length = bArr == null ? 0 : bArr.length;
        int i13 = i11 + i12;
        if (i12 < 0 || i11 < 0 || i13 < 0 || i13 > length) {
            if (!z9) {
                throw new C5258q("Input buffer too short.");
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m21765m(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = 0;
        int i14 = 15;
        while (i13 < i12) {
            bArr2[i14] = bArr[i11 + i13];
            i13++;
            i14--;
        }
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: a */
    public final void mo21736a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArrM2647h;
        C1388t0 c1388t0;
        byte[] bArrM2647h2;
        if (interfaceC5238g instanceof C1330a) {
            C1330a c1330a = (C1330a) interfaceC5238g;
            bArrM2647h2 = AbstractC1064d.m2647h(c1330a.f5464a);
            bArrM2647h = AbstractC1064d.m2647h(c1330a.f5465b);
            c1388t0 = c1330a.f5466c;
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException("invalid parameters passed to GCM-SIV");
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            bArrM2647h = c1344e1.f5515a;
            c1388t0 = (C1388t0) c1344e1.f5516b;
            bArrM2647h2 = null;
        }
        if (bArrM2647h == null || bArrM2647h.length != 12) {
            throw new IllegalArgumentException("Invalid nonce");
        }
        if (c1388t0 != null) {
            byte[] bArr = c1388t0.f5653a;
            if (bArr.length == 16 || bArr.length == 32) {
                this.f46308i = z9;
                this.f46309j = bArrM2647h2;
                this.f46310k = bArrM2647h;
                byte[] bArr2 = new byte[16];
                byte[] bArr3 = new byte[16];
                byte[] bArr4 = new byte[16];
                int length = bArr.length;
                byte[] bArr5 = new byte[length];
                System.arraycopy(bArrM2647h, 0, bArr2, 4, 12);
                InterfaceC5232d interfaceC5232d = this.f46300a;
                interfaceC5232d.mo11668a(true, c1388t0);
                interfaceC5232d.mo11674q(bArr2, bArr3, 0, 0);
                System.arraycopy(bArr3, 0, bArr4, 0, 8);
                bArr2[0] = (byte) (bArr2[0] + 1);
                interfaceC5232d.mo11674q(bArr2, bArr3, 0, 0);
                System.arraycopy(bArr3, 0, bArr4, 8, 8);
                bArr2[0] = (byte) (bArr2[0] + 1);
                interfaceC5232d.mo11674q(bArr2, bArr3, 0, 0);
                System.arraycopy(bArr3, 0, bArr5, 0, 8);
                bArr2[0] = (byte) (bArr2[0] + 1);
                interfaceC5232d.mo11674q(bArr2, bArr3, 0, 0);
                System.arraycopy(bArr3, 0, bArr5, 8, 8);
                if (length == 32) {
                    bArr2[0] = (byte) (bArr2[0] + 1);
                    interfaceC5232d.mo11674q(bArr2, bArr3, 0, 0);
                    System.arraycopy(bArr3, 0, bArr5, 16, 8);
                    bArr2[0] = (byte) (bArr2[0] + 1);
                    interfaceC5232d.mo11674q(bArr2, bArr3, 0, 0);
                    System.arraycopy(bArr3, 0, bArr5, 24, 8);
                }
                interfaceC5232d.mo11668a(true, new C1388t0(0, length, bArr5));
                m21765m(bArr4, bArr3, 0, 16);
                int i11 = 0;
                for (int i12 = 0; i12 < 16; i12++) {
                    byte b9 = bArr3[i12];
                    bArr3[i12] = (byte) (i11 | ((b9 >> 1) & 127));
                    i11 = (b9 & 1) == 0 ? 0 : -128;
                }
                if (i11 != 0) {
                    bArr3[0] = (byte) (bArr3[0] ^ (-31));
                }
                this.f46301b.m18975C0(bArr3);
                this.f46311l |= 1;
                m21769o();
                return;
            }
        }
        throw new IllegalArgumentException("Invalid key");
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: b */
    public final String mo21737b() {
        return this.f46300a.mo11669b() + "-GCM-SIV";
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: c */
    public final int mo21738c(int i11, byte[] bArr) throws C5265x, IOException {
        m21767l(0);
        boolean z9 = true;
        m21764k(bArr, i11, mo21741g(0), true);
        boolean z11 = this.f46308i;
        byte[] bArr2 = this.f46312m;
        InterfaceC5232d interfaceC5232d = this.f46300a;
        int i12 = 16;
        if (z11) {
            byte[] bArrM21766j = m21766j();
            byte[] bArrM12445j = this.f46306g.m12445j();
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArrM21766j);
            bArrM2647h[15] = (byte) (bArrM2647h[15] | (-128));
            byte[] bArr3 = new byte[16];
            int size = this.f46306g.size();
            int i13 = 0;
            while (size > 0) {
                interfaceC5232d.mo11674q(bArrM2647h, bArr3, 0, 0);
                int iMin = Math.min(i12, size);
                boolean z12 = z9;
                int i14 = 0;
                while (i14 < iMin) {
                    bArr3[i14] = (byte) (bArr3[i14] ^ bArrM12445j[i14 + i13]);
                    i14++;
                    i12 = i12;
                }
                int i15 = i12;
                System.arraycopy(bArr3, 0, bArr, i11 + i13, iMin);
                size -= iMin;
                i13 += iMin;
                for (int i16 = 0; i16 < 4; i16++) {
                    byte b9 = (byte) (bArrM2647h[i16] + 1);
                    bArrM2647h[i16] = b9;
                    if (b9 != 0) {
                        break;
                    }
                }
                z9 = z12;
                i12 = i15;
            }
            int size2 = this.f46306g.size() + 16;
            System.arraycopy(bArrM21766j, 0, bArr, this.f46306g.size() + i11, i12);
            System.arraycopy(bArrM21766j, 0, bArr2, 0, bArr2.length);
            m21769o();
            return size2;
        }
        byte[] bArrM12445j2 = this.f46307h.m12445j();
        int size3 = this.f46307h.size();
        int i17 = size3 - 16;
        if (i17 < 0) {
            throw new C5265x("Data too short");
        }
        byte[] bArrM2659t = AbstractC1064d.m2659t(i17, size3, bArrM12445j2);
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArrM2659t);
        bArrM2647h2[15] = (byte) (bArrM2647h2[15] | (-128));
        int i18 = 16;
        byte[] bArr4 = new byte[16];
        int i19 = 0;
        while (i17 > 0) {
            interfaceC5232d.mo11674q(bArrM2647h2, bArr4, 0, 0);
            int iMin2 = Math.min(i18, i17);
            for (int i21 = 0; i21 < iMin2; i21++) {
                bArr4[i21] = (byte) (bArr4[i21] ^ bArrM12445j2[i21 + i19]);
            }
            this.f46306g.write(bArr4, 0, iMin2);
            this.f46305f.m21763a(0, iMin2, bArr4);
            i17 -= iMin2;
            i19 += iMin2;
            for (int i22 = 0; i22 < 4; i22++) {
                byte b11 = (byte) (bArrM2647h2[i22] + 1);
                bArrM2647h2[i22] = b11;
                if (b11 != 0) {
                    break;
                }
            }
            i18 = 16;
        }
        byte[] bArrM21766j2 = m21766j();
        if (!AbstractC1064d.m2657r(bArrM21766j2, bArrM2659t)) {
            m21769o();
            throw new C5265x("mac check failed");
        }
        System.arraycopy(bArrM21766j2, 0, bArr2, 0, bArr2.length);
        int size4 = this.f46306g.size();
        System.arraycopy(this.f46306g.m12445j(), 0, bArr, i11, size4);
        m21769o();
        return size4;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: d */
    public final int mo21739d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        m21767l(i12);
        m21764k(bArr, i11, i12, false);
        if (!this.f46308i) {
            this.f46307h.write(bArr, i11, i12);
            return 0;
        }
        this.f46306g.write(bArr, i11, i12);
        this.f46305f.m21763a(i11, i12, bArr);
        return 0;
    }

    @Override // y00.InterfaceC12202a
    /* JADX INFO: renamed from: e */
    public final InterfaceC5232d mo21735e() {
        return this.f46300a;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: f */
    public final int mo21740f(int i11) {
        return 0;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: g */
    public final int mo21741g(int i11) {
        if (this.f46308i) {
            return this.f46306g.size() + i11 + 16;
        }
        int size = this.f46307h.size() + i11;
        if (size > 16) {
            return size - 16;
        }
        return 0;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: h */
    public final void mo21742h(int i11, int i12, byte[] bArr) {
        int i13 = this.f46311l;
        if ((i13 & 1) == 0) {
            throw new IllegalStateException("Cipher is not initialised");
        }
        if ((i13 & 2) != 0) {
            throw new IllegalStateException("AEAD data cannot be processed after ordinary data");
        }
        C12215n c12215n = this.f46304e;
        if (Long.compareUnsigned(c12215n.f46298c, 2147483623 - i12) > 0) {
            throw new IllegalStateException("AEAD byte count exceeded");
        }
        m21764k(bArr, i11, i12, false);
        c12215n.m21763a(i11, i12, bArr);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: i */
    public final byte[] mo21743i() {
        return AbstractC1064d.m2647h(this.f46312m);
    }

    /* JADX INFO: renamed from: j */
    public final byte[] m21766j() {
        C12215n c12215n = this.f46305f;
        C12216o c12216o = c12215n.f46299d;
        byte[] bArr = c12216o.f46303d;
        if (c12215n.f46297b > 0) {
            Arrays.fill(bArr, (byte) 0);
            m21765m(c12215n.f46296a, bArr, 0, c12215n.f46297b);
            c12216o.m21768n(bArr);
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        AbstractC1064d.m2629Q(c12215n.f46298c * 8, 0, bArr3);
        AbstractC1064d.m2629Q(this.f46304e.f46298c * 8, 8, bArr3);
        m21768n(bArr3);
        m21765m(this.f46302c, bArr2, 0, 16);
        byte[] bArr4 = new byte[16];
        for (int i11 = 0; i11 < 12; i11++) {
            bArr2[i11] = (byte) (bArr2[i11] ^ this.f46310k[i11]);
        }
        bArr2[15] = (byte) (bArr2[15] & (-129));
        this.f46300a.mo11674q(bArr2, bArr4, 0, 0);
        return bArr4;
    }

    /* JADX INFO: renamed from: l */
    public final void m21767l(int i11) {
        long j11;
        int i12 = this.f46311l;
        if ((i12 & 1) == 0) {
            throw new IllegalStateException("Cipher is not initialised");
        }
        if ((i12 & 2) == 0) {
            C12215n c12215n = this.f46304e;
            C12216o c12216o = c12215n.f46299d;
            byte[] bArr = c12216o.f46303d;
            if (c12215n.f46297b > 0) {
                Arrays.fill(bArr, (byte) 0);
                m21765m(c12215n.f46296a, bArr, 0, c12215n.f46297b);
                c12216o.m21768n(bArr);
            }
            this.f46311l |= 2;
        }
        long size = this.f46306g.size();
        if (this.f46308i) {
            j11 = 2147483623;
        } else {
            size = this.f46307h.size();
            j11 = 2147483639;
        }
        if (Long.compareUnsigned(size, j11 - ((long) i11)) > 0) {
            throw new IllegalStateException("byte count exceeded");
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m21768n(byte[] bArr) {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f46302c;
            if (i11 >= 16) {
                this.f46301b.m18978F0(bArr2);
                return;
            } else {
                bArr2[i11] = (byte) (bArr2[i11] ^ bArr[i11]);
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m21769o() {
        C5019d c5019d;
        C5019d c5019d2 = this.f46306g;
        if (c5019d2 != null) {
            c5019d2.m12441a();
        }
        C12215n c12215n = this.f46304e;
        c12215n.f46297b = 0;
        c12215n.f46298c = 0L;
        C12215n c12215n2 = this.f46305f;
        c12215n2.f46297b = 0;
        c12215n2.f46298c = 0L;
        this.f46306g = new C5019d((byte) 0, 5);
        if (this.f46308i) {
            c5019d = null;
        } else {
            c5019d = new C5019d((byte) 0, 5);
        }
        this.f46307h = c5019d;
        this.f46311l &= -3;
        Arrays.fill(this.f46302c, (byte) 0);
        byte[] bArr = this.f46309j;
        if (bArr != null) {
            c12215n.m21763a(0, bArr.length, bArr);
        }
    }
}
