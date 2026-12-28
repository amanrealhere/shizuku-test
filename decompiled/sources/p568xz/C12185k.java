package p568xz;

import f00.C4499r;
import p410qz.AbstractC8771m;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8762j;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xz.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C12185k extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C12176b f46148a;

    /* JADX INFO: renamed from: b */
    public C12177c f46149b;

    /* JADX INFO: renamed from: c */
    public C8762j f46150c;

    /* JADX INFO: renamed from: d */
    public C8762j f46151d;

    /* JADX INFO: renamed from: e */
    public C4499r f46152e;

    /* JADX INFO: renamed from: q */
    public static C12185k m21705q(InterfaceC8753g interfaceC8753g) {
        C12177c c12177c;
        AbstractC8774n abstractC8774nM21704q;
        if (interfaceC8753g instanceof C12185k) {
            return (C12185k) interfaceC8753g;
        }
        if (interfaceC8753g == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C12185k c12185k = new C12185k();
        if (abstractC8801wM18046D.size() < 3) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        c12185k.f46148a = C12176b.m21700q(abstractC8801wM18046D.mo18042F(0));
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(1);
        C8735a c8735a = AbstractC8801w.f36739b;
        if (interfaceC8753gMo18042F == null || (interfaceC8753gMo18042F instanceof C12177c)) {
            c12177c = (C12177c) interfaceC8753gMo18042F;
        } else {
            if (!(interfaceC8753gMo18042F instanceof AbstractC8808z)) {
                throw new IllegalArgumentException("unknown object in factory: ".concat(interfaceC8753gMo18042F.getClass().getName()));
            }
            AbstractC8808z abstractC8808z = (AbstractC8808z) interfaceC8753gMo18042F;
            int i11 = abstractC8808z.f36750c;
            c12177c = new C12177c();
            C8735a c8735a2 = AbstractC8771m.f36684a;
            if (i11 == 0) {
                AbstractC11757i7.m21070a(abstractC8808z);
                AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a2);
                c8735a2.m2700J0(abstractC8792tM18058C);
                abstractC8774nM21704q = (AbstractC8771m) abstractC8792tM18058C;
            } else if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalArgumentException("Unknown tag encountered: " + AbstractC11757i7.m21071b(abstractC8808z.f36749b, i11));
                }
                AbstractC11757i7.m21070a(abstractC8808z);
                AbstractC8792t abstractC8792tM18058C2 = abstractC8808z.m18058C(false, c8735a2);
                c8735a2.m2700J0(abstractC8792tM18058C2);
                abstractC8774nM21704q = (AbstractC8771m) abstractC8792tM18058C2;
            } else {
                abstractC8774nM21704q = C12184j.m21704q((AbstractC8801w) c8735a.m2707Q0(abstractC8808z, false));
            }
            c12177c.f46130b = abstractC8774nM21704q;
            c12177c.f46129a = i11;
        }
        c12185k.f46149b = c12177c;
        c12185k.f46150c = C8762j.m17978F(abstractC8801wM18046D.mo18042F(2));
        int size = abstractC8801wM18046D.size();
        C8735a c8735a3 = C8762j.f36659b;
        if (size > 4) {
            c12185k.f46151d = (C8762j) c8735a3.m2707Q0((AbstractC8808z) abstractC8801wM18046D.mo18042F(3), true);
            c12185k.f46152e = C4499r.m11919s(AbstractC8801w.m18047E((AbstractC8808z) abstractC8801wM18046D.mo18042F(4), true));
            return c12185k;
        }
        if (abstractC8801wM18046D.size() > 3) {
            AbstractC8808z abstractC8808z2 = (AbstractC8808z) abstractC8801wM18046D.mo18042F(3);
            if (abstractC8808z2.f36750c == 0) {
                AbstractC11757i7.m21070a(abstractC8808z2);
                AbstractC8792t abstractC8792tM18058C3 = abstractC8808z2.m18058C(true, c8735a3);
                c8735a3.m2700J0(abstractC8792tM18058C3);
                c12185k.f46151d = (C8762j) abstractC8792tM18058C3;
                return c12185k;
            }
            c12185k.f46152e = C4499r.m11919s((AbstractC8801w) c8735a.m2707Q0(abstractC8808z2, true));
        }
        return c12185k;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(5);
        c8756h.m17969a(this.f46148a);
        c8756h.m17969a(this.f46149b);
        c8756h.m17969a(this.f46150c);
        C8762j c8762j = this.f46151d;
        if (c8762j != null) {
            c8756h.m17969a(new C8746d1(true, 0, c8762j));
        }
        C4499r c4499r = this.f46152e;
        if (c4499r != null) {
            c8756h.m17969a(new C8746d1(true, 1, c4499r));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
