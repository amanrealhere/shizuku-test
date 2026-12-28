package p545x9;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.math.BigInteger;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.q7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11853q7 {
    /* JADX INFO: renamed from: a */
    public static int m21170a(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j15 >>> 32);
    }

    /* JADX INFO: renamed from: b */
    public static int m21171b(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j15 >>> 32);
    }

    /* JADX INFO: renamed from: c */
    public static void m21172c(int i11, int[] iArr, int[] iArr2) {
        iArr2[i11] = iArr[0];
        iArr2[i11 + 1] = iArr[1];
        iArr2[i11 + 2] = iArr[2];
        iArr2[i11 + 3] = iArr[3];
        iArr2[i11 + 4] = iArr[4];
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21173d(int[] iArr, int[] iArr2) {
        for (int i11 = 4; i11 >= 0; i11--) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m21174e(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[5];
        for (int i11 = 0; i11 < 5; i11++) {
            iArr[i11] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public static int m21175f(int[] iArr) {
        return iArr[0] & 1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m21176g(int[] iArr, int[] iArr2) {
        for (int i11 = 4; i11 >= 0; i11--) {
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

    /* JADX INFO: renamed from: h */
    public static boolean m21177h(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 5; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m21178i(int[] iArr) {
        for (int i11 = 0; i11 < 5; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static void m21179j(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = ((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 1;
        long j17 = j16 * j11;
        iArr3[0] = (int) j17;
        char c11 = ' ';
        long j18 = (j17 >>> 32) + (j16 * j12);
        iArr3[1] = (int) j18;
        long j19 = (j18 >>> 32) + (j16 * j13);
        iArr3[2] = (int) j19;
        long j21 = (j19 >>> 32) + (j16 * j14);
        iArr3[3] = (int) j21;
        long j22 = (j16 * j15) + (j21 >>> 32);
        iArr3[4] = (int) j22;
        int i12 = 5;
        iArr3[5] = (int) (j22 >>> 32);
        while (true) {
            int i13 = i11;
            if (i13 >= i12) {
                return;
            }
            long j23 = ((long) iArr[i13]) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j24 = (j23 * j11) + (((long) iArr3[i13]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr3[i13] = (int) j24;
            i11 = i13 + 1;
            char c12 = c11;
            long j25 = (j23 * j12) + (((long) iArr3[i11]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j24 >>> c11);
            iArr3[i11] = (int) j25;
            int i14 = i13 + 2;
            long j26 = j15;
            long j27 = (j23 * j13) + (((long) iArr3[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j25 >>> c12);
            iArr3[i14] = (int) j27;
            long j28 = j27 >>> c12;
            int i15 = i13 + 3;
            long j29 = (j23 * j14) + (((long) iArr3[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + j28;
            iArr3[i15] = (int) j29;
            long j31 = j29 >>> c12;
            int i16 = i13 + 4;
            long j32 = (j23 * j26) + (((long) iArr3[i16]) & SeslTokenColorPrimitives.basic_token_gray_white) + j31;
            iArr3[i16] = (int) j32;
            iArr3[i13 + 5] = (int) (j32 >>> c12);
            c11 = c12;
            j15 = j26;
            i12 = 5;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m21180k(int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = 0;
        long j11 = iArr2[0];
        long j12 = SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = j11 & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j17 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j18 = 0;
        while (i11 < 5) {
            long j19 = j12;
            long j21 = ((long) iArr[i11]) & j19;
            int i12 = i11;
            long j22 = (j21 * j13) + (((long) iArr3[i11]) & j19);
            iArr3[i12] = (int) j22;
            int i13 = i12 + 1;
            long j23 = (j21 * j14) + (((long) iArr3[i13]) & j19) + (j22 >>> 32);
            iArr3[i13] = (int) j23;
            int i14 = i12 + 2;
            long j24 = (j21 * j15) + (((long) iArr3[i14]) & j19) + (j23 >>> 32);
            iArr3[i14] = (int) j24;
            int i15 = i12 + 3;
            long j25 = (j21 * j16) + (((long) iArr3[i15]) & j19) + (j24 >>> 32);
            iArr3[i15] = (int) j25;
            int i16 = i12 + 4;
            long j26 = (j21 * j17) + (((long) iArr3[i16]) & j19) + (j25 >>> 32);
            iArr3[i16] = (int) j26;
            int i17 = i12 + 5;
            long j27 = (j26 >>> 32) + (((long) iArr3[i17]) & j19) + j18;
            iArr3[i17] = (int) j27;
            j18 = j27 >>> 32;
            j12 = j19;
            j13 = j13;
            i11 = i13;
        }
        return (int) j18;
    }

    /* JADX INFO: renamed from: l */
    public static void m21181l(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 10;
        int i12 = 0;
        int i13 = 4;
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
                long jM17543d6 = AbstractC8471a.m17543d(j36, j26, jM17543d5 >>> 32, j41);
                long j43 = j39 + (jM17543d6 >>> 32);
                int i23 = (int) jM17543d4;
                iArr2[5] = (i23 << 1) | i22;
                int i24 = (int) jM17543d5;
                iArr2[6] = (i23 >>> 31) | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) jM17543d6;
                iArr2[7] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) j43;
                iArr2[8] = i27 | (i28 << 1);
                iArr2[9] = ((iArr2[9] + ((int) (j43 >>> 32))) << 1) | (i28 >>> 31);
                return;
            }
            i13 = i14;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m21182m(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j15 >> 32);
    }

    /* JADX INFO: renamed from: n */
    public static void m21183n(int[] iArr, int[] iArr2) {
        long j11 = (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr2[0] = (int) j11;
        long j12 = ((((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j11 >> 32);
        iArr2[1] = (int) j12;
        long j13 = ((((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j12 >> 32);
        iArr2[2] = (int) j13;
        long j14 = ((((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j13 >> 32);
        iArr2[3] = (int) j14;
        iArr2[4] = (int) (((((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white) - (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[4]))) + (j14 >> 32));
    }

    /* JADX INFO: renamed from: o */
    public static BigInteger m21184o(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 != 0) {
                AbstractC1064d.m2615C(i12, (4 - i11) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }
}
