package l00;

import b50.AbstractC1064d;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import h00.InterfaceC5242i;
import h00.InterfaceC5264w;
import java.util.Arrays;

/* JADX INFO: renamed from: l00.n */
/* JADX INFO: loaded from: classes2.dex */
public class C6500n implements InterfaceC5264w {

    /* JADX INFO: renamed from: L */
    public static final long[] f28469L = {1, 32898, -9223372036854742902L, -9223372034707259392L, 32907, 2147483649L, -9223372034707259263L, -9223372036854743031L, 138, 136, 2147516425L, 2147483658L, 2147516555L, -9223372036854775669L, -9223372036854742903L, -9223372036854743037L, -9223372036854743038L, -9223372036854775680L, 32778, -9223372034707292150L, -9223372034707259263L, -9223372036854742912L, 2147483649L, -9223372034707259384L};

    /* JADX INFO: renamed from: H */
    public int f28470H;

    /* JADX INFO: renamed from: a */
    public final EnumC5244j f28471a;

    /* JADX INFO: renamed from: b */
    public final long[] f28472b;

    /* JADX INFO: renamed from: c */
    public final byte[] f28473c;

    /* JADX INFO: renamed from: d */
    public int f28474d;

    /* JADX INFO: renamed from: e */
    public int f28475e;

    /* JADX INFO: renamed from: f */
    public int f28476f;

    /* JADX INFO: renamed from: s */
    public boolean f28477s;

    public C6500n(int i11) {
        this(i11, EnumC5244j.ANY);
    }

