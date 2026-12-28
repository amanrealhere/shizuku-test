package p488uv;

import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p489uw.C10470c;
import p489uw.C10471d;
import sv.C9541g;

/* JADX INFO: renamed from: uv.b0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10426b0 extends AbstractC10449n implements InterfaceC9197f0 {

    /* JADX INFO: renamed from: f */
    public final C10470c f41696f;

    /* JADX INFO: renamed from: s */
    public final String f41697s;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC10426b0(InterfaceC9182a0 module, C10470c fqName) {
        AbstractC6405j.m14278f(module, "module");
        AbstractC6405j.m14278f(fqName, "fqName");
        C10471d c10471d = fqName.f41884a;
        super(module, C9541g.f39176a, c10471d.m19765c() ? C10471d.f41886e : c10471d.m19768g(), InterfaceC9216o0.f38079L0);
        this.f41696f = fqName;
        this.f41697s = "package " + fqName + " of " + module;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo19D(this, obj);
    }

    @Override // p488uv.AbstractC10449n, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9182a0 mo14041j() {
        InterfaceC9209l interfaceC9209lMo14041j = super.mo14041j();
        AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC9182a0) interfaceC9209lMo14041j;
    }

    @Override // p488uv.AbstractC10449n, p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public InterfaceC9216o0 mo13478o() {
        return InterfaceC9216o0.f38079L0;
    }

    @Override // p488uv.AbstractC10447m, p031b8.AbstractC1084g
    public String toString() {
        return this.f41697s;
    }
}
