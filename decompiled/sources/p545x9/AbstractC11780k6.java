package p545x9;

import b50.AbstractC1064d;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Arrays;
import l00.C6479c0;
import o00.C7725e0;
import p257k3.AbstractC6317a;
import q00.C8486p;

/* JADX INFO: renamed from: x9.k6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11780k6 {
    /* JADX INFO: renamed from: a */
    public static void m21085a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11) {
        System.arraycopy(iArr, iArr.length - 16, iArr2, 0, 16);
        int length = iArr.length >>> 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i11 * 2; i14 > 0; i14--) {
            for (int length2 = iArr3.length - 1; length2 >= 0; length2--) {
                iArr3[length2] = iArr2[length2] ^ iArr[i12 + length2];
            }
            C7725e0.m16302i(8, iArr3, iArr2);
            System.arraycopy(iArr2, 0, iArr4, i13, 16);
            i13 = (length + i12) - i13;
            i12 += 16;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21086b(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (iArr2 != null) {
                Arrays.fill(iArr2, 0);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21087c(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i12 >>> i13;
        int i16 = 1 << i13;
        int i17 = i15 - 1;
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i12) - i13;
        int i18 = i14 * 32;
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[i18];
        int[] iArr5 = new int[i18];
        int[][] iArr6 = new int[i16][];
        try {
            System.arraycopy(iArr, i11, iArr5, 0, i18);
            int i19 = 0;
            while (i19 < i16) {
                int[] iArr7 = new int[i15 * i18];
                iArr6[i19] = iArr7;
                int i21 = iNumberOfTrailingZeros;
                int i22 = i16;
                int i23 = 0;
                for (int i24 = 0; i24 < i15; i24 += 2) {
                    System.arraycopy(iArr5, 0, iArr7, i23, i18);
                    int i25 = i23 + i18;
                    m21085a(iArr5, iArr2, iArr3, iArr4, i14);
                    System.arraycopy(iArr4, 0, iArr7, i25, i18);
                    i23 = i25 + i18;
                    m21085a(iArr4, iArr2, iArr3, iArr5, i14);
                }
                i19++;
                iNumberOfTrailingZeros = i21;
                i16 = i22;
            }
            int i26 = iNumberOfTrailingZeros;
            int i27 = i12 - 1;
            for (int i28 = 0; i28 < i12; i28++) {
                int i29 = iArr5[i18 - 16] & i27;
                System.arraycopy(iArr6[i29 >>> i26], (i29 & i17) * i18, iArr4, 0, i18);
                for (int i31 = i18 - 1; i31 >= 0; i31--) {
                    iArr4[i31] = iArr4[i31] ^ iArr5[i31];
                }
                m21085a(iArr4, iArr2, iArr3, iArr5, i14);
            }
            System.arraycopy(iArr5, 0, iArr, i11, i18);
            m21086b(iArr6);
            m21086b(new int[][]{iArr5, iArr2, iArr3, iArr4});
        } catch (Throwable th2) {
            m21086b(iArr6);
            m21086b(new int[][]{iArr5, iArr2, iArr3, iArr4});
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m21088d(int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new IllegalArgumentException("Passphrase P must be provided.");
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException("Salt S must be provided.");
        }
        if (i11 <= 1 || ((i11 - 1) & i11) != 0) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and a power of 2");
        }
        if (i12 == 1 && i11 >= 65536) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and < 65536.");
        }
        if (i12 < 1) {
            throw new IllegalArgumentException("Block size r must be >= 1.");
        }
        int i15 = i12 * 128;
        int i16 = EnumC1814f0.EDITION_MAX_VALUE / (i12 * SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
        if (i13 < 1 || i13 > i16) {
            throw new IllegalArgumentException(AbstractC6317a.m14167k("Parallelisation parameter p must be >= 1 and <= ", " (based on block size r of ", ")", i16, i12));
        }
        if (i14 < 1) {
            throw new IllegalArgumentException("Generated key length dkLen must be >= 1.");
        }
        C8486p c8486p = new C8486p(new C6479c0());
        c8486p.m12704u(1, bArr, bArr2);
        byte[] bArr3 = c8486p.mo12688e(i13 * i15 * 8).f5653a;
        int[] iArr = null;
        try {
            int length = bArr3.length >>> 2;
            iArr = new int[length];
            AbstractC1064d.m2622J(0, bArr3, iArr);
            int i17 = 0;
            for (int i18 = i11 * i12; i11 - i17 > 2 && i18 > 1024; i18 >>>= 1) {
                i17++;
            }
            int i19 = i15 >>> 2;
            for (int i21 = 0; i21 < length; i21 += i19) {
                m21087c(i21, i11, i17, i12, iArr);
            }
            AbstractC1064d.m2619G(0, bArr3, iArr);
            C8486p c8486p2 = new C8486p(new C6479c0());
            c8486p2.m12704u(1, bArr, bArr3);
            byte[] bArr4 = c8486p2.mo12688e(i14 * 8).f5653a;
            Arrays.fill(bArr3, (byte) 0);
            Arrays.fill(iArr, 0);
            return bArr4;
        } catch (Throwable th2) {
            if (bArr3 != null) {
                Arrays.fill(bArr3, (byte) 0);
            }
            if (iArr != null) {
                Arrays.fill(iArr, 0);
            }
            throw th2;
        }
    }
}
