package mu;

import com.google.protobuf.EnumC1814f0;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mu.c0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7315c0 {
    /* JADX INFO: renamed from: a */
    public static int m15647a(int i11) {
        if (i11 < 0) {
            return i11;
        }
        if (i11 < 3) {
            return i11 + 1;
        }
        return i11 < 1073741824 ? (int) ((i11 / 0.75f) + 1.0f) : EnumC1814f0.EDITION_MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    public static Map m15648b(Pair pair) {
        AbstractC6405j.m14278f(pair, "pair");
        Map mapSingletonMap = Collections.singletonMap(pair.f28131a, pair.f28132b);
        AbstractC6405j.m14277e(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: c */
    public static TreeMap m15649c(Map map, Comparator comparator) {
        AbstractC6405j.m14278f(map, "<this>");
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        return treeMap;
    }
}
