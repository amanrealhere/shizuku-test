package c10;

import h00.C5236f;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: c10.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1365l1 extends C5236f {

    /* JADX INFO: renamed from: c */
    public final BigInteger f5565c;

    /* JADX INFO: renamed from: d */
    public final int f5566d;

    public C1365l1(BigInteger bigInteger, SecureRandom secureRandom, int i11, int i12) {
        super(i11, secureRandom);
        if (i11 < 12) {
            throw new IllegalArgumentException("key strength too small");
        }
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("public exponent cannot be even");
        }
        this.f5565c = bigInteger;
        this.f5566d = i12;
    }
}
