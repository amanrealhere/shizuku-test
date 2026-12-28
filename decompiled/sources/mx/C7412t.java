package mx;

import androidx.fragment.app.C0436e0;
import androidx.room.C0651j0;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p271kx.C6455o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.C6984e;
import p295lx.C6990h;
import p295lx.C6993i0;
import p295lx.C7020w;
import p295lx.InterfaceC7001m0;
import p329nx.C7694l;
import p329nx.EnumC7690h;
import p490ux.AbstractC10488k;
import zw.AbstractC13203o;
import zw.C13204p;
import zw.EnumC13202n;

/* JADX INFO: renamed from: mx.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C7412t {

    /* JADX INFO: renamed from: a */
    public static final C7412t f31039a = new C7412t();

    /* JADX INFO: renamed from: a */
    public static ArrayList m15943a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList<AbstractC6977b0> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        AbstractC6405j.m14277e(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) it.next();
            if (!arrayList.isEmpty()) {
                for (AbstractC6977b0 abstractC6977b1 : arrayList) {
                    if (abstractC6977b1 != abstractC6977b0) {
                        AbstractC6405j.m14275c(abstractC6977b1);
                        AbstractC6405j.m14275c(abstractC6977b0);
                        if (((Boolean) function2.invoke(abstractC6977b1, abstractC6977b0)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, lx.i0, rx.d] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [lx.i0] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v18, types: [lx.b0] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, lx.b0, lx.x] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.Set] */
    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 m15944b(ArrayList arrayList) {
        AbstractC6977b0 abstractC6977b0;
        Set setM15724L;
        AbstractC6977b0 abstractC6977b0M15212b;
        arrayList.size();
        ArrayList<AbstractC6977b0> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC6977b0 abstractC6977b1 = (AbstractC6977b0) it.next();
            if (abstractC6977b1.mo15168i0() instanceof C7020w) {
                Collection collectionMo15193g = abstractC6977b1.mo15168i0().mo15193g();
                AbstractC6405j.m14277e(collectionMo15193g, "getSupertypes(...)");
                Collection<AbstractC7022x> collection = collectionMo15193g;
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(collection, 10));
                for (AbstractC7022x abstractC7022x : collection) {
                    AbstractC6405j.m14275c(abstractC7022x);
                    AbstractC6977b0 abstractC6977b0M15136F = AbstractC6979c.m15136F(abstractC7022x);
                    if (abstractC6977b1.mo15124k0()) {
                        abstractC6977b0M15136F = abstractC6977b0M15136F.mo14021u0(true);
                    }
                    arrayList3.add(abstractC6977b0M15136F);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(abstractC6977b1);
            }
        }
        EnumC7411s enumC7411sMo15941a = EnumC7411s.START;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            enumC7411sMo15941a = enumC7411sMo15941a.mo15941a((AbstractC6978b1) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (AbstractC6977b0 abstractC6977b0Mo14021u0 : arrayList2) {
            if (enumC7411sMo15941a == EnumC7411s.NOT_NULL) {
                if (abstractC6977b0Mo14021u0 instanceof C7400h) {
                    C7400h c7400h = (C7400h) abstractC6977b0Mo14021u0;
                    abstractC6977b0Mo14021u0 = new C7400h(c7400h.f31020b, c7400h.f31021c, c7400h.f31022d, c7400h.f31023e, c7400h.f31024f, true);
                }
                AbstractC6405j.m14278f(abstractC6977b0Mo14021u0, "<this>");
                AbstractC6977b0 abstractC6977b0M15181p = C6984e.m15181p(abstractC6977b0Mo14021u0, false);
                abstractC6977b0Mo14021u0 = (abstractC6977b0M15181p == null && (abstractC6977b0M15181p = AbstractC6979c.m15153o(abstractC6977b0Mo14021u0)) == null) ? abstractC6977b0Mo14021u0.mo14021u0(false) : abstractC6977b0M15181p;
            }
            linkedHashSet.add(abstractC6977b0Mo14021u0);
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((AbstractC6977b0) it3.next()).mo15167a0());
        }
        Iterator it4 = arrayList4.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it4.next();
        while (it4.hasNext()) {
            C6993i0 other = (C6993i0) it4.next();
            next = (C6993i0) next;
            next.getClass();
            C6455o c6455o = C6993i0.f30074b;
            AbstractC6405j.m14278f(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) c6455o.f28242b).values();
                AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    C6990h c6990h = (C6990h) next.f38177a.get(iIntValue);
                    C6990h c6990h2 = (C6990h) other.f38177a.get(iIntValue);
                    if (c6990h != null) {
                        if (!AbstractC6405j.m14274b(c6990h2, c6990h)) {
                            c6990h = null;
                        }
                        c6990h2 = c6990h;
                    } else if (c6990h2 == null || !AbstractC6405j.m14274b(c6990h, c6990h2)) {
                        c6990h2 = null;
                    }
                    AbstractC10488k.m19782a(arrayList5, c6990h2);
                }
                next = C6455o.m14342m(arrayList5);
            }
        }
        C6993i0 c6993i0 = (C6993i0) next;
        if (linkedHashSet.size() == 1) {
            abstractC6977b0M15212b = (AbstractC6977b0) AbstractC7332o.m15748j0(linkedHashSet);
        } else {
            ArrayList arrayListM15943a = m15943a(linkedHashSet, new C0651j0(2, this, C7412t.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 3));
            arrayListM15943a.isEmpty();
            EnumC13202n enumC13202n = EnumC13202n.INTERSECTION_TYPE;
            if (arrayListM15943a.isEmpty()) {
                abstractC6977b0 = null;
            } else {
                Iterator it6 = arrayListM15943a.iterator();
                if (!it6.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                ?? next2 = it6.next();
                while (it6.hasNext()) {
                    AbstractC6977b0 abstractC6977b2 = (AbstractC6977b0) it6.next();
                    next2 = (AbstractC6977b0) next2;
                    if (next2 != 0 && abstractC6977b2 != null) {
                        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = next2.mo15168i0();
                        InterfaceC7001m0 interfaceC7001m0Mo15168i1 = abstractC6977b2.mo15168i0();
                        boolean z9 = interfaceC7001m0Mo15168i0 instanceof C13204p;
                        if (z9 && (interfaceC7001m0Mo15168i1 instanceof C13204p)) {
                            Set set = ((C13204p) interfaceC7001m0Mo15168i0).f48436a;
                            Set set2 = ((C13204p) interfaceC7001m0Mo15168i1).f48436a;
                            int i11 = AbstractC13203o.f48435a[enumC13202n.ordinal()];
                            if (i11 == 1) {
                                setM15724L = AbstractC7332o.m15724L(set, set2);
                            } else {
                                if (i11 != 2) {
                                    throw new C0436e0(7);
                                }
                                Set set3 = set;
                                Set other2 = set2;
                                AbstractC6405j.m14278f(set3, "<this>");
                                AbstractC6405j.m14278f(other2, "other");
                                setM15724L = AbstractC7332o.m15770z0(set3);
                                AbstractC7337t.m15788r(setM15724L, other2);
                            }
                            C13204p c13204p = new C13204p(setM15724L);
                            C6993i0.f30074b.getClass();
                            C6993i0 attributes = C6993i0.f30075c;
                            AbstractC6405j.m14278f(attributes, "attributes");
                            next2 = AbstractC6979c.m15160v(C7694l.m16249a(EnumC7690h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), C7339v.f30921a, attributes, c13204p, false);
                        } else if (z9) {
                            if (((C13204p) interfaceC7001m0Mo15168i0).f48436a.contains(abstractC6977b2)) {
                                next2 = abstractC6977b2;
                            }
                        } else if (!(interfaceC7001m0Mo15168i1 instanceof C13204p) || !((C13204p) interfaceC7001m0Mo15168i1).f48436a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                abstractC6977b0 = (AbstractC6977b0) next2;
            }
            if (abstractC6977b0 != null) {
                abstractC6977b0M15212b = abstractC6977b0;
            } else {
                InterfaceC7403k.f31033b.getClass();
                ArrayList arrayListM15943a2 = m15943a(arrayListM15943a, new C0651j0(2, C7402j.f31032b, C7404l.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 4));
                arrayListM15943a2.isEmpty();
                abstractC6977b0M15212b = arrayListM15943a2.size() < 2 ? (AbstractC6977b0) AbstractC7332o.m15748j0(arrayListM15943a2) : new C7020w(linkedHashSet).m15212b();
            }
        }
        return abstractC6977b0M15212b.mo14016A0(c6993i0);
    }
}
