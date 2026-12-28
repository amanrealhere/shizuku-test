package p545x9;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.math.BigInteger;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.r7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11865r7 {
    /* JADX INFO: renamed from: a */
    public static int m21191a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr3[0] = (int) j11;
        long j12 = (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j11 >>> 32);
        iArr3[1] = (int) j12;
        long j13 = (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        iArr3[2] = (int) j13;
        long j14 = (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        iArr3[3] = (int) j14;
        long j15 = (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j14 >>> 32);
        iArr3[4] = (int) j15;
        long j16 = (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j15 >>> 32);
        iArr3[5] = (int) j16;
        return (int) (j16 >>> 32);
    }

    /* JADX INFO: renamed from: b */
    public static int m21192b(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr3[0] = (int) j11;
        long j12 = (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j11 >>> 32);
        iArr3[1] = (int) j12;
        long j13 = (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        iArr3[2] = (int) j13;
        long j14 = (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        iArr3[3] = (int) j14;
        long j15 = (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j14 >>> 32);
        iArr3[4] = (int) j15;
        long j16 = (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j15 >>> 32);
        iArr3[5] = (int) j16;
        return (int) (j16 >>> 32);
    }

    /* JADX INFO: renamed from: c */
    public static int m21193c(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        long j11 = (((long) iArr[i11]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) i13) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr2[i12] = (int) j11;
        int i14 = i12 + 1;
        long j12 = (((long) iArr[i11 + 1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j11 >>> 32);
        iArr2[i14] = (int) j12;
        int i15 = i12 + 2;
        long j13 = (((long) iArr[i11 + 2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        iArr2[i15] = (int) j13;
        int i16 = i12 + 3;
        long j14 = (((long) iArr[i11 + 3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i16]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        iArr2[i16] = (int) j14;
        int i17 = i12 + 4;
        long j15 = (((long) iArr[i11 + 4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i17]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j14 >>> 32);
        iArr2[i17] = (int) j15;
        int i18 = i12 + 5;
        long j16 = (((long) iArr[i11 + 5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[i18])) + (j15 >>> 32);
        iArr2[i18] = (int) j16;
        return (int) (j16 >>> 32);
    }

    /* JADX INFO: renamed from: d */
    public static int m21194d(int[] iArr, int[] iArr2) {
        long j11 = (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[12]) & SeslTokenColorPrimitives.basic_token_gray_white);
        int i11 = (int) j11;
        iArr[6] = i11;
        iArr2[12] = i11;
        long j12 = (((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[13]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j11 >>> 32);
        int i12 = (int) j12;
        iArr[7] = i12;
        iArr2[13] = i12;
        long j13 = (((long) iArr[8]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        int i13 = (int) j13;
        iArr[8] = i13;
        iArr2[14] = i13;
        long j14 = (((long) iArr[9]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        int i14 = (int) j14;
        iArr[9] = i14;
        iArr2[15] = i14;
        long j15 = (((long) iArr[10]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[16]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j14 >>> 32);
        int i15 = (int) j15;
        iArr[10] = i15;
        iArr2[16] = i15;
        long j16 = (((long) iArr[11]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[17])) + (j15 >>> 32);
        int i16 = (int) j16;
        iArr[11] = i16;
        iArr2[17] = i16;
        return (int) (j16 >>> 32);
    }

    /* JADX INFO: renamed from: e */
    public static void m21195e(int i11, int[] iArr, int[] iArr2) {
        iArr2[i11] = iArr[0];
        iArr2[i11 + 1] = iArr[1];
        iArr2[i11 + 2] = iArr[2];
        iArr2[i11 + 3] = iArr[3];
        iArr2[i11 + 4] = iArr[4];
        iArr2[i11 + 5] = iArr[5];
    }

    /* JADX INFO: renamed from: f */
    public static void m21196f(int i11, long[] jArr, long[] jArr2) {
        jArr2[i11] = jArr[0];
        jArr2[i11 + 1] = jArr[1];
        jArr2[i11 + 2] = jArr[2];
    }

    /* JADX INFO: renamed from: g */
    public static boolean m21197g(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z9;
        int i11 = 5;
        while (true) {
            z9 = true;
            if (i11 < 0) {
                break;
            }
            int i12 = iArr[6 + i11] - Integer.MIN_VALUE;
            int i13 = iArr2[i11] - Integer.MIN_VALUE;
            if (i12 < i13) {
                z9 = false;
                break;
            }
            if (i12 > i13) {
                break;
            }
            i11--;
        }
        if (z9) {
            m21209s(iArr, 6, iArr2, 0, iArr3);
            return z9;
        }
        m21209s(iArr2, 0, iArr, 6, iArr3);
        return z9;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21198h(int[] iArr, int[] iArr2) {
        for (int i11 = 5; i11 >= 0; i11--) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static int[] m21199i(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr[i11] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    public static int m21200j(int[] iArr) {
        return iArr[0] & 1;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m21201k(int[] iArr, int[] iArr2) {
        for (int i11 = 5; i11 >= 0; i11--) {
            int i12 = iArr[i11] - Integer.MIN_VALUE;
            int i13 = iArr2[i11] - Integer.MIN_VALUE;
            if (i12 < i13) {
                return false;
            }
            if (i12 > i13) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m21202l(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 6; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m21203m(int[] iArr) {
        for (int i11 = 0; i11 < 6; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m21204n(long[] jArr) {
        for (int i11 = 0; i11 < 3; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static void m21205o(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = ((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 1;
        long j17 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j18 = j17 * j11;
        iArr3[0] = (int) j18;
        long j19 = (j17 * j12) + (j18 >>> 32);
        iArr3[1] = (int) j19;
        long j21 = (j17 * j13) + (j19 >>> 32);
        iArr3[2] = (int) j21;
        long j22 = (j17 * j14) + (j21 >>> 32);
        iArr3[3] = (int) j22;
        long j23 = (j17 * j15) + (j22 >>> 32);
        iArr3[4] = (int) j23;
        long j24 = (j17 * j16) + (j23 >>> 32);
        iArr3[5] = (int) j24;
        int i12 = 6;
        iArr3[6] = (int) (j24 >>> 32);
        while (true) {
            int i13 = i11;
            if (i13 >= i12) {
                return;
            }
            long j25 = ((long) iArr[i13]) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j26 = (j25 * j11) + (((long) iArr3[i13]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr3[i13] = (int) j26;
            i11 = i13 + 1;
            long j27 = j15;
            long j28 = (j25 * j12) + (((long) iArr3[i11]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j26 >>> 32);
            iArr3[i11] = (int) j28;
            int i14 = i13 + 2;
            long j29 = (j25 * j13) + (((long) iArr3[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j28 >>> 32);
            iArr3[i14] = (int) j29;
            int i15 = i13 + 3;
            long j31 = (j25 * j14) + (((long) iArr3[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j29 >>> 32);
            iArr3[i15] = (int) j31;
            int i16 = i13 + 4;
            long j32 = (j25 * j27) + (((long) iArr3[i16]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j31 >>> 32);
            iArr3[i16] = (int) j32;
            int i17 = i13 + 5;
            long j33 = (j25 * j16) + (((long) iArr3[i17]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j32 >>> 32);
            iArr3[i17] = (int) j33;
            iArr3[i13 + 6] = (int) (j33 >>> 32);
            j15 = j27;
            i12 = 6;
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m21206p(int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = 0;
        long j11 = ((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j17 = 0;
        while (i11 < 6) {
            long j18 = j11;
            int i12 = i11;
            long j19 = ((long) iArr[i11]) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j21 = (((long) iArr3[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j19 * j18);
            iArr3[i12] = (int) j21;
            int i13 = i12 + 1;
            long j22 = (j19 * j12) + (((long) iArr3[i13]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j21 >>> 32);
            iArr3[i13] = (int) j22;
            int i14 = i12 + 2;
            long j23 = (j19 * j13) + (((long) iArr3[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j22 >>> 32);
            iArr3[i14] = (int) j23;
            int i15 = i12 + 3;
            long j24 = (j19 * j14) + (((long) iArr3[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j23 >>> 32);
            iArr3[i15] = (int) j24;
            int i16 = i12 + 4;
            long j25 = (j19 * j15) + (((long) iArr3[i16]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j24 >>> 32);
            iArr3[i16] = (int) j25;
            int i17 = i12 + 5;
            long j26 = (j19 * j16) + (((long) iArr3[i17]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j25 >>> 32);
            iArr3[i17] = (int) j26;
            int i18 = i12 + 6;
            long j27 = (j26 >>> 32) + (((long) iArr3[i18]) & SeslTokenColorPrimitives.basic_token_gray_white) + j17;
            iArr3[i18] = (int) j27;
            j17 = j27 >>> 32;
            i11 = i13;
            j11 = j18;
        }
        return (int) j17;
    }

    /* JADX INFO: renamed from: q */
    public static void m21207q(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 12;
        int i12 = 0;
        int i13 = 5;
        while (true) {
            int i14 = i13 - 1;
            long j12 = ((long) iArr[i13]) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j13 = j12 * j12;
            iArr2[i11 - 1] = (i12 << 31) | ((int) (j13 >>> 33));
            i11 -= 2;
            iArr2[i11] = (int) (j13 >>> 1);
            i12 = (int) j13;
            if (i14 <= 0) {
                long j14 = j11 * j11;
                long j15 = (j14 >>> 33) | (((long) (i12 << 31)) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr2[0] = (int) j14;
                int i15 = ((int) (j14 >>> 32)) & 1;
                long j16 = ((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j17 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j18 = (j16 * j11) + j15;
                int i16 = (int) j18;
                iArr2[1] = i15 | (i16 << 1);
                long j19 = ((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j21 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j22 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j23 = (j19 * j11) + j17 + (j18 >>> 32);
                int i17 = (int) j23;
                iArr2[2] = (i17 << 1) | (i16 >>> 31);
                long jM17543d = AbstractC8471a.m17543d(j19, j16, j23 >>> 32, j21);
                long j24 = j22 + (jM17543d >>> 32);
                long j25 = jM17543d & SeslTokenColorPrimitives.basic_token_gray_white;
                long j26 = ((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j27 = (((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j24 >>> 32);
                long j28 = j24 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j29 = (((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j27 >>> 32);
                long j31 = j27 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j32 = (j26 * j11) + j25;
                int i18 = (int) j32;
                iArr2[3] = (i17 >>> 31) | (i18 << 1);
                int i19 = i18 >>> 31;
                long jM17543d2 = AbstractC8471a.m17543d(j26, j16, j32 >>> 32, j28);
                long jM17543d3 = AbstractC8471a.m17543d(j26, j19, jM17543d2 >>> 32, j31);
                long j33 = jM17543d2 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j34 = j29 + (jM17543d3 >>> 32);
                long j35 = jM17543d3 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j36 = ((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j37 = (((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j34 >>> 32);
                long j38 = j34 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j39 = (((long) iArr2[8]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j37 >>> 32);
                long j41 = j37 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j42 = (j36 * j11) + j33;
                int i21 = (int) j42;
                iArr2[4] = i19 | (i21 << 1);
                int i22 = i21 >>> 31;
                long jM17543d4 = AbstractC8471a.m17543d(j36, j16, j42 >>> 32, j35);
                long jM17543d5 = AbstractC8471a.m17543d(j36, j19, jM17543d4 >>> 32, j38);
                long j43 = jM17543d4 & SeslTokenColorPrimitives.basic_token_gray_white;
                long jM17543d6 = AbstractC8471a.m17543d(j36, j26, jM17543d5 >>> 32, j41);
                long j44 = jM17543d5 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j45 = j39 + (jM17543d6 >>> 32);
                long j46 = jM17543d6 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j47 = ((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j48 = (((long) iArr2[9]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j45 >>> 32);
                long j49 = j45 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j51 = (((long) iArr2[10]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j48 >>> 32);
                long j52 = j48 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j53 = (j47 * j11) + j43;
                int i23 = (int) j53;
                iArr2[5] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                long jM17543d7 = AbstractC8471a.m17543d(j47, j16, j53 >>> 32, j44);
                long jM17543d8 = AbstractC8471a.m17543d(j47, j19, jM17543d7 >>> 32, j46);
                long jM17543d9 = AbstractC8471a.m17543d(j47, j26, jM17543d8 >>> 32, j49);
                long jM17543d10 = AbstractC8471a.m17543d(j47, j36, jM17543d9 >>> 32, j52);
                long j54 = j51 + (jM17543d10 >>> 32);
                int i25 = (int) jM17543d7;
                iArr2[6] = (i25 << 1) | i24;
                int i26 = (int) jM17543d8;
                iArr2[7] = (i25 >>> 31) | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) jM17543d9;
                iArr2[8] = i27 | (i28 << 1);
                int i29 = i28 >>> 31;
                int i31 = (int) jM17543d10;
                iArr2[9] = i29 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) j54;
                iArr2[10] = i32 | (i33 << 1);
                iArr2[11] = ((iArr2[11] + ((int) (j54 >>> 32))) << 1) | (i33 >>> 31);
                return;
            }
            i13 = i14;
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m21208r(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr3[0] = (int) j11;
        long j12 = ((((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j11 >> 32);
        iArr3[1] = (int) j12;
        long j13 = ((((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j12 >> 32);
        iArr3[2] = (int) j13;
        long j14 = ((((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j13 >> 32);
        iArr3[3] = (int) j14;
        long j15 = ((((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j14 >> 32);
        iArr3[4] = (int) j15;
        long j16 = ((((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j15 >> 32);
        iArr3[5] = (int) j16;
        return (int) (j16 >> 32);
    }

    /* JADX INFO: renamed from: s */
    public static void m21209s(int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3) {
        long j11 = (((long) iArr[i11]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr3[0] = (int) j11;
        long j12 = ((((long) iArr[i11 + 1]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 1]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j11 >> 32);
        iArr3[1] = (int) j12;
        long j13 = ((((long) iArr[i11 + 2]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 2]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j12 >> 32);
        iArr3[2] = (int) j13;
        long j14 = ((((long) iArr[i11 + 3]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 3]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j13 >> 32);
        iArr3[3] = (int) j14;
        long j15 = ((((long) iArr[i11 + 4]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 4]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j14 >> 32);
        iArr3[4] = (int) j15;
        iArr3[5] = (int) (((((long) iArr[i11 + 5]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 5]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j15 >> 32));
    }

    /* JADX INFO: renamed from: t */
    public static void m21210t(int[] iArr, int[] iArr2) {
        long j11 = (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr2[0] = (int) j11;
        long j12 = ((((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j11 >> 32);
        iArr2[1] = (int) j12;
        long j13 = ((((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j12 >> 32);
        iArr2[2] = (int) j13;
        long j14 = ((((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j13 >> 32);
        iArr2[3] = (int) j14;
        long j15 = ((((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j14 >> 32);
        iArr2[4] = (int) j15;
        iArr2[5] = (int) (((((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) - (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[5]))) + (j15 >> 32));
    }

    /* JADX INFO: renamed from: u */
    public static BigInteger m21211u(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i11 = 0; i11 < 6; i11++) {
            int i12 = iArr[i11];
            if (i12 != 0) {
                AbstractC1064d.m2615C(i12, (5 - i11) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    /* JADX INFO: renamed from: v */
    public static BigInteger m21212v(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i11 = 0; i11 < 3; i11++) {
            long j11 = jArr[i11];
            if (j11 != 0) {
                AbstractC1064d.m2629Q(j11, (2 - i11) << 3, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }
}
