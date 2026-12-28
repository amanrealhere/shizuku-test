package p625zz;

import b50.AbstractC1062b;
import g00.C5003g;
import java.math.BigInteger;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;

/* JADX INFO: renamed from: zz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C13228a extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final AbstractC8801w f48516a;

    public C13228a(int i11, BigInteger bigInteger, AbstractC8741c abstractC8741c, C5003g c5003g) {
        byte[] bArrM2605c = AbstractC1062b.m2605c((i11 + 7) / 8, bigInteger);
        C8756h c8756h = new C8756h(4);
        c8756h.m17969a(C8768l.f36675f);
        c8756h.m17969a(new C8805x0(bArrM2605c));
        c8756h.m17969a(new C8746d1(true, 0, c5003g));
        if (abstractC8741c != null) {
            c8756h.m17969a(new C8746d1(true, 1, abstractC8741c));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        this.f48516a = c8737a1;
    }

    /* JADX INFO: renamed from: q */
    public static C13228a m22702q(Object obj) {
        if (obj instanceof C13228a) {
            return (C13228a) obj;
        }
        if (obj != null) {
            return new C13228a(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f48516a;
    }

    /* JADX INFO: renamed from: r */
    public final BigInteger m22703r() {
        return new BigInteger(1, ((AbstractC8786r) this.f48516a.mo18042F(1)).f36714a);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC8792t m22704s(int i11, int i12) {
        AbstractC8801w abstractC8801w = this.f48516a;
        int size = abstractC8801w.size();
        for (int i13 = 0; i13 < size; i13++) {
            AbstractC8808z abstractC8808zM18055D = AbstractC8808z.m18055D(abstractC8801w.mo18042F(i13), i11);
            if (abstractC8808zM18055D != null) {
                return i12 < 0 ? abstractC8808zM18055D.m18059E().mo2505f() : abstractC8808zM18055D.m18057B(i12);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC8741c m22705t() {
        return (AbstractC8741c) m22704s(1, 3);
    }

    public C13228a(AbstractC8786r abstractC8786r, AbstractC8792t abstractC8792t) {
        C8756h c8756h = new C8756h(4);
        c8756h.m17969a(C8768l.f36675f);
        c8756h.m17969a(abstractC8786r);
        if (abstractC8792t != null) {
            c8756h.m17969a(new C8746d1(true, 0, abstractC8792t));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        this.f48516a = c8737a1;
    }

    public C13228a(AbstractC8801w abstractC8801w) {
        this.f48516a = abstractC8801w;
    }
}
