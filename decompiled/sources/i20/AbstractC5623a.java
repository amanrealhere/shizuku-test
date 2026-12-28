package i20;

import b50.AbstractC1062b;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: i20.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5623a {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f25679a = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: b */
    public static final BigInteger f25680b = BigInteger.valueOf(2);

    static {
        BigInteger.valueOf(3L);
    }

    /* JADX INFO: renamed from: a */
    public static void m13144a(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 1 || bigInteger.bitLength() < 2) {
            throw new IllegalArgumentException("'candidate' must be non-null and >= 2");
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m13145b(BigInteger bigInteger) {
        m13144a(bigInteger);
        int iIntValue = bigInteger.mod(BigInteger.valueOf(223092870)).intValue();
        if (iIntValue % 2 == 0 || iIntValue % 3 == 0 || iIntValue % 5 == 0 || iIntValue % 7 == 0 || iIntValue % 11 == 0 || iIntValue % 13 == 0 || iIntValue % 17 == 0 || iIntValue % 19 == 0 || iIntValue % 23 == 0) {
            return true;
        }
        int iIntValue2 = bigInteger.mod(BigInteger.valueOf(58642669)).intValue();
        if (iIntValue2 % 29 == 0 || iIntValue2 % 31 == 0 || iIntValue2 % 37 == 0 || iIntValue2 % 41 == 0 || iIntValue2 % 43 == 0) {
            return true;
        }
        int iIntValue3 = bigInteger.mod(BigInteger.valueOf(600662303)).intValue();
        if (iIntValue3 % 47 == 0 || iIntValue3 % 53 == 0 || iIntValue3 % 59 == 0 || iIntValue3 % 61 == 0 || iIntValue3 % 67 == 0) {
            return true;
        }
        int iIntValue4 = bigInteger.mod(BigInteger.valueOf(33984931)).intValue();
        if (iIntValue4 % 71 == 0 || iIntValue4 % 73 == 0 || iIntValue4 % 79 == 0 || iIntValue4 % 83 == 0) {
            return true;
        }
        int iIntValue5 = bigInteger.mod(BigInteger.valueOf(89809099)).intValue();
        if (iIntValue5 % 89 == 0 || iIntValue5 % 97 == 0 || iIntValue5 % 101 == 0 || iIntValue5 % Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER == 0) {
            return true;
        }
        int iIntValue6 = bigInteger.mod(BigInteger.valueOf(167375713)).intValue();
        if (iIntValue6 % 107 == 0 || iIntValue6 % 109 == 0 || iIntValue6 % 113 == 0 || iIntValue6 % 127 == 0) {
            return true;
        }
        int iIntValue7 = bigInteger.mod(BigInteger.valueOf(371700317)).intValue();
        if (iIntValue7 % 131 == 0 || iIntValue7 % 137 == 0 || iIntValue7 % 139 == 0 || iIntValue7 % 149 == 0) {
            return true;
        }
        int iIntValue8 = bigInteger.mod(BigInteger.valueOf(645328247)).intValue();
        if (iIntValue8 % 151 == 0 || iIntValue8 % 157 == 0 || iIntValue8 % 163 == 0 || iIntValue8 % 167 == 0) {
            return true;
        }
        int iIntValue9 = bigInteger.mod(BigInteger.valueOf(1070560157)).intValue();
        if (iIntValue9 % 173 == 0 || iIntValue9 % 179 == 0 || iIntValue9 % LlmServiceConst.Error.Code.DEVICE_WATCH_DATA_LAYER_ERROR == 0 || iIntValue9 % 191 == 0) {
            return true;
        }
        int iIntValue10 = bigInteger.mod(BigInteger.valueOf(1596463769)).intValue();
        return iIntValue10 % 193 == 0 || iIntValue10 % 197 == 0 || iIntValue10 % 199 == 0 || iIntValue10 % 211 == 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m13146c(BigInteger bigInteger, SecureRandom secureRandom, int i11) {
        m13144a(bigInteger);
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        }
        if (bigInteger.bitLength() != 2) {
            if (bigInteger.testBit(0)) {
                BigInteger bigInteger2 = f25679a;
                BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
                BigInteger bigInteger3 = f25680b;
                BigInteger bigIntegerSubtract2 = bigInteger.subtract(bigInteger3);
                int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
                BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
                loop0: for (int i12 = 0; i12 < i11; i12++) {
                    BigInteger bigIntegerModPow = AbstractC1062b.m2607e(bigInteger3, bigIntegerSubtract2, secureRandom).modPow(bigIntegerShiftRight, bigInteger);
                    if (!bigIntegerModPow.equals(bigInteger2) && !bigIntegerModPow.equals(bigIntegerSubtract)) {
                        for (int i13 = 1; i13 < lowestSetBit; i13++) {
                            bigIntegerModPow = bigIntegerModPow.modPow(bigInteger3, bigInteger);
                            if (bigIntegerModPow.equals(bigIntegerSubtract)) {
                                continue;
                            } else {
                                if (bigIntegerModPow.equals(bigInteger2)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
