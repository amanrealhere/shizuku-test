package p251jx;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import mu.C7341x;
import p010a9.C0178c;
import p130ex.C4345f;
import p202hx.C5500k;
import p202hx.C5502m;
import p328nw.C7669h;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p488uv.AbstractC10426b0;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p545x9.AbstractC11734g8;
import p578y9.AbstractC12507le;
import p622zv.EnumC13187c;
import p622zv.InterfaceC13185a;
import pw.C8303f0;
import pw.C8307g1;
import pw.C8346z0;
import rw.AbstractC9239a;
import rw.C9249k;
import rw.InterfaceC9244f;
import tv.InterfaceC9890c;

/* JADX INFO: renamed from: jx.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C6225r extends AbstractC6224q {

    /* JADX INFO: renamed from: g */
    public final InterfaceC9197f0 f27620g;

    /* JADX INFO: renamed from: h */
    public final String f27621h;

    /* JADX INFO: renamed from: i */
    public final C10470c f27622i;

    public C6225r(InterfaceC9197f0 interfaceC9197f0, C8303f0 proto, InterfaceC9244f nameResolver, AbstractC9239a metadataVersion, C7669h c7669h, C5500k components, String debugName, Function0 function0) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
        AbstractC6405j.m14278f(components, "components");
        AbstractC6405j.m14278f(debugName, "debugName");
        C8346z0 c8346z0 = proto.f35000s;
        AbstractC6405j.m14277e(c8346z0, "getTypeTable(...)");
        C0178c c0178c = new C0178c(c8346z0);
        C9249k c9249k = C9249k.f38171b;
        C8307g1 c8307g1 = proto.f34992H;
        AbstractC6405j.m14277e(c8307g1, "getVersionRequirementTable(...)");
        C5502m c5502mM13025a = components.m13025a(interfaceC9197f0, nameResolver, c0178c, AbstractC11734g8.m21033a(c8307g1), metadataVersion, c7669h);
        List list = proto.f34997d;
        AbstractC6405j.m14277e(list, "getFunctionList(...)");
        List list2 = proto.f34998e;
        AbstractC6405j.m14277e(list2, "getPropertyList(...)");
        List list3 = proto.f34999f;
        AbstractC6405j.m14277e(list3, "getTypeAliasList(...)");
        super(c5502mM13025a, list, list2, list3, function0);
        this.f27620g = interfaceC9197f0;
        this.f27621h = debugName;
        this.f27622i = ((AbstractC10426b0) interfaceC9197f0).f41696f;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        List listM14047i = m14047i(kindFilter, function1, EnumC13187c.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterable = ((C5500k) this.f27616b.f25308a).f25291k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((InterfaceC9890c) it.next()).mo17370a(this.f27622i));
        }
        return AbstractC7332o.m15744f0(listM14047i, arrayList);
    }

    @Override // p251jx.AbstractC6224q, p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        AbstractC12507le.m22023a(((C5500k) this.f27616b.f25308a).f25289i, location, this.f27620g, name);
        return super.mo11798e(name, location);
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: h */
    public final void mo14030h(ArrayList arrayList, Function1 function1) {
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: l */
    public final C10469b mo14033l(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return new C10469b(this.f27622i, name);
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: n */
    public final Set mo14034n() {
        return C7341x.f30923a;
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: o */
    public final Set mo14035o() {
        return C7341x.f30923a;
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: p */
    public final Set mo14036p() {
        return C7341x.f30923a;
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: q */
    public final boolean mo14049q(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        if (super.mo14049q(name)) {
            return true;
        }
        Iterable iterable = ((C5500k) this.f27616b.f25308a).f25291k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((InterfaceC9890c) it.next()).mo17372c(this.f27622i, name)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f27621h;
    }
}
