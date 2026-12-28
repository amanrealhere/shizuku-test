package p545x9;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.o7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11829o7 {
    /* JADX INFO: renamed from: a */
    public static int m21132a(int i11, int[] iArr, int[] iArr2) {
        int i12 = i11 - 1;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = iArr[i14] + iArr2[i14] + i13;
            iArr[i14] = 1073741823 & i15;
            i13 = i15 >> 30;
        }
        int i16 = iArr[i12] + iArr2[i12] + i13;
        iArr[i12] = i16;
        return i16 >> 30;
    }

    /* JADX INFO: renamed from: b */
    public static void m21133b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (m21142k(iArr, iArr2, iArr3) == 0) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21134c(int i11, int i12, int[] iArr) {
        int i13 = i11 - 1;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            int i16 = ((iArr[i15] ^ i12) - i12) + i14;
            iArr[i15] = 1073741823 & i16;
            i14 = i16 >> 30;
        }
        iArr[i13] = ((iArr[i13] ^ i12) - i12) + i14;
    }

    /* JADX INFO: renamed from: d */
    public static void m21135d(int i11, int[] iArr, int[] iArr2) {
        int i12 = 0;
        long j11 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i11 > 0) {
            while (i12 < Math.min(32, i11)) {
                j11 |= ((long) iArr[i13]) << i12;
                i12 += 30;
                i13++;
            }
            iArr2[i14] = (int) j11;
            j11 >>>= 32;
            i12 -= 32;
            i11 -= 32;
            i14++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m21136e(int i11, int i12, int i13, int[] iArr) {
        int i14;
        int i15 = 30;
        int i16 = 1;
        int i17 = 1;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(((-1) << i15) | i13);
            int i21 = i13 >> iNumberOfTrailingZeros;
            i16 <<= iNumberOfTrailingZeros;
            i18 <<= iNumberOfTrailingZeros;
            i11 -= iNumberOfTrailingZeros;
            i15 -= iNumberOfTrailingZeros;
            if (i15 <= 0) {
                iArr[0] = i16;
                iArr[1] = i18;
                iArr[2] = i19;
                iArr[3] = i17;
                return i11;
            }
            if (i11 <= 0) {
                i11 = 2 - i11;
                int i22 = -i12;
                int i23 = -i16;
                int i24 = -i18;
                i14 = ((-1) >>> (32 - (i11 > i15 ? i15 : i11))) & 63 & (((i21 * i21) - 2) * i21 * i22);
                i21 = i22;
                i12 = i21;
                int i25 = i19;
                i19 = i23;
                i16 = i25;
                int i26 = i17;
                i17 = i24;
                i18 = i26;
            } else {
                i14 = ((-1) >>> (32 - (i11 > i15 ? i15 : i11))) & 15 & (((((i12 + 1) & 4) << 1) + i12) * (-i21));
            }
            i13 = i21 + (i12 * i14);
            i19 += i16 * i14;
            i17 += i14 * i18;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m21137f(int i11, int[] iArr, int[] iArr2) {
        int i12 = 0;
        long j11 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i11 > 0) {
            if (i12 < Math.min(30, i11)) {
                j11 |= (((long) iArr[i13]) & SeslTokenColorPrimitives.basic_token_gray_white) << i12;
                i12 += 32;
                i13++;
            }
            iArr2[i14] = ((int) j11) & 1073741823;
            j11 >>>= 30;
            i12 -= 30;
            i11 -= 30;
            i14++;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m21138g(int i11, int i12, int[] iArr) {
        int i13 = i12 ^ iArr[0];
        for (int i14 = 1; i14 < i11; i14++) {
            i13 |= iArr[i14];
        }
        return AbstractC11949y7.m21343h(i13);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21139h(int i11, int i12, int[] iArr) {
        int i13 = i12 ^ iArr[0];
        if (i13 == 0) {
            for (int i14 = 1; i14 < i11; i14++) {
                i13 |= iArr[i14];
            }
            if (i13 == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static int m21140i(int i11, int i12, int i13, int[] iArr) {
        int i14 = 1073741824;
        int i15 = 1073741824;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < 30; i18++) {
            int i19 = i11 >> 31;
            int i21 = -(i13 & 1);
            int i22 = i13 - ((i12 ^ i19) & i21);
            int i23 = i17 - ((i14 ^ i19) & i21);
            int i24 = i15 - ((i16 ^ i19) & i21);
            int i25 = (~i19) & i21;
            i11 = (i11 ^ i25) + 1;
            i12 += i22 & i25;
            i14 += i23 & i25;
            i16 += i25 & i24;
            i13 = i22 >> 1;
            i17 = i23 >> 1;
            i15 = i24 >> 1;
        }
        iArr[0] = i14;
        iArr[1] = i16;
        iArr[2] = i17;
        iArr[3] = i15;
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public static int m21141j(int i11) {
        int i12 = (2 - (i11 * i11)) * i11;
        int i13 = (2 - (i11 * i12)) * i12;
        int i14 = (2 - (i11 * i13)) * i13;
        return (2 - (i11 * i14)) * i14;
    }

    /* JADX INFO: renamed from: k */
    public static int m21142k(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int iNumberOfLeadingZeros = (length * 32) - Integer.numberOfLeadingZeros(iArr[length - 1]);
        int i11 = (iNumberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i11];
        int[] iArr6 = new int[i11];
        int[] iArr7 = new int[i11];
        int[] iArr8 = new int[i11];
        int[] iArr9 = new int[i11];
        iArr6[0] = 1;
        m21137f(iNumberOfLeadingZeros, iArr2, iArr8);
        m21137f(iNumberOfLeadingZeros, iArr, iArr9);
        System.arraycopy(iArr9, 0, iArr7, 0, i11);
        int iM21141j = m21141j(iArr9[0]);
        int i12 = (int) (((((long) iNumberOfLeadingZeros) * 150964) + 99243) >>> 16);
        int iM21140i = 0;
        for (int i13 = 0; i13 < i12; i13 += 30) {
            iM21140i = m21140i(iM21140i, iArr7[0], iArr8[0], iArr4);
            m21146o(i11, iM21141j, iArr5, iArr6, iArr4, iArr9);
            m21147p(i11, iArr7, iArr8, iArr4);
        }
        int i14 = i11 - 1;
        int i15 = iArr7[i14] >> 31;
        m21134c(i11, i15, iArr7);
        int i16 = iArr5[i14] >> 31;
        int i17 = 0;
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = (((iArr5[i18] + (iArr9[i18] & i16)) ^ i15) - i15) + i17;
            iArr5[i18] = i19 & 1073741823;
            i17 = i19 >> 30;
        }
        int i21 = (((iArr5[i14] + (i16 & iArr9[i14])) ^ i15) - i15) + i17;
        iArr5[i14] = i21;
        int i22 = i21 >> 31;
        int i23 = 0;
        for (int i24 = 0; i24 < i14; i24++) {
            int i25 = iArr5[i24] + (iArr9[i24] & i22) + i23;
            iArr5[i24] = i25 & 1073741823;
            i23 = i25 >> 30;
        }
        iArr5[i14] = iArr5[i14] + (i22 & iArr9[i14]) + i23;
        m21135d(iNumberOfLeadingZeros, iArr5, iArr3);
        return m21138g(i11, 1, iArr7) & m21138g(i11, 0, iArr8);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m21143l(int[] iArr, int[] iArr2, int[] iArr3) {
        int iM2645f;
        int length = iArr.length;
        int i11 = length * 32;
        int i12 = length - 1;
        int iNumberOfLeadingZeros = i11 - Integer.numberOfLeadingZeros(iArr[i12]);
        int i13 = (iNumberOfLeadingZeros + 29) / 30;
        while (true) {
            if (i12 < 0) {
                iM2645f = 0;
                break;
            }
            int i14 = iArr2[i12];
            if (i14 != 0) {
                iM2645f = AbstractC1064d.m2645f(i14) + (i12 * 32);
                break;
            }
            i12--;
        }
        int i15 = iNumberOfLeadingZeros - iM2645f;
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i13];
        int[] iArr6 = new int[i13];
        int[] iArr7 = new int[i13];
        int[] iArr8 = new int[i13];
        int[] iArr9 = new int[i13];
        iArr6[0] = 1;
        m21137f(iNumberOfLeadingZeros, iArr2, iArr8);
        m21137f(iNumberOfLeadingZeros, iArr, iArr9);
        System.arraycopy(iArr9, 0, iArr7, 0, i13);
        int iM21136e = -i15;
        int iM21141j = m21141j(iArr9[0]);
        int i16 = (int) (((((long) iNumberOfLeadingZeros) * 188898) + ((long) (iNumberOfLeadingZeros < 46 ? 308405 : 181188))) >>> 16);
        int iM21145n = i13;
        while (!m21139h(iM21145n, 0, iArr8)) {
            if (i15 >= i16) {
                return false;
            }
            i15 += 30;
            iM21136e = m21136e(iM21136e, iArr7[0], iArr8[0], iArr4);
            m21146o(i13, iM21141j, iArr5, iArr6, iArr4, iArr9);
            m21147p(iM21145n, iArr7, iArr8, iArr4);
            iM21145n = m21145n(iM21145n, iArr7, iArr8);
        }
        int i17 = iArr7[iM21145n - 1] >> 31;
        int iM21144m = iArr5[i13 - 1] >> 31;
        if (iM21144m < 0) {
            iM21144m = m21132a(i13, iArr5, iArr9);
        }
        if (i17 < 0) {
            iM21144m = m21144m(i13, iArr5);
            m21144m(iM21145n, iArr7);
        }
        if (!m21139h(iM21145n, 1, iArr7)) {
            return false;
        }
        if (iM21144m < 0) {
            m21132a(i13, iArr5, iArr9);
        }
        m21135d(iNumberOfLeadingZeros, iArr5, iArr3);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static int m21144m(int i11, int[] iArr) {
        int i12 = i11 - 1;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = i13 - iArr[i14];
            iArr[i14] = 1073741823 & i15;
            i13 = i15 >> 30;
        }
        int i16 = i13 - iArr[i12];
        iArr[i12] = i16;
        return i16 >> 30;
    }

    /* JADX INFO: renamed from: n */
    public static int m21145n(int i11, int[] iArr, int[] iArr2) {
        int i12 = i11 - 1;
        int i13 = iArr[i12];
        int i14 = iArr2[i12];
        int i15 = i11 - 2;
        if (((i15 >> 31) | ((i13 >> 31) ^ i13) | ((i14 >> 31) ^ i14)) != 0) {
            return i11;
        }
        iArr[i15] = (i13 << 30) | iArr[i15];
        iArr2[i15] = iArr2[i15] | (i14 << 30);
        return i11 - 1;
    }

    /* JADX INFO: renamed from: o */
    public static void m21146o(int i11, int i12, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int i13 = i11;
        int i14 = iArr3[0];
        int i15 = iArr3[1];
        int i16 = iArr3[2];
        int i17 = iArr3[3];
        int i18 = i13 - 1;
        int i19 = iArr[i18] >> 31;
        int i21 = iArr2[i18] >> 31;
        int i22 = (i14 & i19) + (i15 & i21);
        int i23 = (i19 & i16) + (i21 & i17);
        int i24 = iArr4[0];
        long j11 = i14;
        long j12 = iArr[0];
        long j13 = i15;
        long j14 = iArr2[0];
        long j15 = (j13 * j14) + (j11 * j12);
        long j16 = i16;
        long j17 = i17;
        long j18 = (j17 * j14) + (j12 * j16);
        int i25 = i22 - (((((int) j15) * i12) + i22) & 1073741823);
        long j19 = i24;
        long j21 = i25;
        long j22 = (j19 * j21) + j15;
        long j23 = i23 - (((((int) j18) * i12) + i23) & 1073741823);
        char c11 = 30;
        long j24 = j22 >> 30;
        long j25 = ((j19 * j23) + j18) >> 30;
        int i26 = 1;
        while (i26 < i13) {
            int i27 = iArr4[i26];
            char c12 = c11;
            long j26 = j23;
            long j27 = iArr[i26];
            long j28 = j11 * j27;
            long j29 = iArr2[i26];
            long j31 = i27;
            long j32 = j21;
            long jM17543d = AbstractC8471a.m17543d(j31, j32, (j13 * j29) + j28, j24);
            long jM17543d2 = AbstractC8471a.m17543d(j31, j26, (j29 * j17) + (j16 * j27), j25);
            int i28 = i26 - 1;
            iArr[i28] = ((int) jM17543d) & 1073741823;
            j24 = jM17543d >> c12;
            iArr2[i28] = ((int) jM17543d2) & 1073741823;
            j25 = jM17543d2 >> c12;
            i26++;
            i13 = i11;
            c11 = c12;
            j21 = j32;
            j23 = j26;
        }
        iArr[i18] = (int) j24;
        iArr2[i18] = (int) j25;
    }

    /* JADX INFO: renamed from: p */
    public static void m21147p(int i11, int[] iArr, int[] iArr2, int[] iArr3) {
        int i12 = iArr3[0];
        int i13 = 1;
        int i14 = iArr3[1];
        int i15 = iArr3[2];
        int i16 = iArr3[3];
        long j11 = i12;
        long j12 = iArr[0];
        long j13 = i14;
        long j14 = iArr2[0];
        long j15 = (j13 * j14) + (j11 * j12);
        long j16 = i15;
        long j17 = i16;
        long j18 = ((j14 * j17) + (j12 * j16)) >> 30;
        int i17 = 1;
        long j19 = j15 >> 30;
        while (i17 < i11) {
            long j21 = iArr[i17];
            int i18 = i13;
            long j22 = j16;
            long j23 = iArr2[i17];
            long jM17543d = AbstractC8471a.m17543d(j13, j23, j11 * j21, j19);
            long j24 = j17;
            long jM17543d2 = AbstractC8471a.m17543d(j24, j23, j22 * j21, j18);
            int i19 = i17 - 1;
            iArr[i19] = ((int) jM17543d) & 1073741823;
            j19 = jM17543d >> 30;
            iArr2[i19] = ((int) jM17543d2) & 1073741823;
            j18 = jM17543d2 >> 30;
            i17++;
            i13 = i18;
            j17 = j24;
            j16 = j22;
        }
        int i21 = i11 - i13;
        iArr[i21] = (int) j19;
        iArr2[i21] = (int) j18;
    }
}
