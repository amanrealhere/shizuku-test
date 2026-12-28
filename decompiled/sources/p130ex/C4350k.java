package p130ex;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p489uw.C10473f;
import p565xw.AbstractC12149p;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: ex.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4350k implements InterfaceC4354o {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21712b = 1;

    /* JADX INFO: renamed from: c */
    public final Object f21713c;

    public C4350k(InterfaceC4354o interfaceC4354o) {
        this.f21713c = interfaceC4354o;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        return m11810l().mo11794a();
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public Collection mo11795b(C4345f kindFilter, Function1 function1) {
        switch (this.f21712b) {
            case 1:
                AbstractC6405j.m14278f(kindFilter, "kindFilter");
                Collection collectionM11807i = m11807i(kindFilter, function1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionM11807i) {
                    if (((InterfaceC9209l) obj) instanceof InterfaceC9184b) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                return AbstractC7332o.m15744f0(AbstractC12149p.m21628o(arrayList, C4351l.f21717e), arrayList2);
            default:
                return m11807i(kindFilter, function1);
        }
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public Collection mo11796c(C10473f name, InterfaceC13185a location) {
        switch (this.f21712b) {
            case 1:
                AbstractC6405j.m14278f(name, "name");
                AbstractC6405j.m14278f(location, "location");
                return AbstractC12149p.m21628o(m11809k(name, location), C4351l.f21716d);
            default:
                return m11809k(name, location);
        }
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        return m11810l().mo11797d();
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return m11810l().mo11798e(name, location);
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public Collection mo11799f(C10473f name, InterfaceC13185a location) {
        switch (this.f21712b) {
            case 1:
                AbstractC6405j.m14278f(name, "name");
                AbstractC6405j.m14278f(location, "location");
                return AbstractC12149p.m21628o(m11808j(name, location), C4351l.f21715c);
            default:
                return m11808j(name, location);
        }
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        return m11810l().mo11800g();
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC4354o m11806h() {
        if (!(m11810l() instanceof C4350k)) {
            return m11810l();
        }
        InterfaceC4354o interfaceC4354oM11810l = m11810l();
        AbstractC6405j.m14276d(interfaceC4354oM11810l, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((C4350k) interfaceC4354oM11810l).m11806h();
    }

    /* JADX INFO: renamed from: i */
    public final Collection m11807i(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return m11810l().mo11795b(kindFilter, function1);
    }

    /* JADX INFO: renamed from: j */
    public final Collection m11808j(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return m11810l().mo11799f(name, location);
    }

    /* JADX INFO: renamed from: k */
    public final Collection m11809k(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return m11810l().mo11796c(name, location);
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC4354o m11810l() {
        switch (this.f21712b) {
            case 0:
                return (InterfaceC4354o) ((C6449i) this.f21713c).invoke();
            default:
                return (InterfaceC4354o) this.f21713c;
        }
    }

    public C4350k(InterfaceC6456p storageManager, Function0 function0) {
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f21713c = new C6449i((C6452l) storageManager, new C4349j(0, function0));
    }
}
