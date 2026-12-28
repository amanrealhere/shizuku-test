package c10;

import b50.AbstractC1064d;
import g00.C5005i;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.InterfaceC5995a;
import java.math.BigInteger;

/* JADX INFO: renamed from: c10.s */
/* JADX INFO: loaded from: classes2.dex */
public class C1384s implements InterfaceC5995a {

    /* JADX INFO: renamed from: a */
    public final AbstractC6005h f5640a;

    /* JADX INFO: renamed from: b */
    public final byte[] f5641b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6013p f5642c;

    /* JADX INFO: renamed from: d */
    public final BigInteger f5643d;

    /* JADX INFO: renamed from: e */
    public final BigInteger f5644e;

    /* JADX INFO: renamed from: f */
    public BigInteger f5645f;

    public C1384s(C5005i c5005i) {
        this(c5005i.f23591b.f23586a, c5005i.f23592c.m12423q(), c5005i.f23593d, c5005i.f23594e, c5005i.m12420r());
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6013p m3060a(AbstractC6005h abstractC6005h, AbstractC6013p abstractC6013p) {
        if (abstractC6013p == null) {
            throw new NullPointerException("Point cannot be null");
        }
        if (!abstractC6005h.m13766i(abstractC6013p.f26911a)) {
            throw new IllegalArgumentException("Point must be on the same curve");
        }
        AbstractC6013p abstractC6013pM13816p = abstractC6005h.mo13764n(abstractC6013p).m13816p();
        if (abstractC6013pM13816p.m13813l()) {
            throw new IllegalArgumentException("Point at infinity");
        }
        if (abstractC6013pM13816p.m13812k(false, true)) {
            return abstractC6013pM13816p;
        }
        throw new IllegalArgumentException("Point not on curve");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1384s)) {
            return false;
        }
        C1384s c1384s = (C1384s) obj;
        return this.f5640a.m13766i(c1384s.f5640a) && this.f5642c.m13807d(c1384s.f5642c) && this.f5643d.equals(c1384s.f5643d);
    }

    public final int hashCode() {
        return this.f5643d.hashCode() ^ ((((this.f5640a.hashCode() ^ 1028) * 257) ^ this.f5642c.hashCode()) * 257);
    }

    public C1384s(AbstractC6005h abstractC6005h, AbstractC6013p abstractC6013p, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f5645f = null;
        if (abstractC6005h == null) {
            throw new NullPointerException("curve");
        }
        if (bigInteger == null) {
            throw new NullPointerException("n");
        }
        this.f5640a = abstractC6005h;
        this.f5642c = m3060a(abstractC6005h, abstractC6013p);
        this.f5643d = bigInteger;
        this.f5644e = bigInteger2;
        this.f5641b = AbstractC1064d.m2647h(bArr);
    }
}
