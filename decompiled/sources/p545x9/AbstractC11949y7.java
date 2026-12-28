package p545x9;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.math.BigInteger;

/* JADX INFO: renamed from: x9.y7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11949y7 {
    /* JADX INFO: renamed from: A */
    public static int m21331A(int i11, int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            long j12 = ((((long) iArr[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) - (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[i12]))) + j11;
            iArr3[i12] = (int) j12;
            j11 = j12 >> 32;
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: B */
    public static void m21332B(int i11, int i12, int[] iArr) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr[0] = (int) j11;
        long j12 = ((SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[1])) - 1) + (j11 >> 32);
        iArr[1] = (int) j12;
        if ((j12 >> 32) == 0) {
            return;
        }
        m21344i(i11, 2, iArr);
    }

    /* JADX INFO: renamed from: C */
    public static int m21333C(int i11, int i12, int[] iArr, int[] iArr2) {
        long j11 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i12 + i13;
            long j12 = ((((long) iArr2[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) - (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[i13]))) + j11;
            iArr2[i14] = (int) j12;
            j11 = j12 >> 32;
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: D */
    public static void m21334D(int i11, int[] iArr, int[] iArr2) {
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            long j12 = ((((long) iArr2[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) - (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[i12]))) + j11;
            iArr2[i12] = (int) j12;
            j11 = j12 >> 32;
        }
    }

    /* JADX INFO: renamed from: E */
    public static BigInteger m21335E(int i11, int[] iArr) {
        byte[] bArr = new byte[i11 << 2];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i13 != 0) {
                AbstractC1064d.m2615C(i13, ((i11 - 1) - i12) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static int m21336a(int i11, int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            long j12 = (((long) iArr[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[i12])) + j11;
            iArr3[i12] = (int) j12;
            j11 = j12 >>> 32;
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: b */
    public static void m21337b(int i11, int i12, int[] iArr) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr[0] = (int) j11;
        long j12 = (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[1])) + 1 + (j11 >>> 32);
        iArr[1] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return;
        }
        m21353r(i11, 2, iArr);
    }

    /* JADX INFO: renamed from: c */
    public static int m21338c(int i11, int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            long j12 = (((long) iArr[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr3[i12])) + j11;
            iArr3[i12] = (int) j12;
            j11 = j12 >>> 32;
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: d */
    public static int m21339d(int i11, int i12, int[] iArr, int[] iArr2) {
        long j11 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i12 + i13;
            long j12 = (((long) iArr[i13]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[i14])) + j11;
            iArr2[i14] = (int) j12;
            j11 = j12 >>> 32;
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: e */
    public static int m21340e(int i11, int[] iArr, int[] iArr2) {
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            long j12 = (((long) iArr[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[i12])) + j11;
            iArr2[i12] = (int) j12;
            j11 = j12 >>> 32;
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: f */
    public static void m21341f(int i11, int i12, int i13, int[] iArr) {
        long j11 = (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[i13]));
        iArr[i13] = (int) j11;
        if ((j11 >>> 32) == 0) {
            return;
        }
        m21353r(i11, i13 + 1, iArr);
    }

    /* JADX INFO: renamed from: g */
    public static int m21342g(int i11, int i12, int[] iArr) {
        long j11 = (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[0]));
        iArr[0] = (int) j11;
        if ((j11 >>> 32) == 0) {
            return 0;
        }
        return m21353r(i11, 1, iArr);
    }

    /* JADX INFO: renamed from: h */
    public static int m21343h(int i11) {
        return ((~i11) & (i11 - 1)) >> 31;
    }

    /* JADX INFO: renamed from: i */
    public static int m21344i(int i11, int i12, int[] iArr) {
        while (i12 < i11) {
            int i13 = iArr[i12] - 1;
            iArr[i12] = i13;
            if (i13 != -1) {
                return 0;
            }
            i12++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m21345j(int i11, int[] iArr, int[] iArr2) {
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            if (iArr[i12] != iArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static int m21346k(int i11, int[] iArr) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 |= iArr[i13];
        }
        return m21343h(i12);
    }

    /* JADX INFO: renamed from: l */
    public static int[] m21347l(int i11, BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i11) {
            throw new IllegalArgumentException();
        }
        int i12 = (i11 + 31) >> 5;
        int[] iArr = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i13] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: m */
    public static long[] m21348m(int i11, BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i11) {
            throw new IllegalArgumentException();
        }
        int i12 = (i11 + 63) >> 6;
        long[] jArr = new long[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            jArr[i13] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return jArr;
    }

    /* JADX INFO: renamed from: n */
    public static int m21349n(int[] iArr) {
        return iArr[0] & 1;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m21350o(int i11, int[] iArr, int[] iArr2) {
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            int i13 = iArr[i12] - Integer.MIN_VALUE;
            int i14 = iArr2[i12] - Integer.MIN_VALUE;
            if (i13 < i14) {
                return false;
            }
            if (i13 > i14) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public static int m21351p(int i11, int[] iArr, int[] iArr2) {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = iArr[i12] + 1;
            iArr2[i12] = i13;
            i12++;
            if (i13 != 0) {
                while (i12 < i11) {
                    iArr2[i12] = iArr[i12];
                    i12++;
                }
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public static int m21352q(int[] iArr) {
        for (int i11 = 0; i11 < 16; i11++) {
            int i12 = iArr[i11] + 1;
            iArr[i11] = i12;
            if (i12 != 0) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: r */
    public static int m21353r(int i11, int i12, int[] iArr) {
        while (i12 < i11) {
            int i13 = iArr[i12] + 1;
            iArr[i12] = i13;
            if (i13 != 0) {
                return 0;
            }
            i12++;
        }
        return 1;
    }

    /* JADX INFO: renamed from: s */
    public static int m21354s(int i11, int i12, int[] iArr) {
        while (i12 < i11) {
            int i13 = iArr[i12] + 1;
            iArr[i12] = i13;
            if (i13 != 0) {
                return 0;
            }
            i12++;
        }
        return 1;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m21355t(int i11, int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i12 = 1; i12 < i11; i12++) {
            if (iArr[i12] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m21356u(int i11, int[] iArr) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public static int m21357v(int i11, int[] iArr, int[] iArr2) {
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            j11 = (((((long) iArr[i12]) & SeslTokenColorPrimitives.basic_token_gray_white) - (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr2[i12]))) + j11) >> 32;
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: w */
    public static int m21358w(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        long j11 = ((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = 0;
        int i14 = 0;
        do {
            int i15 = i13 + i14;
            long j13 = ((((long) iArr[i14]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr2[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + j12;
            iArr2[i15] = (int) j13;
            j12 = j13 >>> 32;
            i14++;
        } while (i14 < i11);
        return (int) j12;
    }

    /* JADX INFO: renamed from: x */
    public static int m21359x(int i11, int i12, int[] iArr, int[] iArr2) {
        int i13 = 0;
        while (i13 < i11) {
            int i14 = iArr[i13];
            iArr2[i13] = (i12 >>> 31) | (i14 << 1);
            i13++;
            i12 = i14;
        }
        return i12 >>> 31;
    }

    /* JADX INFO: renamed from: y */
    public static int m21360y(int i11, int[] iArr) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = iArr[i12];
            iArr[i12] = (i13 >>> (-2)) | (i14 << 2);
            i12++;
            i13 = i14;
        }
        return i13 >>> (-2);
    }

    /* JADX INFO: renamed from: z */
    public static int m21361z(int i11, int[] iArr, int[] iArr2) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = iArr[i12];
            iArr2[i12] = (i13 >>> (-3)) | (i14 << 3);
            i12++;
            i13 = i14;
        }
        return i13 >>> (-3);
    }
}
