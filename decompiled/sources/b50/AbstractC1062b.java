package b50;

import com.samsung.android.sdk.cover.ScoverState;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: b50.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1062b {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f4799a = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: b */
    public static final BigInteger f4800b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: c */
    public static final BigInteger f4801c = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: d */
    public static final BigInteger f4802d = BigInteger.valueOf(3);

    /* JADX INFO: renamed from: e */
    public static final BigInteger f4803e = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* JADX INFO: renamed from: a */
    public static boolean m2603a(int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        byte[] bArrM2605c = m2605c(i11, bigInteger);
        byte[] bArrM2605c2 = m2605c(i11, bigInteger2);
        boolean zM2657r = AbstractC1064d.m2657r(bArrM2605c, bArrM2605c2);
        Arrays.fill(bArrM2605c, (byte) 0);
        Arrays.fill(bArrM2605c2, (byte) 0);
        return zM2657r;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX INFO: renamed from: b */
    public static void m2604b(int i11, int i12, BigInteger bigInteger, byte[] bArr) {
        int i13;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i12) {
            System.arraycopy(byteArray, 0, bArr, i11, i12);
            return;
        }
        if (byteArray[0] == 0) {
            i13 = byteArray.length == 1 ? 0 : 1;
        }
        int length = byteArray.length - i13;
        if (length > i12) {
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        int i14 = (i12 - length) + i11;
        Arrays.fill(bArr, i11, i14, (byte) 0);
        System.arraycopy(byteArray, i13, bArr, i14, length);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m2605c(int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i11) {
            return byteArray;
        }
        int i12 = 0;
        if (byteArray[0] == 0 && byteArray.length != 1) {
            i12 = 1;
        }
        int length = byteArray.length - i12;
        if (length > i11) {
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        byte[] bArr = new byte[i11];
        System.arraycopy(byteArray, i12, bArr, i11 - length, length);
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public static BigInteger m2606d(int i11, SecureRandom secureRandom) {
        if (i11 < 1) {
            throw new IllegalArgumentException("bitLength must be at least 1");
        }
        int i12 = (i11 + 7) / 8;
        byte[] bArr = new byte[i12];
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & ((byte) (ScoverState.TYPE_NFC_SMART_COVER >>> ((i12 * 8) - i11))));
        return new BigInteger(1, bArr);
    }

    /* JADX INFO: renamed from: e */
    public static BigInteger m2607e(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger bigIntegerM2606d;
        int iCompareTo = bigInteger.compareTo(bigInteger2);
        if (iCompareTo >= 0) {
            if (iCompareTo <= 0) {
                return bigInteger;
            }
            throw new IllegalArgumentException("'min' may not be greater than 'max'");
        }
        if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
            bigIntegerM2606d = m2607e(f4799a, bigInteger2.subtract(bigInteger), secureRandom);
        } else {
            for (int i11 = 0; i11 < 1000; i11++) {
                BigInteger bigIntegerM2606d2 = m2606d(bigInteger2.bitLength(), secureRandom);
                if (bigIntegerM2606d2.compareTo(bigInteger) >= 0 && bigIntegerM2606d2.compareTo(bigInteger2) <= 0) {
                    return bigIntegerM2606d2;
                }
            }
            bigIntegerM2606d = m2606d(bigInteger2.subtract(bigInteger).bitLength() - 1, secureRandom);
        }
        return bigIntegerM2606d.add(bigInteger);
    }

    /* JADX INFO: renamed from: f */
    public static BigInteger m2608f(int i11, int i12, byte[] bArr) {
        if (i11 != 0 || i12 != bArr.length) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }

    /* JADX INFO: renamed from: g */
    public static int m2609g(BigInteger bigInteger) {
        if (bigInteger.equals(f4799a)) {
            return 1;
        }
        return (bigInteger.bitLength() + 7) / 8;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m2610h(BigInteger bigInteger) {
        int iM2645f;
        boolean zM21139h = false;
        if (!bigInteger.testBit(0)) {
            return true;
        }
        int iBitLength = bigInteger.bitLength();
        BigInteger bigIntegerMod = f4803e;
        if (iBitLength < bigIntegerMod.bitLength()) {
            bigIntegerMod = bigInteger;
            bigInteger = bigIntegerMod;
        }
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigIntegerMod.signum() < 0 || bigIntegerMod.bitLength() > bigInteger.bitLength()) {
            bigIntegerMod = bigIntegerMod.mod(bigInteger);
        }
        if (bigIntegerMod.equals(f4800b)) {
            zM21139h = true;
        } else {
            int iBitLength2 = bigInteger.bitLength();
            int[] iArrM21347l = AbstractC11949y7.m21347l(iBitLength2, bigInteger);
            int[] iArrM21347l2 = AbstractC11949y7.m21347l(iBitLength2, bigIntegerMod);
            int length = iArrM21347l.length;
            int i11 = length * 32;
            int i12 = length - 1;
            int iNumberOfLeadingZeros = i11 - Integer.numberOfLeadingZeros(iArrM21347l[i12]);
            int iM21145n = (iNumberOfLeadingZeros + 29) / 30;
            while (true) {
                if (i12 < 0) {
                    iM2645f = 0;
                    break;
                }
                int i13 = iArrM21347l2[i12];
                if (i13 != 0) {
                    iM2645f = AbstractC1064d.m2645f(i13) + (i12 * 32);
                    break;
                }
                i12--;
            }
            int i14 = iNumberOfLeadingZeros - iM2645f;
            int[] iArr = new int[4];
            int[] iArr2 = new int[iM21145n];
            int[] iArr3 = new int[iM21145n];
            int[] iArr4 = new int[iM21145n];
            AbstractC11829o7.m21137f(iNumberOfLeadingZeros, iArrM21347l2, iArr3);
            AbstractC11829o7.m21137f(iNumberOfLeadingZeros, iArrM21347l, iArr4);
            System.arraycopy(iArr4, 0, iArr2, 0, iM21145n);
            int iM21136e = -i14;
            int i15 = (int) (((((long) iNumberOfLeadingZeros) * 188898) + ((long) (iNumberOfLeadingZeros < 46 ? 308405 : 181188))) >>> 16);
            while (!AbstractC11829o7.m21139h(iM21145n, 0, iArr3)) {
                if (i14 < i15) {
                    i14 += 30;
                    iM21136e = AbstractC11829o7.m21136e(iM21136e, iArr2[0], iArr3[0], iArr);
                    AbstractC11829o7.m21147p(iM21145n, iArr2, iArr3, iArr);
                    iM21145n = AbstractC11829o7.m21145n(iM21145n, iArr2, iArr3);
                }
            }
            if ((iArr2[iM21145n - 1] >> 31) < 0) {
                AbstractC11829o7.m21144m(iM21145n, iArr2);
            }
            zM21139h = AbstractC11829o7.m21139h(iM21145n, 1, iArr2);
        }
        return !zM21139h;
    }

    /* JADX INFO: renamed from: i */
    public static BigInteger m2611i(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigInteger2.signum() < 0 || bigInteger2.bitLength() > bigInteger.bitLength()) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        int iBitLength = bigInteger.bitLength();
        int[] iArrM21347l = AbstractC11949y7.m21347l(iBitLength, bigInteger);
        int[] iArrM21347l2 = AbstractC11949y7.m21347l(iBitLength, bigInteger2);
        int length = iArrM21347l.length;
        int[] iArr = new int[length];
        if (AbstractC11829o7.m21142k(iArrM21347l, iArrM21347l2, iArr) != 0) {
            return AbstractC11949y7.m21335E(length, iArr);
        }
        throw new ArithmeticException("BigInteger not invertible.");
    }

    /* JADX INFO: renamed from: j */
    public static BigInteger m2612j(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        BigInteger bigInteger3 = f4800b;
        if (bigInteger.equals(bigInteger3)) {
            return f4799a;
        }
        if (bigInteger2.signum() < 0 || bigInteger2.bitLength() > bigInteger.bitLength()) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        if (bigInteger2.equals(bigInteger3)) {
            return bigInteger3;
        }
        int iBitLength = bigInteger.bitLength();
        int[] iArrM21347l = AbstractC11949y7.m21347l(iBitLength, bigInteger);
        int[] iArrM21347l2 = AbstractC11949y7.m21347l(iBitLength, bigInteger2);
        int length = iArrM21347l.length;
        int[] iArr = new int[length];
        if (AbstractC11829o7.m21143l(iArrM21347l, iArrM21347l2, iArr)) {
            return AbstractC11949y7.m21335E(length, iArr);
        }
        throw new ArithmeticException("BigInteger not invertible.");
    }
}
