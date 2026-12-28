package p488uv;

import cz.C3604m;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import p129ew.C4328o;
import p271kx.C6448h;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9227u;
import p489uw.AbstractC10475h;
import p489uw.C10473f;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10450n0 extends AbstractC10461t implements InterfaceC10448m0 {

    /* JADX INFO: renamed from: A2 */
    public static final /* synthetic */ KProperty[] f41776A2 = {AbstractC6416u.f28156a.mo14292g(new C6410o(C10450n0.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    /* JADX INFO: renamed from: z2 */
    public static final C10428c0 f41777z2 = new C10428c0();

    /* JADX INFO: renamed from: w2 */
    public final InterfaceC6456p f41778w2;

    /* JADX INFO: renamed from: x2 */
    public final InterfaceC9222r0 f41779x2;

    /* JADX INFO: renamed from: y2 */
    public C10439i f41780y2;

    public C10450n0(InterfaceC6456p interfaceC6456p, InterfaceC9222r0 interfaceC9222r0, C10439i c10439i, InterfaceC10448m0 interfaceC10448m0, InterfaceC9542h interfaceC9542h, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0) {
        super(enumC9187c, interfaceC9222r0, interfaceC10448m0, interfaceC9216o0, interfaceC9542h, AbstractC10475h.f41900e);
        this.f41778w2 = interfaceC6456p;
        this.f41779x2 = interfaceC9222r0;
        C3604m c3604m = new C3604m(20, this, c10439i, false);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        new C6448h(c6452l, c3604m);
        this.f41780y2 = c10439i;
    }

    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public final AbstractC10461t mo12642b1(EnumC9187c kind, InterfaceC9209l newOwner, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h annotations, C10473f c10473f) {
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(annotations, "annotations");
        EnumC9187c enumC9187c = EnumC9187c.DECLARATION;
        if (kind != enumC9187c) {
            EnumC9187c enumC9187c2 = EnumC9187c.SYNTHESIZED;
        }
        return new C10450n0(this.f41778w2, this.f41779x2, this.f41780y2, this, annotations, enumC9187c, interfaceC9216o0);
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9184b
    public final AbstractC7022x getReturnType() {
        AbstractC7022x abstractC7022x = this.f41827H;
        AbstractC6405j.m14275c(abstractC7022x);
        return abstractC7022x;
    }

    @Override // p488uv.AbstractC10449n, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9205j mo14041j() {
        return this.f41779x2;
    }

    @Override // p488uv.AbstractC10461t, p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public final InterfaceC10448m0 mo16224a() {
        InterfaceC9227u interfaceC9227uMo16224a = super.mo16224a();
        AbstractC6405j.m14276d(interfaceC9227uMo16224a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC10448m0) interfaceC9227uMo16224a;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u, p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public final C10450n0 mo14054d(C7021w0 substitutor) {
        AbstractC6405j.m14278f(substitutor, "substitutor");
        InterfaceC9227u interfaceC9227uMo14054d = super.mo14054d(substitutor);
        AbstractC6405j.m14276d(interfaceC9227uMo14054d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        C10450n0 c10450n0 = (C10450n0) interfaceC9227uMo14054d;
        AbstractC7022x abstractC7022x = c10450n0.f41827H;
        AbstractC6405j.m14275c(abstractC7022x);
        C10439i c10439iMo14054d = this.f41780y2.mo19684Y0().mo14054d(C7021w0.m15217d(abstractC7022x));
        if (c10439iMo14054d == null) {
            return null;
        }
        c10450n0.f41780y2 = c10439iMo14054d;
        return c10450n0;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: m0 */
    public final InterfaceC9190d mo16218m0(InterfaceC9196f newOwner, EnumC9237z enumC9237z, C4328o visibility, EnumC9187c kind) {
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(visibility, "visibility");
        AbstractC6405j.m14278f(kind, "kind");
        C10459s c10459sM19742f1 = m19742f1(C7021w0.f30117b);
        c10459sM19742f1.f41811b = newOwner;
        c10459sM19742f1.f41812c = enumC9237z;
        c10459sM19742f1.f41813d = visibility;
        c10459sM19742f1.f41815f = kind;
        c10459sM19742f1.f41808Y = false;
        InterfaceC9535a interfaceC9535aMo17373c1 = c10459sM19742f1.f41824p2.mo17373c1(c10459sM19742f1);
        AbstractC6405j.m14276d(interfaceC9535aMo17373c1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC10448m0) interfaceC9535aMo17373c1;
    }

    @Override // p432rv.InterfaceC9207k
    /* JADX INFO: renamed from: x */
    public final boolean mo18463x() {
        return this.f41780y2.f41756w2;
    }

    @Override // p432rv.InterfaceC9207k
    /* JADX INFO: renamed from: y */
    public final InterfaceC9196f mo18464y() {
        InterfaceC9196f interfaceC9196fMo18464y = this.f41780y2.mo18464y();
        AbstractC6405j.m14277e(interfaceC9196fMo18464y, "getConstructedClass(...)");
        return interfaceC9196fMo18464y;
    }

    @Override // p488uv.AbstractC10449n, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        return this.f41779x2;
    }
}
