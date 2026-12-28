package p599yz;

import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8754g0;
import p410qz.C8756h;
import p410qz.C8763j0;
import p410qz.C8773m1;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: yz.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12904c extends AbstractC8774n implements InterfaceC12916o {

    /* JADX INFO: renamed from: a */
    public C8783q f47688a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8753g f47689b;

    /* JADX INFO: renamed from: c */
    public boolean f47690c = true;

    public C12904c(C8783q c8783q, AbstractC8774n abstractC8774n) {
        this.f47688a = c8783q;
        this.f47689b = abstractC8774n;
    }

    /* JADX INFO: renamed from: q */
    public static C12904c m22396q(Object obj) {
        if (obj instanceof C12904c) {
            return (C12904c) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12904c c12904c = new C12904c();
        c12904c.f47690c = true;
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c12904c.f47688a = (C8783q) enumerationMo18043G.nextElement();
        if (enumerationMo18043G.hasMoreElements()) {
            c12904c.f47689b = ((AbstractC8808z) enumerationMo18043G.nextElement()).m18059E();
        }
        c12904c.f47690c = abstractC8801wM18046D instanceof C8754g0;
        return c12904c;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(this.f47688a);
        InterfaceC8753g interfaceC8753g = this.f47689b;
        if (interfaceC8753g != null) {
            c8756h.m17969a(new C8763j0(true, 0, interfaceC8753g));
        }
        if (this.f47690c) {
            return new C8754g0(c8756h);
        }
        C8773m1 c8773m1 = new C8773m1(c8756h);
        c8773m1.f36688c = -1;
        return c8773m1;
    }
}
