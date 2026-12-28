package p568xz;

import d00.C3688d;
import e00.C4163b;
import f00.C4499r;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8762j;
import p410qz.C8768l;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: xz.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12183i extends AbstractC8774n {

    /* JADX INFO: renamed from: s */
    public static final C8768l f46139s = C8768l.f36674e;

    /* JADX INFO: renamed from: a */
    public boolean f46140a;

    /* JADX INFO: renamed from: b */
    public C8768l f46141b;

    /* JADX INFO: renamed from: c */
    public C12181g f46142c;

    /* JADX INFO: renamed from: d */
    public C8762j f46143d;

    /* JADX INFO: renamed from: e */
    public AbstractC8801w f46144e;

    /* JADX INFO: renamed from: f */
    public C4499r f46145f;

    /* JADX INFO: renamed from: q */
    public static C12183i m21703q(Object obj) {
        C12181g c12181g;
        C12181g c12181g2;
        if (obj instanceof C12183i) {
            return (C12183i) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12183i c12183i = new C12183i();
        int i11 = 0;
        boolean z9 = abstractC8801wM18046D.mo18042F(0) instanceof AbstractC8808z;
        C8768l c8768l = f46139s;
        if (z9 && ((AbstractC8808z) abstractC8801wM18046D.mo18042F(0)).f36750c == 0) {
            c12183i.f46140a = true;
            c12183i.f46141b = (C8768l) C8768l.f36672c.m2707Q0((AbstractC8808z) abstractC8801wM18046D.mo18042F(0), true);
            i11 = 1;
        } else {
            c12183i.f46141b = c8768l;
        }
        int i12 = i11 + 1;
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(i11);
        if (interfaceC8753gMo18042F instanceof C12181g) {
            c12181g2 = (C12181g) interfaceC8753gMo18042F;
        } else {
            if (interfaceC8753gMo18042F instanceof C8805x0) {
                c12181g = new C12181g((C8805x0) interfaceC8753gMo18042F);
            } else if (interfaceC8753gMo18042F instanceof AbstractC8808z) {
                AbstractC8808z abstractC8808z = (AbstractC8808z) interfaceC8753gMo18042F;
                if (abstractC8808z.f36750c == 1) {
                    C4163b c4163b = C3688d.f19784f;
                    c12181g = new C12181g(C3688d.m10913q((AbstractC8801w) AbstractC8801w.f36739b.m2707Q0(abstractC8808z, true)));
                } else {
                    AbstractC11757i7.m21070a(abstractC8808z);
                    C8735a c8735a = AbstractC8786r.f36712b;
                    AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(true, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C);
                    c12181g = new C12181g((AbstractC8786r) abstractC8792tM18058C);
                }
            } else {
                c12181g = new C12181g(C3688d.m10913q(interfaceC8753gMo18042F));
            }
            c12181g2 = c12181g;
        }
        c12183i.f46142c = c12181g2;
        int i13 = i11 + 2;
        c12183i.f46143d = C8762j.m17978F(abstractC8801wM18046D.mo18042F(i12));
        int i14 = i11 + 3;
        c12183i.f46144e = (AbstractC8801w) abstractC8801wM18046D.mo18042F(i13);
        if (abstractC8801wM18046D.size() > i14) {
            c12183i.f46145f = C4499r.m11919s(AbstractC8801w.m18047E((AbstractC8808z) abstractC8801wM18046D.mo18042F(i14), true));
        }
        return c12183i;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8768l c8768l = this.f46141b;
        C8756h c8756h = new C8756h(5);
        if (this.f46140a || !c8768l.m18033x(f46139s)) {
            c8756h.m17969a(new C8746d1(true, 0, c8768l));
        }
        c8756h.m17969a(this.f46142c);
        c8756h.m17969a(this.f46143d);
        c8756h.m17969a(this.f46144e);
        C4499r c4499r = this.f46145f;
        if (c4499r != null) {
            c8756h.m17969a(new C8746d1(true, 1, c4499r));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
