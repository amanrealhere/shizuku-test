package v20;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import com.samsung.android.sdk.cover.ScoverState;
import java.lang.reflect.Array;
import l00.C6489h0;
import p545x9.AbstractC11817n7;
import p578y9.AbstractC12467ja;

/* JADX INFO: renamed from: v20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10656c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f42558c;

    public C10656c(C10655b c10655b, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super((Object) c10655b, true);
        byte[] bArr6 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length + bArr5.length];
        this.f42558c = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr6, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr4, 0, bArr6, length3, bArr4.length);
        System.arraycopy(bArr5, 0, bArr6, length3 + bArr4.length, bArr5.length);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m19994a() {
        long[] jArr;
        int i11;
        int i12;
        byte[][] bArr;
        int i13;
        int i14;
        boolean z9;
        int i15;
        long j11;
        int i16;
        long jM2625M;
        short sM19997c;
        C10654a c10654a = ((C10655b) this.f220b).f42557c;
        byte[] bArr2 = new byte[c10654a.m19993a()];
        int i17 = c10654a.f42537c;
        int i18 = 1 << i17;
        short[] sArr = new short[i18];
        int[] iArr = new int[i18];
        int i19 = c10654a.f42535a;
        int i21 = i19 / 8;
        int i22 = i18 * 4;
        int i23 = i22 + i21;
        byte[] bArr3 = new byte[i23];
        int i24 = ((i23 - 32) - c10654a.f42538d) - i22;
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.mo11226d((byte) 64);
        int i25 = 1;
        byte[] bArr4 = this.f42558c;
        c6489h0.m14448k(0, 32, bArr4);
        c6489h0.mo12729h(0, i23, bArr3);
        for (int i26 = 0; i26 < i18; i26++) {
            iArr[i26] = AbstractC1064d.m2621I((i26 * 4) + i24, bArr3);
        }
        boolean z11 = c10654a.f42543i;
        int i27 = c10654a.f42541g;
        C10658e c10658e = c10654a.f42542h;
        int i28 = c10654a.f42539e;
        int i29 = 0;
        int i31 = c10654a.f42536b;
        short[] sArr2 = new short[i31 + 1];
        sArr2[i31] = 1;
        int i32 = 0;
        while (i32 < i31) {
            short[] sArr3 = sArr2;
            sArr3[i32] = (short) (AbstractC1064d.m2627O((i32 * 2) + 40, bArr4) & i27);
            i32++;
            sArr2 = sArr3;
        }
        short[] sArr4 = sArr2;
        long[] jArr2 = new long[i18];
        int i33 = 0;
        while (i33 < i18) {
            short[] sArr5 = sArr;
            long j12 = iArr[i33];
            jArr2[i33] = j12;
            long j13 = j12 << 31;
            jArr2[i33] = j13;
            long j14 = j13 | ((long) i33);
            jArr2[i33] = j14;
            jArr2[i33] = j14 & Long.MAX_VALUE;
            i33++;
            sArr = sArr5;
            iArr = iArr;
        }
        short[] sArr6 = sArr;
        int i34 = 2;
        if (i18 >= 2) {
            int i35 = 1;
            while (i35 < i18 - i35) {
                i35 += i35;
            }
            int i36 = i35;
            while (i36 > 0) {
                int i37 = i34;
                int i38 = 0;
                while (i38 < i18 - i36) {
                    if ((i38 & i36) == 0) {
                        int i39 = i38 + i36;
                        long j15 = jArr2[i39];
                        long j16 = jArr2[i38];
                        long j17 = (-((j15 - j16) >>> 63)) & (j16 ^ j15);
                        jArr2[i38] = j16 ^ j17;
                        jArr2[i39] = jArr2[i39] ^ j17;
                    }
                    i38++;
                    i35 = i35;
                }
                int i41 = i35;
                int i42 = 0;
                int i43 = i41;
                while (i43 > i36) {
                    while (i42 < i18 - i43) {
                        if ((i42 & i36) == 0) {
                            int i44 = i42 + i36;
                            long j18 = jArr2[i44];
                            jArr = jArr2;
                            int i45 = i43;
                            while (i45 > i36) {
                                int i46 = i42 + i45;
                                long j19 = jArr[i46];
                                int i47 = i43;
                                long j21 = (-((j19 - j18) >>> 63)) & (j18 ^ j19);
                                j18 ^= j21;
                                jArr[i46] = j19 ^ j21;
                                i45 >>>= 1;
                                i43 = i47;
                                i44 = i44;
                            }
                            i11 = i43;
                            jArr[i44] = j18;
                        } else {
                            jArr = jArr2;
                            i11 = i43;
                        }
                        i42++;
                        jArr2 = jArr;
                        i43 = i11;
                    }
                    i43 >>>= 1;
                }
                i36 >>>= 1;
                i34 = i37;
                i35 = i41;
            }
        }
        long[] jArr3 = jArr2;
        int i48 = i34;
        for (int i49 = 1; i49 < i18; i49++) {
            if ((jArr3[i49 - 1] >> 31) == (jArr3[i49] >> 31)) {
                return bArr2;
            }
        }
        short[] sArr7 = new short[i19];
        int i51 = 0;
        while (i51 < i18) {
            int i52 = i51;
            sArr6[i52] = (short) (((long) i27) & jArr3[i51]);
            i51 = i52 + 1;
            i18 = i18;
        }
        int i53 = 0;
        while (true) {
            i12 = 8;
            if (i53 >= i19) {
                break;
            }
            short s5 = sArr6[i53];
            short s6 = (short) (((s5 & 65280) >> 8) | ((s5 & 255) << 8));
            short s11 = (short) (((s6 & 61680) >> 4) | ((s6 & 3855) << 4));
            short s12 = (short) (((s11 & 52428) >> 2) | ((s11 & 13107) << 2));
            short s13 = (short) (((s12 & 43690) >> 1) | ((s12 & 21845) << 1));
            sArr7[i53] = (short) (i17 == 12 ? s13 >> 4 : s13 >> 3);
            i53++;
        }
        short[] sArr8 = new short[i19];
        for (int i54 = 0; i54 < i19; i54++) {
            short s14 = sArr7[i54];
            short sM19995a = sArr4[i31];
            for (int i55 = i31 - 1; i55 >= 0; i55--) {
                sM19995a = (short) (c10658e.m19995a(sM19995a, s14) ^ sArr4[i55]);
            }
            sArr8[i54] = sM19995a;
        }
        int i56 = 0;
        while (i56 < i19) {
            short s15 = sArr8[i56];
            switch (c10658e.f42560a) {
                case 0:
                    short sM19995a2 = c10658e.m19995a(c10658e.m19997c(s15), s15);
                    short sM19995a3 = c10658e.m19995a(c10658e.m19997c(c10658e.m19997c(sM19995a2)), sM19995a2);
                    sM19997c = c10658e.m19997c(c10658e.m19995a(c10658e.m19997c(c10658e.m19995a(c10658e.m19997c(c10658e.m19997c(c10658e.m19995a(c10658e.m19997c(c10658e.m19997c(c10658e.m19997c(c10658e.m19997c(sM19995a3)))), sM19995a3))), sM19995a2)), s15));
                    break;
                default:
                    short sM19999e = c10658e.m19999e(s15, s15);
                    short sM19998d = c10658e.m19998d(sM19999e, sM19999e);
                    sM19997c = c10658e.m19999e(c10658e.m19998d(c10658e.m19996b(AbstractC11817n7.m21118a(c10658e.m19996b(AbstractC11817n7.m21118a(c10658e.m19998d(c10658e.m19996b(AbstractC11817n7.m21118a(c10658e.m19996b(AbstractC11817n7.m21118a(sM19998d)))), sM19998d))))), sM19998d), (short) 1);
                    break;
            }
            sArr8[i56] = sM19997c;
            i56++;
            i12 = i12;
        }
        int i57 = i12;
        int[] iArr2 = new int[i48];
        iArr2[1] = i21;
        iArr2[0] = i28;
        byte[][] bArr5 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, iArr2);
        for (int i58 = 0; i58 < i28; i58++) {
            for (int i59 = 0; i59 < i21; i59++) {
                bArr5[i58][i59] = 0;
            }
        }
        for (int i60 = 0; i60 < i31; i60++) {
            for (int i61 = 0; i61 < i19; i61 += 8) {
                for (int i62 = 0; i62 < i17; i62++) {
                    bArr5[(i60 * i17) + i62][i61 / 8] = (byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((sArr8[i61 + 7] >>> i62) & 1)) << 1)) | ((sArr8[i61 + 6] >>> i62) & 1))) << 1)) | ((sArr8[i61 + 5] >>> i62) & 1))) << 1)) | ((sArr8[i61 + 4] >>> i62) & 1))) << 1)) | ((sArr8[i61 + 3] >>> i62) & 1))) << 1)) | ((sArr8[i61 + 2] >>> i62) & 1))) << 1)) | ((sArr8[i61 + 1] >>> i62) & 1))) << 1)) | ((sArr8[i61] >>> i62) & 1));
                }
            }
            for (int i63 = 0; i63 < i19; i63++) {
                sArr8[i63] = c10658e.m19995a(sArr8[i63], sArr7[i63]);
            }
        }
        int i64 = (i21 + 7) / 8;
        long[][] jArr4 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i28, i64);
        for (int i65 = 0; i65 < i28; i65++) {
            C10654a.m19991b(i21, bArr5[i65], jArr4[i65]);
        }
        int i66 = 0;
        while (i66 < i28) {
            int i67 = i66 >>> 6;
            int i68 = i66 & 63;
            if (c10654a.f42544j && i66 == (i16 = i28 - 32)) {
                for (int i69 = i29; i69 < i28; i69++) {
                    C10654a.m19992c(i21, bArr5[i69], jArr4[i69]);
                }
                j11 = 0;
                long[] jArr5 = new long[64];
                long[] jArr6 = new long[32];
                byte[] bArr6 = new byte[9];
                int i70 = i16 / 8;
                int i71 = i16 % 8;
                if (z11) {
                    bArr = bArr5;
                    int i72 = i29;
                    while (i72 < 32) {
                        int i73 = i72;
                        for (int i74 = i29; i74 < 9; i74++) {
                            bArr6[i74] = bArr[i16 + i73][i70 + i74];
                        }
                        int i75 = i29;
                        for (int i76 = i57; i75 < i76; i76 = 8) {
                            int i77 = i75 + 1;
                            bArr6[i75] = (byte) (((bArr6[i75] & 255) >> i71) | (bArr6[i77] << (8 - i71)));
                            i75 = i77;
                        }
                        jArr5[i73] = AbstractC1064d.m2625M(i29, bArr6);
                        i72 = i73 + 1;
                        i57 = 8;
                        i29 = 0;
                    }
                } else {
                    bArr = bArr5;
                    for (int i78 = 0; i78 < 32; i78++) {
                        jArr5[i78] = AbstractC1064d.m2625M(i70, bArr[i16 + i78]);
                    }
                }
                int i79 = 0;
                int i80 = 32;
                while (i79 < i80) {
                    int i81 = i79 + 1;
                    int i82 = i67;
                    int i83 = i19;
                    long j22 = jArr5[i79];
                    int i84 = i79;
                    int i85 = i81;
                    while (i85 < i80) {
                        j22 |= jArr5[i85];
                        i85++;
                        i80 = 32;
                    }
                    if (j22 == 0) {
                        return bArr2;
                    }
                    long j23 = ~j22;
                    long j24 = 72340172838076673L;
                    long j25 = 0;
                    for (int i86 = 0; i86 < 8; i86++) {
                        j24 &= j23 >>> i86;
                        j25 += j24;
                    }
                    long j26 = j25 & 578721382704613384L;
                    long j27 = j26 | (j26 >>> i25);
                    long j28 = j27 | (j27 >>> 2);
                    long j29 = j25 >>> 8;
                    long j31 = j25 + (j29 & j28);
                    long j32 = j28;
                    long j33 = j31;
                    int i87 = 2;
                    for (int i88 = 8; i87 < i88; i88 = 8) {
                        j32 &= j32 >>> i88;
                        j29 >>>= i88;
                        j33 += j29 & j32;
                        i87++;
                    }
                    int i89 = ((int) j33) & ScoverState.TYPE_NFC_SMART_COVER;
                    jArr6[i84] = i89;
                    int i90 = i81;
                    while (true) {
                        int i91 = 32;
                        if (i90 < 32) {
                            long j34 = jArr5[i84];
                            jArr5[i84] = j34 ^ (jArr5[i90] & (((j34 >> i89) & 1) - 1));
                            i90++;
                        } else {
                            int i92 = i81;
                            while (i92 < i91) {
                                long j35 = jArr5[i92];
                                jArr5[i92] = j35 ^ (jArr5[i84] & (-((j35 >> i89) & 1)));
                                i92++;
                                i91 = 32;
                            }
                            i80 = i91;
                            i79 = i81;
                            i19 = i83;
                            i67 = i82;
                        }
                    }
                }
                i13 = i67;
                i14 = i19;
                int i93 = 0;
                while (i93 < i80) {
                    int i94 = i93 + 1;
                    int i95 = i94;
                    while (i95 < 64) {
                        int i96 = i16 + i93;
                        short s16 = sArr6[i96];
                        int i97 = i16 + i95;
                        int i98 = i93;
                        boolean z12 = z11;
                        long j36 = ((long) (s16 ^ sArr6[i97])) & (-((((long) (((short) i95) ^ ((short) jArr6[i98]))) - 1) >>> 63));
                        sArr6[i96] = (short) (((long) s16) ^ j36);
                        sArr6[i97] = (short) (((long) sArr6[i97]) ^ j36);
                        i95++;
                        z11 = z12;
                        i93 = i98;
                        i68 = i68;
                    }
                    i93 = i94;
                    i80 = 32;
                }
                z9 = z11;
                i15 = i68;
                int i99 = 0;
                while (i99 < i28) {
                    if (z9) {
                        for (int i100 = 0; i100 < 9; i100++) {
                            bArr6[i100] = bArr[i99][i70 + i100];
                        }
                        int i101 = 0;
                        while (i101 < 8) {
                            int i102 = i101 + 1;
                            bArr6[i101] = (byte) (((bArr6[i101] & 255) >> i71) | (bArr6[i102] << (8 - i71)));
                            i101 = i102;
                        }
                        jM2625M = AbstractC1064d.m2625M(0, bArr6);
                    } else {
                        jM2625M = AbstractC1064d.m2625M(i70, bArr[i99]);
                    }
                    for (int i103 = 0; i103 < 32; i103++) {
                        int i104 = (int) jArr6[i103];
                        long j37 = ((jM2625M >> i103) ^ (jM2625M >> i104)) & 1;
                        jM2625M = (j37 << i103) ^ ((j37 << i104) ^ jM2625M);
                    }
                    if (z9) {
                        AbstractC12467ja.m21983a(jM2625M, 0, bArr6);
                        byte[] bArr7 = bArr[i99];
                        int i105 = i70 + 8;
                        int i106 = 8 - i71;
                        bArr7[i105] = (byte) ((((bArr7[i105] & 255) >>> i71) << i71) | ((bArr6[7] & 255) >>> i106));
                        bArr7[i70] = (byte) (((bArr6[0] & 255) << i71) | (((bArr7[i70] & 255) << i106) >>> i106));
                        int i107 = 7;
                        for (int i108 = i25; i107 >= i108; i108 = 1) {
                            bArr[i99][i70 + i107] = (byte) (((bArr6[i107] & 255) << i71) | ((bArr6[i107 - 1] & 255) >>> i106));
                            i107--;
                        }
                    } else {
                        AbstractC12467ja.m21983a(jM2625M, i70, bArr[i99]);
                    }
                    i99++;
                    i25 = 1;
                }
                for (int i109 = 0; i109 < i28; i109++) {
                    C10654a.m19991b(i21, bArr[i109], jArr4[i109]);
                }
            } else {
                jArr4 = jArr4;
                bArr = bArr5;
                i13 = i67;
                i14 = i19;
                z9 = z11;
                i15 = i68;
                j11 = 0;
            }
            long[] jArr7 = jArr4[i66];
            int i110 = i66 + 1;
            for (int i111 = i110; i111 < i28; i111++) {
                long[] jArr8 = jArr4[i111];
                long j38 = -(((jArr7[i13] ^ jArr8[i13]) >>> i15) & 1);
                for (int i112 = 0; i112 < i64; i112++) {
                    jArr7[i112] = jArr7[i112] ^ (jArr8[i112] & j38);
                }
            }
            if (((jArr7[i13] >>> i15) & 1) == j11) {
                return bArr2;
            }
            for (int i113 = 0; i113 < i28; i113++) {
                if (i113 != i66) {
                    long[] jArr9 = jArr4[i113];
                    long j39 = -((jArr9[i13] >>> i15) & 1);
                    for (int i114 = 0; i114 < i64; i114++) {
                        jArr9[i114] = jArr9[i114] ^ (jArr7[i114] & j39);
                    }
                }
            }
            i66 = i110;
            c10654a = c10654a;
            jArr4 = jArr4;
            bArr5 = bArr;
            z11 = z9;
            i19 = i14;
            i57 = 8;
            i25 = 1;
            i29 = 0;
        }
        long[][] jArr10 = jArr4;
        byte[][] bArr8 = bArr5;
        int i115 = i19;
        boolean z13 = z11;
        for (int i116 = 0; i116 < i28; i116++) {
            C10654a.m19992c(i21, bArr8[i116], jArr10[i116]);
        }
        int i117 = i28 - 1;
        int i118 = i117 >>> 3;
        if (z13) {
            int i119 = i28 % 8;
            if (i119 == 0) {
                System.arraycopy(bArr8[i118], i117 / 8, bArr2, 0, i21);
                return bArr2;
            }
            int i120 = 0;
            int i121 = 0;
            while (i121 < i28) {
                int i122 = i117 / 8;
                while (i122 < i21 - 1) {
                    byte[] bArr9 = bArr8[i121];
                    int i123 = (bArr9[i122] & 255) >>> i119;
                    i122++;
                    bArr2[i120] = (byte) ((bArr9[i122] << (8 - i119)) | i123);
                    i120++;
                }
                bArr2[i120] = (byte) ((bArr8[i121][i122] & 255) >>> i119);
                i121++;
                i120++;
            }
        } else {
            int i124 = ((i115 - i28) + 7) / 8;
            for (int i125 = 0; i125 < i28; i125++) {
                System.arraycopy(bArr8[i125], i28 / 8, bArr2, i124 * i125, i124);
            }
        }
        return bArr2;
    }
}
