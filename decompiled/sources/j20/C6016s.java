package j20;

import java.math.BigInteger;
import n20.C7462a;
import n20.C7463b;
import p143f9.C4679l;
import p271kx.C6455o;

/* JADX INFO: renamed from: j20.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C6016s extends AbstractC5996a0 {

    /* JADX INFO: renamed from: f */
    public final AbstractC6005h f26920f;

    /* JADX INFO: renamed from: s */
    public final C7463b f26921s;

    public C6016s(AbstractC6005h abstractC6005h, C7463b c7463b) {
        super(2);
        if (abstractC6005h.f26893d == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.f26920f = abstractC6005h;
        this.f26921s = c7463b;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: A */
    public final AbstractC6013p mo13721A(AbstractC6013p abstractC6013p, BigInteger bigInteger) {
        AbstractC6005h abstractC6005h = abstractC6013p.f26911a;
        AbstractC6005h abstractC6005h2 = abstractC6013p.f26911a;
        if (!this.f26920f.m13766i(abstractC6005h)) {
            throw new IllegalStateException();
        }
        BigInteger bigIntegerMod = bigInteger.mod(abstractC6005h2.f26893d);
        C7463b c7463b = this.f26921s;
        BigInteger[] bigIntegerArrM15996a = c7463b.m15996a(bigIntegerMod);
        BigInteger bigInteger2 = bigIntegerArrM15996a[0];
        BigInteger bigInteger3 = bigIntegerArrM15996a[1];
        boolean z9 = bigInteger2.signum() < 0;
        boolean z11 = bigInteger3.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger2.abs();
        BigInteger bigIntegerAbs2 = bigInteger3.abs();
        C6023z c6023zM13709C = AbstractC5996a0.m13709C(abstractC6013p, AbstractC5996a0.m13717n(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()), 8, AbstractC5996a0.f26862b));
        AbstractC6013p abstractC6013p2 = ((C7462a) abstractC6005h2.m13769q(abstractC6013p, "bc_endo", new C6455o(11, c7463b, abstractC6013p))).f31231b;
        C6023z c6023z = (C6023z) abstractC6013p2.f26911a.m13769q(abstractC6013p2, "bc_wnaf", new C4679l(23, (Object) c6023zM13709C, (Object) c7463b.f31233b, false));
        int iMin = Math.min(8, c6023zM13709C.f26940f);
        int iMin2 = Math.min(8, c6023z.f26940f);
        return AbstractC5996a0.m13719p(z9 ? c6023zM13709C.f26938d : c6023zM13709C.f26937c, z9 ? c6023zM13709C.f26937c : c6023zM13709C.f26938d, AbstractC5996a0.m13714h(iMin, bigIntegerAbs), z11 ? c6023z.f26938d : c6023z.f26937c, z11 ? c6023z.f26937c : c6023z.f26938d, AbstractC5996a0.m13714h(iMin2, bigIntegerAbs2));
    }
}
