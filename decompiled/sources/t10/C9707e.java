package t10;

import b50.AbstractC1064d;
import java.math.BigInteger;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: t10.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9707e extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final byte[] f40071a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f40072b;

    /* JADX INFO: renamed from: c */
    public final BigInteger f40073c;

    /* JADX INFO: renamed from: d */
    public final BigInteger f40074d;

    /* JADX INFO: renamed from: e */
    public final BigInteger f40075e;

    public C9707e(AbstractC8801w abstractC8801w) {
        if (abstractC8801w.size() != 4 && abstractC8801w.size() != 5) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801w, new StringBuilder("invalid sequence: size = ")));
        }
        this.f40071a = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801w.mo18042F(0)).f36714a);
        this.f40072b = C8768l.m17994B(abstractC8801w.mo18042F(1)).m17999D();
        this.f40073c = C8768l.m17994B(abstractC8801w.mo18042F(2)).m17999D();
        this.f40074d = C8768l.m17994B(abstractC8801w.mo18042F(3)).m17999D();
        this.f40075e = abstractC8801w.size() == 5 ? C8768l.m17994B(abstractC8801w.mo18042F(4)).m17999D() : null;
    }

    /* JADX INFO: renamed from: q */
    public static C9707e m18991q(Object obj) {
        if (obj instanceof C9707e) {
            return (C9707e) obj;
        }
        if (obj != null) {
            return new C9707e(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(5);
        c8756h.m17969a(new C8805x0(this.f40071a));
        c8756h.m17969a(new C8768l(this.f40072b));
        c8756h.m17969a(new C8768l(this.f40073c));
        c8756h.m17969a(new C8768l(this.f40074d));
        BigInteger bigInteger = this.f40075e;
        if (bigInteger != null) {
            c8756h.m17969a(new C8768l(bigInteger));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9707e(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f40071a = AbstractC1064d.m2647h(bArr);
        this.f40072b = bigInteger;
        this.f40073c = bigInteger2;
        this.f40074d = bigInteger3;
        this.f40075e = bigInteger4;
    }
}
