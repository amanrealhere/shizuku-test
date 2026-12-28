package f00;

import d00.C3688d;
import java.util.Enumeration;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8736a0;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8762j;
import p410qz.C8768l;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4485j extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C4486j0 f22036a;

    /* JADX INFO: renamed from: b */
    public C4469b f22037b;

    /* JADX INFO: renamed from: c */
    public AbstractC8741c f22038c;

    /* JADX INFO: renamed from: d */
    public boolean f22039d;

    /* JADX INFO: renamed from: e */
    public int f22040e;

    /* JADX INFO: renamed from: q */
    public static C4485j m11901q(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g instanceof C4485j) {
            return (C4485j) interfaceC8753g;
        }
        C4486j0 c4486j0 = null;
        if (interfaceC8753g == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C4485j c4485j = new C4485j();
        int i11 = 0;
        c4485j.f22039d = false;
        if (abstractC8801wM18046D.size() != 3) {
            throw new IllegalArgumentException("sequence wrong size for CertificateList");
        }
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(0);
        if (interfaceC8753gMo18042F instanceof C4486j0) {
            c4486j0 = (C4486j0) interfaceC8753gMo18042F;
        } else if (interfaceC8753gMo18042F != null) {
            AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
            C4486j0 c4486j1 = new C4486j0();
            if (abstractC8801wM18046D2.size() < 3 || abstractC8801wM18046D2.size() > 7) {
                throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D2, new StringBuilder("Bad sequence size: ")));
            }
            if (abstractC8801wM18046D2.mo18042F(0) instanceof C8768l) {
                c4486j1.f22041a = C8768l.m17994B(abstractC8801wM18046D2.mo18042F(0));
                i11 = 1;
            } else {
                c4486j1.f22041a = null;
            }
            c4486j1.f22042b = C4469b.m11870q(abstractC8801wM18046D2.mo18042F(i11));
            int i12 = i11 + 2;
            C3688d c3688dM10913q = C3688d.m10913q(abstractC8801wM18046D2.mo18042F(i11 + 1));
            c4486j1.f22043c = c3688dM10913q;
            if (c3688dM10913q.f19788d.length == 0) {
                throw new IllegalArgumentException("CRL issuer is an empty distinguished name");
            }
            int i13 = i11 + 3;
            c4486j1.f22044d = C4490l0.m11906r(abstractC8801wM18046D2.mo18042F(i12));
            if (i13 < abstractC8801wM18046D2.size() && ((abstractC8801wM18046D2.mo18042F(i13) instanceof C8736a0) || (abstractC8801wM18046D2.mo18042F(i13) instanceof C8762j) || (abstractC8801wM18046D2.mo18042F(i13) instanceof C4490l0))) {
                c4486j1.f22045e = C4490l0.m11906r(abstractC8801wM18046D2.mo18042F(i13));
                i13 = i11 + 4;
            }
            if (i13 < abstractC8801wM18046D2.size() && !(abstractC8801wM18046D2.mo18042F(i13) instanceof AbstractC8808z)) {
                c4486j1.f22046f = AbstractC8801w.m18046D(abstractC8801wM18046D2.mo18042F(i13));
                i13++;
            }
            if (i13 < abstractC8801wM18046D2.size() && (abstractC8801wM18046D2.mo18042F(i13) instanceof AbstractC8808z)) {
                c4486j1.f22047s = C4499r.m11919s(AbstractC8801w.m18047E((AbstractC8808z) abstractC8801wM18046D2.mo18042F(i13), true));
            }
            c4486j0 = c4486j1;
        }
        c4485j.f22036a = c4486j0;
        c4485j.f22037b = C4469b.m11870q(abstractC8801wM18046D.mo18042F(1));
        c4485j.f22038c = AbstractC8741c.m17953D(abstractC8801wM18046D.mo18042F(2));
        return c4485j;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f22036a);
        c8756h.m17969a(this.f22037b);
        c8756h.m17969a(this.f22038c);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    @Override // p410qz.AbstractC8774n
    public final int hashCode() {
        if (!this.f22039d) {
            this.f22040e = super.hashCode();
            this.f22039d = true;
        }
        return this.f22040e;
    }

    /* JADX INFO: renamed from: r */
    public final Enumeration m11902r() {
        AbstractC8801w abstractC8801w = this.f22036a.f22046f;
        return abstractC8801w == null ? new C4482h0() : new C4484i0(abstractC8801w.mo18043G());
    }
}
