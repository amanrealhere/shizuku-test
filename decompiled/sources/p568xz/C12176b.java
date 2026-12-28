package p568xz;

import b50.AbstractC1064d;
import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8799v0;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xz.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12176b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C4469b f46125a;

    /* JADX INFO: renamed from: b */
    public AbstractC8786r f46126b;

    /* JADX INFO: renamed from: c */
    public AbstractC8786r f46127c;

    /* JADX INFO: renamed from: d */
    public C8768l f46128d;

    /* JADX INFO: renamed from: q */
    public static C12176b m21700q(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g instanceof C12176b) {
            return (C12176b) interfaceC8753g;
        }
        if (interfaceC8753g == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C12176b c12176b = new C12176b();
        if (abstractC8801wM18046D.size() < 4) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        c12176b.f46125a = C4469b.m11870q(abstractC8801wM18046D.mo18042F(0));
        c12176b.f46126b = (AbstractC8786r) abstractC8801wM18046D.mo18042F(1);
        c12176b.f46127c = (AbstractC8786r) abstractC8801wM18046D.mo18042F(2);
        c12176b.f46128d = (C8768l) abstractC8801wM18046D.mo18042F(3);
        return c12176b;
    }

    @Override // p410qz.AbstractC8774n
    public final boolean equals(Object obj) {
        boolean zEquals;
        C4469b c4469b = this.f46125a;
        if (this != obj) {
            if (!(obj instanceof InterfaceC8753g)) {
                return false;
            }
            try {
                C12176b c12176bM21700q = m21700q((InterfaceC8753g) obj);
                if (!c4469b.f21996a.m18033x(c12176bM21700q.f46125a.f21996a)) {
                    return false;
                }
                InterfaceC8753g interfaceC8753g = c4469b.f21997b;
                InterfaceC8753g interfaceC8753g2 = c12176bM21700q.f46125a.f21997b;
                C8799v0 c8799v0 = C8799v0.f36735b;
                if (interfaceC8753g != interfaceC8753g2) {
                    if (interfaceC8753g == null) {
                        zEquals = c8799v0.m18032w(interfaceC8753g2);
                    } else {
                        zEquals = (c8799v0.m18032w(interfaceC8753g) && interfaceC8753g2 == null) ? true : interfaceC8753g.equals(interfaceC8753g2);
                    }
                }
                if (!zEquals || !this.f46126b.m18033x(c12176bM21700q.f46126b) || !this.f46127c.m18033x(c12176bM21700q.f46127c) || !this.f46128d.m18033x(c12176bM21700q.f46128d)) {
                    return false;
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(4);
        c8756h.m17969a(this.f46125a);
        c8756h.m17969a(this.f46126b);
        c8756h.m17969a(this.f46127c);
        c8756h.m17969a(this.f46128d);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    @Override // p410qz.AbstractC8774n
    public final int hashCode() {
        C4469b c4469b = this.f46125a;
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        return (((((((AbstractC1064d.m2664y(this.f46128d.f36677a) * 7) + AbstractC1064d.m2664y(this.f46127c.f36714a)) * 7) + AbstractC1064d.m2664y(this.f46126b.f36714a)) * 7) + AbstractC1064d.m2664y(c4469b.f21996a.f36700a)) * 7) + ((interfaceC8753g == null || C8799v0.f36735b.m18032w(interfaceC8753g)) ? 0 : interfaceC8753g.hashCode());
    }
}
