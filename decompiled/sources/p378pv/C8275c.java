package p378pv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mx.C7398f;
import p129ew.C4328o;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p200hv.C5478g;
import p200hv.C5479h;
import p226ix.C5897c;
import p271kx.C6452l;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8047q;
import p432rv.AbstractC9217p;
import p432rv.AbstractC9226t0;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p488uv.AbstractC10425b;
import p488uv.C10439i;
import p488uv.C10452o0;
import p489uw.C10469b;
import p489uw.C10473f;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: pv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8275c extends AbstractC10425b {

    /* JADX INFO: renamed from: X */
    public static final C10469b f34848X = new C10469b(AbstractC8047q.f34099l, C10473f.m19773e("Function"));

    /* JADX INFO: renamed from: Y */
    public static final C10469b f34849Y = new C10469b(AbstractC8047q.f34096i, C10473f.m19773e("KFunction"));

    /* JADX INFO: renamed from: H */
    public final int f34850H;

    /* JADX INFO: renamed from: L */
    public final C8274b f34851L;

    /* JADX INFO: renamed from: M */
    public final C8278f f34852M;

    /* JADX INFO: renamed from: Q */
    public final List f34853Q;

    /* JADX INFO: renamed from: e */
    public final C6452l f34854e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9197f0 f34855f;

    /* JADX INFO: renamed from: s */
    public final AbstractC8284l f34856s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8275c(C6452l c6452l, C5897c containingDeclaration, AbstractC8284l abstractC8284l, int i11) {
        super(c6452l, abstractC8284l.m17374a(i11));
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        this.f34854e = c6452l;
        this.f34855f = containingDeclaration;
        this.f34856s = abstractC8284l;
        this.f34850H = i11;
        this.f34851L = new C8274b(this);
        this.f34852M = new C8278f(c6452l, this);
        ArrayList arrayList = new ArrayList();
        C5479h c5479h = new C5479h(1, i11, 1);
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c5479h, 10));
        C5478g it = c5479h.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            arrayList.add(C10452o0.m19726c1(this, EnumC6981c1.IN_VARIANCE, C10473f.m19773e("P" + iNextInt), arrayList.size(), this.f34854e));
            arrayList2.add(Unit.f28134a);
        }
        arrayList.add(C10452o0.m19726c1(this, EnumC6981c1.OUT_VARIANCE, C10473f.m19773e("R"), arrayList.size(), this.f34854e));
        this.f34853Q = AbstractC7332o.m15762v0(arrayList);
        C8276d c8276d = EnumC8277e.Companion;
        AbstractC8284l functionTypeKind = this.f34856s;
        c8276d.getClass();
        AbstractC6405j.m14278f(functionTypeKind, "functionTypeKind");
        if (functionTypeKind.equals(C8280h.f34857c) || functionTypeKind.equals(C8283k.f34860c) || functionTypeKind.equals(C8281i.f34858c)) {
            return;
        }
        functionTypeKind.equals(C8282j.f34859c);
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
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: K */
    public final /* bridge */ /* synthetic */ C10439i mo13441K() {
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
        return EnumC9199g.INTERFACE;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        return EnumC9237z.ABSTRACT;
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

    @Override // p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    public final boolean isInline() {
        return false;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        return this.f34855f;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: m */
    public final InterfaceC4354o mo13447m(C7398f c7398f) {
        return this.f34852M;
    }

    @Override // p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo13478o() {
        return InterfaceC9216o0.f38079L0;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        return this.f34853Q;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: r0 */
    public final AbstractC9226t0 mo13450r0() {
        return null;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        return this.f34851L;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: t */
    public final boolean mo13452t() {
        return false;
    }

    public final String toString() {
        String strM19776b = getName().m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        return strM19776b;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: v */
    public final /* bridge */ /* synthetic */ Collection mo13453v() {
        return C7339v.f30921a;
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
