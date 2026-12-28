package j20;

import java.math.BigInteger;
import p143f9.C4679l;

/* JADX INFO: renamed from: j20.x */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6021x {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f26926a;

    /* JADX INFO: renamed from: b */
    public static final BigInteger f26927b;

    /* JADX INFO: renamed from: c */
    public static final C4679l[] f26928c;

    /* JADX INFO: renamed from: d */
    public static final byte[][] f26929d;

    /* JADX INFO: renamed from: e */
    public static final C4679l[] f26930e;

    /* JADX INFO: renamed from: f */
    public static final byte[][] f26931f;

    static {
        BigInteger bigInteger = InterfaceC5995a.f26860y0;
        BigInteger bigIntegerNegate = bigInteger.negate();
        f26926a = bigIntegerNegate;
        f26927b = InterfaceC5995a.f26861z0.negate();
        BigInteger bigInteger2 = InterfaceC5995a.f26856A0;
        BigInteger bigIntegerNegate2 = bigInteger2.negate();
        BigInteger bigInteger3 = InterfaceC5995a.f26859x0;
        int i11 = 24;
        boolean z9 = false;
        f26928c = new C4679l[]{null, new C4679l(i11, bigInteger, bigInteger3, z9), null, new C4679l(i11, bigIntegerNegate2, bigIntegerNegate, z9), null, new C4679l(i11, bigIntegerNegate, bigIntegerNegate, z9), null, new C4679l(i11, bigInteger, bigIntegerNegate, z9), null, new C4679l(i11, bigIntegerNegate, bigInteger, z9), null, new C4679l(i11, bigInteger, bigInteger, z9), null, new C4679l(i11, bigInteger2, bigInteger, z9), null, new C4679l(i11, bigIntegerNegate, bigInteger3, z9)};
        f26929d = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};
        int i12 = 24;
        f26930e = new C4679l[]{null, new C4679l(i12, bigInteger, bigInteger3, z9), null, new C4679l(i12, bigIntegerNegate2, bigInteger, z9), null, new C4679l(i12, bigIntegerNegate, bigInteger, z9), null, new C4679l(i12, bigInteger, bigInteger, z9), null, new C4679l(i12, bigIntegerNegate, bigIntegerNegate, z9), null, new C4679l(i12, bigInteger, bigIntegerNegate, z9), null, new C4679l(i12, bigInteger2, bigIntegerNegate, z9), null, new C4679l(i12, bigIntegerNegate, bigInteger3, z9)};
        f26931f = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};
    }

    /* JADX INFO: renamed from: a */
    public static C6020w m13837a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b9, int i11) {
        int i12 = (i11 + 5) / 2;
        BigInteger bigIntegerMultiply = bigInteger2.multiply(bigInteger.shiftRight(((i11 - (i12 + 10)) - 2) + b9));
        BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigInteger3.multiply(bigIntegerMultiply.shiftRight(i11)));
        BigInteger bigIntegerShiftRight = bigIntegerAdd.shiftRight(i12);
        if (bigIntegerAdd.testBit(i12 - 1)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(InterfaceC5995a.f26860y0);
        }
        return new C6020w(10, bigIntegerShiftRight);
    }

    /* JADX INFO: renamed from: b */
    public static BigInteger[] m13838b(byte b9, int i11, boolean z9) {
        BigInteger bigInteger;
        BigInteger bigIntegerSubtract;
        if (b9 != 1 && b9 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        if (z9) {
            bigInteger = InterfaceC5995a.f26861z0;
            bigIntegerSubtract = BigInteger.valueOf(b9);
        } else {
            bigInteger = InterfaceC5995a.f26859x0;
            bigIntegerSubtract = InterfaceC5995a.f26860y0;
        }
        int i12 = 1;
        while (i12 < i11) {
            i12++;
            BigInteger bigInteger2 = bigIntegerSubtract;
            bigIntegerSubtract = (b9 < 0 ? bigIntegerSubtract.negate() : bigIntegerSubtract).subtract(bigInteger.shiftLeft(1));
            bigInteger = bigInteger2;
        }
        return new BigInteger[]{bigInteger, bigIntegerSubtract};
    }

    /* JADX INFO: renamed from: c */
    public static BigInteger[] m13839c(AbstractC5999c abstractC5999c) {
        int i11;
        if (!abstractC5999c.mo13751u()) {
            throw new IllegalArgumentException("si is defined for Koblitz curves only");
        }
        int iMo13761l = abstractC5999c.mo13761l();
        int iIntValue = abstractC5999c.f26891b.mo13729L().intValue();
        BigInteger bigInteger = abstractC5999c.f26894e;
        byte b9 = (byte) (iIntValue == 0 ? -1 : 1);
        if (bigInteger != null) {
            if (bigInteger.equals(InterfaceC5995a.f26861z0)) {
                i11 = 1;
            } else if (bigInteger.equals(InterfaceC5995a.f26857B0)) {
                i11 = 2;
            }
            BigInteger[] bigIntegerArrM13838b = m13838b(b9, (iMo13761l + 3) - iIntValue, false);
            if (b9 == 1) {
                bigIntegerArrM13838b[0] = bigIntegerArrM13838b[0].negate();
                bigIntegerArrM13838b[1] = bigIntegerArrM13838b[1].negate();
            }
            BigInteger bigInteger2 = InterfaceC5995a.f26860y0;
            return new BigInteger[]{bigInteger2.add(bigIntegerArrM13838b[1]).shiftRight(i11), bigInteger2.add(bigIntegerArrM13838b[0]).shiftRight(i11).negate()};
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }
}
