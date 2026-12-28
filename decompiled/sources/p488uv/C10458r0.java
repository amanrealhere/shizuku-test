package p488uv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p129ew.C4328o;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p378pv.C8279g;
import p432rv.AbstractC9217p;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9208k0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9230v0;
import p489uw.C10473f;
import sv.InterfaceC9542h;
import zw.AbstractC13195g;

/* JADX INFO: renamed from: uv.r0 */
/* JADX INFO: loaded from: classes2.dex */
public class C10458r0 extends AbstractC10460s0 implements InterfaceC9208k0, InterfaceC9230v0 {

    /* JADX INFO: renamed from: H */
    public final boolean f41796H;

    /* JADX INFO: renamed from: L */
    public final boolean f41797L;

    /* JADX INFO: renamed from: M */
    public final boolean f41798M;

    /* JADX INFO: renamed from: Q */
    public final AbstractC7022x f41799Q;

    /* JADX INFO: renamed from: X */
    public final C10458r0 f41800X;

    /* JADX INFO: renamed from: s */
    public final int f41801s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10458r0(InterfaceC9184b containingDeclaration, C10458r0 c10458r0, int i11, InterfaceC9542h annotations, C10473f name, AbstractC7022x outType, boolean z9, boolean z11, boolean z12, AbstractC7022x abstractC7022x, InterfaceC9216o0 source) {
        super(containingDeclaration, annotations, name, outType, source);
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(annotations, "annotations");
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(outType, "outType");
        AbstractC6405j.m14278f(source, "source");
        this.f41801s = i11;
        this.f41796H = z9;
        this.f41797L = z11;
        this.f41798M = z12;
        this.f41799Q = abstractC7022x;
        this.f41800X = c10458r0 == null ? this : c10458r0;
    }

    @Override // p432rv.InterfaceC9230v0
    /* JADX INFO: renamed from: N */
    public final /* bridge */ /* synthetic */ AbstractC13195g mo16230N() {
        return null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo48r(this, obj);
    }

    /* JADX INFO: renamed from: Z0 */
    public C10458r0 mo19733Z0(C8279g c8279g, C10473f c10473f, int i11) {
        InterfaceC9542h annotations = getAnnotations();
        AbstractC6405j.m14277e(annotations, "<get-annotations>(...)");
        AbstractC7022x type = getType();
        AbstractC6405j.m14277e(type, "getType(...)");
        return new C10458r0(c8279g, null, i11, annotations, c10473f, type, m19734a1(), this.f41797L, this.f41798M, this.f41799Q, InterfaceC9216o0.f38079L0);
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m19734a1() {
        if (!this.f41796H) {
            return false;
        }
        EnumC9187c enumC9187cMo16238f = ((InterfaceC9190d) mo14041j()).mo16238f();
        enumC9187cMo16238f.getClass();
        return enumC9187cMo16238f != EnumC9187c.FAKE_OVERRIDE;
    }

    @Override // p432rv.InterfaceC9230v0
    /* JADX INFO: renamed from: b0 */
    public final boolean mo16234b0() {
        return false;
    }

    @Override // p488uv.AbstractC10449n, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9184b mo14041j() {
        InterfaceC9209l interfaceC9209lMo14041j = super.mo14041j();
        AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC9184b) interfaceC9209lMo14041j;
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public final C10458r0 mo16224a() {
        C10458r0 c10458r0 = this.f41800X;
        return c10458r0 == this ? this : c10458r0.mo16224a();
    }

    @Override // p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: d */
    public final InterfaceC9211m mo14054d(C7021w0 substitutor) {
        AbstractC6405j.m14278f(substitutor, "substitutor");
        if (substitutor.f30118a.mo15198e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o LOCAL = AbstractC9217p.f38085f;
        AbstractC6405j.m14277e(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: k */
    public final Collection mo16242k() {
        Collection collectionMo16242k = mo14041j().mo16242k();
        AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
        Collection collection = collectionMo16242k;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((C10458r0) ((InterfaceC9184b) it.next()).mo16231Q().get(this.f41801s));
        }
        return arrayList;
    }
}
