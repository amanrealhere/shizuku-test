package l20;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p545x9.AbstractC11889t7;

/* JADX INFO: renamed from: l20.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6547b {

    /* JADX INFO: renamed from: a */
    public static final int[] f28673a = {-1, -1, 0, -1, -1, -1, -1, -2};

    /* JADX INFO: renamed from: b */
    public static final int[] f28674b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    /* JADX INFO: renamed from: a */
    public static void m14588a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (AbstractC11889t7.m21263a(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && AbstractC11889t7.m21275m(iArr3, f28673a))) {
            m14589b(iArr3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14589b(int[] iArr) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + 1;
        iArr[0] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr[1] = (int) j13;
            j12 = j13 >> 32;
        }
        long j14 = ((((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - 1) + j12;
        iArr[2] = (int) j14;
        long j15 = (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + 1 + (j14 >> 32);
        iArr[3] = (int) j15;
        long j16 = j15 >> 32;
        if (j16 != 0) {
            long j17 = j16 + (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr[4] = (int) j17;
            long j18 = (j17 >> 32) + (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr[5] = (int) j18;
            long j19 = (j18 >> 32) + (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr[6] = (int) j19;
            j16 = j19 >> 32;
        }
        iArr[7] = (int) ((SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[7])) + 1 + j16);
    }

    /* JADX INFO: renamed from: c */
    public static void m14590c(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        AbstractC11889t7.m21280r(iArr, iArr2, iArr4);
        m14591d(iArr4, iArr3);
    }

    /* JADX INFO: renamed from: d */
    public static void m14591d(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[8]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((long) iArr[9]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = ((long) iArr[10]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr[11]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr[12]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr[13]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j17 = ((long) iArr[14]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j18 = ((long) iArr[15]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j19 = j13 + j14;
        long j21 = j16 + j17;
        long j22 = j21 + (j18 << 1);
        long j23 = j11 + j12 + j21;
        long j24 = j19 + j15 + j18 + j23;
        long j25 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + j24 + j16 + j17 + j18;
        iArr2[0] = (int) j25;
        long j26 = (((((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + j24) - j11) + j17 + j18 + (j25 >> 32);
        iArr2[1] = (int) j26;
        long j27 = ((((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - j23) + (j26 >> 32);
        iArr2[2] = (int) j27;
        long j28 = ((((((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + j24) - j12) - j13) + j16 + (j27 >> 32);
        iArr2[3] = (int) j28;
        long j29 = ((((((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + j24) - j19) - j11) + j17 + (j28 >> 32);
        iArr2[4] = (int) j29;
        long j31 = (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + j22 + j13 + (j29 >> 32);
        iArr2[5] = (int) j31;
        long j32 = (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + j14 + j17 + j18 + (j31 >> 32);
        iArr2[6] = (int) j32;
        long j33 = (((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + j24 + j22 + j15 + (j32 >> 32);
        iArr2[7] = (int) j33;
        m14592e((int) (j33 >> 32), iArr2);
    }

    /* JADX INFO: renamed from: e */
    public static void m14592e(int i11, int[] iArr) {
        long j11;
        if (i11 != 0) {
            long j12 = ((long) i11) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j13 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + j12;
            iArr[0] = (int) j13;
            long j14 = j13 >> 32;
            if (j14 != 0) {
                long j15 = j14 + (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr[1] = (int) j15;
                j14 = j15 >> 32;
            }
            long j16 = ((((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - j12) + j14;
            iArr[2] = (int) j16;
            long j17 = (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + j12 + (j16 >> 32);
            iArr[3] = (int) j17;
            long j18 = j17 >> 32;
            if (j18 != 0) {
                long j19 = j18 + (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr[4] = (int) j19;
                long j21 = (j19 >> 32) + (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr[5] = (int) j21;
                long j22 = (j21 >> 32) + (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr[6] = (int) j22;
                j18 = j22 >> 32;
            }
            long j23 = (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[7])) + j12 + j18;
            iArr[7] = (int) j23;
            j11 = j23 >> 32;
        } else {
            j11 = 0;
        }
        if (j11 != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && AbstractC11889t7.m21275m(iArr, f28673a))) {
            m14589b(iArr);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m14593f(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        AbstractC11889t7.m21282t(iArr, iArr3);
        m14591d(iArr3, iArr2);
    }

    /* JADX INFO: renamed from: g */
    public static void m14594g(int i11, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        AbstractC11889t7.m21282t(iArr, iArr3);
        while (true) {
            m14591d(iArr3, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                AbstractC11889t7.m21282t(iArr2, iArr3);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m14595h(int[] iArr, int[] iArr2, int[] iArr3) {
        if (AbstractC11889t7.m21283u(iArr, iArr2, iArr3) != 0) {
            long j11 = (((long) iArr3[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - 1;
            iArr3[0] = (int) j11;
            long j12 = j11 >> 32;
            if (j12 != 0) {
                long j13 = j12 + (((long) iArr3[1]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr3[1] = (int) j13;
                j12 = j13 >> 32;
            }
            long j14 = (((long) iArr3[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + 1 + j12;
            iArr3[2] = (int) j14;
            long j15 = ((((long) iArr3[3]) & SeslTokenColorPrimitives.basic_token_gray_white) - 1) + (j14 >> 32);
            iArr3[3] = (int) j15;
            long j16 = j15 >> 32;
            if (j16 != 0) {
                long j17 = j16 + (((long) iArr3[4]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr3[4] = (int) j17;
                long j18 = (j17 >> 32) + (((long) iArr3[5]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr3[5] = (int) j18;
                long j19 = (j18 >> 32) + (((long) iArr3[6]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr3[6] = (int) j19;
                j16 = j19 >> 32;
            }
            iArr3[7] = (int) (((SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr3[7])) - 1) + j16);
        }
    }
}
