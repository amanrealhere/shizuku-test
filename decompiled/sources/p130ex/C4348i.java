package p130ex;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9222r0;
import p489uw.C10473f;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: ex.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4348i extends AbstractC4355p {

    /* JADX INFO: renamed from: b */
    public final InterfaceC4354o f21709b;

    public C4348i(InterfaceC4354o workerScope) {
        AbstractC6405j.m14278f(workerScope, "workerScope");
        this.f21709b = workerScope;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        return this.f21709b.mo11794a();
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        int i11 = C4345f.f21694l & kindFilter.f21703b;
        C4345f c4345f = i11 == 0 ? null : new C4345f(i11, kindFilter.f21702a);
        if (c4345f == null) {
            return C7339v.f30921a;
        }
        Collection collectionMo11795b = this.f21709b.mo11795b(c4345f, function1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo11795b) {
            if (obj instanceof InterfaceC9205j) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        return this.f21709b.mo11797d();
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        InterfaceC9203i interfaceC9203iMo11798e = this.f21709b.mo11798e(name, location);
        if (interfaceC9203iMo11798e != null) {
            InterfaceC9196f interfaceC9196f = interfaceC9203iMo11798e instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo11798e : null;
            if (interfaceC9196f != null) {
                return interfaceC9196f;
            }
            if (interfaceC9203iMo11798e instanceof InterfaceC9222r0) {
                return (InterfaceC9222r0) interfaceC9203iMo11798e;
            }
        }
        return null;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        return this.f21709b.mo11800g();
    }

    public final String toString() {
        return "Classes from " + this.f21709b;
    }
}