    /* JADX INFO: renamed from: a */
    public final void m14446a(int i11, byte[] bArr) {
        int i12 = this.f28474d >>> 6;
        for (int i13 = 0; i13 < i12; i13++) {
            long[] jArr = this.f28472b;
            jArr[i13] = jArr[i13] ^ AbstractC1064d.m2625M(i11, bArr);
            i11 += 8;
        }
        m14447j();
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public String mo11224b() {
        return "Keccak-" + this.f28476f;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public int mo11225c(int i11, byte[] bArr) {
        m14452p(this.f28476f, i11, bArr);
        reset();
        return mo11228i();
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28475e;
        if (i11 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f28477s) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        byte[] bArr = this.f28473c;
        bArr[i11 >>> 3] = b9;
        int i12 = i11 + 8;
        this.f28475e = i12;
        if (i12 == this.f28474d) {
            m14446a(0, bArr);
            this.f28475e = 0;
        }
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        m14448k(i11, i12, bArr);
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return this.f28474d / 8;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public int mo11228i() {
        return this.f28476f / 8;
    }

    /* JADX INFO: renamed from: j */
    public final void m14447j() {
        long[] jArr = this.f28472b;
        long j11 = jArr[0];
        long j12 = jArr[1];
        char c11 = 2;
        long j13 = jArr[2];
        char c12 = 3;
        long j14 = jArr[3];
        char c13 = 4;
        long j15 = jArr[4];
        long j16 = jArr[5];
        long j17 = jArr[6];
        long j18 = jArr[7];
        long j19 = jArr[8];
        long j21 = jArr[9];
        long j22 = jArr[10];
        long j23 = jArr[11];
        long j24 = jArr[12];
        long j25 = jArr[13];
        long j26 = jArr[14];
        long j27 = jArr[15];
        long j28 = jArr[16];
        long j29 = jArr[17];
        long j31 = jArr[18];
        long j32 = jArr[19];
        long j33 = jArr[20];
        long j34 = jArr[21];
        long j35 = jArr[22];
        long j36 = jArr[23];
        int i11 = 24;
        long j37 = jArr[24];
        int i12 = 0;
        while (i12 < i11) {
            long j38 = (((j11 ^ j16) ^ j22) ^ j27) ^ j33;
            long j39 = (((j12 ^ j17) ^ j23) ^ j28) ^ j34;
            long j41 = (((j13 ^ j18) ^ j24) ^ j29) ^ j35;
            long j42 = (((j14 ^ j19) ^ j25) ^ j31) ^ j36;
            long j43 = (((j15 ^ j21) ^ j26) ^ j32) ^ j37;
            long j44 = ((j39 << 1) | (j39 >>> (-1))) ^ j43;
            long j45 = ((j41 << 1) | (j41 >>> (-1))) ^ j38;
            long j46 = ((j42 << 1) | (j42 >>> (-1))) ^ j39;
            long j47 = ((j43 << 1) | (j43 >>> (-1))) ^ j41;
            long j48 = ((j38 << 1) | (j38 >>> (-1))) ^ j42;
            long j49 = j11 ^ j44;
            long j51 = j16 ^ j44;
            long j52 = j22 ^ j44;
            long j53 = j27 ^ j44;
            long j54 = j33 ^ j44;
            long j55 = j12 ^ j45;
            long j56 = j17 ^ j45;
            long j57 = j23 ^ j45;
            long j58 = j28 ^ j45;
            long j59 = j34 ^ j45;
            long j60 = j13 ^ j46;
            long j61 = j18 ^ j46;
            long j62 = j24 ^ j46;
            long j63 = j29 ^ j46;
            long j64 = j35 ^ j46;
            long j65 = j14 ^ j47;
            long j66 = j19 ^ j47;
            long j67 = j25 ^ j47;
            long j68 = j31 ^ j47;
            long j69 = j36 ^ j47;
            long j70 = j15 ^ j48;
            long j71 = j21 ^ j48;
            long j72 = j26 ^ j48;
            long j73 = j32 ^ j48;
            long j74 = j37 ^ j48;
            long j75 = (j55 << 1) | (j55 >>> 63);
            char c14 = c11;
            long j76 = (j56 << 44) | (j56 >>> 20);
            char c15 = c12;
            long j77 = (j71 << 20) | (j71 >>> 44);
            char c16 = c13;
            long j78 = (j64 << 61) | (j64 >>> c15);
            int i13 = i11;
            long j79 = (j72 << 39) | (j72 >>> 25);
            int i14 = i12;
            long j80 = (j54 << 18) | (j54 >>> 46);
            long[] jArr2 = jArr;
            long j81 = (j60 << 62) | (j60 >>> c14);
            long j82 = (j62 << 43) | (j62 >>> 21);
            long j83 = (j67 << 25) | (j67 >>> 39);
            long j84 = (j73 << 8) | (j73 >>> 56);
            long j85 = (j69 << 56) | (j69 >>> 8);
            long j86 = (j53 << 41) | (j53 >>> 23);
            long j87 = (j70 << 27) | (j70 >>> 37);
            long j88 = (j74 << 14) | (j74 >>> 50);
            long j89 = (j59 << c14) | (j59 >>> 62);
            long j90 = (j66 << 55) | (j66 >>> 9);
            long j91 = (j58 << 45) | (j58 >>> 19);
            long j92 = (j51 << 36) | (j51 >>> 28);
            long j93 = (j65 << 28) | (j65 >>> 36);
            long j94 = (j68 << 21) | (j68 >>> 43);
            long j95 = (j63 << 15) | (j63 >>> 49);
            long j96 = (j57 << 10) | (j57 >>> 54);
            long j97 = (j61 << 6) | (j61 >>> 58);
            long j98 = (j52 << c15) | (j52 >>> 61);
            long j99 = j49 ^ ((~j76) & j82);
            j12 = j76 ^ ((~j82) & j94);
            long j100 = j82 ^ ((~j94) & j88);
            long j101 = ((~j88) & j49) ^ j94;
            long j102 = j88 ^ (j76 & (~j49));
            long j103 = j93 ^ ((~j77) & j98);
            long j104 = ((~j98) & j91) ^ j77;
            long j105 = ((~j91) & j78) ^ j98;
            j19 = j91 ^ ((~j78) & j93);
            long j106 = ((~j93) & j77) ^ j78;
            j22 = j75 ^ ((~j97) & j83);
            long j107 = ((~j83) & j84) ^ j97;
            long j108 = ((~j84) & j80) ^ j83;
            long j109 = j84 ^ ((~j80) & j75);
            long j110 = ((~j75) & j97) ^ j80;
            long j111 = j87 ^ ((~j92) & j96);
            long j112 = ((~j96) & j95) ^ j92;
            long j113 = j96 ^ ((~j95) & j85);
            j31 = j95 ^ ((~j85) & j87);
            long j114 = j85 ^ ((~j87) & j92);
            long j115 = j81 ^ ((~j90) & j79);
            long j116 = j90 ^ ((~j79) & j86);
            long j117 = j79 ^ ((~j86) & j89);
            j36 = j86 ^ ((~j89) & j81);
            long j118 = j89 ^ ((~j81) & j90);
            j11 = j99 ^ f28469L[i14];
            i12 = i14 + 1;
            j17 = j104;
            j24 = j108;
            j26 = j110;
            j25 = j109;
            j18 = j105;
            c13 = c16;
            j14 = j101;
            j33 = j115;
            j32 = j114;
            c12 = c15;
            j28 = j112;
            j23 = j107;
            j34 = j116;
            j35 = j117;
            j21 = j106;
            j29 = j113;
            j27 = j111;
            j15 = j102;
            j16 = j103;
            j13 = j100;
            c11 = c14;
            j37 = j118;
            jArr = jArr2;
            i11 = i13;
        }
        long[] jArr3 = jArr;
        jArr3[0] = j11;
        jArr3[1] = j12;
        jArr3[c11] = j13;
        jArr3[c12] = j14;
        jArr3[c13] = j15;
        jArr3[5] = j16;
        jArr3[6] = j17;
        jArr3[7] = j18;
        jArr3[8] = j19;
        jArr3[9] = j21;
        jArr3[10] = j22;
        jArr3[11] = j23;
        jArr3[12] = j24;
        jArr3[13] = j25;
        jArr3[14] = j26;
        jArr3[15] = j27;
        jArr3[16] = j28;
        jArr3[17] = j29;
        jArr3[18] = j31;
        jArr3[19] = j32;
        jArr3[20] = j33;
        jArr3[21] = j34;
        jArr3[22] = j35;
        jArr3[23] = j36;
        jArr3[i11] = j37;
    }

    /* JADX INFO: renamed from: k */
    public final void m14448k(int i11, int i12, byte[] bArr) {
        int i13;
        int i14;
        int i15 = this.f28475e;
        if (i15 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f28477s) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        int i16 = i15 >>> 3;
        int i17 = this.f28474d >>> 3;
        int i18 = i17 - i16;
        byte[] bArr2 = this.f28473c;
        if (i12 < i18) {
            System.arraycopy(bArr, i11, bArr2, i16, i12);
            i14 = this.f28475e + (i12 << 3);
        } else {
            if (i16 > 0) {
                System.arraycopy(bArr, i11, bArr2, i16, i18);
                m14446a(0, bArr2);
            } else {
                i18 = 0;
            }
            while (true) {
                i13 = i12 - i18;
                if (i13 < i17) {
                    break;
                }
                m14446a(i11 + i18, bArr);
                i18 += i17;
            }
            System.arraycopy(bArr, i11 + i18, bArr2, 0, i13);
            i14 = i13 << 3;
        }
        this.f28475e = i14;
    }

    /* JADX INFO: renamed from: l */
    public final void m14449l(int i11, int i12) {
        if (i12 < 1 || i12 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i13 = this.f28475e;
        if (i13 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f28477s) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        byte[] bArr = this.f28473c;
        bArr[i13 >>> 3] = (byte) (i11 & ((1 << i12) - 1));
        this.f28475e = i13 + i12;
    }

    /* JADX INFO: renamed from: m */
    public final void m14450m(C6500n c6500n) {
        if (this.f28471a != c6500n.f28471a) {
            throw new IllegalArgumentException("attempt to copy digest of different purpose");
        }
        long[] jArr = c6500n.f28472b;
        System.arraycopy(jArr, 0, this.f28472b, 0, jArr.length);
        byte[] bArr = c6500n.f28473c;
        System.arraycopy(bArr, 0, this.f28473c, 0, bArr.length);
        this.f28474d = c6500n.f28474d;
        this.f28475e = c6500n.f28475e;
        this.f28476f = c6500n.f28476f;
        this.f28477s = c6500n.f28477s;
        this.f28470H = c6500n.f28470H;
        mo14426n();
        AbstractC5254o.m12721a();
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC5242i mo14426n() {
        return AbstractC6503o0.m14460a(this);
    }

    /* JADX INFO: renamed from: o */
    public final void m14451o(int i11) {
        if (i11 != 128 && i11 != 224 && i11 != 256 && i11 != 288 && i11 != 384 && i11 != 512) {
            throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
        }
        int i12 = 1600 - (i11 << 1);
        if (i12 <= 0 || i12 >= 1600 || i12 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.f28474d = i12;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f28472b;
            if (i13 >= jArr.length) {
                Arrays.fill(this.f28473c, (byte) 0);
                this.f28475e = 0;
                this.f28470H = 0;
                this.f28477s = false;
                this.f28476f = (1600 - i12) / 2;
                return;
            }
            jArr[i13] = 0;
            i13++;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m14452p(long j11, int i11, byte[] bArr) {
        long[] jArr;
        boolean z9 = this.f28477s;
        int i12 = 0;
        long[] jArr2 = this.f28472b;
        byte[] bArr2 = this.f28473c;
        if (!z9) {
            int i13 = this.f28475e;
            int i14 = i13 >>> 3;
            bArr2[i14] = (byte) (bArr2[i14] | ((byte) (1 << (i13 & 7))));
            int i15 = i13 + 1;
            this.f28475e = i15;
            if (i15 == this.f28474d) {
                m14446a(0, bArr2);
            } else {
                int i16 = i15 >>> 6;
                int i17 = i15 & 63;
                int i18 = 0;
                for (int i19 = 0; i19 < i16; i19++) {
                    jArr2[i19] = jArr2[i19] ^ AbstractC1064d.m2625M(i18, bArr2);
                    i18 += 8;
                }
                if (i17 > 0) {
                    jArr2[i16] = (AbstractC1064d.m2625M(i18, bArr2) & ((1 << i17) - 1)) ^ jArr2[i16];
                }
            }
            int i21 = (this.f28474d - 1) >>> 6;
            jArr2[i21] = jArr2[i21] ^ Long.MIN_VALUE;
            this.f28475e = 0;
            this.f28477s = true;
        }
        long j12 = 0;
        if (j11 % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j12 < j11) {
            if (this.f28475e == 0) {
                m14447j();
                this.f28470H = i12;
                this.f28475e = this.f28474d;
            }
            int iMin = (int) Math.min(this.f28475e, j11 - j12);
            int i22 = (this.f28474d - this.f28475e) / 8;
            int i23 = iMin / 8;
            int i24 = i22 + i23;
            int i25 = this.f28470H;
            if (i25 < i24) {
                int i26 = i25 >>> 3;
                int i27 = (i24 + 7) >>> 3;
                int i28 = i27 - i26;
                int i29 = i12;
                while (i29 < i28) {
                    long[] jArr3 = jArr2;
                    AbstractC1064d.m2631S(jArr3[i26 + i29], i25, bArr2);
                    i25 += 8;
                    i29++;
                    jArr2 = jArr3;
                }
                jArr = jArr2;
                this.f28470H = i27 << 3;
            } else {
                jArr = jArr2;
            }
            System.arraycopy(bArr2, i22, bArr, i11 + ((int) (j12 / 8)), i23);
            this.f28475e -= iMin;
            j12 += (long) iMin;
            jArr2 = jArr;
            i12 = 0;
        }
    }

    @Override // h00.InterfaceC5263v
    public void reset() {
        m14451o(this.f28476f);
    }

    public C6500n(int i11, EnumC5244j enumC5244j) {
        this.f28472b = new long[25];
        this.f28473c = new byte[192];
        this.f28471a = enumC5244j;
        m14451o(i11);
        mo14426n();
        AbstractC5254o.m12721a();
    }

    public C6500n(C6500n c6500n) {
        long[] jArr = new long[25];
        this.f28472b = jArr;
        byte[] bArr = new byte[192];
        this.f28473c = bArr;
        this.f28471a = c6500n.f28471a;
        long[] jArr2 = c6500n.f28472b;
        System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
        byte[] bArr2 = c6500n.f28473c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        this.f28474d = c6500n.f28474d;
        this.f28475e = c6500n.f28475e;
        this.f28476f = c6500n.f28476f;
        this.f28477s = c6500n.f28477s;
        this.f28470H = c6500n.f28470H;
        mo14426n();
        AbstractC5254o.m12721a();
    }
}
