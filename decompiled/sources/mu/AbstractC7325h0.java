package mu;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import nu.C7657g;
import nu.C7660j;

/* JADX INFO: renamed from: mu.h0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7325h0 {
    /* JADX INFO: renamed from: a */
    public static C7660j m15653a(C7660j c7660j) {
        C7657g c7657g = c7660j.f32106a;
        c7657g.m16186b();
        return c7657g.f32089L > 0 ? c7660j : C7660j.f32105b;
    }

    /* JADX INFO: renamed from: b */
    public static LinkedHashSet m15654b(Set set, Object obj) {
        AbstractC6405j.m14278f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(set.size()));
        boolean z9 = false;
        for (Object obj2 : set) {
            boolean z11 = true;
            if (!z9 && AbstractC6405j.m14274b(obj2, obj)) {
                z9 = true;
                z11 = false;
            }
            if (z11) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public static Set m15655c(Set set, Iterable elements) {
        AbstractC6405j.m14278f(set, "<this>");
        AbstractC6405j.m14278f(elements, "elements");
        Collection<?> collectionM15762v0 = elements instanceof Collection ? (Collection) elements : AbstractC7332o.m15762v0(elements);
        if (collectionM15762v0.isEmpty()) {
            return AbstractC7332o.m15711A0(set);
        }
        if (!(collectionM15762v0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM15762v0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionM15762v0).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: d */
    public static Set m15656d(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(objArr.length));
        AbstractC7329l.m15679M(objArr, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public static LinkedHashSet m15657e(Set set, Iterable elements) {
        int size;
        AbstractC6405j.m14278f(set, "<this>");
        AbstractC6405j.m14278f(elements, "elements");
        Integer numValueOf = elements instanceof Collection ? Integer.valueOf(((Collection) elements).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(size));
        linkedHashSet.addAll(set);
        AbstractC7337t.m15788r(linkedHashSet, elements);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: f */
    public static LinkedHashSet m15658f(Set set, Object obj) {
        AbstractC6405j.m14278f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: g */
    public static Set m15659g(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        AbstractC6405j.m14277e(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
