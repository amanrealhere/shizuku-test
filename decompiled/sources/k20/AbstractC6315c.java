package k20;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: k20.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6315c {

    /* JADX INFO: renamed from: a */
    public static final int[] f27930a = {-19, -1, -1, -1, -1, -1, -1, EnumC1814f0.EDITION_MAX_VALUE};

    /* JADX INFO: renamed from: b */
    public static final int[] f27931b = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    /* JADX INFO: renamed from: a */
    public static void m14145a(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        AbstractC11889t7.m21280r(iArr, iArr2, iArr4);
        m14146b(iArr4, iArr3);
    }

    /* JADX INFO: renamed from: b */
    public static void m14146b(int[] iArr, int[] iArr2) {
        int i11 = iArr[7];
        int i12 = i11;
        int i13 = 0;
        while (i13 < 8) {
            int i14 = iArr[8 + i13];
            iArr2[i13] = (i12 >>> 31) | (i14 << 1);
            i13++;
            i12 = i14;
        }
        long j11 = ((long) 19) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        iArr2[0] = (int) j12;
        long j13 = ((((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        iArr2[1] = (int) j13;
        long j14 = ((((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        iArr2[2] = (int) j14;
        long j15 = ((((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j14 >>> 32);
        iArr2[3] = (int) j15;
        long j16 = ((((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j15 >>> 32);
        iArr2[4] = (int) j16;
        long j17 = ((((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j16 >>> 32);
        iArr2[5] = (int) j17;
        long j18 = ((((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white) * j11) + (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j17 >>> 32);
        iArr2[6] = (int) j18;
        long j19 = (j11 * (((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr[7])) + (j18 >>> 32);
        int i15 = (int) j19;
        iArr2[7] = i15;
        iArr2[7] = AbstractC11949y7.m21342g(7, (((i15 >>> 31) - (i11 >>> 31)) + (((int) (j19 >>> 32)) << 1)) * 19, iArr2) + (Integer.MAX_VALUE & i15);
        if (AbstractC11889t7.m21275m(iArr2, f27930a)) {
            m14150f(iArr2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m14147c(int i11, int[] iArr) {
        int i12 = iArr[7];
        int i13 = (i11 << 1) | (i12 >>> 31);
        iArr[7] = AbstractC11949y7.m21342g(7, i13 * 19, iArr) + (i12 & EnumC1814f0.EDITION_MAX_VALUE);
        if (AbstractC11889t7.m21275m(iArr, f27930a)) {
            m14150f(iArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m14148d(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        AbstractC11889t7.m21282t(iArr, iArr3);
        m14146b(iArr3, iArr2);
    }

    /* JADX INFO: renamed from: e */
    public static void m14149e(int i11, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        AbstractC11889t7.m21282t(iArr, iArr3);
        while (true) {
            m14146b(iArr3, iArr2);
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                AbstractC11889t7.m21282t(iArr2, iArr3);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m14150f(int[] iArr) {
        long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + 19;
        iArr[0] = (int) j11;
        long jM21353r = j11 >> 32;
        if (jM21353r != 0) {
            jM21353r = AbstractC11949y7.m21353r(7, 1, iArr);
        }
        iArr[7] = (int) (((((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white) - 2147483648L) + jM21353r);
    }

    /* JADX INFO: renamed from: g */
    public static void m14151g(int[] iArr, int[] iArr2, int[] iArr3) {
        if (AbstractC11889t7.m21283u(iArr, iArr2, iArr3) != 0) {
            long j11 = (((long) iArr3[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - 19;
            iArr3[0] = (int) j11;
            long jM21344i = j11 >> 32;
            if (jM21344i != 0) {
                jM21344i = AbstractC11949y7.m21344i(7, 1, iArr3);
            }
            iArr3[7] = (int) ((SeslTokenColorPrimitives.basic_token_gray_white & ((long) iArr3[7])) + 2147483648L + jM21344i);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m14152h(int[] iArr, int[] iArr2) {
        AbstractC11949y7.m21359x(8, 0, iArr, iArr2);
        if (AbstractC11889t7.m21275m(iArr2, f27930a)) {
            m14150f(iArr2);
        }
    }
}
