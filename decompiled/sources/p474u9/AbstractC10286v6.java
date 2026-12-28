package p474u9;

import java.math.RoundingMode;
import p091dc.AbstractC3988a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: u9.v6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10286v6 {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r0 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r4 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r4 < 0) goto L19;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m19548a(int i11, int i12) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i12 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i13 = i11 / i12;
        int i14 = i11 - (i12 * i13);
        if (i14 != 0) {
            int i15 = ((i11 ^ i12) >> 31) | 1;
            switch (AbstractC3988a.f20751a[roundingMode.ordinal()]) {
                case 1:
                    if (i14 != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                case 2:
                    return i13;
                case 3:
                    break;
                case 4:
                    return i13 + i15;
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i14);
                    int iAbs2 = iAbs - (Math.abs(i12) - iAbs);
                    if (iAbs2 == 0) {
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    }
                    return i13;
                default:
                    throw new AssertionError();
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: b */
    public static int m19549b(int i11) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i11 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "x (", ") must be > 0"));
        }
        switch (AbstractC3988a.f20751a[roundingMode.ordinal()]) {
            case 1:
                if (!((i11 > 0) & (((i11 + (-1)) & i11) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i11 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i11))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i11);
    }
}
