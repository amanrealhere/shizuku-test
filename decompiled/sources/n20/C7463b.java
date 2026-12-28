package n20;

import bz.C1234h;
import j20.AbstractC6001d;
import java.math.BigInteger;
import p271kx.C6455o;
import p522w9.AbstractC11004cg;
import tm.C9809a;

/* JADX INFO: renamed from: n20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7463b {

    /* JADX INFO: renamed from: a */
    public final C6455o f31232a;

    /* JADX INFO: renamed from: b */
    public final C9809a f31233b;

    public C7463b(AbstractC6001d abstractC6001d, C6455o c6455o) {
        this.f31232a = c6455o;
        this.f31233b = new C9809a(20, abstractC6001d.mo13760j((BigInteger) c6455o.f28242b));
    }

    /* JADX INFO: renamed from: a */
    public final BigInteger[] m15996a(BigInteger bigInteger) {
        C1234h c1234h = (C1234h) this.f31232a.f28243c;
        int i11 = c1234h.f5162b;
        BigInteger bigIntegerM20355a = AbstractC11004cg.m20355a(i11, bigInteger, (BigInteger) c1234h.f5167g);
        BigInteger bigIntegerM20355a2 = AbstractC11004cg.m20355a(i11, bigInteger, (BigInteger) c1234h.f5168h);
        return new BigInteger[]{bigInteger.subtract(bigIntegerM20355a.multiply((BigInteger) c1234h.f5163c).add(bigIntegerM20355a2.multiply((BigInteger) c1234h.f5165e))), bigIntegerM20355a.multiply((BigInteger) c1234h.f5164d).add(bigIntegerM20355a2.multiply((BigInteger) c1234h.f5166f)).negate()};
    }
}
