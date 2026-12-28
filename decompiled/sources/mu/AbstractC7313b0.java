package mu;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mu.b0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7313b0 extends AbstractC7315c0 {
    /* JADX INFO: renamed from: d */
    public static Object m15637d(Object obj, Map map) {
        AbstractC6405j.m14278f(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    /* JADX INFO: renamed from: e */
    public static HashMap m15638e(Pair... pairArr) {
        HashMap map = new HashMap(AbstractC7315c0.m15647a(pairArr.length));
        m15642i(map, pairArr);
        return map;
    }

    /* JADX INFO: renamed from: f */
    public static LinkedHashMap m15639f(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(pairArr.length));
        m15642i(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: g */
    public static Map m15640g(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return C7340w.f30922a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(pairArr.length));
        m15642i(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: h */
    public static LinkedHashMap m15641h(Map map, Map map2) {
        AbstractC6405j.m14278f(map, "<this>");
        AbstractC6405j.m14278f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: i */
    public static final void m15642i(AbstractMap abstractMap, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            abstractMap.put(pair.f28131a, pair.f28132b);
        }
    }

    /* JADX INFO: renamed from: j */
    public static List m15643j(Map map) {
        AbstractC6405j.m14278f(map, "<this>");
        int size = map.size();
        C7339v c7339v = C7339v.f30921a;
        if (size == 0) {
            return c7339v;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return c7339v;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return AbstractC7333p.m15779i(new Pair(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static Map m15644k(LinkedHashMap linkedHashMap) {
        AbstractC6405j.m14278f(linkedHashMap, "<this>");
        int size = linkedHashMap.size();
        if (size == 0) {
            return C7340w.f30922a;
        }
        if (size != 1) {
            return m15646m(linkedHashMap);
        }
        AbstractC6405j.m14278f(linkedHashMap, "<this>");
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        AbstractC6405j.m14277e(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: l */
    public static Map m15645l(List list) {
        int size = list.size();
        if (size == 0) {
            return C7340w.f30922a;
        }
        if (size == 1) {
            return AbstractC7315c0.m15648b((Pair) list.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.f28131a, pair.f28132b);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: m */
    public static LinkedHashMap m15646m(Map map) {
        AbstractC6405j.m14278f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
