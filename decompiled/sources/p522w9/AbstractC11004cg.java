package p522w9;

import j20.InterfaceC5995a;
import java.math.BigInteger;

/* JADX INFO: renamed from: w9.cg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11004cg {
    /* JADX INFO: renamed from: a */
    public static BigInteger m20355a(int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        boolean z9 = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i11 - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i11);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(InterfaceC5995a.f26860y0);
        }
        return z9 ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }
}
