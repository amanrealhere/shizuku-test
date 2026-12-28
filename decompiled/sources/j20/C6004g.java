package j20;

import ac.C0222h;
import b50.AbstractC1068h;
import h00.AbstractC5254o;
import i20.AbstractC5623a;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: j20.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6004g extends AbstractC6001d {

    /* JADX INFO: renamed from: l */
    public static final Set f26885l = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: m */
    public static final C0222h f26886m = new C0222h((byte) 0, 2);

    /* JADX INFO: renamed from: i */
    public BigInteger f26887i;

    /* JADX INFO: renamed from: j */
    public BigInteger f26888j;

    /* JADX INFO: renamed from: k */
    public C6012o f26889k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    public C6004g(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, boolean z9) {
        boolean zContainsKey;
        int iM19435a;
        super(bigInteger);
        Set set = f26885l;
        if (z9) {
            set.add(bigInteger);
        } else if (!set.contains(bigInteger)) {
            C0222h c0222h = f26886m;
            synchronized (c0222h) {
                zContainsKey = ((WeakHashMap) c0222h.f677c).containsKey(bigInteger);
            }
            if (!zContainsKey) {
                int iM2667a = AbstractC1068h.m2667a(1042, "org.bouncycastle.ec.fp_max_size");
                int iM2667a2 = AbstractC1068h.m2667a(100, "org.bouncycastle.ec.fp_certainty");
                int iBitLength = bigInteger.bitLength();
                if (iM2667a < iBitLength) {
                    throw new IllegalArgumentException("Fp q value out of range");
                }
                if (!AbstractC5623a.m13145b(bigInteger)) {
                    SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
                    if (iBitLength >= 1536) {
                        if (iM2667a2 <= 100) {
                            iM19435a = 3;
                        } else if (iM2667a2 <= 128) {
                            iM19435a = 4;
                        } else {
                            iM19435a = AbstractC10177l0.m19435a(iM2667a2, 127, 2, 4);
                        }
                    } else if (iBitLength >= 1024) {
                        if (iM2667a2 <= 100) {
                            iM19435a = 4;
                        } else if (iM2667a2 <= 112) {
                            iM19435a = 5;
                        } else {
                            iM19435a = AbstractC10177l0.m19435a(iM2667a2, 111, 2, 5);
                        }
                    } else if (iBitLength < 512) {
                        iM19435a = iM2667a2 <= 80 ? 40 : AbstractC10177l0.m19435a(iM2667a2, 79, 2, 40);
                    } else if (iM2667a2 <= 80) {
                        iM19435a = 5;
                    } else {
                        iM19435a = iM2667a2 <= 100 ? 7 : AbstractC10177l0.m19435a(iM2667a2, 99, 2, 7);
                    }
                    if (AbstractC5623a.m13146c(bigInteger, secureRandomM12722b, iM19435a)) {
                        c0222h.m531b(bigInteger);
                    }
                }
                throw new IllegalArgumentException("Fp q value not prime");
            }
        }
        this.f26887i = bigInteger;
        int iBitLength2 = bigInteger.bitLength();
        AbstractC5996a0 abstractC5996a0 = null;
        this.f26888j = (iBitLength2 < 96 || bigInteger.shiftRight(iBitLength2 + (-64)).longValue() != -1) ? null : InterfaceC5995a.f26860y0.shiftLeft(iBitLength2).subtract(bigInteger);
        this.f26889k = new C6012o(this, abstractC5996a0, abstractC5996a0, 0);
        this.f26891b = mo13760j(bigInteger2);
        this.f26892c = mo13760j(bigInteger3);
        this.f26893d = bigInteger4;
        this.f26894e = bigInteger5;
        this.f26895f = 4;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        BigInteger bigInteger = this.f26887i;
        BigInteger bigInteger2 = this.f26888j;
        AbstractC5996a0 abstractC5996a0 = this.f26891b;
        AbstractC5996a0 abstractC5996a1 = this.f26892c;
        BigInteger bigInteger3 = this.f26893d;
        BigInteger bigInteger4 = this.f26894e;
        C6004g c6004g = new C6004g(bigInteger);
        c6004g.f26887i = bigInteger;
        c6004g.f26888j = bigInteger2;
        AbstractC5996a0 abstractC5996a2 = null;
        c6004g.f26889k = new C6012o(c6004g, abstractC5996a2, abstractC5996a2, 0);
        c6004g.f26891b = abstractC5996a0;
        c6004g.f26892c = abstractC5996a1;
        c6004g.f26893d = bigInteger3;
        c6004g.f26894e = bigInteger4;
        c6004g.f26895f = 4;
        return c6004g;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, 0);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 0);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        BigInteger bigInteger2 = this.f26887i;
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(bigInteger2) >= 0) {
            throw new IllegalArgumentException("x value invalid for Fp field element");
        }
        return new C6009l(bigInteger2, this.f26888j, bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return this.f26887i.bitLength();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f26889k;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: n */
    public final AbstractC6013p mo13764n(AbstractC6013p abstractC6013p) {
        int i11;
        return (this == abstractC6013p.f26911a || this.f26895f != 2 || abstractC6013p.m13813l() || !((i11 = abstractC6013p.f26911a.f26895f) == 2 || i11 == 3 || i11 == 4)) ? super.mo13764n(abstractC6013p) : new C6012o(this, mo13760j(abstractC6013p.f26912b.mo13729L()), mo13760j(abstractC6013p.f26913c.mo13729L()), new AbstractC5996a0[]{mo13760j(abstractC6013p.f26914d[0].mo13729L())}, 0);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 0 || i11 == 1 || i11 == 2 || i11 == 4;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return this.f26887i;
    }
}
