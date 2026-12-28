package p130ex;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p086d7.C3950h;
import p295lx.AbstractC7013s0;
import p295lx.C7021w0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9220q0;
import p489uw.C10473f;
import p522w9.AbstractC11248pe;
import p578y9.AbstractC12525me;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: ex.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C4359t implements InterfaceC4354o {

    /* JADX INFO: renamed from: b */
    public final InterfaceC4354o f21729b;

    /* JADX INFO: renamed from: c */
    public final C7021w0 f21730c;

    /* JADX INFO: renamed from: d */
    public HashMap f21731d;

    /* JADX INFO: renamed from: e */
    public final C6866o f21732e;

    public C4359t(InterfaceC4354o workerScope, C7021w0 givenSubstitutor) {
        AbstractC6405j.m14278f(workerScope, "workerScope");
        AbstractC6405j.m14278f(givenSubstitutor, "givenSubstitutor");
        this.f21729b = workerScope;
        AbstractC11248pe.m20529b(new C3950h(3, givenSubstitutor));
        AbstractC7013s0 abstractC7013s0M15220f = givenSubstitutor.m15220f();
        AbstractC6405j.m14277e(abstractC7013s0M15220f, "getSubstitution(...)");
        this.f21730c = new C7021w0(AbstractC12525me.m22044b(abstractC7013s0M15220f));
        this.f21732e = AbstractC11248pe.m20529b(new C3950h(4, this));
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        return this.f21729b.mo11794a();
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return (Collection) this.f21732e.getValue();
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return m11811h(this.f21729b.mo11796c(name, location));
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        return this.f21729b.mo11797d();
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        InterfaceC9203i interfaceC9203iMo11798e = this.f21729b.mo11798e(name, location);
        if (interfaceC9203iMo11798e != null) {
            return (InterfaceC9203i) m11812i(interfaceC9203iMo11798e);
        }
        return null;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public final Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return m11811h(this.f21729b.mo11799f(name, location));
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        return this.f21729b.mo11800g();
    }

    /* JADX INFO: renamed from: h */
    public final Collection m11811h(Collection collection) {
        if (this.f21730c.f30118a.mo15198e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(m11812i((InterfaceC9209l) it.next()));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC9209l m11812i(InterfaceC9209l interfaceC9209l) {
        C7021w0 c7021w0 = this.f21730c;
        if (c7021w0.f30118a.mo15198e()) {
            return interfaceC9209l;
        }
        if (this.f21731d == null) {
            this.f21731d = new HashMap();
        }
        HashMap map = this.f21731d;
        AbstractC6405j.m14275c(map);
        Object objMo14054d = map.get(interfaceC9209l);
        if (objMo14054d == null) {
            if (!(interfaceC9209l instanceof InterfaceC9220q0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + interfaceC9209l).toString());
            }
            objMo14054d = ((InterfaceC9220q0) interfaceC9209l).mo14054d(c7021w0);
            if (objMo14054d == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + interfaceC9209l + " substitution fails");
            }
            map.put(interfaceC9209l, objMo14054d);
        }
        return (InterfaceC9209l) objMo14054d;
    }
}
