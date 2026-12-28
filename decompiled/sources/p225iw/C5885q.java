package p225iw;

import aq.C0726b0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import p130ex.InterfaceC4354o;
import p201hw.C5480a;
import p257k3.AbstractC6317a;
import p271kx.C6443c;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p432rv.InterfaceC9216o0;
import p488uv.AbstractC10426b0;
import p522w9.AbstractC11364w1;
import p522w9.AbstractC11382x1;
import p564xv.C12132y;
import rw.C9243e;
import sv.C9541g;
import sv.InterfaceC9542h;
import tm.C9809a;

/* JADX INFO: renamed from: iw.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5885q extends AbstractC10426b0 {

    /* JADX INFO: renamed from: Z */
    public static final /* synthetic */ KProperty[] f26455Z;

    /* JADX INFO: renamed from: H */
    public final C12132y f26456H;

    /* JADX INFO: renamed from: L */
    public final C0726b0 f26457L;

    /* JADX INFO: renamed from: M */
    public final C6449i f26458M;

    /* JADX INFO: renamed from: Q */
    public final C5869d f26459Q;

    /* JADX INFO: renamed from: X */
    public final C6443c f26460X;

    /* JADX INFO: renamed from: Y */
    public final InterfaceC9542h f26461Y;

    static {
        C6410o c6410o = new C6410o(C5885q.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f26455Z = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C5885q.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0, c6417v)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5885q(C0726b0 outerContext, C12132y c12132y) {
        AbstractC6405j.m14278f(outerContext, "outerContext");
        C5480a c5480a = (C5480a) outerContext.f3519b;
        super(c5480a.f25244o, c12132y.f46067a);
        this.f26456H = c12132y;
        C0726b0 c0726b0M20611a = AbstractC11364w1.m20611a(outerContext, this, null, 6);
        this.f26457L = c0726b0M20611a;
        c5480a.f25233d.m16199c().f25283c.getClass();
        C9243e c9243e = C9243e.f38160g;
        C5480a c5480a2 = (C5480a) c0726b0M20611a.f3519b;
        InterfaceC6456p interfaceC6456p = c5480a2.f25230a;
        C5883o c5883o = new C5883o(this, 0);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f26458M = new C6449i(c6452l, c5883o);
        this.f26459Q = new C5869d(c0726b0M20611a, c12132y, this);
        C5883o c5883o2 = new C5883o(this, 1);
        C6452l c6452l2 = (C6452l) interfaceC6456p;
        c6452l2.getClass();
        this.f26460X = new C6443c(c6452l2, c5883o2);
        this.f26461Y = c5480a2.f25251v.f811b ? C9541g.f39176a : AbstractC11382x1.m20650a(c0726b0M20611a, c12132y);
        ((C6452l) interfaceC6456p).m14337a(new C5883o(this, 2));
    }

    @Override // p432rv.InterfaceC9197f0
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo13477O() {
        return this.f26459Q;
    }

    @Override // p031b8.AbstractC1084g, sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return this.f26461Y;
    }

    @Override // p488uv.AbstractC10426b0, p488uv.AbstractC10449n, p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo13478o() {
        return new C9809a(29, this);
    }

    @Override // p488uv.AbstractC10426b0, p488uv.AbstractC10447m, p031b8.AbstractC1084g
    public final String toString() {
        return "Lazy Java package fragment: " + this.f41696f + " of module " + ((C5480a) this.f26457L.f3519b).f25244o;
    }
}
