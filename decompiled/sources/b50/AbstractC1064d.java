package b50;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.io.IOException;
import java.util.Arrays;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: b50.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1064d {

    /* JADX INFO: renamed from: a */
    public static final char[] f4804a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: A */
    public static IllegalArgumentException m2613A(Exception exc, String str) {
        return (IllegalArgumentException) new IllegalArgumentException(str).initCause(exc);
    }

    /* JADX INFO: renamed from: B */
    public static IllegalStateException m2614B(Exception exc, String str) {
        return (IllegalStateException) new IllegalStateException(str).initCause(exc);
    }

    /* JADX INFO: renamed from: C */
    public static void m2615C(int i11, int i12, byte[] bArr) {
        bArr[i12] = (byte) (i11 >>> 24);
        bArr[i12 + 1] = (byte) (i11 >>> 16);
        bArr[i12 + 2] = (byte) (i11 >>> 8);
        bArr[i12 + 3] = (byte) i11;
    }

    /* JADX INFO: renamed from: D */
    public static void m2616D(int i11, byte[] bArr) {
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
    }

    /* JADX INFO: renamed from: E */
    public static byte[] m2617E(int i11) {
        byte[] bArr = new byte[4];
        m2615C(i11, 0, bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: F */
    public static void m2618F(int i11, int i12, byte[] bArr) {
        bArr[i12] = (byte) i11;
        bArr[i12 + 1] = (byte) (i11 >>> 8);
        bArr[i12 + 2] = (byte) (i11 >>> 16);
        bArr[i12 + 3] = (byte) (i11 >>> 24);
    }

    /* JADX INFO: renamed from: G */
    public static void m2619G(int i11, byte[] bArr, int[] iArr) {
        for (int i12 : iArr) {
            m2618F(i12, i11, bArr);
            i11 += 4;
        }
    }

    /* JADX INFO: renamed from: H */
    public static IOException m2620H(Exception exc, String str) {
        return (IOException) new IOException(str).initCause(exc);
    }

    /* JADX INFO: renamed from: I */
    public static int m2621I(int i11, byte[] bArr) {
        return (bArr[i11 + 3] << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: J */
    public static void m2622J(int i11, byte[] bArr, int[] iArr) {
        for (int i12 = 0; i12 < iArr.length; i12++) {
            iArr[i12] = m2621I(i11, bArr);
            i11 += 4;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m2623K(byte[] bArr, int i11, int[] iArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            iArr[i12 + i14] = m2621I(i11, bArr);
            i11 += 4;
        }
    }

    /* JADX INFO: renamed from: L */
    public static int m2624L(int i11, byte[] bArr) {
        return ((bArr[i11 + 2] & 255) << 16) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8);
    }

    /* JADX INFO: renamed from: M */
    public static long m2625M(int i11, byte[] bArr) {
        return ((((long) m2621I(i11 + 4, bArr)) & SeslTokenColorPrimitives.basic_token_gray_white) << 32) | (((long) m2621I(i11, bArr)) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: N */
    public static void m2626N(int i11, byte[] bArr, long[] jArr) {
        for (int i12 = 0; i12 < jArr.length; i12++) {
            jArr[i12] = m2625M(i11, bArr);
            i11 += 8;
        }
    }

    /* JADX INFO: renamed from: O */
    public static short m2627O(int i11, byte[] bArr) {
        return (short) (((bArr[i11 + 1] & 255) << 8) | (bArr[i11] & 255));
    }

    /* JADX INFO: renamed from: P */
    public static short[] m2628P(int i11, byte[] bArr) {
        short[] sArr = new short[i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            sArr[i13] = m2627O(i12, bArr);
            i12 += 2;
        }
        return sArr;
    }

    /* JADX INFO: renamed from: Q */
    public static void m2629Q(long j11, int i11, byte[] bArr) {
        m2615C((int) (j11 >>> 32), i11, bArr);
        m2615C((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white), i11 + 4, bArr);
    }

    /* JADX INFO: renamed from: R */
    public static void m2630R(int i11, byte[] bArr, long[] jArr) {
        for (long j11 : jArr) {
            m2631S(j11, i11, bArr);
            i11 += 8;
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m2631S(long j11, int i11, byte[] bArr) {
        m2618F((int) (SeslTokenColorPrimitives.basic_token_gray_white & j11), i11, bArr);
        m2618F((int) (j11 >>> 32), i11 + 4, bArr);
    }

    /* JADX INFO: renamed from: T */
    public static byte[] m2632T(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i11 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return bArr2;
            }
            bArr2[length] = bArr[i11];
            i11++;
        }
    }

    /* JADX INFO: renamed from: U */
    public static boolean m2633U(int i11, int i12, int i13, int i14) {
        return i12 > 0 && i14 > 0 && i11 - i13 < i14 && i13 - i11 < i12;
    }

    /* JADX INFO: renamed from: V */
    public static void m2634V(short s5, byte[] bArr, int i11) {
        bArr[i11] = (byte) (s5 >>> 8);
        bArr[i11 + 1] = (byte) s5;
    }

    /* JADX INFO: renamed from: W */
    public static void m2635W(short s5, byte[] bArr, int i11) {
        bArr[i11] = (byte) s5;
        bArr[i11 + 1] = (byte) (s5 >>> 8);
    }

    /* JADX INFO: renamed from: X */
    public static void m2636X(int i11, int i12, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'buf' cannot be null");
        }
        int length = bArr.length - i11;
        if ((length | i11 | i12 | (length - i12)) >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("buf.length: ");
        AbstractC6317a.m14178v(sb2, bArr.length, ", off: ", i11, ", len: ");
        sb2.append(i12);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    /* JADX INFO: renamed from: Y */
    public static void m2637Y(int i11, int i12, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i13 = 0; i13 < 16; i13++) {
            bArr3[i12 + i13] = (byte) (bArr[i13] ^ bArr2[i11 + i13]);
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m2638Z(int i11, byte[] bArr, byte[] bArr2) {
        for (int i12 = 0; i12 < i11; i12++) {
            bArr2[i12] = (byte) (bArr2[i12] ^ bArr[i12]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2639a(byte[] bArr, byte b9) {
        if (bArr == null) {
            return new byte[]{b9};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        bArr2[length] = b9;
        return bArr2;
    }

    /* JADX INFO: renamed from: a0 */
    public static void m2640a0(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = i13 + i14;
            bArr2[i15] = (byte) (bArr2[i15] ^ bArr[i12 + i14]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2641b(Object obj, Object obj2) {
        if (obj != obj2) {
            return (obj == null || obj2 == null || !obj.equals(obj2)) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2642c(byte[] bArr, byte[] bArr2, int i11, int i12) {
        if (i11 == i12) {
            for (int i13 = 0; i13 < i11; i13++) {
                if (bArr[i13] == bArr2[i13]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static int m2643d(int i11, byte[] bArr) {
        return (bArr[i11 + 3] & 255) | (bArr[i11] << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: e */
    public static long m2644e(int i11, byte[] bArr) {
        int iM2643d = m2643d(i11, bArr);
        int iM2643d2 = m2643d(i11 + 4, bArr);
        return (((long) iM2643d2) & SeslTokenColorPrimitives.basic_token_gray_white) | ((((long) iM2643d) & SeslTokenColorPrimitives.basic_token_gray_white) << 32);
    }

    /* JADX INFO: renamed from: f */
    public static int m2645f(int i11) {
        return 32 - Integer.numberOfLeadingZeros(i11);
    }

    /* JADX INFO: renamed from: g */
    public static void m2646g(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m2647h(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    /* JADX INFO: renamed from: i */
    public static int[] m2648i(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    /* JADX INFO: renamed from: j */
    public static long[] m2649j(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            return null;
        }
        if (jArr2 == null || jArr2.length != jArr.length) {
            return (long[]) jArr.clone();
        }
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        return jArr2;
    }

    /* JADX INFO: renamed from: k */
    public static short[] m2650k(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    /* JADX INFO: renamed from: l */
    public static int m2651l(int i11, int i12) {
        int i13 = i11 - Integer.MIN_VALUE;
        int i14 = i12 - Integer.MIN_VALUE;
        if (i13 < i14) {
            return -1;
        }
        return i13 == i14 ? 0 : 1;
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m2652m(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return m2647h(bArr2);
        }
        if (bArr2 == null) {
            return m2647h(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* JADX INFO: renamed from: n */
    public static byte[] m2653n(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return m2652m(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return m2652m(bArr, bArr3);
        }
        if (bArr3 == null) {
            return m2652m(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m2654o(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null) {
            return m2653n(bArr2, bArr3, bArr4);
        }
        if (bArr2 == null) {
            return m2653n(bArr, bArr3, bArr4);
        }
        if (bArr3 == null) {
            return m2653n(bArr, bArr2, bArr4);
        }
        if (bArr4 == null) {
            return m2653n(bArr, bArr2, bArr3);
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr5, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr5, length2, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, length2 + bArr3.length, bArr4.length);
        return bArr5;
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m2655p(byte[][] bArr) {
        int length = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            length += bArr[i11].length;
        }
        byte[] bArr2 = new byte[length];
        int length2 = 0;
        for (int i12 = 0; i12 != bArr.length; i12++) {
            byte[] bArr3 = bArr[i12];
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr[i12].length;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m2656q(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (bArr == null) {
            throw new NullPointerException("'a' cannot be null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("'b' cannot be null");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i12 > bArr.length - i11) {
            throw new IndexOutOfBoundsException("'aOff' value invalid for specified length");
        }
        if (i13 > bArr2.length - i11) {
            throw new IndexOutOfBoundsException("'bOff' value invalid for specified length");
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            i14 |= bArr[i12 + i15] ^ bArr2[i13 + i15];
        }
        return i14 == 0;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m2657r(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            if (bArr == bArr2) {
                return true;
            }
            int length = bArr.length < bArr2.length ? bArr.length : bArr2.length;
            int length2 = bArr.length ^ bArr2.length;
            for (int i11 = 0; i11 != length; i11++) {
                length2 |= bArr[i11] ^ bArr2[i11];
            }
            while (length < bArr2.length) {
                byte b9 = bArr2[length];
                length2 |= b9 ^ (~b9);
                length++;
            }
            if (length2 == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static byte[] m2658s(int i11, byte[] bArr) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i11));
        return bArr2;
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m2659t(int i11, int i12, byte[] bArr) {
        int iM2662w = m2662w(i11, i12);
        byte[] bArr2 = new byte[iM2662w];
        System.arraycopy(bArr, i11, bArr2, 0, Math.min(bArr.length - i11, iM2662w));
        return bArr2;
    }

    /* JADX INFO: renamed from: u */
    public static int[] m2660u(int i11, int i12, int[] iArr) {
        int iM2662w = m2662w(i11, i12);
        int[] iArr2 = new int[iM2662w];
        System.arraycopy(iArr, i11, iArr2, 0, Math.min(iArr.length - i11, iM2662w));
        return iArr2;
    }

    /* JADX INFO: renamed from: v */
    public static String m2661v(Object obj) {
        Class<?> cls = obj == null ? null : obj.getClass();
        return cls == null ? "null" : cls.getName();
    }

    /* JADX INFO: renamed from: w */
    public static int m2662w(int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 >= 0) {
            return i13;
        }
        throw new IllegalArgumentException(i11 + " > " + i12);
    }

    /* JADX INFO: renamed from: x */
    public static int m2663x(int i11, int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int i12 = i11 + 1;
        while (true) {
            i11--;
            if (i11 < 0) {
                return i12;
            }
            i12 = (i12 * 257) ^ iArr[i11];
        }
    }

    /* JADX INFO: renamed from: y */
    public static int m2664y(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ bArr[length];
        }
    }

    /* JADX INFO: renamed from: z */
    public static int m2665z(long[] jArr, int i11) {
        if (jArr == null) {
            return 0;
        }
        int i12 = i11 + 1;
        while (true) {
            i11--;
            if (i11 < 0) {
                return i12;
            }
            long j11 = jArr[i11];
            i12 = (((i12 * 257) ^ ((int) j11)) * 257) ^ ((int) (j11 >>> 32));
        }
    }
}
