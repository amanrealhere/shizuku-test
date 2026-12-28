package p545x9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.p7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11841p7 {
    /* JADX INFO: renamed from: a */
    public static int m21152a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr3[0] = (int) j11;
        long j12 = (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j11 >>> 32);
        iArr3[1] = (int) j12;
        long j13 = (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        iArr3[2] = (int) j13;
        long j14 = (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr3[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        iArr3[3] = (int) j14;
        return (int) (j14 >>> 32);
    }

    /* JADX INFO: renamed from: b */
    public static void m21153b(int i11, int[] iArr, int[] iArr2) {
        iArr2[i11] = iArr[0];
        iArr2[i11 + 1] = iArr[1];
        iArr2[i11 + 2] = iArr[2];
        iArr2[i11 + 3] = iArr[3];
    }

    /* JADX INFO: renamed from: c */
    public static void m21154c(int i11, long[] jArr, long[] jArr2) {
        jArr2[i11] = jArr[0];
        jArr2[i11 + 1] = jArr[1];
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21155d(int[] iArr, int[] iArr2) {
        for (int i11 = 3; i11 >= 0; i11--) {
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

    /* JADX INFO: renamed from: e */
    public static boolean m21156e(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 4; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21157f(int[] iArr) {
        for (int i11 = 0; i11 < 4; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static void m21158g(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = iArr2[0];
        long j12 = SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = j11 & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 1;
        long j14 = ((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j17 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j18 = j17 * j13;
        iArr3[0] = (int) j18;
        long j19 = (j17 * j14) + (j18 >>> 32);
        iArr3[1] = (int) j19;
        long j21 = (j17 * j15) + (j19 >>> 32);
        iArr3[2] = (int) j21;
        long j22 = (j17 * j16) + (j21 >>> 32);
        iArr3[3] = (int) j22;
        iArr3[4] = (int) (j22 >>> 32);
        for (int i12 = 4; i11 < i12; i12 = 4) {
            long j23 = ((long) iArr[i11]) & j12;
            long j24 = (j23 * j13) + (((long) iArr3[i11]) & j12);
            iArr3[i11] = (int) j24;
            int i13 = i11 + 1;
            long j25 = j12;
            long j26 = (j23 * j14) + (((long) iArr3[i13]) & j25) + (j24 >>> 32);
            iArr3[i13] = (int) j26;
            int i14 = i11 + 2;
            long j27 = (j23 * j15) + (((long) iArr3[i14]) & j25) + (j26 >>> 32);
            iArr3[i14] = (int) j27;
            long j28 = j27 >>> 32;
            int i15 = i11 + 3;
            long j29 = (j23 * j16) + (((long) iArr3[i15]) & j25) + j28;
            iArr3[i15] = (int) j29;
            iArr3[i11 + 4] = (int) (j29 >>> 32);
            i11 = i13;
            j12 = j25;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m21159h(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 8;
        int i12 = 0;
        int i13 = 3;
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
                int i17 = i16 >>> 31;
                long j19 = ((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j21 = ((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j22 = ((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j23 = (j19 * j11) + j17 + (j18 >>> 32);
                int i18 = (int) j23;
                iArr2[2] = i17 | (i18 << 1);
                long jM17543d = AbstractC8471a.m17543d(j19, j16, j23 >>> 32, j21);
                long j24 = j22 + (jM17543d >>> 32);
                long j25 = jM17543d & SeslTokenColorPrimitives.basic_token_gray_white;
                long j26 = ((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white;
                long j27 = (((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j24 >>> 32);
                long j28 = j24 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j29 = (((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j27 >>> 32);
                long j31 = j27 & SeslTokenColorPrimitives.basic_token_gray_white;
                long j32 = (j11 * j26) + j25;
                int i19 = (int) j32;
                iArr2[3] = (i18 >>> 31) | (i19 << 1);
                long jM17543d2 = AbstractC8471a.m17543d(j26, j16, j32 >>> 32, j28);
                long jM17543d3 = AbstractC8471a.m17543d(j26, j19, jM17543d2 >>> 32, j31);
                long j33 = j29 + (jM17543d3 >>> 32);
                long j34 = jM17543d3 & SeslTokenColorPrimitives.basic_token_gray_white;
                int i21 = (int) jM17543d2;
                iArr2[4] = (i19 >>> 31) | (i21 << 1);
                int i22 = i21 >>> 31;
                int i23 = (int) j34;
                iArr2[5] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) j33;
                iArr2[6] = i24 | (i25 << 1);
                iArr2[7] = (i25 >>> 31) | ((iArr2[7] + ((int) (j33 >>> 32))) << 1);
                return;
            }
            i13 = i14;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m21160i(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr3[0] = (int) j11;
        long j12 = ((((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j11 >> 32);
        iArr3[1] = (int) j12;
        long j13 = ((((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j12 >> 32);
        iArr3[2] = (int) j13;
        long j14 = ((((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j13 >> 32);
        iArr3[3] = (int) j14;
        return (int) (j14 >> 32);
    }
}
