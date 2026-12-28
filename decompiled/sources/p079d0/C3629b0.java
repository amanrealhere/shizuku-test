package p079d0;

import androidx.room.C0637e1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlin.reflect.KProperty;
import p003a2.C0069z0;
import p021ay.AbstractC0878d0;
import p040c0.C1275f;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1450n;
import p042c2.InterfaceC1456p;
import p042c2.InterfaceC1485y1;
import p134f0.C4457d;
import p134f0.C4458e;
import p134f0.C4462i;
import p206i0.C5583x;
import p208i2.AbstractC5611h;
import p208i2.AbstractC5621r;
import p208i2.C5604a;
import p208i2.C5612i;
import p208i2.C5619p;
import p208i2.C5622s;
import p255k1.C6274u;
import p255k1.EnumC6272s;
import p255k1.InterfaceC6256c;
import p255k1.InterfaceC6270q;

/* JADX INFO: renamed from: d0.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3629b0 extends AbstractC1450n implements InterfaceC6256c, InterfaceC1485y1, InterfaceC1456p, InterfaceC6270q {

    /* JADX INFO: renamed from: h2 */
    public EnumC6272s f19589h2;

    /* JADX INFO: renamed from: i2 */
    public final C3626a0 f19590i2;

    /* JADX INFO: renamed from: j2 */
    public final C3632c0 f19591j2;

    /* JADX INFO: renamed from: k2 */
    public final C3635d0 f19592k2;

    public C3629b0(C4462i c4462i) {
        C3626a0 c3626a0 = new C3626a0();
        c3626a0.f19579Z = c4462i;
        m3264v0(c3626a0);
        this.f19590i2 = c3626a0;
        C3632c0 c3632c0 = new C3632c0();
        m3264v0(c3632c0);
        this.f19591j2 = c3632c0;
        C3635d0 c3635d0 = new C3635d0();
        m3264v0(c3635d0);
        this.f19592k2 = c3635d0;
        m3264v0(new C6274u());
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        EnumC6272s enumC6272s = this.f19589h2;
        boolean z9 = false;
        if (enumC6272s != null && enumC6272s.m14118a()) {
            z9 = true;
        }
        KProperty[] kPropertyArr = AbstractC5621r.f25675a;
        C5622s c5622s = C5619p.f25658k;
        KProperty kProperty = AbstractC5621r.f25675a[4];
        c5622s.m13143a(c5612i, Boolean.valueOf(z9));
        c5612i.m13122f(AbstractC5611h.f25608t, new C5604a(null, new C0069z0(10, this)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p255k1.InterfaceC6256c
    /* JADX INFO: renamed from: a0 */
    public final void mo3089a0(EnumC6272s enumC6272s) {
        C3638e0 c3638e0M10863v0;
        if (AbstractC6405j.m14274b(this.f19589h2, enumC6272s)) {
            return;
        }
        boolean zM14118a = enumC6272s.m14118a();
        C5583x c5583x = null;
        Object[] objArr = 0;
        if (zM14118a) {
            AbstractC0878d0.m2345C(m11933j0(), null, null, new C0637e1(this, objArr == true ? 1 : 0, 2), 3);
        }
        if (this.f22173Y) {
            AbstractC1426f.m3131p(this);
        }
        C3626a0 c3626a0 = this.f19590i2;
        C4462i c4462i = c3626a0.f19579Z;
        if (c4462i != null) {
            if (zM14118a) {
                C4457d c4457d = c3626a0.f19578V1;
                if (c4457d != null) {
                    c3626a0.m10860v0(c4462i, new C4458e(c4457d));
                    c3626a0.f19578V1 = null;
                }
                C4457d c4457d2 = new C4457d();
                c3626a0.m10860v0(c4462i, c4457d2);
                c3626a0.f19578V1 = c4457d2;
            } else {
                C4457d c4457d3 = c3626a0.f19578V1;
                if (c4457d3 != null) {
                    c3626a0.m10860v0(c4462i, new C4458e(c4457d3));
                    c3626a0.f19578V1 = null;
                }
            }
        }
        C3635d0 c3635d0 = this.f19592k2;
        if (zM14118a != c3635d0.f19607Z) {
            if (zM14118a) {
                AbstractC1440j1 abstractC1440j1 = c3635d0.f19606V1;
                if (abstractC1440j1 != null && abstractC1440j1.mo3073B0().f22173Y && (c3638e0M10863v0 = c3635d0.m10863v0()) != null) {
                    c3638e0M10863v0.m10864v0(c3635d0.f19606V1);
                }
            } else {
                C3638e0 c3638e0M10863v1 = c3635d0.m10863v0();
                if (c3638e0M10863v1 != null) {
                    c3638e0M10863v1.m10864v0(null);
                }
            }
            c3635d0.f19607Z = zM14118a;
        }
        C3632c0 c3632c0 = this.f19591j2;
        if (zM14118a) {
            c3632c0.getClass();
            C6415t c6415t = new C6415t();
            AbstractC1426f.m3134s(c3632c0, new C1275f(4, c6415t, c3632c0));
            C5583x c5583x2 = (C5583x) c6415t.f28155a;
            if (c5583x2 != null) {
                c5583x2.m13102a();
                c5583x = c5583x2;
            }
            c3632c0.f19600Z = c5583x;
        } else {
            C5583x c5583x3 = c3632c0.f19600Z;
            if (c5583x3 != null) {
                c5583x3.m13103b();
            }
            c3632c0.f19600Z = null;
        }
        c3632c0.f19599V1 = zM14118a;
        this.f19589h2 = enumC6272s;
    }

    @Override // p042c2.InterfaceC1456p
    /* JADX INFO: renamed from: g0 */
    public final void mo3094g0(AbstractC1440j1 abstractC1440j1) {
        this.f19592k2.mo3094g0(abstractC1440j1);
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m10861y0(C4462i c4462i) {
        C4457d c4457d;
        C3626a0 c3626a0 = this.f19590i2;
        if (AbstractC6405j.m14274b(c3626a0.f19579Z, c4462i)) {
            return;
        }
        C4462i c4462i2 = c3626a0.f19579Z;
        if (c4462i2 != null && (c4457d = c3626a0.f19578V1) != null) {
            c4462i2.m11868b(new C4458e(c4457d));
        }
        c3626a0.f19578V1 = null;
        c3626a0.f19579Z = c4462i;
    }
}
