package q00;

import b50.AbstractC1062b;
import c10.C1369n;
import c10.C1372o;
import c10.C1375p;
import c10.C1378q;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import j20.AbstractC5996a0;
import java.math.BigInteger;
import java.security.SecureRandom;
import p522w9.AbstractC11246pc;

/* JADX INFO: renamed from: q00.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8478h implements InterfaceC5228b {

    /* JADX INFO: renamed from: b */
    public static final BigInteger f35958b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public C1369n f35959a;

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public final void mo2525K(C5236f c5236f) {
        C1369n c1369n = (C1369n) c5236f;
        this.f35959a = c1369n;
        AbstractC11246pc.m20525b(c1369n.f5573c.f5585c);
        C1372o c1372o = this.f35959a.f5573c;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public final C5250m mo2526u() {
        BigInteger bigIntegerM2607e;
        C1369n c1369n = this.f35959a;
        C1372o c1372o = c1369n.f5573c;
        BigInteger bigInteger = c1372o.f5584b;
        SecureRandom secureRandom = c1369n.f24422a;
        int iBitLength = bigInteger.bitLength() >>> 2;
        do {
            BigInteger bigInteger2 = f35958b;
            bigIntegerM2607e = AbstractC1062b.m2607e(bigInteger2, bigInteger.subtract(bigInteger2), secureRandom);
        } while (AbstractC5996a0.m13716l(bigIntegerM2607e) < iBitLength);
        return new C5250m(new C1378q(c1372o.f5583a.modPow(bigIntegerM2607e, c1372o.f5585c), c1372o), new C1375p(bigIntegerM2607e, c1372o));
    }
}
