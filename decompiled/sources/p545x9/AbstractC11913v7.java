package p545x9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.v7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11913v7 {
    /* JADX INFO: renamed from: a */
    public static void m21305a(int[] iArr, int[] iArr2, int[] iArr3) {
        AbstractC11865r7.m21205o(iArr, iArr2, iArr3);
        long j11 = ((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j12 = ((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = ((long) iArr2[8]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j14 = ((long) iArr2[9]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j15 = ((long) iArr2[10]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j16 = ((long) iArr2[11]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j17 = ((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white;
        long j18 = j17 * j11;
        iArr3[12] = (int) j18;
        long j19 = (j17 * j12) + (j18 >>> 32);
        iArr3[13] = (int) j19;
        long j21 = (j17 * j13) + (j19 >>> 32);
        iArr3[14] = (int) j21;
        long j22 = (j17 * j14) + (j21 >>> 32);
        iArr3[15] = (int) j22;
        long j23 = (j17 * j15) + (j22 >>> 32);
        iArr3[16] = (int) j23;
        long j24 = (j17 * j16) + (j23 >>> 32);
        iArr3[17] = (int) j24;
        iArr3[18] = (int) (j24 >>> 32);
        int i11 = 12;
        int i12 = 1;
        while (i12 < 6) {
            int i13 = i11 + 1;
            int i14 = i12;
            long j25 = ((long) iArr[6 + i12]) & SeslTokenColorPrimitives.basic_token_gray_white;
            long j26 = j13;
            long j27 = (j25 * j11) + (((long) iArr3[i13]) & SeslTokenColorPrimitives.basic_token_gray_white);
            iArr3[i13] = (int) j27;
            int i15 = i11 + 2;
            long j28 = (j25 * j12) + (((long) iArr3[i15]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j27 >>> 32);
            iArr3[i15] = (int) j28;
            int i16 = i11 + 3;
            long j29 = (j25 * j26) + (((long) iArr3[i16]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j28 >>> 32);
            iArr3[i16] = (int) j29;
            int i17 = i11 + 4;
            long j31 = (j25 * j14) + (((long) iArr3[i17]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j29 >>> 32);
            iArr3[i17] = (int) j31;
            int i18 = i11 + 5;
            long j32 = (j25 * j15) + (((long) iArr3[i18]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j31 >>> 32);
            iArr3[i18] = (int) j32;
            int i19 = i11 + 6;
            long j33 = (j25 * j16) + (((long) iArr3[i19]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j32 >>> 32);
            iArr3[i19] = (int) j33;
            iArr3[i11 + 7] = (int) (j33 >>> 32);
            i12 = i14 + 1;
            i11 = i13;
            j13 = j26;
        }
        int iM21194d = AbstractC11865r7.m21194d(iArr3, iArr3);
        int iM21193c = AbstractC11865r7.m21193c(18, 12, iArr3, iArr3, AbstractC11865r7.m21193c(0, 6, iArr3, iArr3, 0) + iM21194d) + iM21194d;
        int[] iArr4 = new int[6];
        int[] iArr5 = new int[6];
        boolean z9 = AbstractC11865r7.m21197g(iArr, iArr, iArr4) != AbstractC11865r7.m21197g(iArr2, iArr2, iArr5);
        int[] iArr6 = new int[12];
        AbstractC11865r7.m21205o(iArr4, iArr5, iArr6);
        AbstractC11949y7.m21341f(24, iM21193c + (z9 ? AbstractC11949y7.m21339d(12, 6, iArr6, iArr3) : AbstractC11949y7.m21333C(12, 6, iArr6, iArr3)), 18, iArr3);
    }

    /* JADX INFO: renamed from: b */
    public static void m21306b(int[] iArr, int[] iArr2) {
        AbstractC11865r7.m21207q(iArr, iArr2);
        long j11 = iArr[6];
        long j12 = SeslTokenColorPrimitives.basic_token_gray_white;
        long j13 = j11 & SeslTokenColorPrimitives.basic_token_gray_white;
        int i11 = 5;
        int i12 = 12;
        int i13 = 0;
        while (true) {
            int i14 = i11 - 1;
            long j14 = ((long) iArr[i11 + 6]) & j12;
            long j15 = j14 * j14;
            long j16 = j12;
            iArr2[i12 + 11] = ((int) (j15 >>> 33)) | (i13 << 31);
            int i15 = i12 - 2;
            iArr2[i12 + 10] = (int) (j15 >>> 1);
            i13 = (int) j15;
            if (i14 <= 0) {
                long j17 = j13 * j13;
                iArr2[12] = (int) j17;
                long j18 = ((long) iArr[7]) & j16;
                long j19 = ((long) iArr2[14]) & j16;
                long j21 = (j18 * j13) + ((((long) (i13 << 31)) & j16) | (j17 >>> 33));
                int i16 = (int) j21;
                iArr2[13] = (i16 << 1) | (((int) (j17 >>> 32)) & 1);
                long j22 = ((long) iArr[8]) & j16;
                long j23 = ((long) iArr2[15]) & j16;
                long j24 = ((long) iArr2[16]) & j16;
                long j25 = (j22 * j13) + j19 + (j21 >>> 32);
                int i17 = (int) j25;
                iArr2[14] = (i17 << 1) | (i16 >>> 31);
                long jM17543d = AbstractC8471a.m17543d(j22, j18, j25 >>> 32, j23);
                long j26 = j24 + (jM17543d >>> 32);
                long j27 = ((long) iArr[9]) & j16;
                long j28 = (((long) iArr2[17]) & j16) + (j26 >>> 32);
                long j29 = (((long) iArr2[18]) & j16) + (j28 >>> 32);
                long j31 = (j27 * j13) + (jM17543d & j16);
                int i18 = (int) j31;
                iArr2[15] = (i17 >>> 31) | (i18 << 1);
                long jM17543d2 = AbstractC8471a.m17543d(j27, j18, j31 >>> 32, j26 & j16);
                long jM17543d3 = AbstractC8471a.m17543d(j27, j22, jM17543d2 >>> 32, j28 & j16);
                long j32 = j29 + (jM17543d3 >>> 32);
                long j33 = jM17543d3 & j16;
                long j34 = ((long) iArr[10]) & j16;
                long j35 = (((long) iArr2[19]) & j16) + (j32 >>> 32);
                long j36 = j32 & j16;
                long j37 = (((long) iArr2[20]) & j16) + (j35 >>> 32);
                long j38 = j35 & j16;
                long j39 = (j34 * j13) + (jM17543d2 & j16);
                int i19 = (int) j39;
                iArr2[16] = (i19 << 1) | (i18 >>> 31);
                long jM17543d4 = AbstractC8471a.m17543d(j34, j18, j39 >>> 32, j33);
                long jM17543d5 = AbstractC8471a.m17543d(j34, j22, jM17543d4 >>> 32, j36);
                long jM17543d6 = AbstractC8471a.m17543d(j34, j27, jM17543d5 >>> 32, j38);
                long j41 = jM17543d5 & j16;
                long j42 = j37 + (jM17543d6 >>> 32);
                long j43 = jM17543d6 & j16;
                long j44 = ((long) iArr[11]) & j16;
                long j45 = (((long) iArr2[21]) & j16) + (j42 >>> 32);
                long j46 = j42 & j16;
                long j47 = (((long) iArr2[22]) & j16) + (j45 >>> 32);
                long j48 = j45 & j16;
                long j49 = (j44 * j13) + (jM17543d4 & j16);
                int i21 = (int) j49;
                iArr2[17] = (i19 >>> 31) | (i21 << 1);
                int i22 = i21 >>> 31;
                long jM17543d7 = AbstractC8471a.m17543d(j44, j18, j49 >>> 32, j41);
                long jM17543d8 = AbstractC8471a.m17543d(j44, j22, jM17543d7 >>> 32, j43);
                long jM17543d9 = AbstractC8471a.m17543d(j44, j27, jM17543d8 >>> 32, j46);
                long jM17543d10 = AbstractC8471a.m17543d(j44, j34, jM17543d9 >>> 32, j48);
                long j51 = j47 + (jM17543d10 >>> 32);
                int i23 = (int) jM17543d7;
                iArr2[18] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) jM17543d8;
                iArr2[19] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) jM17543d9;
                iArr2[20] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) jM17543d10;
                iArr2[21] = i28 | (i29 << 1);
                int i31 = i29 >>> 31;
                int i32 = (int) j51;
                iArr2[22] = i31 | (i32 << 1);
                iArr2[23] = ((iArr2[23] + ((int) (j51 >>> 32))) << 1) | (i32 >>> 31);
                int iM21194d = AbstractC11865r7.m21194d(iArr2, iArr2);
                int iM21193c = AbstractC11865r7.m21193c(18, 12, iArr2, iArr2, AbstractC11865r7.m21193c(0, 6, iArr2, iArr2, 0) + iM21194d) + iM21194d;
                int[] iArr3 = new int[6];
                AbstractC11865r7.m21197g(iArr, iArr, iArr3);
                int[] iArr4 = new int[12];
                AbstractC11865r7.m21207q(iArr3, iArr4);
                AbstractC11949y7.m21341f(24, AbstractC11949y7.m21333C(12, 6, iArr4, iArr2) + iM21193c, 18, iArr2);
                return;
            }
            i12 = i15;
            i11 = i14;
            j12 = j16;
        }
    }
}
