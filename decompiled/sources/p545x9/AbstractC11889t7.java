package p545x9;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.math.BigInteger;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.t7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11889t7 {
    /* JADX INFO: renamed from: a */
    public static int m21263a(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j17 = (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j16 >>> 32);
        iArr3[6] = (int) j17;
        long j18 = (((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j17 >>> 32);
        iArr3[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    /* JADX INFO: renamed from: b */
    public static int m21264b(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j17 = (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j16 >>> 32);
        iArr3[6] = (int) j17;
        long j18 = (((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j17 >>> 32);
        iArr3[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    /* JADX INFO: renamed from: c */
    public static int m21265c(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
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
        long j16 = (((long) iArr[i11 + 5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i18]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j15 >>> 32);
        iArr2[i18] = (int) j16;
        int i19 = i12 + 6;
        long j17 = (((long) iArr[i11 + 6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i19]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j16 >>> 32);
        iArr2[i19] = (int) j17;
        int i21 = i12 + 7;
        long j18 = (((long) iArr[i11 + 7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[i21])) + (j17 >>> 32);
        iArr2[i21] = (int) j18;
        return (int) (j18 >>> 32);
    }

    /* JADX INFO: renamed from: d */
    public static int m21266d(int[] iArr, int[] iArr2) {
        long j11 = (((long) iArr[8]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[16]) & SeslTokenColorPrimitives.basic_token_gray_white);
        int i11 = (int) j11;
        iArr[8] = i11;
        iArr2[16] = i11;
        long j12 = (((long) iArr[9]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[17]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j11 >>> 32);
        int i12 = (int) j12;
        iArr[9] = i12;
        iArr2[17] = i12;
        long j13 = (((long) iArr[10]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[18]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        int i13 = (int) j13;
        iArr[10] = i13;
        iArr2[18] = i13;
        long j14 = (((long) iArr[11]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[19]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        int i14 = (int) j14;
        iArr[11] = i14;
        iArr2[19] = i14;
        long j15 = (((long) iArr[12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[20]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j14 >>> 32);
        int i15 = (int) j15;
        iArr[12] = i15;
        iArr2[20] = i15;
        long j16 = (((long) iArr[13]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[21]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j15 >>> 32);
        int i16 = (int) j16;
        iArr[13] = i16;
        iArr2[21] = i16;
        long j17 = (((long) iArr[14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[22]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j16 >>> 32);
        int i17 = (int) j17;
        iArr[14] = i17;
        iArr2[22] = i17;
        long j18 = (((long) iArr[15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[23])) + (j17 >>> 32);
        int i18 = (int) j18;
        iArr[15] = i18;
        iArr2[23] = i18;
        return (int) (j18 >>> 32);
    }

    /* JADX INFO: renamed from: e */
    public static void m21267e(int i11, int[] iArr, int[] iArr2) {
        iArr2[i11] = iArr[0];
        iArr2[i11 + 1] = iArr[1];
        iArr2[i11 + 2] = iArr[2];
        iArr2[i11 + 3] = iArr[3];
        iArr2[i11 + 4] = iArr[4];
        iArr2[i11 + 5] = iArr[5];
        iArr2[i11 + 6] = iArr[6];
        iArr2[i11 + 7] = iArr[7];
    }

    /* JADX INFO: renamed from: f */
    public static void m21268f(int i11, long[] jArr, long[] jArr2) {
        jArr2[i11] = jArr[0];
        jArr2[i11 + 1] = jArr[1];
        jArr2[i11 + 2] = jArr[2];
        jArr2[i11 + 3] = jArr[3];
    }

    /* JADX INFO: renamed from: g */
    public static void m21269g(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21270h(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z9;
        int i11 = 7;
        while (true) {
            z9 = true;
            if (i11 < 0) {
                break;
            }
            int i12 = iArr[8 + i11] - Integer.MIN_VALUE;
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
            m21284v(iArr, 8, iArr2, 0, iArr3);
            return z9;
        }
        m21284v(iArr2, 0, iArr, 8, iArr3);
        return z9;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m21271i(int[] iArr, int[] iArr2) {
        for (int i11 = 7; i11 >= 0; i11--) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m21272j(long[] jArr, long[] jArr2) {
        for (int i11 = 3; i11 >= 0; i11--) {
            if (jArr[i11] != jArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static int[] m21273k(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[8];
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public static int m21274l(int[] iArr) {
        return iArr[0] & 1;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m21275m(int[] iArr, int[] iArr2) {
        for (int i11 = 7; i11 >= 0; i11--) {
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

    /* JADX INFO: renamed from: n */
    public static boolean m21276n(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 8; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m21277o(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 4; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m21278p(int[] iArr) {
        for (int i11 = 0; i11 < 8; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m21279q(long[] jArr) {
        for (int i11 = 0; i11 < 4; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public static void m21280r(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = ((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j17 = ((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j18 = ((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j19 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j21 = j19 * j11;
        iArr3[0] = (int) j21;
        long j22 = (j19 * j12) + (j21 >>> 32);
        iArr3[1] = (int) j22;
        long j23 = (j19 * j13) + (j22 >>> 32);
        iArr3[2] = (int) j23;
        long j24 = (j19 * j14) + (j23 >>> 32);
        iArr3[3] = (int) j24;
        long j25 = (j19 * j15) + (j24 >>> 32);
        iArr3[4] = (int) j25;
        long j26 = (j19 * j16) + (j25 >>> 32);
        iArr3[5] = (int) j26;
        long j27 = (j19 * j17) + (j26 >>> 32);
        iArr3[6] = (int) j27;
        long j28 = (j19 * j18) + (j27 >>> 32);
        iArr3[7] = (int) j28;
        int i11 = (int) (j28 >>> 32);
        iArr3[8] = i11;
        int i12 = 1;
        for (int i13 = 8; i12 < i13; i13 = 8) {
            long j29 = ((long) iArr[i12]) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j31 = j15;
            long j32 = (j29 * j11) + (((long) iArr3[i12]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr3[i12] = (int) j32;
            int i14 = i12 + 1;
            long j33 = (j29 * j12) + (((long) iArr3[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j32 >>> 32);
            iArr3[i14] = (int) j33;
            int i15 = i12 + 2;
            long j34 = (j29 * j13) + (((long) iArr3[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j33 >>> 32);
            iArr3[i15] = (int) j34;
            int i16 = i12 + 3;
            long j35 = (j29 * j14) + (((long) iArr3[i16]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j34 >>> 32);
            iArr3[i16] = (int) j35;
            int i17 = i12 + 4;
            long j36 = (j29 * j31) + (((long) iArr3[i17]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j35 >>> 32);
            iArr3[i17] = (int) j36;
            int i18 = i12 + 5;
            long j37 = (j29 * j16) + (((long) iArr3[i18]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j36 >>> 32);
            iArr3[i18] = (int) j37;
            int i19 = i12 + 6;
            long j38 = (j29 * j17) + (((long) iArr3[i19]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j37 >>> 32);
            iArr3[i19] = (int) j38;
            long j39 = j38 >>> 32;
            int i21 = i12 + 7;
            long j41 = (j29 * j18) + (((long) iArr3[i21]) & SeslTokenColorPrimitives.basic_token_gray_white) + j39;
            iArr3[i21] = (int) j41;
            iArr3[i12 + 8] = (int) (j41 >>> 32);
            i12 = i14;
            j15 = j31;
        }
    }

    /* JADX INFO: renamed from: s */
    public static int m21281s(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = ((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j17 = ((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j18 = ((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j19 = 0;
        int i11 = 0;
        while (i11 < 8) {
            long j21 = ((long) iArr[i11]) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j22 = (j21 * j11) + (((long) iArr3[i11]) & SeslTokenColorPrimitives.basic_token_gray_white);
            int i12 = i11;
            iArr3[i12] = (int) j22;
            int i13 = i12 + 1;
            long j23 = (j21 * j12) + (((long) iArr3[i13]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j22 >>> 32);
            iArr3[i13] = (int) j23;
            int i14 = i12 + 2;
            long j24 = (j21 * j13) + (((long) iArr3[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j23 >>> 32);
            iArr3[i14] = (int) j24;
            int i15 = i12 + 3;
            long j25 = (j21 * j14) + (((long) iArr3[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j24 >>> 32);
            iArr3[i15] = (int) j25;
            int i16 = i12 + 4;
            long j26 = (j21 * j15) + (((long) iArr3[i16]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j25 >>> 32);
            iArr3[i16] = (int) j26;
            int i17 = i12 + 5;
            long j27 = (j21 * j16) + (((long) iArr3[i17]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j26 >>> 32);
            iArr3[i17] = (int) j27;
            int i18 = i12 + 6;
            long j28 = (j21 * j17) + (((long) iArr3[i18]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j27 >>> 32);
            iArr3[i18] = (int) j28;
            int i19 = i12 + 7;
            long j29 = (j21 * j18) + (((long) iArr3[i19]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j28 >>> 32);
            iArr3[i19] = (int) j29;
            int i21 = i12 + 8;
            long j31 = (j29 >>> 32) + (((long) iArr3[i21]) & SeslTokenColorPrimitives.basic_token_gray_white) + j19;
            iArr3[i21] = (int) j31;
            j19 = j31 >>> 32;
            i11 = i13;
        }
        return (int) j19;
    }

    /* JADX INFO: renamed from: t */
    public static void m21282t(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 16;
        int i12 = 0;
        int i13 = 7;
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
                int i22 = (int) j53;
                iArr2[5] = (i21 >>> 31) | (i22 << 1);
                int i23 = i22 >>> 31;
                long jM17543d7 = AbstractC8471a.m17543d(j47, j16, j53 >>> 32, j44);
                long jM17543d8 = AbstractC8471a.m17543d(j47, j19, jM17543d7 >>> 32, j46);
                long j54 = jM17543d7 & SeslTokenColorPrimitives.basic_token_gray_white;
                long jM17543d9 = AbstractC8471a.m17543d(j47, j26, jM17543d8 >>> 32, j49);
                long j55 = jM17543d8 & SeslTokenColorPrimitives.basic_token_gray_white;
                long jM17543d10 = AbstractC8471a.m17543d(j47, j36, jM17543d9 >>> 32, j52);
                long j56 = jM17543d9 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j57 = j51 + (jM17543d10 >>> 32);
                long j58 = jM17543d10 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j59 = ((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j60 = (((long) iArr2[11]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j57 >>> 32);
                long j61 = j57 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j62 = (((long) iArr2[12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j60 >>> 32);
                long j63 = j60 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j64 = (j59 * j11) + j54;
                int i24 = (int) j64;
                iArr2[6] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                long jM17543d11 = AbstractC8471a.m17543d(j59, j16, j64 >>> 32, j55);
                long jM17543d12 = AbstractC8471a.m17543d(j59, j19, jM17543d11 >>> 32, j56);
                long j65 = jM17543d11 & SeslTokenColorPrimitives.basic_token_gray_white;
                long jM17543d13 = AbstractC8471a.m17543d(j59, j26, jM17543d12 >>> 32, j58);
                long j66 = jM17543d12 & SeslTokenColorPrimitives.basic_token_gray_white;
                long jM17543d14 = AbstractC8471a.m17543d(j59, j36, jM17543d13 >>> 32, j61);
                long j67 = jM17543d13 & SeslTokenColorPrimitives.basic_token_gray_white;
                long jM17543d15 = AbstractC8471a.m17543d(j59, j47, jM17543d14 >>> 32, j63);
                long j68 = jM17543d14 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j69 = j62 + (jM17543d15 >>> 32);
                long j70 = jM17543d15 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j71 = ((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j72 = (((long) iArr2[13]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j69 >>> 32);
                long j73 = j69 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j74 = (((long) iArr2[14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j72 >>> 32);
                long j75 = j72 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j76 = (j71 * j11) + j65;
                int i26 = (int) j76;
                iArr2[7] = (i26 << 1) | i25;
                int i27 = i26 >>> 31;
                long jM17543d16 = AbstractC8471a.m17543d(j71, j16, j76 >>> 32, j66);
                long jM17543d17 = AbstractC8471a.m17543d(j71, j19, jM17543d16 >>> 32, j67);
                long jM17543d18 = AbstractC8471a.m17543d(j71, j26, jM17543d17 >>> 32, j68);
                long jM17543d19 = AbstractC8471a.m17543d(j71, j36, jM17543d18 >>> 32, j70);
                long jM17543d20 = AbstractC8471a.m17543d(j71, j47, jM17543d19 >>> 32, j73);
                long jM17543d21 = AbstractC8471a.m17543d(j71, j59, jM17543d20 >>> 32, j75);
                long j77 = j74 + (jM17543d21 >>> 32);
                int i28 = (int) jM17543d16;
                iArr2[8] = (i28 << 1) | i27;
                int i29 = (int) jM17543d17;
                iArr2[9] = (i28 >>> 31) | (i29 << 1);
                int i31 = i29 >>> 31;
                int i32 = (int) jM17543d18;
                iArr2[10] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) jM17543d19;
                iArr2[11] = i33 | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) jM17543d20;
                iArr2[12] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) jM17543d21;
                iArr2[13] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i41 = (int) j77;
                iArr2[14] = i39 | (i41 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j77 >>> 32))) << 1) | (i41 >>> 31);
                return;
            }
            i13 = i14;
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m21283u(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j17 = ((((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j16 >> 32);
        iArr3[6] = (int) j17;
        long j18 = ((((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j17 >> 32);
        iArr3[7] = (int) j18;
        return (int) (j18 >> 32);
    }

    /* JADX INFO: renamed from: v */
    public static void m21284v(int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3) {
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
        long j16 = ((((long) iArr[i11 + 5]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 5]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j15 >> 32);
        iArr3[5] = (int) j16;
        long j17 = ((((long) iArr[i11 + 6]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 6]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j16 >> 32);
        iArr3[6] = (int) j17;
        iArr3[7] = (int) (((((long) iArr[i11 + 7]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[i12 + 7]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j17 >> 32));
    }

    /* JADX INFO: renamed from: w */
    public static void m21285w(int[] iArr, int[] iArr2) {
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
        long j16 = ((((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j15 >> 32);
        iArr2[5] = (int) j16;
        long j17 = ((((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j16 >> 32);
        iArr2[6] = (int) j17;
        iArr2[7] = (int) (((((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white) - (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[7]))) + (j17 >> 32));
    }

    /* JADX INFO: renamed from: x */
    public static BigInteger m21286x(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = iArr[i11];
            if (i12 != 0) {
                AbstractC1064d.m2615C(i12, (7 - i11) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    /* JADX INFO: renamed from: y */
    public static BigInteger m21287y(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i11 = 0; i11 < 4; i11++) {
            long j11 = jArr[i11];
            if (j11 != 0) {
                AbstractC1064d.m2629Q(j11, (3 - i11) << 3, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }
}
