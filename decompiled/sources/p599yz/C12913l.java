package p599yz;

import b50.AbstractC1064d;
import f00.C4469b;
import java.math.BigInteger;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8799v0;
import p410qz.C8805x0;

/* JADX INFO: renamed from: yz.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C12913l extends AbstractC8774n {

    /* JADX INFO: renamed from: e */
    public static final C4469b f47707e = new C4469b(InterfaceC12916o.f47779s1, C8799v0.f36735b);

    /* JADX INFO: renamed from: a */
    public final AbstractC8786r f47708a;

    /* JADX INFO: renamed from: b */
    public final C8768l f47709b;

    /* JADX INFO: renamed from: c */
    public final C8768l f47710c;

    /* JADX INFO: renamed from: d */
    public final C4469b f47711d;

    public C12913l(AbstractC8801w abstractC8801w) {
        Enumeration enumerationMo18043G = abstractC8801w.mo18043G();
        this.f47708a = (AbstractC8786r) enumerationMo18043G.nextElement();
        this.f47709b = (C8768l) enumerationMo18043G.nextElement();
        if (!enumerationMo18043G.hasMoreElements()) {
            this.f47710c = null;
            this.f47711d = null;
            return;
        }
        Object objNextElement = enumerationMo18043G.nextElement();
        if (objNextElement instanceof C8768l) {
            this.f47710c = C8768l.m17994B(objNextElement);
            objNextElement = enumerationMo18043G.hasMoreElements() ? enumerationMo18043G.nextElement() : null;
        } else {
            this.f47710c = null;
        }
        if (objNextElement != null) {
            this.f47711d = C4469b.m11870q(objNextElement);
        } else {
            this.f47711d = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static C12913l m22402q(Object obj) {
        if (obj instanceof C12913l) {
            return (C12913l) obj;
        }
        if (obj != null) {
            return new C12913l(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(4);
        c8756h.m17969a(this.f47708a);
        c8756h.m17969a(this.f47709b);
        C8768l c8768l = this.f47710c;
        if (c8768l != null) {
            c8756h.m17969a(c8768l);
        }
        C4469b c4469b = this.f47711d;
        if (c4469b != null && !c4469b.equals(f47707e)) {
            c8756h.m17969a(c4469b);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX INFO: renamed from: r */
    public final BigInteger m22403r() {
        C8768l c8768l = this.f47710c;
        if (c8768l != null) {
            return c8768l.m17999D();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final C4469b m22404s() {
        C4469b c4469b = this.f47711d;
        return c4469b != null ? c4469b : f47707e;
    }

    /* JADX INFO: renamed from: t */
    public final byte[] m22405t() {
        return AbstractC1064d.m2647h(this.f47708a.f36714a);
    }

    public C12913l(byte[] bArr, int i11, int i12, C4469b c4469b) {
        this.f47708a = new C8805x0(AbstractC1064d.m2647h(bArr));
        this.f47709b = C8768l.m17997K(i11);
        this.f47710c = i12 > 0 ? C8768l.m17997K(i12) : null;
        this.f47711d = c4469b;
    }
}
