package j20;

import b50.AbstractC1062b;
import b50.AbstractC1068h;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;
import q00.AbstractC8471a;
import q20.AbstractC8496b;
import q20.C8497c;
import q20.C8498d;
import q20.C8499e;

/* JADX INFO: renamed from: j20.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5999c extends AbstractC6005h {

    /* JADX INFO: renamed from: i */
    public BigInteger[] f26873i;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC5999c(int i11, int i12, int i13, int i14) {
        if (i11 > AbstractC1068h.m2667a(1142, "org.bouncycastle.ec.max_f2m_field_size")) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "field size out of range: "));
        }
        int[] iArr = (i13 | i14) == 0 ? new int[]{0, i12, i11} : new int[]{0, i12, i13, i14, i11};
        C8499e c8499e = AbstractC8496b.f36011a;
        if (iArr[0] != 0) {
            throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
        }
        for (int i15 = 1; i15 < iArr.length; i15++) {
            if (iArr[i15] <= iArr[i15 - 1]) {
                throw new IllegalArgumentException("Polynomial exponents must be monotonically increasing");
            }
        }
        super(new C8498d(AbstractC8496b.f36011a, new C8497c(iArr)));
        this.f26873i = null;
        if (AbstractC1068h.m2669c("org.bouncycastle.ec.disable")) {
            throw new UnsupportedOperationException("F2M disabled by \"org.bouncycastle.ec.disable\"");
        }
        if (AbstractC1068h.m2669c("org.bouncycastle.ec.disable_f2m")) {
            throw new UnsupportedOperationException("F2M disabled by \"org.bouncycastle.ec.disable_f2m\"");
        }
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: d */
    public final AbstractC6013p mo13747d(BigInteger bigInteger, BigInteger bigInteger2) {
        AbstractC5996a0 abstractC5996a0Mo13760j = mo13760j(bigInteger);
        AbstractC5996a0 abstractC5996a0Mo13760j2 = mo13760j(bigInteger2);
        int i11 = this.f26895f;
        if (i11 == 5 || i11 == 6) {
            if (!abstractC5996a0Mo13760j.mo13740t()) {
                abstractC5996a0Mo13760j2 = abstractC5996a0Mo13760j2.mo13733f(abstractC5996a0Mo13760j).mo13730a(abstractC5996a0Mo13760j);
            } else if (!abstractC5996a0Mo13760j2.mo13724F().equals(this.f26892c)) {
                throw new IllegalArgumentException();
            }
        }
        return mo13758e(abstractC5996a0Mo13760j, abstractC5996a0Mo13760j2);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: h */
    public final AbstractC6013p mo13748h(int i11, BigInteger bigInteger) {
        AbstractC5996a0 abstractC5996a0Mo13730a;
        AbstractC5996a0 abstractC5996a0Mo13760j = mo13760j(bigInteger);
        if (abstractC5996a0Mo13760j.mo13740t()) {
            abstractC5996a0Mo13730a = this.f26892c.mo13723E();
        } else {
            AbstractC5996a0 abstractC5996a0M13752v = m13752v(abstractC5996a0Mo13760j.mo13724F().mo13738q().mo13744x(this.f26892c).mo13730a(this.f26891b).mo13730a(abstractC5996a0Mo13760j));
            if (abstractC5996a0M13752v != null) {
                if (abstractC5996a0M13752v.mo13728K() != (i11 == 1)) {
                    abstractC5996a0M13752v = abstractC5996a0M13752v.mo13731b();
                }
                int i12 = this.f26895f;
                abstractC5996a0Mo13730a = (i12 == 5 || i12 == 6) ? abstractC5996a0M13752v.mo13730a(abstractC5996a0Mo13760j) : abstractC5996a0M13752v.mo13744x(abstractC5996a0Mo13760j);
            } else {
                abstractC5996a0Mo13730a = null;
            }
        }
        if (abstractC5996a0Mo13730a != null) {
            return mo13758e(abstractC5996a0Mo13760j, abstractC5996a0Mo13730a);
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: o */
    public final boolean mo13749o(BigInteger bigInteger) {
        return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= mo13761l();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public final AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        BigInteger bigIntegerM2606d;
        BigInteger bigIntegerM2606d2;
        int iMo13761l = mo13761l();
        do {
            bigIntegerM2606d = AbstractC1062b.m2606d(iMo13761l, secureRandom);
        } while (bigIntegerM2606d.signum() <= 0);
        AbstractC5996a0 abstractC5996a0Mo13760j = mo13760j(bigIntegerM2606d);
        do {
            bigIntegerM2606d2 = AbstractC1062b.m2606d(iMo13761l, secureRandom);
        } while (bigIntegerM2606d2.signum() <= 0);
        return abstractC5996a0Mo13760j.mo13744x(mo13760j(bigIntegerM2606d2));
    }

    /* JADX INFO: renamed from: u */
    public boolean mo13751u() {
        if (this.f26893d == null || this.f26894e == null || !this.f26892c.mo13739s()) {
            return false;
        }
        return this.f26891b.mo13740t() || this.f26891b.mo13739s();
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC5996a0 m13752v(AbstractC5996a0 abstractC5996a0) {
        AbstractC5996a0 abstractC5996a0Mo13730a;
        AbstractC6006i abstractC6006i = (AbstractC6006i) abstractC5996a0;
        boolean zMo13772N = abstractC6006i.mo13772N();
        if (zMo13772N && abstractC6006i.mo13773O() != 0) {
            return null;
        }
        int iMo13761l = mo13761l();
        if ((iMo13761l & 1) != 0) {
            AbstractC5996a0 abstractC5996a0Mo13771M = abstractC6006i.mo13771M();
            if (zMo13772N || abstractC5996a0Mo13771M.mo13724F().mo13730a(abstractC5996a0Mo13771M).mo13730a(abstractC5996a0).mo13740t()) {
                return abstractC5996a0Mo13771M;
            }
            return null;
        }
        if (abstractC5996a0.mo13740t()) {
            return abstractC5996a0;
        }
        AbstractC5996a0 abstractC5996a0Mo13760j = mo13760j(InterfaceC5995a.f26859x0);
        Random random = new Random();
        do {
            AbstractC5996a0 abstractC5996a0Mo13760j2 = mo13760j(new BigInteger(iMo13761l, random));
            AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0;
            abstractC5996a0Mo13730a = abstractC5996a0Mo13760j;
            for (int i11 = 1; i11 < iMo13761l; i11++) {
                AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a2.mo13724F();
                abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13724F().mo13730a(abstractC5996a0Mo13724F.mo13744x(abstractC5996a0Mo13760j2));
                abstractC5996a0Mo13730a2 = abstractC5996a0Mo13724F.mo13730a(abstractC5996a0);
            }
            if (!abstractC5996a0Mo13730a2.mo13740t()) {
                return null;
            }
        } while (abstractC5996a0Mo13730a.mo13724F().mo13730a(abstractC5996a0Mo13730a).mo13740t());
        return abstractC5996a0Mo13730a;
    }
}
