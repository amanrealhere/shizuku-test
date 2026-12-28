package j20;

import b50.AbstractC1062b;
import java.math.BigInteger;
import java.security.SecureRandom;
import q20.AbstractC8496b;
import q20.C8499e;

/* JADX INFO: renamed from: j20.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6001d extends AbstractC6005h {
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC6001d(BigInteger bigInteger) {
        C8499e c8499e;
        C8499e c8499e2 = AbstractC8496b.f36011a;
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (iBitLength < 3) {
            BigInteger bigInteger2 = AbstractC1062b.f4799a;
            int iIntValueExact = bigInteger.intValueExact();
            if (iIntValueExact == 2) {
                c8499e = AbstractC8496b.f36011a;
            } else if (iIntValueExact != 3) {
                c8499e = new C8499e(bigInteger);
            } else {
                c8499e = AbstractC8496b.f36012b;
            }
        } else {
            c8499e = new C8499e(bigInteger);
        }
        super(c8499e);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: h */
    public final AbstractC6013p mo13748h(int i11, BigInteger bigInteger) {
        AbstractC5996a0 abstractC5996a0Mo13760j = mo13760j(bigInteger);
        AbstractC5996a0 abstractC5996a0Mo13723E = abstractC5996a0Mo13760j.mo13724F().mo13730a(this.f26891b).mo13744x(abstractC5996a0Mo13760j).mo13730a(this.f26892c).mo13723E();
        if (abstractC5996a0Mo13723E == null) {
            throw new IllegalArgumentException("Invalid point compression");
        }
        if (abstractC5996a0Mo13723E.mo13728K() != (i11 == 1)) {
            abstractC5996a0Mo13723E = abstractC5996a0Mo13723E.mo13722B();
        }
        return mo13758e(abstractC5996a0Mo13760j, abstractC5996a0Mo13723E);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: o */
    public final boolean mo13749o(BigInteger bigInteger) {
        return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(mo13753u()) < 0;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        BigInteger bigIntegerM2606d;
        BigInteger bigIntegerMo13753u = mo13753u();
        while (true) {
            bigIntegerM2606d = AbstractC1062b.m2606d(bigIntegerMo13753u.bitLength(), secureRandom);
            if (bigIntegerM2606d.signum() > 0 && bigIntegerM2606d.compareTo(bigIntegerMo13753u) < 0) {
                break;
            }
        }
        AbstractC5996a0 abstractC5996a0Mo13760j = mo13760j(bigIntegerM2606d);
        while (true) {
            BigInteger bigIntegerM2606d2 = AbstractC1062b.m2606d(bigIntegerMo13753u.bitLength(), secureRandom);
            if (bigIntegerM2606d2.signum() > 0 && bigIntegerM2606d2.compareTo(bigIntegerMo13753u) < 0) {
                return abstractC5996a0Mo13760j.mo13744x(mo13760j(bigIntegerM2606d2));
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract BigInteger mo13753u();
}
