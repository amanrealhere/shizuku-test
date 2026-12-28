package p545x9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p359ow.C8055d;
import p404qs.C8689c;

/* JADX INFO: renamed from: x9.u6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11900u6 {
    /* JADX INFO: renamed from: a */
    public static C8055d m21291a(List from, Function1 function1, Function2 function2) {
        Object obj;
        AbstractC6405j.m14278f(from, "from");
        Iterator it = from.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Comparable comparable = (Comparable) function1.invoke(next);
                do {
                    Object next2 = it.next();
                    Comparable comparable2 = (Comparable) function1.invoke(next2);
                    if (comparable.compareTo(comparable2) < 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        if (obj == null) {
            throw new NoSuchElementException("Unable to build char tree from an empty list");
        }
        ((Number) function1.invoke(obj)).intValue();
        if (!from.isEmpty()) {
            Iterator it2 = from.iterator();
            while (it2.hasNext()) {
                if (((Number) function1.invoke(it2.next())).intValue() == 0) {
                    throw new IllegalArgumentException("There should be no empty entries");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        m21292b(arrayList, from, 0, function1, function2);
        arrayList.trimToSize();
        return new C8055d(new C8689c((char) 0, C7339v.f30921a, arrayList));
    }

    /* JADX INFO: renamed from: b */
    public static void m21292b(ArrayList arrayList, List list, int i11, Function1 function1, Function2 function2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Character ch2 = (Character) function2.invoke(obj, Integer.valueOf(i11));
            ch2.getClass();
            Object arrayList2 = linkedHashMap.get(ch2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(ch2, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            char cCharValue = ((Character) entry.getKey()).charValue();
            List list2 = (List) entry.getValue();
            int i12 = i11 + 1;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list2) {
                if (((Number) function1.invoke(obj2)).intValue() > i12) {
                    arrayList4.add(obj2);
                }
            }
            m21292b(arrayList3, arrayList4, i12, function1, function2);
            arrayList3.trimToSize();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list2) {
                if (((Number) function1.invoke(obj3)).intValue() == i12) {
                    arrayList5.add(obj3);
                }
            }
            arrayList.add(new C8689c(cCharValue, arrayList5, arrayList3));
        }
    }
}
