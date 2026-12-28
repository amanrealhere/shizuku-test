package p432rv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7333p;
import mu.C7341x;
import mx.C7398f;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p200hv.C5478g;
import p200hv.C5479h;
import p271kx.C6452l;
import p295lx.C6994j;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p488uv.AbstractC10441j;
import p488uv.C10439i;
import p488uv.C10452o0;
import p489uw.C10473f;
import p522w9.AbstractC11346v1;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: rv.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9194e0 extends AbstractC10441j {

    /* JADX INFO: renamed from: H */
    public final ArrayList f38066H;

    /* JADX INFO: renamed from: L */
    public final C6994j f38067L;

    /* JADX INFO: renamed from: s */
    public final boolean f38068s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9194e0(C6452l c6452l, InterfaceC9201h container, C10473f c10473f, boolean z9, int i11) {
        super(c6452l, container, c10473f, InterfaceC9216o0.f38079L0);
        AbstractC6405j.m14278f(container, "container");
        this.f38068s = z9;
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, i11);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
        C5478g it = c5479hM20600g.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            arrayList.add(C10452o0.m19726c1(this, EnumC6981c1.INVARIANT, C10473f.m19773e("T" + iNextInt), iNextInt, c6452l));
        }
        this.f38066H = arrayList;
        this.f38067L = new C6994j(this, AbstractC9231w.m18476c(this), AbstractC7325h0.m15659g(AbstractC1226e.m2949j(this).mo16225e().m17084e()), c6452l);
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: B0 */
    public final boolean mo13438B0() {
        return false;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return false;
    }

    @Override // p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: F */
    public final boolean mo13440F() {
        return this.f38068s;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: K */
    public final C10439i mo13441K() {
        return null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: L */
    public final /* bridge */ /* synthetic */ InterfaceC4354o mo13442L() {
        return C4353n.f21720b;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: f */
    public final EnumC9199g mo13444f() {
        return EnumC9199g.CLASS;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        return EnumC9237z.FINAL;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return C9541g.f39176a;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x, p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o PUBLIC = AbstractC9217p.f38084e;
        AbstractC6405j.m14277e(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: h */
    public final boolean mo13446h() {
        return false;
    }

    @Override // p488uv.AbstractC10441j, p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    public final boolean isInline() {
        return false;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: m */
    public final InterfaceC4354o mo13447m(C7398f c7398f) {
        return C4353n.f21720b;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        return this.f38066H;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: r0 */
    public final AbstractC9226t0 mo13450r0() {
        return null;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        return this.f38067L;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: t */
    public final boolean mo13452t() {
        return false;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: v */
    public final Collection mo13453v() {
        return C7341x.f30923a;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: z */
    public final boolean mo13456z() {
        return false;
    }
}
