package g00;

import java.util.Enumeration;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: g00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4998b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8768l f23571a;

    /* JADX INFO: renamed from: b */
    public final C8768l f23572b;

    /* JADX INFO: renamed from: c */
    public final C8768l f23573c;

    /* JADX INFO: renamed from: d */
    public final C8768l f23574d;

    /* JADX INFO: renamed from: e */
    public final C5000d f23575e;

    public C4998b(AbstractC8801w abstractC8801w) {
        if (abstractC8801w.size() < 3 || abstractC8801w.size() > 5) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801w, new StringBuilder("Bad sequence size: ")));
        }
        Enumeration enumerationMo18043G = abstractC8801w.mo18043G();
        this.f23571a = C8768l.m17994B(enumerationMo18043G.nextElement());
        this.f23572b = C8768l.m17994B(enumerationMo18043G.nextElement());
        this.f23573c = C8768l.m17994B(enumerationMo18043G.nextElement());
        C5000d c5000d = null;
        InterfaceC8753g interfaceC8753g = enumerationMo18043G.hasMoreElements() ? (InterfaceC8753g) enumerationMo18043G.nextElement() : null;
        if (interfaceC8753g == null || !(interfaceC8753g instanceof C8768l)) {
            this.f23574d = null;
        } else {
            this.f23574d = C8768l.m17994B(interfaceC8753g);
            interfaceC8753g = enumerationMo18043G.hasMoreElements() ? (InterfaceC8753g) enumerationMo18043G.nextElement() : null;
        }
        if (interfaceC8753g == null) {
            this.f23575e = null;
            return;
        }
        AbstractC8792t abstractC8792tMo2505f = interfaceC8753g.mo2505f();
        if (abstractC8792tMo2505f != null) {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tMo2505f);
            c5000d = new C5000d();
            if (abstractC8801wM18046D.size() != 2) {
                throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
            }
            c5000d.f23579a = AbstractC8741c.m17953D(abstractC8801wM18046D.mo18042F(0));
            c5000d.f23580b = C8768l.m17994B(abstractC8801wM18046D.mo18042F(1));
        }
        this.f23575e = c5000d;
    }

    /* JADX INFO: renamed from: q */
    public static C4998b m12414q(Object obj) {
        if (obj instanceof C4998b) {
            return (C4998b) obj;
        }
        if (obj != null) {
            return new C4998b(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(5);
        c8756h.m17969a(this.f23571a);
        c8756h.m17969a(this.f23572b);
        c8756h.m17969a(this.f23573c);
        C8768l c8768l = this.f23574d;
        if (c8768l != null) {
            c8756h.m17969a(c8768l);
        }
        C5000d c5000d = this.f23575e;
        if (c5000d != null) {
            c8756h.m17969a(c5000d);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
