package p522w9;

import j20.AbstractC6005h;
import java.math.BigInteger;

/* JADX INFO: renamed from: w9.pc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11246pc {
    /* JADX INFO: renamed from: a */
    public static int m20524a(AbstractC6005h abstractC6005h) {
        int iMo13761l = (abstractC6005h.mo13761l() + 1) / 2;
        if (iMo13761l > 256) {
            return 256;
        }
        return iMo13761l;
    }

    /* JADX INFO: renamed from: b */
    public static int m20525b(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        if (iBitLength < 2048) {
            return iBitLength >= 1024 ? 80 : 20;
        }
        if (iBitLength < 3072) {
            return 112;
        }
        if (iBitLength >= 7680) {
            return iBitLength >= 15360 ? 256 : 192;
        }
        return 128;
    }
}
