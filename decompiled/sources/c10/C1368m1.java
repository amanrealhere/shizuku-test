package c10;

import ac.C0222h;
import b50.AbstractC1062b;
import b50.AbstractC1068h;
import d10.C3721a;
import h00.AbstractC5254o;
import i20.AbstractC5623a;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: c10.m1 */
/* JADX INFO: loaded from: classes2.dex */
public class C1368m1 extends AbstractC1333b {

    /* JADX INFO: renamed from: d */
    public static final C0222h f5570d = new C0222h((byte) 0, 2);

    /* JADX INFO: renamed from: b */
    public final BigInteger f5571b;

    /* JADX INFO: renamed from: c */
    public final BigInteger f5572c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public C1368m1(boolean z9, BigInteger bigInteger, BigInteger bigInteger2, boolean z11) {
        boolean zContainsKey;
        C3721a c3721a;
        boolean z12;
        BigInteger bigIntegerModPow;
        boolean z13;
        super(z9);
        boolean z14 = false;
        if (!z9 && !bigInteger2.testBit(0)) {
            throw new IllegalArgumentException("RSA publicExponent is even");
        }
        C0222h c0222h = f5570d;
        synchronized (c0222h) {
            zContainsKey = ((WeakHashMap) c0222h.f677c).containsKey(bigInteger);
        }
        if (!zContainsKey) {
            if (z11) {
                c0222h.m531b(bigInteger);
            } else {
                if (!bigInteger.testBit(0)) {
                    throw new IllegalArgumentException("RSA modulus is even");
                }
                if (!AbstractC1068h.m2669c("org.bouncycastle.rsa.allow_unsafe_mod")) {
                    if (AbstractC1068h.m2667a(16384, "org.bouncycastle.rsa.max_size") < bigInteger.bitLength()) {
                        throw new IllegalArgumentException("RSA modulus out of range");
                    }
                    if (AbstractC1062b.m2610h(bigInteger)) {
                        throw new IllegalArgumentException("RSA modulus has a small prime factor");
                    }
                    int iBitLength = bigInteger.bitLength() / 2;
                    int iM2667a = AbstractC1068h.m2667a(iBitLength >= 1536 ? 3 : iBitLength >= 1024 ? 4 : iBitLength >= 512 ? 7 : 50, "org.bouncycastle.rsa.max_mr_tests");
                    if (iM2667a > 0) {
                        SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
                        BigInteger bigInteger3 = AbstractC5623a.f25679a;
                        BigInteger bigInteger4 = AbstractC5623a.f25680b;
                        AbstractC5623a.m13144a(bigInteger);
                        if (secureRandomM12722b == null) {
                            throw new IllegalArgumentException("'random' cannot be null");
                        }
                        boolean z15 = true;
                        if (iM2667a < 1) {
                            throw new IllegalArgumentException("'iterations' must be > 0");
                        }
                        if (bigInteger.bitLength() != 2) {
                            if (bigInteger.testBit(0)) {
                                BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger3);
                                BigInteger bigIntegerSubtract2 = bigInteger.subtract(bigInteger4);
                                int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
                                BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= iM2667a) {
                                        c3721a = new C3721a(false);
                                        break;
                                    }
                                    BigInteger bigIntegerM2607e = AbstractC1062b.m2607e(bigInteger4, bigIntegerSubtract2, secureRandomM12722b);
                                    if (bigIntegerM2607e.gcd(bigInteger).compareTo(bigInteger3) > 0) {
                                        c3721a = new C3721a(z15);
                                        break;
                                    }
                                    BigInteger bigIntegerModPow2 = bigIntegerM2607e.modPow(bigIntegerShiftRight, bigInteger);
                                    if (bigIntegerModPow2.equals(bigInteger3) || bigIntegerModPow2.equals(bigIntegerSubtract)) {
                                        z12 = z15;
                                    } else {
                                        ?? r15 = z15;
                                        while (true) {
                                            if (r15 < lowestSetBit) {
                                                bigIntegerModPow = bigIntegerModPow2.modPow(bigInteger4, bigInteger);
                                                if (bigIntegerModPow.equals(bigIntegerSubtract)) {
                                                    z13 = true;
                                                    break;
                                                } else if (!bigIntegerModPow.equals(bigInteger3)) {
                                                    bigIntegerModPow2 = bigIntegerModPow;
                                                    r15++;
                                                }
                                            } else {
                                                bigIntegerModPow = bigIntegerModPow2;
                                            }
                                            z13 = false;
                                            break;
                                        }
                                        if (!z13) {
                                            if (!bigIntegerModPow.equals(bigInteger3)) {
                                                bigIntegerModPow2 = bigIntegerModPow.modPow(bigInteger4, bigInteger);
                                                if (bigIntegerModPow2.equals(bigInteger3)) {
                                                    bigIntegerModPow2 = bigIntegerModPow;
                                                }
                                            }
                                            if (bigIntegerModPow2.subtract(bigInteger3).gcd(bigInteger).compareTo(bigInteger3) <= 0) {
                                                c3721a = new C3721a(true);
                                                break;
                                            } else {
                                                c3721a = new C3721a(true);
                                                break;
                                            }
                                        }
                                        z12 = true;
                                    }
                                    i11++;
                                    z15 = z12;
                                }
                            } else {
                                c3721a = new C3721a(z15);
                            }
                        } else {
                            c3721a = new C3721a(z14);
                        }
                        if (!c3721a.f19902a) {
                            throw new IllegalArgumentException("RSA modulus is not composite");
                        }
                    }
                    c0222h.m531b(bigInteger);
                }
            }
        }
        this.f5571b = bigInteger;
        this.f5572c = bigInteger2;
    }
}
