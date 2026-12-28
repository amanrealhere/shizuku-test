package p378pv;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p433rx.AbstractC9266q;
import p488uv.AbstractC10461t;
import p488uv.C10444k0;
import p488uv.C10458r0;
import p488uv.C10459s;
import p489uw.C10473f;
import p545x9.AbstractC11738h0;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: pv.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8279g extends C10444k0 {
    public C8279g(InterfaceC9209l interfaceC9209l, C8279g c8279g, EnumC9187c enumC9187c, boolean z9) {
        super(interfaceC9209l, c8279g, C9541g.f39176a, AbstractC9266q.f38214g, enumC9187c, InterfaceC9216o0.f38079L0);
        this.f41834Z = true;
        this.f41842n2 = z9;
        this.f41843o2 = false;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: J */
    public final boolean mo14024J() {
        return false;
    }

    @Override // p488uv.C10444k0, p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public final AbstractC10461t mo12642b1(EnumC9187c kind, InterfaceC9209l newOwner, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h annotations, C10473f c10473f) {
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(annotations, "annotations");
        return new C8279g(newOwner, (C8279g) interfaceC9227u, kind, this.f41842n2);
    }

    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: c1 */
    public final AbstractC10461t mo17373c1(C10459s c10459s) {
        C10473f c10473f;
        C8279g c8279g = (C8279g) super.mo17373c1(c10459s);
        if (c8279g == null) {
            return null;
        }
        List listMo16231Q = c8279g.mo16231Q();
        AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
        if (listMo16231Q.isEmpty()) {
            return c8279g;
        }
        Iterator it = listMo16231Q.iterator();
        while (it.hasNext()) {
            AbstractC7022x type = ((C10458r0) it.next()).getType();
            AbstractC6405j.m14277e(type, "getType(...)");
            if (AbstractC11738h0.m21041c(type) != null) {
                List listMo16231Q2 = c8279g.mo16231Q();
                AbstractC6405j.m14277e(listMo16231Q2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo16231Q2, 10));
                Iterator it2 = listMo16231Q2.iterator();
                while (it2.hasNext()) {
                    AbstractC7022x type2 = ((C10458r0) it2.next()).getType();
                    AbstractC6405j.m14277e(type2, "getType(...)");
                    arrayList.add(AbstractC11738h0.m21041c(type2));
                }
                int size = c8279g.mo16231Q().size() - arrayList.size();
                boolean z9 = true;
                if (size == 0) {
                    List listMo16231Q3 = c8279g.mo16231Q();
                    AbstractC6405j.m14277e(listMo16231Q3, "getValueParameters(...)");
                    ArrayList<Pair> arrayListM15715C0 = AbstractC7332o.m15715C0(arrayList, listMo16231Q3);
                    if (arrayListM15715C0.isEmpty()) {
                        return c8279g;
                    }
                    for (Pair pair : arrayListM15715C0) {
                        if (!AbstractC6405j.m14274b((C10473f) pair.f28131a, ((C10458r0) pair.f28132b).getName())) {
                        }
                    }
                    return c8279g;
                }
                List<C10458r0> listMo16231Q4 = c8279g.mo16231Q();
                AbstractC6405j.m14277e(listMo16231Q4, "getValueParameters(...)");
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(listMo16231Q4, 10));
                for (C10458r0 c10458r0 : listMo16231Q4) {
                    C10473f name = c10458r0.getName();
                    AbstractC6405j.m14277e(name, "getName(...)");
                    int i11 = c10458r0.f41801s;
                    int i12 = i11 - size;
                    if (i12 >= 0 && (c10473f = (C10473f) arrayList.get(i12)) != null) {
                        name = c10473f;
                    }
                    arrayList2.add(c10458r0.mo19733Z0(c8279g, name, i11));
                }
                C10459s c10459sM19742f1 = c8279g.m19742f1(C7021w0.f30117b);
                if (arrayList.isEmpty()) {
                    z9 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((C10473f) it3.next()) == null) {
                        }
                    }
                    z9 = false;
                }
                c10459sM19742f1.f41822n2 = Boolean.valueOf(z9);
                c10459sM19742f1.f41825s = arrayList2;
                c10459sM19742f1.f41814e = c8279g.mo16224a();
                AbstractC10461t abstractC10461tMo17373c1 = super.mo17373c1(c10459sM19742f1);
                AbstractC6405j.m14275c(abstractC10461tMo17373c1);
                return abstractC10461tMo17373c1;
            }
        }
        return c8279g;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return false;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    public final boolean isInline() {
        return false;
    }
}
