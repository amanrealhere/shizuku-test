package p599yz;

import b50.AbstractC1064d;
import f00.C4469b;
import f00.C4489l;
import java.math.BigInteger;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8754g0;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: yz.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C12917p extends AbstractC8774n implements InterfaceC12916o {

    /* JADX INFO: renamed from: a */
    public C12904c f47787a;

    /* JADX INFO: renamed from: b */
    public C12910i f47788b;

    /* JADX INFO: renamed from: q */
    public static C12917p m22408q(AbstractC8792t abstractC8792t) {
        C12910i c12910i = null;
        C4489l c4489l = null;
        if (abstractC8792t == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792t);
        C12917p c12917p = new C12917p();
        c12917p.f47788b = null;
        if (!C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m18000E(3)) {
            throw new IllegalArgumentException("wrong version for PFX PDU");
        }
        c12917p.f47787a = C12904c.m22396q(abstractC8801wM18046D.mo18042F(1));
        if (abstractC8801wM18046D.size() == 3) {
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(2);
            BigInteger bigInteger = C12910i.f47699d;
            if (interfaceC8753gMo18042F instanceof C12910i) {
                c12910i = (C12910i) interfaceC8753gMo18042F;
            } else if (interfaceC8753gMo18042F != null) {
                AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                C12910i c12910i2 = new C12910i();
                InterfaceC8753g interfaceC8753gMo18042F2 = abstractC8801wM18046D2.mo18042F(0);
                if (interfaceC8753gMo18042F2 instanceof C4489l) {
                    c4489l = (C4489l) interfaceC8753gMo18042F2;
                } else if (interfaceC8753gMo18042F2 != null) {
                    AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(interfaceC8753gMo18042F2);
                    c4489l = new C4489l();
                    Enumeration enumerationMo18043G = abstractC8801wM18046D3.mo18043G();
                    c4489l.f22063b = C4469b.m11870q(enumerationMo18043G.nextElement());
                    c4489l.f22062a = AbstractC8786r.m18027B(enumerationMo18043G.nextElement()).f36714a;
                }
                c12910i2.f47700a = c4489l;
                c12910i2.f47701b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D2.mo18042F(1)).f36714a);
                c12910i2.f47702c = abstractC8801wM18046D2.size() == 3 ? C8768l.m17994B(abstractC8801wM18046D2.mo18042F(2)).m17999D() : C12910i.f47699d;
                c12910i = c12910i2;
            }
            c12917p.f47788b = c12910i;
        }
        return c12917p;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(C8768l.f36676s);
        c8756h.m17969a(this.f47787a);
        C12910i c12910i = this.f47788b;
        if (c12910i != null) {
            c8756h.m17969a(c12910i);
        }
        return new C8754g0(c8756h);
    }
}
