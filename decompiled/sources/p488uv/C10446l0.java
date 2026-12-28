package p488uv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import mu.C7341x;
import p130ex.AbstractC4355p;
import p130ex.C4342c;
import p130ex.C4345f;
import p432rv.InterfaceC9182a0;
import p489uw.C10470c;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p522w9.AbstractC11190md;

/* JADX INFO: renamed from: uv.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10446l0 extends AbstractC4355p {

    /* JADX INFO: renamed from: b */
    public final InterfaceC9182a0 f41771b;

    /* JADX INFO: renamed from: c */
    public final C10470c f41772c;

    public C10446l0(InterfaceC9182a0 moduleDescriptor, C10470c fqName) {
        AbstractC6405j.m14278f(moduleDescriptor, "moduleDescriptor");
        AbstractC6405j.m14278f(fqName, "fqName");
        this.f41771b = moduleDescriptor;
        this.f41772c = fqName;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        if (kindFilter.m11802a(C4345f.f21690h)) {
            C10470c c10470c = this.f41772c;
            if (!c10470c.f41884a.m19765c() || !kindFilter.f21702a.contains(C4342c.f21682a)) {
                InterfaceC9182a0 interfaceC9182a0 = this.f41771b;
                Collection collectionMo16227i = interfaceC9182a0.mo16227i(c10470c, function1);
                ArrayList arrayList = new ArrayList(collectionMo16227i.size());
                Iterator it = collectionMo16227i.iterator();
                while (it.hasNext()) {
                    C10473f c10473fM19768g = ((C10470c) it.next()).f41884a.m19768g();
                    if (((Boolean) function1.invoke(c10473fM19768g)).booleanValue()) {
                        C10464w c10464w = null;
                        if (!c10473fM19768g.f41893b) {
                            C10464w c10464w2 = (C10464w) interfaceC9182a0.mo16221E(c10470c.m19760a(c10473fM19768g));
                            if (!((Boolean) AbstractC11190md.m20489a(c10464w2.f41862s, C10464w.f41857L[1])).booleanValue()) {
                                c10464w = c10464w2;
                            }
                        }
                        AbstractC10488k.m19782a(arrayList, c10464w);
                    }
                }
                return arrayList;
            }
        }
        return C7339v.f30921a;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        return C7341x.f30923a;
    }

    public final String toString() {
        return "subpackages of " + this.f41772c + " from " + this.f41771b;
    }
}
