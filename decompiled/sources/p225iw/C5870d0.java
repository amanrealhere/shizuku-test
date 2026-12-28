package p225iw;

import aq.C0726b0;
import cx.C3575a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7341x;
import mx.C7404l;
import p106dy.C4075x;
import p130ex.C4345f;
import p130ex.C4351l;
import p201hw.C5480a;
import p358ov.AbstractC8047q;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p474u9.AbstractC10308x8;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p522w9.AbstractC10970b1;
import p564xv.C12122o;
import p565xw.AbstractC12149p;
import p622zv.EnumC13187c;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: iw.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5870d0 extends AbstractC5872e0 {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f26394p = 0;

    /* JADX INFO: renamed from: n */
    public final C12122o f26395n;

    /* JADX INFO: renamed from: o */
    public final C5877i f26396o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5870d0(C0726b0 c0726b0, C12122o jClass, C5877i c5877i) {
        super(c0726b0, null);
        AbstractC6405j.m14278f(jClass, "jClass");
        this.f26395n = jClass;
        this.f26396o = c5877i;
    }

    /* JADX INFO: renamed from: v */
    public static InterfaceC9212m0 m13429v(InterfaceC9212m0 interfaceC9212m0) {
        EnumC9187c enumC9187cMo16238f = interfaceC9212m0.mo16238f();
        enumC9187cMo16238f.getClass();
        if (enumC9187cMo16238f != EnumC9187c.FAKE_OVERRIDE) {
            return interfaceC9212m0;
        }
        Collection collectionMo16242k = interfaceC9212m0.mo16242k();
        AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
        Collection<InterfaceC9212m0> collection = collectionMo16242k;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collection, 10));
        for (InterfaceC9212m0 interfaceC9212m1 : collection) {
            AbstractC6405j.m14275c(interfaceC9212m1);
            arrayList.add(m13429v(interfaceC9212m1));
        }
        return (InterfaceC9212m0) AbstractC7332o.m15749k0(AbstractC7332o.m15712B(arrayList));
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public final InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return null;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: h */
    public final Set mo13415h(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return C7341x.f30923a;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: i */
    public final Set mo13416i(C4345f kindFilter, C4351l c4351l) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        Set setM15770z0 = AbstractC7332o.m15770z0(((InterfaceC5867c) this.f26376e.invoke()).mo13407a());
        C5877i thisDescriptor = this.f26396o;
        C5870d0 c5870d0M20337b = AbstractC10970b1.m20337b(thisDescriptor);
        Set setMo11794a = c5870d0M20337b != null ? c5870d0M20337b.mo11794a() : null;
        if (setMo11794a == null) {
            setMo11794a = C7341x.f30923a;
        }
        setM15770z0.addAll(setMo11794a);
        if (this.f26395n.f46058a.isEnum()) {
            setM15770z0.addAll(AbstractC7333p.m15780j(AbstractC8047q.f34090c, AbstractC8047q.f34088a));
        }
        C0726b0 c11 = this.f26373b;
        ((C3575a) ((C5480a) c11.f3519b).f25253x).getClass();
        AbstractC6405j.m14278f(thisDescriptor, "thisDescriptor");
        AbstractC6405j.m14278f(c11, "c");
        setM15770z0.addAll(new ArrayList());
        return setM15770z0;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: j */
    public final void mo13417j(ArrayList arrayList, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        C0726b0 c11 = this.f26373b;
        ((C3575a) ((C5480a) c11.f3519b).f25253x).getClass();
        C5877i thisDescriptor = this.f26396o;
        AbstractC6405j.m14278f(thisDescriptor, "thisDescriptor");
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(c11, "c");
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: k */
    public final InterfaceC5867c mo13418k() {
        return new C5863a(this.f26395n, C5880l.f26437d);
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: m */
    public final void mo13419m(LinkedHashSet linkedHashSet, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        C5877i c5877i = this.f26396o;
        C5870d0 c5870d0M20337b = AbstractC10970b1.m20337b(c5877i);
        Collection collectionM15711A0 = c5870d0M20337b == null ? C7341x.f30923a : AbstractC7332o.m15711A0(c5870d0M20337b.mo11799f(name, EnumC13187c.WHEN_GET_SUPER_MEMBERS));
        C5480a c5480a = (C5480a) this.f26373b.f3519b;
        linkedHashSet.addAll(AbstractC10308x8.m19569e(name, collectionM15711A0, linkedHashSet, this.f26396o, c5480a.f25235f, ((C7404l) c5480a.f25250u).f31035d));
        if (this.f26395n.f46058a.isEnum()) {
            if (name.equals(AbstractC8047q.f34090c)) {
                linkedHashSet.add(AbstractC12149p.m21622i(c5877i));
            } else if (name.equals(AbstractC8047q.f34088a)) {
                linkedHashSet.add(AbstractC12149p.m21623j(c5877i));
            }
        }
    }

    @Override // p225iw.AbstractC5872e0, p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: n */
    public final void mo13420n(ArrayList arrayList, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C4075x c4075x = new C4075x(11, name);
        C5877i c5877i = this.f26396o;
        AbstractC10488k.m19785f(AbstractC7333p.m15779i(c5877i), C5866b0.f26385a, new C5868c0(c5877i, linkedHashSet, c4075x));
        boolean zIsEmpty = arrayList.isEmpty();
        C0726b0 c0726b0 = this.f26373b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                InterfaceC9212m0 interfaceC9212m0M13429v = m13429v((InterfaceC9212m0) obj);
                Object arrayList2 = linkedHashMap.get(interfaceC9212m0M13429v);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(interfaceC9212m0M13429v, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                C5480a c5480a = (C5480a) c0726b0.f3519b;
                AbstractC7337t.m15788r(arrayList3, AbstractC10308x8.m19569e(name, collection, arrayList, this.f26396o, c5480a.f25235f, ((C7404l) c5480a.f25250u).f31035d));
            }
            arrayList.addAll(arrayList3);
        } else {
            C5480a c5480a2 = (C5480a) c0726b0.f3519b;
            arrayList.addAll(AbstractC10308x8.m19569e(name, linkedHashSet, arrayList, this.f26396o, c5480a2.f25235f, ((C7404l) c5480a2.f25250u).f31035d));
        }
        if (this.f26395n.f46058a.isEnum() && name.equals(AbstractC8047q.f34089b)) {
            AbstractC10488k.m19782a(arrayList, AbstractC12149p.m21621h(c5877i));
        }
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: o */
    public final Set mo13421o(C4345f kindFilter) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        Set setM15770z0 = AbstractC7332o.m15770z0(((InterfaceC5867c) this.f26376e.invoke()).mo13411e());
        C5880l c5880l = C5880l.f26438e;
        C5877i c5877i = this.f26396o;
        AbstractC10488k.m19785f(AbstractC7333p.m15779i(c5877i), C5866b0.f26385a, new C5868c0(c5877i, setM15770z0, c5880l));
        if (this.f26395n.f46058a.isEnum()) {
            setM15770z0.add(AbstractC8047q.f34089b);
        }
        return setM15770z0;
    }

    @Override // p225iw.AbstractC5864a0
    /* JADX INFO: renamed from: q */
    public final InterfaceC9209l mo13423q() {
        return this.f26396o;
    }
}
