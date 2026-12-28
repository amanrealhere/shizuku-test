package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import c10.C1350g1;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import h00.InterfaceC5264w;
import java.lang.reflect.Array;
import o00.C7746p;

/* JADX INFO: renamed from: l00.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6484f implements InterfaceC5264w, InterfaceC1065e {

    /* JADX INFO: renamed from: l2 */
    public static final byte[] f28380l2 = {0, -1, 0, -1, 0, -1, 0, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 0, -1};

    /* JADX INFO: renamed from: H */
    public int f28381H;

    /* JADX INFO: renamed from: L */
    public long f28382L;

    /* JADX INFO: renamed from: M */
    public final C7746p f28383M;

    /* JADX INFO: renamed from: Q */
    public byte[] f28384Q;

    /* JADX INFO: renamed from: V1 */
    public final short[] f28385V1;

    /* JADX INFO: renamed from: X */
    public final byte[] f28386X;

    /* JADX INFO: renamed from: Y */
    public final byte[] f28387Y;

    /* JADX INFO: renamed from: Z */
    public final short[] f28388Z;

    /* JADX INFO: renamed from: a */
    public final EnumC5244j f28389a;

    /* JADX INFO: renamed from: b */
    public final byte[] f28390b;

    /* JADX INFO: renamed from: c */
    public final byte[] f28391c;

    /* JADX INFO: renamed from: d */
    public final byte[] f28392d;

    /* JADX INFO: renamed from: e */
    public final byte[] f28393e;

    /* JADX INFO: renamed from: f */
    public final byte[][] f28394f;

    /* JADX INFO: renamed from: h2 */
    public final byte[] f28395h2;

    /* JADX INFO: renamed from: i2 */
    public final byte[] f28396i2;

    /* JADX INFO: renamed from: j2 */
    public byte[] f28397j2;

    /* JADX INFO: renamed from: k2 */
    public final byte[] f28398k2;

    /* JADX INFO: renamed from: s */
    public final byte[] f28399s;

    public C6484f() {
        this(EnumC5244j.ANY);
    }

    /* JADX INFO: renamed from: a */
    public final void m14414a(byte[] bArr) {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f28387Y;
            if (i11 >= 8) {
                System.arraycopy(bArr, 8, bArr, 0, 24);
                System.arraycopy(bArr2, 0, bArr, 24, 8);
                return;
            } else {
                bArr2[i11] = (byte) (bArr[i11] ^ bArr[i11 + 8]);
                i11++;
            }
        }
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "GOST3411";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        long j11 = this.f28382L * 8;
        byte[] bArr2 = this.f28391c;
        AbstractC1064d.m2631S(j11, 0, bArr2);
        while (this.f28381H != 0) {
            mo11226d((byte) 0);
        }
        m14417l(bArr2);
        m14417l(this.f28393e);
        byte[] bArr3 = this.f28390b;
        System.arraycopy(bArr3, 0, bArr, i11, bArr3.length);
        reset();
        return 32;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6484f(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28381H;
        int i12 = i11 + 1;
        this.f28381H = i12;
        byte[] bArr = this.f28399s;
        bArr[i11] = b9;
        if (i12 == bArr.length) {
            m14418m(bArr);
            m14417l(bArr);
            this.f28381H = 0;
        }
        this.f28382L++;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        while (this.f28381H != 0 && i12 > 0) {
            mo11226d(bArr[i11]);
            i11++;
            i12--;
        }
        while (true) {
            byte[] bArr2 = this.f28399s;
            if (i12 < bArr2.length) {
                break;
            }
            System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
            m14418m(bArr2);
            m14417l(bArr2);
            i11 += bArr2.length;
            i12 -= bArr2.length;
            this.f28382L += (long) bArr2.length;
        }
        while (i12 > 0) {
            mo11226d(bArr[i11]);
            i11++;
            i12--;
        }
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6484f c6484f = (C6484f) interfaceC1065e;
        byte[] bArr = c6484f.f28384Q;
        this.f28384Q = bArr;
        this.f28383M.mo11668a(true, new C1350g1(null, bArr));
        reset();
        byte[] bArr2 = c6484f.f28390b;
        System.arraycopy(bArr2, 0, this.f28390b, 0, bArr2.length);
        byte[] bArr3 = c6484f.f28391c;
        System.arraycopy(bArr3, 0, this.f28391c, 0, bArr3.length);
        byte[] bArr4 = c6484f.f28392d;
        System.arraycopy(bArr4, 0, this.f28392d, 0, bArr4.length);
        byte[] bArr5 = c6484f.f28393e;
        System.arraycopy(bArr5, 0, this.f28393e, 0, bArr5.length);
        byte[][] bArr6 = c6484f.f28394f;
        byte[] bArr7 = bArr6[1];
        byte[][] bArr8 = this.f28394f;
        System.arraycopy(bArr7, 0, bArr8[1], 0, bArr7.length);
        byte[] bArr9 = bArr6[2];
        System.arraycopy(bArr9, 0, bArr8[2], 0, bArr9.length);
        byte[] bArr10 = bArr6[3];
        System.arraycopy(bArr10, 0, bArr8[3], 0, bArr10.length);
        byte[] bArr11 = c6484f.f28399s;
        System.arraycopy(bArr11, 0, this.f28399s, 0, bArr11.length);
        this.f28381H = c6484f.f28381H;
        this.f28382L = c6484f.f28382L;
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 32;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 32;
    }

    /* JADX INFO: renamed from: j */
    public final byte[] m14415j(byte[] bArr) {
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f28386X;
            if (i11 >= 8) {
                return bArr2;
            }
            int i12 = i11 * 4;
            bArr2[i12] = bArr[i11];
            bArr2[i12 + 1] = bArr[i11 + 8];
            bArr2[i12 + 2] = bArr[i11 + 16];
            bArr2[i12 + 3] = bArr[i11 + 24];
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14416k(byte[] bArr) {
        short[] sArr;
        int i11 = 0;
        while (true) {
            int length = bArr.length / 2;
            sArr = this.f28388Z;
            if (i11 >= length) {
                break;
            }
            int i12 = i11 * 2;
            sArr[i11] = (short) ((bArr[i12] & 255) | ((bArr[i12 + 1] << 8) & 65280));
            i11++;
        }
        short s5 = (short) (((((sArr[0] ^ sArr[1]) ^ sArr[2]) ^ sArr[3]) ^ sArr[12]) ^ sArr[15]);
        short[] sArr2 = this.f28385V1;
        sArr2[15] = s5;
        System.arraycopy(sArr, 1, sArr2, 0, 15);
        for (int i13 = 0; i13 < bArr.length / 2; i13++) {
            int i14 = i13 * 2;
            short s6 = sArr2[i13];
            bArr[i14 + 1] = (byte) (s6 >> 8);
            bArr[i14] = (byte) s6;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m14417l(byte[] bArr) {
        byte[] bArr2;
        byte[] bArr3 = this.f28392d;
        System.arraycopy(bArr, 0, bArr3, 0, 32);
        byte[] bArr4 = this.f28390b;
        byte[] bArr5 = this.f28396i2;
        System.arraycopy(bArr4, 0, bArr5, 0, 32);
        System.arraycopy(bArr3, 0, this.f28397j2, 0, 32);
        int i11 = 0;
        while (true) {
            bArr2 = this.f28398k2;
            if (i11 >= 32) {
                break;
            }
            bArr2[i11] = (byte) (bArr5[i11] ^ this.f28397j2[i11]);
            i11++;
        }
        C1388t0 c1388t0 = new C1388t0(m14415j(bArr2));
        C7746p c7746p = this.f28383M;
        c7746p.mo11668a(true, c1388t0);
        byte[] bArr6 = this.f28395h2;
        c7746p.mo11674q(bArr4, bArr6, 0, 0);
        for (int i12 = 1; i12 < 4; i12++) {
            m14414a(bArr5);
            for (int i13 = 0; i13 < 32; i13++) {
                bArr5[i13] = (byte) (bArr5[i13] ^ this.f28394f[i12][i13]);
            }
            byte[] bArr7 = this.f28397j2;
            m14414a(bArr7);
            m14414a(bArr7);
            this.f28397j2 = bArr7;
            for (int i14 = 0; i14 < 32; i14++) {
                bArr2[i14] = (byte) (bArr5[i14] ^ this.f28397j2[i14]);
            }
            int i15 = i12 * 8;
            c7746p.mo11668a(true, new C1388t0(m14415j(bArr2)));
            c7746p.mo11674q(bArr4, bArr6, i15, i15);
        }
        for (int i16 = 0; i16 < 12; i16++) {
            m14416k(bArr6);
        }
        for (int i17 = 0; i17 < 32; i17++) {
            bArr6[i17] = (byte) (bArr6[i17] ^ bArr3[i17]);
        }
        m14416k(bArr6);
        for (int i18 = 0; i18 < 32; i18++) {
            bArr6[i18] = (byte) (bArr4[i18] ^ bArr6[i18]);
        }
        for (int i19 = 0; i19 < 61; i19++) {
            m14416k(bArr6);
        }
        System.arraycopy(bArr6, 0, bArr4, 0, bArr4.length);
    }

    /* JADX INFO: renamed from: m */
    public final void m14418m(byte[] bArr) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = this.f28393e;
            if (i11 == bArr2.length) {
                return;
            }
            int i13 = (bArr2[i11] & 255) + (bArr[i11] & 255) + i12;
            bArr2[i11] = (byte) i13;
            i12 = i13 >>> 8;
            i11++;
        }
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        byte[][] bArr;
        this.f28382L = 0L;
        this.f28381H = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f28390b;
            if (i11 >= bArr2.length) {
                break;
            }
            bArr2[i11] = 0;
            i11++;
        }
        int i12 = 0;
        while (true) {
            byte[] bArr3 = this.f28391c;
            if (i12 >= bArr3.length) {
                break;
            }
            bArr3[i12] = 0;
            i12++;
        }
        int i13 = 0;
        while (true) {
            byte[] bArr4 = this.f28392d;
            if (i13 >= bArr4.length) {
                break;
            }
            bArr4[i13] = 0;
            i13++;
        }
        int i14 = 0;
        while (true) {
            bArr = this.f28394f;
            byte[] bArr5 = bArr[1];
            if (i14 >= bArr5.length) {
                break;
            }
            bArr5[i14] = 0;
            i14++;
        }
        int i15 = 0;
        while (true) {
            byte[] bArr6 = bArr[3];
            if (i15 >= bArr6.length) {
                break;
            }
            bArr6[i15] = 0;
            i15++;
        }
        int i16 = 0;
        while (true) {
            byte[] bArr7 = this.f28393e;
            if (i16 >= bArr7.length) {
                break;
            }
            bArr7[i16] = 0;
            i16++;
        }
        int i17 = 0;
        while (true) {
            byte[] bArr8 = this.f28399s;
            if (i17 >= bArr8.length) {
                System.arraycopy(f28380l2, 0, bArr[2], 0, 32);
                return;
            } else {
                bArr8[i17] = 0;
                i17++;
            }
        }
    }

    public C6484f(EnumC5244j enumC5244j) {
        this.f28390b = new byte[32];
        this.f28391c = new byte[32];
        this.f28392d = new byte[32];
        this.f28393e = new byte[32];
        this.f28394f = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.f28399s = new byte[32];
        C7746p c7746p = new C7746p();
        this.f28383M = c7746p;
        this.f28386X = new byte[32];
        this.f28387Y = new byte[8];
        this.f28388Z = new short[16];
        this.f28385V1 = new short[16];
        this.f28395h2 = new byte[32];
        this.f28396i2 = new byte[32];
        this.f28397j2 = new byte[32];
        this.f28398k2 = new byte[32];
        this.f28389a = enumC5244j;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        byte[] bArrM16384f = C7746p.m16384f("D-A");
        this.f28384Q = bArrM16384f;
        c7746p.mo11668a(true, new C1350g1(null, bArrM16384f));
        reset();
    }

    public C6484f(C6484f c6484f) {
        this.f28390b = new byte[32];
        this.f28391c = new byte[32];
        this.f28392d = new byte[32];
        this.f28393e = new byte[32];
        this.f28394f = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.f28399s = new byte[32];
        this.f28383M = new C7746p();
        this.f28386X = new byte[32];
        this.f28387Y = new byte[8];
        this.f28388Z = new short[16];
        this.f28385V1 = new short[16];
        this.f28395h2 = new byte[32];
        this.f28396i2 = new byte[32];
        this.f28397j2 = new byte[32];
        this.f28398k2 = new byte[32];
        this.f28389a = c6484f.f28389a;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        mo2666f(c6484f);
    }

    public C6484f(byte[] bArr) {
        EnumC5244j enumC5244j = EnumC5244j.ANY;
        this.f28390b = new byte[32];
        this.f28391c = new byte[32];
        this.f28392d = new byte[32];
        this.f28393e = new byte[32];
        this.f28394f = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 32);
        this.f28399s = new byte[32];
        C7746p c7746p = new C7746p();
        this.f28383M = c7746p;
        this.f28386X = new byte[32];
        this.f28387Y = new byte[8];
        this.f28388Z = new short[16];
        this.f28385V1 = new short[16];
        this.f28395h2 = new byte[32];
        this.f28396i2 = new byte[32];
        this.f28397j2 = new byte[32];
        this.f28398k2 = new byte[32];
        this.f28389a = enumC5244j;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
        this.f28384Q = bArrM2647h;
        c7746p.mo11668a(true, new C1350g1(null, bArrM2647h));
        reset();
    }
}
