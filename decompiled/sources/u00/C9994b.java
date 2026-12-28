package u00;

import b50.AbstractC1064d;
import c10.C1339d;
import p321nd.C7539a;
import p578y9.AbstractC12457j0;

/* JADX INFO: renamed from: u00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9994b {

    /* JADX INFO: renamed from: a */
    public final int f40875a;

    /* JADX INFO: renamed from: b */
    public final int f40876b;

    /* JADX INFO: renamed from: c */
    public final int f40877c;

    /* JADX INFO: renamed from: e */
    public final int f40879e;

    /* JADX INFO: renamed from: f */
    public final int f40880f;

    /* JADX INFO: renamed from: g */
    public final int f40881g;

    /* JADX INFO: renamed from: h */
    public final int f40882h;

    /* JADX INFO: renamed from: j */
    public final int[] f40884j;

    /* JADX INFO: renamed from: l */
    public final C9993a f40886l;

    /* JADX INFO: renamed from: m */
    public final boolean f40887m;

    /* JADX INFO: renamed from: n */
    public final boolean f40888n;

    /* JADX INFO: renamed from: o */
    public final boolean f40889o;

    /* JADX INFO: renamed from: p */
    public final boolean f40890p;

    /* JADX INFO: renamed from: d */
    public final int f40878d = 12800;

    /* JADX INFO: renamed from: i */
    public final int f40883i = 8191;

    /* JADX INFO: renamed from: k */
    public final C7539a f40885k = new C7539a(18);

    public C9994b(int i11, int i12, int[] iArr, boolean z9, boolean z11) {
        this.f40889o = z9;
        this.f40890p = z11;
        this.f40875a = i11;
        this.f40876b = i12;
        this.f40884j = iArr;
        this.f40877c = i12 * 2;
        int i13 = i12 * 13;
        this.f40879e = i13;
        int i14 = i11 - i13;
        this.f40880f = i14;
        this.f40881g = (i14 + 7) / 8;
        this.f40882h = (i13 + 7) / 8;
        this.f40886l = new C9993a(i11, i12);
        this.f40887m = i12 % 8 != 0;
        this.f40888n = 8192 > i11;
    }

    /* JADX INFO: renamed from: a */
    public static void m19268a(byte[] bArr, long j11, long j12, short[] sArr, int i11, long j13, long j14, int[] iArr) {
        long j15;
        int i12;
        int i13;
        int i14;
        char c11;
        long j16;
        long j17;
        long j18;
        long j19 = j14;
        long j21 = 1;
        long j22 = 7;
        char c12 = 3;
        if (j13 == 1) {
            int i15 = (int) (j11 >> 3);
            bArr[i15] = (byte) ((m19270e(i11, iArr) << ((int) (j11 & 7))) ^ bArr[i15]);
            return;
        }
        if (sArr != null) {
            long j23 = 0;
            while (j23 < j19) {
                int i16 = (int) j23;
                long j24 = j21;
                iArr[i16] = sArr[(int) (j23 ^ j24)] | ((sArr[i16] ^ 1) << 16);
                j23 += j24;
                j21 = j24;
            }
            j15 = j21;
        } else {
            j15 = 1;
            long j25 = 0;
            while (j25 < j19) {
                long j26 = i11;
                iArr[(int) j25] = ((m19270e((int) (j26 + j25), iArr) ^ 1) << 16) | m19270e((int) (j26 + (j25 ^ 1)), iArr);
                j25++;
                j22 = j22;
            }
        }
        long j27 = j22;
        int i17 = (int) j19;
        m19273h(0, i17, iArr);
        long j28 = 0;
        while (true) {
            i12 = 65535;
            if (j28 >= j19) {
                break;
            }
            int i18 = (int) j28;
            int i19 = 65535 & iArr[i18];
            if (j28 >= i19) {
                i18 = i19;
            }
            iArr[(int) (j19 + j28)] = i18 | (i19 << 16);
            j28 += j15;
        }
        for (long j29 = 0; j29 < j19; j29 += j15) {
            int i21 = (int) j29;
            iArr[i21] = (int) (((long) (iArr[i21] << 16)) | j29);
        }
        m19273h(0, i17, iArr);
        long j31 = 0;
        while (j31 < j19) {
            int i22 = (int) j31;
            iArr[i22] = (iArr[i22] << 16) + (iArr[(int) (j19 + j31)] >> 16);
            j31 += j15;
            c12 = c12;
        }
        char c13 = c12;
        m19273h(0, i17, iArr);
        if (j13 <= 10) {
            for (long j32 = 0; j32 < j19; j32 += j15) {
                int i23 = (int) (j19 + j32);
                iArr[i23] = ((iArr[(int) j32] & 65535) << 10) | (iArr[i23] & 1023);
            }
            long j33 = j15;
            while (j33 < j13 - j15) {
                long j34 = 0;
                while (j34 < j19) {
                    iArr[(int) j34] = (int) (((long) ((iArr[(int) (j19 + j34)] & (-1024)) << 6)) | j34);
                    j34 += j15;
                    j33 = j33;
                }
                long j35 = j33;
                m19273h(0, i17, iArr);
                for (long j36 = 0; j36 < j19; j36 += j15) {
                    int i24 = (int) j36;
                    iArr[i24] = (iArr[i24] << 20) | iArr[(int) (j19 + j36)];
                }
                m19273h(0, i17, iArr);
                for (long j37 = 0; j37 < j19; j37 += j15) {
                    int i25 = iArr[(int) j37];
                    int i26 = 1048575 & i25;
                    int i27 = (int) (j19 + j37);
                    int i28 = (i25 & 1047552) | (iArr[i27] & 1023);
                    if (i26 >= i28) {
                        i26 = i28;
                    }
                    iArr[i27] = i26;
                }
                j33 = j35 + j15;
            }
            for (long j38 = 0; j38 < j19; j38 += j15) {
                int i29 = (int) (j19 + j38);
                iArr[i29] = iArr[i29] & 1023;
            }
            i13 = 65535;
            i14 = -65536;
            c11 = c13;
            j16 = j15;
        } else {
            int i31 = -65536;
            for (long j39 = 0; j39 < j19; j39 += j15) {
                int i32 = (int) (j19 + j39);
                iArr[i32] = (iArr[(int) j39] << 16) | (iArr[i32] & 65535);
            }
            long j41 = j15;
            while (j41 < j13 - j15) {
                long j42 = 0;
                while (j42 < j19) {
                    int i33 = i31;
                    iArr[(int) j42] = (int) (((long) (iArr[(int) (j19 + j42)] & i33)) | j42);
                    j42 += j15;
                    i12 = i12;
                    i31 = i33;
                }
                int i34 = i12;
                int i35 = i31;
                m19273h(0, i17, iArr);
                long j43 = 0;
                while (j43 < j19) {
                    int i36 = (int) j43;
                    long j44 = j15;
                    iArr[i36] = (iArr[i36] << 16) | (iArr[(int) (j19 + j43)] & i34);
                    j43 += j44;
                    c13 = c13;
                    j15 = j44;
                }
                char c14 = c13;
                long j45 = j15;
                if (j41 < j13 - 2) {
                    for (long j46 = 0; j46 < j19; j46 += j45) {
                        int i37 = (int) (j19 + j46);
                        iArr[i37] = (iArr[(int) j46] & i35) | (iArr[i37] >> 16);
                    }
                    m19273h(i17, (int) (j19 * 2), iArr);
                    for (long j47 = 0; j47 < j19; j47 += j45) {
                        int i38 = (int) (j19 + j47);
                        iArr[i38] = (iArr[i38] << 16) | (iArr[(int) j47] & i34);
                    }
                }
                m19273h(0, i17, iArr);
                for (long j48 = 0; j48 < j19; j48 += j45) {
                    int i39 = (int) (j19 + j48);
                    int i41 = iArr[i39];
                    int i42 = (i41 & i35) | (iArr[(int) j48] & i34);
                    if (i42 < i41) {
                        iArr[i39] = i42;
                    }
                }
                j41 += j45;
                i12 = i34;
                c13 = c14;
                i31 = i35;
                j15 = j45;
            }
            i13 = i12;
            i14 = i31;
            c11 = c13;
            j16 = j15;
            for (long j49 = 0; j49 < j19; j49 += j16) {
                int i43 = (int) (j19 + j49);
                iArr[i43] = iArr[i43] & i13;
            }
        }
        long j51 = 0;
        if (sArr != null) {
            while (j51 < j19) {
                int i44 = (int) j51;
                iArr[i44] = (int) (((long) (sArr[i44] << 16)) + j51);
                j51 += j16;
            }
        } else {
            while (j51 < j19) {
                iArr[(int) j51] = (int) (((long) (m19270e((int) (((long) i11) + j51), iArr) << 16)) + j51);
                j51 += j16;
            }
        }
        m19273h(0, i17, iArr);
        long j52 = j11;
        int i45 = i13;
        long j53 = 0;
        while (true) {
            j17 = j19 / 2;
            if (j53 >= j17) {
                break;
            }
            long j54 = j53 * 2;
            long j55 = j19 + j54;
            int i46 = (int) j55;
            int i47 = i45;
            int i48 = iArr[i46] & 1;
            char c15 = c11;
            int i49 = (int) (((long) i48) + j54);
            long j56 = j52;
            int i51 = (int) (j56 >> c15);
            bArr[i51] = (byte) ((i48 << ((int) (j56 & j27))) ^ bArr[i51]);
            j52 = j56 + j12;
            iArr[i46] = (iArr[(int) j54] << 16) | i49;
            iArr[(int) (j55 + j16)] = (iArr[(int) (j54 + j16)] << 16) | (i49 ^ 1);
            j53 += j16;
            i45 = i47;
            j19 = j14;
            c11 = c15;
        }
        int i52 = i45;
        char c16 = c11;
        long j57 = j14 * 2;
        m19273h(i17, (int) j57, iArr);
        long j58 = j13 * 2;
        long j59 = ((j58 - 3) * j12 * j17) + j52;
        long j60 = 0;
        while (true) {
            j18 = j57;
            if (j60 >= j17) {
                break;
            }
            long j61 = j60 * 2;
            long j62 = j58;
            long j63 = j14 + j61;
            int i53 = iArr[(int) j63];
            int i54 = i53 & 1;
            int i55 = (int) (((long) i54) + j61);
            int i56 = i55 ^ 1;
            int i57 = (int) (j59 >> c16);
            bArr[i57] = (byte) (bArr[i57] ^ (i54 << ((int) (j59 & j27))));
            j59 += j12;
            iArr[(int) j61] = (i53 & i52) | (i55 << 16);
            iArr[(int) (j61 + j16)] = (i56 << 16) | (iArr[(int) (j63 + j16)] & i52);
            j60 += j16;
            j57 = j18;
            j58 = j62;
        }
        m19273h(0, i17, iArr);
        long j64 = j59 - (((j58 - 2) * j12) * j17);
        short[] sArr2 = new short[i17 * 4];
        for (long j65 = 0; j65 < j18; j65 += j16) {
            long j66 = j65 * 2;
            int i58 = iArr[(int) j65];
            sArr2[(int) j66] = (short) i58;
            sArr2[(int) (j66 + j16)] = (short) ((i58 & i14) >> 16);
        }
        for (long j67 = 0; j67 < j17; j67 += j16) {
            long j68 = j67 * 2;
            sArr2[(int) j67] = (short) ((iArr[(int) j68] & i52) >>> 1);
            sArr2[(int) (j67 + j17)] = (short) ((iArr[(int) (j68 + j16)] & i52) >>> 1);
        }
        for (long j69 = 0; j69 < j17; j69 += j16) {
            long j70 = j69 * 2;
            iArr[(int) ((j14 / 4) + j14 + j69)] = sArr2[(int) j70] | (sArr2[(int) (j70 + j16)] << 16);
        }
        long j71 = j12 * 2;
        long j72 = (j14 / 4) + j14;
        long j73 = j13 - j16;
        m19268a(bArr, j64, j71, null, ((int) j72) * 2, j73, j17, iArr);
        m19268a(bArr, j64 + j12, j71, null, (int) ((j72 * 2) + j17), j73, j17, iArr);
    }

    /* JADX INFO: renamed from: c */
    public static C9994b m19269c(C1339d c1339d) {
        c1339d.getClass();
        return new C9994b(c1339d.f5505b, c1339d.f5506c, AbstractC1064d.m2648i(c1339d.f5507d), c1339d.f5508e, c1339d.f5509f);
    }

    /* JADX INFO: renamed from: e */
    public static short m19270e(int i11, int[] iArr) {
        int i12 = i11 / 2;
        return (short) (i11 % 2 == 0 ? iArr[i12] : (iArr[i12] & (-65536)) >> 16);
    }

    /* JADX INFO: renamed from: f */
    public static void m19271f(short[] sArr, byte[] bArr, int i11, int i12, int i13) {
        int i14 = 1 << i12;
        int i15 = 0;
        for (int i16 = 0; i16 < i13; i16 += i14 * 2) {
            for (int i17 = 0; i17 < i14; i17++) {
                int i18 = i16 + i17;
                short s5 = sArr[i18];
                int i19 = i18 + i14;
                int i21 = (sArr[i19] ^ s5) & (-((bArr[(i15 >> 3) + i11] >> (i15 & 7)) & 1));
                sArr[i18] = (short) (s5 ^ i21);
                sArr[i19] = (short) (sArr[i19] ^ i21);
                i15++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m19272g(int i11, byte[] bArr, long[] jArr) {
        int i12 = i11 & (-8);
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            jArr[i15] = AbstractC1064d.m2625M(i14, bArr);
            i14 += 8;
            i15++;
        }
        if (i14 < i11) {
            long j11 = 0;
            while (i14 < i11) {
                j11 |= (((long) bArr[i14]) & 255) << i13;
                i13 += 8;
                i14++;
            }
            jArr[i15] = j11;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m19273h(int i11, int i12, int[] iArr) {
        int i13 = i12 - i11;
        if (i13 < 2) {
            return;
        }
        int i14 = 1;
        while (i14 < i13 - i14) {
            i14 += i14;
        }
        for (int i15 = i14; i15 > 0; i15 >>>= 1) {
            int i16 = 0;
            for (int i17 = 0; i17 < i13 - i15; i17++) {
                if ((i17 & i15) == 0) {
                    int i18 = i11 + i17;
                    int i19 = i18 + i15;
                    int i21 = iArr[i19];
                    int i22 = iArr[i18];
                    int i23 = i21 ^ i22;
                    int i24 = i21 - i22;
                    int i25 = ((((i21 ^ i24) & i23) ^ i24) >> 31) & i23;
                    iArr[i18] = i22 ^ i25;
                    iArr[i19] = iArr[i19] ^ i25;
                }
            }
            for (int i26 = i14; i26 > i15; i26 >>>= 1) {
                while (i16 < i13 - i26) {
                    if ((i16 & i15) == 0) {
                        int i27 = i11 + i16;
                        int i28 = i27 + i15;
                        int i29 = iArr[i28];
                        for (int i31 = i26; i31 > i15; i31 >>>= 1) {
                            int i32 = i27 + i31;
                            int i33 = iArr[i32];
                            int i34 = i33 ^ i29;
                            int i35 = i33 - i29;
                            int i36 = i34 & ((i35 ^ ((i35 ^ i33) & i34)) >> 31);
                            i29 ^= i36;
                            iArr[i32] = i33 ^ i36;
                        }
                        iArr[i28] = i29;
                    }
                    i16++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m19274j(int i11, byte[] bArr, long[] jArr) {
        int i12 = i11 & (-8);
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            AbstractC12457j0.m21979b(jArr[i14], i13, bArr);
            i13 += 8;
            i14++;
        }
        if (i13 < i11) {
            long j11 = jArr[i14];
            while (i13 < i11) {
                bArr[i13] = (byte) j11;
                j11 >>>= 8;
                i13++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m19275b() {
        boolean z9 = this.f40890p;
        int i11 = this.f40882h;
        return z9 ? i11 + 32 : i11;
    }

    /* JADX INFO: renamed from: d */
    public final int m19276d() {
        boolean z9 = this.f40887m;
        int i11 = this.f40879e;
        return z9 ? ((this.f40875a / 8) - ((i11 - 1) / 8)) * i11 : (i11 * this.f40880f) / 8;
    }

    /* JADX INFO: renamed from: i */
    public final void m19277i(short[] sArr, short[] sArr2, short[] sArr3, byte[] bArr) {
        int i11;
        C7539a c7539a;
        short s5 = (short) (bArr[0] & 1);
        short s6 = sArr3[0];
        short sM16076f = (short) ((-s5) & sArr2[0]);
        sArr[0] = sM16076f;
        int i12 = 1;
        while (true) {
            i11 = this.f40876b * 2;
            c7539a = this.f40885k;
            if (i12 >= i11) {
                break;
            }
            sM16076f = c7539a.m16076f(sM16076f, s6);
            sArr[i12] = sM16076f;
            i12++;
        }
        for (int i13 = 1; i13 < this.f40875a; i13++) {
            short s11 = (short) ((bArr[i13 / 8] >> (i13 % 8)) & 1);
            short s12 = sArr3[i13];
            short sM16076f2 = c7539a.m16076f(sArr2[i13], s11);
            sArr[0] = (short) (sArr[0] ^ sM16076f2);
            for (int i14 = 1; i14 < i11; i14++) {
                sM16076f2 = c7539a.m16076f(sM16076f2, s12);
                sArr[i14] = (short) (sArr[i14] ^ sM16076f2);
            }
        }
    }
}
