package p251jx;

import aq.C0726b0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import mx.C7398f;
import mx.C7404l;
import p130ex.C4345f;
import p202hx.C5500k;
import p202hx.C5502m;
import p271kx.C6449i;
import p271kx.C6450j;
import p271kx.C6452l;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p489uw.C10469b;
import p489uw.C10473f;
import p522w9.AbstractC11400y1;
import p622zv.EnumC13187c;
import p622zv.InterfaceC13185a;
import pw.C8315k;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: jx.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6215h extends AbstractC6224q {

    /* JADX INFO: renamed from: g */
    public final C7398f f27574g;

    /* JADX INFO: renamed from: h */
    public final C6449i f27575h;

    /* JADX INFO: renamed from: i */
    public final C6449i f27576i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C6216i f27577j;

    public C6215h(C6216i c6216i, C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f27577j = c6216i;
        C5502m c5502m = c6216i.f27583X;
        C8315k c8315k = c6216i.f27586e;
        List list = c8315k.f35138i2;
        AbstractC6405j.m14277e(list, "getFunctionList(...)");
        List list2 = c8315k.f35139j2;
        AbstractC6405j.m14277e(list2, "getPropertyList(...)");
        List list3 = c8315k.f35140k2;
        AbstractC6405j.m14277e(list3, "getTypeAliasList(...)");
        List list4 = c8315k.f35127Q;
        AbstractC6405j.m14277e(list4, "getNestedClassNameList(...)");
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c6216i.f27583X.f25309b;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC11400y1.m20676b(interfaceC9244f, ((Number) it.next()).intValue()));
        }
        super(c5502m, list, list2, list3, new C6212e(0, arrayList));
        C5500k c5500k = (C5500k) c5502m.f25308a;
        this.f27574g = kotlinTypeRefiner;
        C6452l c6452l = c5500k.f25281a;
        C6213f c6213f = new C6213f(this, 0);
        c6452l.getClass();
        this.f27575h = new C6449i(c6452l, c6213f);
        C6452l c6452l2 = c5500k.f25281a;
        C6213f c6213f2 = new C6213f(this, 1);
        c6452l2.getClass();
        this.f27576i = new C6449i(c6452l2, c6213f2);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return (Collection) this.f27575h.invoke();
    }

    @Override // p251jx.AbstractC6224q, p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        m14038s(name, location);
        return super.mo11796c(name, location);
    }

    @Override // p251jx.AbstractC6224q, p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        InterfaceC9196f interfaceC9196f;
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        m14038s(name, location);
        C0726b0 c0726b0 = this.f27577j.f27588h2;
        return (c0726b0 == null || (interfaceC9196f = (InterfaceC9196f) ((C6450j) c0726b0.f3520c).invoke(name)) == null) ? super.mo11798e(name, location) : interfaceC9196f;
    }

    @Override // p251jx.AbstractC6224q, p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public final Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        m14038s(name, location);
        return super.mo11799f(name, location);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v3, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: h */
    public final void mo14030h(ArrayList arrayList, Function1 function1) {
        ?? arrayList2;
        C0726b0 c0726b0 = this.f27577j.f27588h2;
        if (c0726b0 != null) {
            Set<C10473f> setKeySet = ((LinkedHashMap) c0726b0.f3519b).keySet();
            arrayList2 = new ArrayList();
            for (C10473f name : setKeySet) {
                AbstractC6405j.m14278f(name, "name");
                InterfaceC9196f interfaceC9196f = (InterfaceC9196f) ((C6450j) c0726b0.f3520c).invoke(name);
                if (interfaceC9196f != null) {
                    arrayList2.add(interfaceC9196f);
                }
            }
        } else {
            arrayList2 = 0;
        }
        if (arrayList2 == 0) {
            arrayList2 = C7339v.f30921a;
        }
        arrayList.addAll(arrayList2);
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: j */
    public final void mo14031j(ArrayList arrayList, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f27576i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC7022x) it.next()).mo14019O().mo11799f(name, EnumC13187c.FOR_ALREADY_TRACKED));
        }
        C5502m c5502m = this.f27616b;
        arrayList.addAll(((C5500k) c5502m.f25308a).f25294n.mo17872d(name, this.f27577j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((C7404l) ((C5500k) c5502m.f25308a).f25297q).f31035d.m21612h(name, arrayList2, arrayList3, this.f27577j, new C6214g(arrayList, 0));
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: k */
    public final void mo14032k(ArrayList arrayList, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f27576i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC7022x) it.next()).mo14019O().mo11796c(name, EnumC13187c.FOR_ALREADY_TRACKED));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((C7404l) ((C5500k) this.f27616b.f25308a).f25297q).f31035d.m21612h(name, arrayList2, arrayList3, this.f27577j, new C6214g(arrayList, 0));
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: l */
    public final C10469b mo14033l(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return this.f27577j.f27578H.m19756d(name);
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: n */
    public final Set mo14034n() {
        List listMo15193g = this.f27577j.f27585Z.mo15193g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listMo15193g.iterator();
        while (it.hasNext()) {
            Set setMo11797d = ((AbstractC7022x) it.next()).mo14019O().mo11797d();
            if (setMo11797d == null) {
                return null;
            }
            AbstractC7337t.m15788r(linkedHashSet, setMo11797d);
        }
        return linkedHashSet;
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: o */
    public final Set mo14035o() {
        C6216i c6216i = this.f27577j;
        List listMo15193g = c6216i.f27585Z.mo15193g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listMo15193g.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(linkedHashSet, ((AbstractC7022x) it.next()).mo14019O().mo11794a());
        }
        linkedHashSet.addAll(((C5500k) this.f27616b.f25308a).f25294n.mo17873e(c6216i));
        return linkedHashSet;
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: p */
    public final Set mo14036p() {
        List listMo15193g = this.f27577j.f27585Z.mo15193g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listMo15193g.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(linkedHashSet, ((AbstractC7022x) it.next()).mo14019O().mo11800g());
        }
        return linkedHashSet;
    }

    @Override // p251jx.AbstractC6224q
    /* JADX INFO: renamed from: r */
    public final boolean mo14037r(C6227t c6227t) {
        return ((C5500k) this.f27616b.f25308a).f25295o.mo17870b(this.f27577j, c6227t);
    }

    /* JADX INFO: renamed from: s */
    public final void m14038s(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        AbstractC6405j.m14278f(((C5500k) this.f27616b.f25308a).f25289i, "<this>");
        C6216i scopeOwner = this.f27577j;
        AbstractC6405j.m14278f(scopeOwner, "scopeOwner");
    }
}
