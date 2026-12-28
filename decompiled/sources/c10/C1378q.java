package c10;

import a30.AbstractC0084a;
import b50.AbstractC1068h;
import java.math.BigInteger;

/* JADX INFO: renamed from: c10.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C1378q extends AbstractC0084a {

    /* JADX INFO: renamed from: d */
    public static final BigInteger f5597d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e */
    public static final BigInteger f5598e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c */
    public final BigInteger f5599c;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (c10.C1378q.f5597d.equals(r4.modPow(r5.f5584b, r0)) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1378q(BigInteger bigInteger, C1372o c1372o) {
        super((Object) c1372o, false);
        if (c1372o != null) {
            BigInteger bigInteger2 = c1372o.f5585c;
            if (bigInteger2.bitLength() > AbstractC1068h.m2667a(16384, "org.bouncycastle.dsa.max_size")) {
                throw new IllegalArgumentException("DSA modulus out of range");
            }
            BigInteger bigInteger3 = f5598e;
            if (bigInteger3.compareTo(bigInteger) <= 0 && bigInteger2.subtract(bigInteger3).compareTo(bigInteger) >= 0) {
            }
            throw new IllegalArgumentException("y value does not appear to be in correct group");
        }
        this.f5599c = bigInteger;
    }
}
