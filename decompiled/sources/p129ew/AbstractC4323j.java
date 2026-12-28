package p129ew;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import mu.AbstractC7313b0;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10476i;

/* JADX INFO: renamed from: ew.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4323j {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f21609a;

    /* JADX INFO: renamed from: b */
    public static final Map f21610b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f21609a = linkedHashMap;
        m11785b(C10476i.f41927x, m11784a("java.util.ArrayList", "java.util.LinkedList"));
        m11785b(C10476i.f41928y, m11784a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        m11785b(C10476i.f41929z, m11784a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        C10470c c10470c = new C10470c("java.util.function.Function");
        m11785b(new C10469b(c10470c.m19761b(), c10470c.f41884a.m19768g()), m11784a("java.util.function.UnaryOperator"));
        C10470c c10470c2 = new C10470c("java.util.function.BiFunction");
        m11785b(new C10469b(c10470c2.m19761b(), c10470c2.f41884a.m19768g()), m11784a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((C10469b) entry.getKey()).m19754a(), ((C10469b) entry.getValue()).m19754a()));
        }
        f21610b = AbstractC7313b0.m15645l(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m11784a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            C10470c c10470c = new C10470c(str);
            arrayList.add(new C10469b(c10470c.m19761b(), c10470c.f41884a.m19768g()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m11785b(C10469b c10469b, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f21609a.put(obj, c10469b);
        }
    }
}
