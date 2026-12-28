package g10;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c10.AbstractC1393v;
import c10.C1347f1;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import h00.AbstractC5254o;
import h00.InterfaceC5238g;
import h00.InterfaceC5256p;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6014q;
import java.math.BigInteger;
import java.security.SecureRandom;
import p522w9.AbstractC11345v0;

/* JADX INFO: renamed from: g10.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5018c implements InterfaceC5256p {

    /* JADX INFO: renamed from: c */
    public static final BigInteger f23653c = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public AbstractC1393v f23654a;

    /* JADX INFO: renamed from: b */
    public SecureRandom f23655b;

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: a */
    public final void mo208a(boolean z9, InterfaceC5238g interfaceC5238g) {
        SecureRandom secureRandomM12722b = null;
        if (z9) {
            if (interfaceC5238g instanceof C1347f1) {
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                secureRandomM12722b = c1347f1.f5521a;
                interfaceC5238g = c1347f1.f5522b;
            }
            this.f23654a = (C1399x) interfaceC5238g;
            if (secureRandomM12722b == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
        } else {
            this.f23654a = (C1402y) interfaceC5238g;
        }
        this.f23655b = secureRandomM12722b;
        AbstractC11345v0.m20592a("DSTU4145", this.f23654a, z9);
        AbstractC5254o.m12721a();
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: f */
    public final BigInteger[] mo213f(byte[] bArr) {
        C1384s c1384s = this.f23654a.f5659b;
        AbstractC6005h abstractC6005h = c1384s.f5640a;
        BigInteger bigInteger = new BigInteger(1, AbstractC1064d.m2632T(bArr));
        int iMo13761l = abstractC6005h.mo13761l();
        int iBitLength = bigInteger.bitLength();
        BigInteger bigInteger2 = f23653c;
        if (iBitLength > iMo13761l) {
            bigInteger = bigInteger.mod(bigInteger2.shiftLeft(iMo13761l));
        }
        AbstractC5996a0 abstractC5996a0Mo13760j = abstractC6005h.mo13760j(bigInteger);
        if (abstractC5996a0Mo13760j.mo13740t()) {
            abstractC5996a0Mo13760j = abstractC6005h.mo13760j(bigInteger2);
        }
        BigInteger bigInteger3 = c1384s.f5643d;
        BigInteger bigInteger4 = ((C1399x) this.f23654a).f5673c;
        C6014q c6014q = new C6014q(0);
        while (true) {
            BigInteger bigInteger5 = BigInteger.ONE;
            BigInteger bigIntegerM2607e = AbstractC1062b.m2607e(bigInteger5, bigInteger3.subtract(bigInteger5), this.f23655b);
            AbstractC6013p abstractC6013pM13816p = c6014q.m13743w(c1384s.f5642c, bigIntegerM2607e).m13816p();
            abstractC6013pM13816p.m13806b();
            AbstractC5996a0 abstractC5996a0 = abstractC6013pM13816p.f26912b;
            if (!abstractC5996a0.mo13740t()) {
                BigInteger bigIntegerMo13729L = abstractC5996a0Mo13760j.mo13744x(abstractC5996a0).mo13729L();
                int iBitLength2 = bigInteger3.bitLength() - 1;
                if (bigIntegerMo13729L.bitLength() > iBitLength2) {
                    bigIntegerMo13729L = bigIntegerMo13729L.mod(bigInteger2.shiftLeft(iBitLength2));
                }
                if (bigIntegerMo13729L.signum() != 0) {
                    BigInteger bigIntegerMod = bigIntegerMo13729L.multiply(bigInteger4).add(bigIntegerM2607e).mod(bigInteger3);
                    if (bigIntegerMod.signum() != 0) {
                        return new BigInteger[]{bigIntegerMo13729L, bigIntegerMod};
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: g */
    public final boolean mo214g(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        if (bigInteger.signum() <= 0 || bigInteger2.signum() <= 0) {
            return false;
        }
        C1384s c1384s = this.f23654a.f5659b;
        BigInteger bigInteger3 = c1384s.f5643d;
        if (bigInteger.compareTo(bigInteger3) >= 0 || bigInteger2.compareTo(bigInteger3) >= 0) {
            return false;
        }
        AbstractC6005h abstractC6005h = c1384s.f5640a;
        BigInteger bigInteger4 = new BigInteger(1, AbstractC1064d.m2632T(bArr));
        int iMo13761l = abstractC6005h.mo13761l();
        int iBitLength = bigInteger4.bitLength();
        BigInteger bigInteger5 = f23653c;
        if (iBitLength > iMo13761l) {
            bigInteger4 = bigInteger4.mod(bigInteger5.shiftLeft(iMo13761l));
        }
        AbstractC5996a0 abstractC5996a0Mo13760j = abstractC6005h.mo13760j(bigInteger4);
        if (abstractC5996a0Mo13760j.mo13740t()) {
            abstractC5996a0Mo13760j = abstractC6005h.mo13760j(bigInteger5);
        }
        AbstractC6013p abstractC6013pM13816p = AbstractC5996a0.m13711J(c1384s.f5642c, bigInteger2, ((C1402y) this.f23654a).f5684c, bigInteger).m13816p();
        if (abstractC6013pM13816p.m13813l()) {
            return false;
        }
        abstractC6013pM13816p.m13806b();
        BigInteger bigIntegerMo13729L = abstractC5996a0Mo13760j.mo13744x(abstractC6013pM13816p.f26912b).mo13729L();
        int iBitLength2 = bigInteger3.bitLength() - 1;
        if (bigIntegerMo13729L.bitLength() > iBitLength2) {
            bigIntegerMo13729L = bigIntegerMo13729L.mod(bigInteger5.shiftLeft(iBitLength2));
        }
        return bigIntegerMo13729L.compareTo(bigInteger) == 0;
    }

    @Override // h00.InterfaceC5256p
    public final BigInteger getOrder() {
        return this.f23654a.f5659b.f5643d;
    }
}
