package p129ew;

import cx.EnumC3577c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p489uw.C10473f;

/* JADX INFO: renamed from: ew.g0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4320g0 {

    /* JADX INFO: renamed from: a */
    public static final ArrayList f21597a;

    /* JADX INFO: renamed from: b */
    public static final ArrayList f21598b;

    /* JADX INFO: renamed from: c */
    public static final Object f21599c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f21600d;

    /* JADX INFO: renamed from: e */
    public static final Set f21601e;

    /* JADX INFO: renamed from: f */
    public static final Set f21602f;

    /* JADX INFO: renamed from: g */
    public static final C4312c0 f21603g;

    /* JADX INFO: renamed from: h */
    public static final Object f21604h;

    /* JADX INFO: renamed from: i */
    public static final LinkedHashMap f21605i;

    /* JADX INFO: renamed from: j */
    public static final HashSet f21606j;

    /* JADX INFO: renamed from: k */
    public static final LinkedHashMap f21607k;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.Object, java.util.Map] */
    static {
        Set<String> setM15683Q = AbstractC7329l.m15683Q(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(setM15683Q, 10));
        for (String str : setM15683Q) {
            String strM10796d = EnumC3577c.BOOLEAN.m10796d();
            AbstractC6405j.m14277e(strM10796d, "getDesc(...)");
            arrayList.add(C4325l.m11786a("java/util/Collection", str, "Ljava/util/Collection;", strM10796d));
        }
        f21597a = arrayList;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C4312c0) it.next()).f21583e);
        }
        f21598b = arrayList2;
        ArrayList arrayList3 = f21597a;
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((C4312c0) it2.next()).f21580b.m19776b());
        }
        String strConcat = "java/util/".concat("Collection");
        EnumC3577c enumC3577c = EnumC3577c.BOOLEAN;
        String strM10796d2 = enumC3577c.m10796d();
        AbstractC6405j.m14277e(strM10796d2, "getDesc(...)");
        C4312c0 c4312c0M11786a = C4325l.m11786a(strConcat, "contains", "Ljava/lang/Object;", strM10796d2);
        EnumC4318f0 enumC4318f0 = EnumC4318f0.FALSE;
        Pair pair = new Pair(c4312c0M11786a, enumC4318f0);
        String strConcat2 = "java/util/".concat("Collection");
        String strM10796d3 = enumC3577c.m10796d();
        AbstractC6405j.m14277e(strM10796d3, "getDesc(...)");
        Pair pair2 = new Pair(C4325l.m11786a(strConcat2, "remove", "Ljava/lang/Object;", strM10796d3), enumC4318f0);
        String strConcat3 = "java/util/".concat("Map");
        String strM10796d4 = enumC3577c.m10796d();
        AbstractC6405j.m14277e(strM10796d4, "getDesc(...)");
        Pair pair3 = new Pair(C4325l.m11786a(strConcat3, "containsKey", "Ljava/lang/Object;", strM10796d4), enumC4318f0);
        String strConcat4 = "java/util/".concat("Map");
        String strM10796d5 = enumC3577c.m10796d();
        AbstractC6405j.m14277e(strM10796d5, "getDesc(...)");
        Pair pair4 = new Pair(C4325l.m11786a(strConcat4, "containsValue", "Ljava/lang/Object;", strM10796d5), enumC4318f0);
        String strConcat5 = "java/util/".concat("Map");
        String strM10796d6 = enumC3577c.m10796d();
        AbstractC6405j.m14277e(strM10796d6, "getDesc(...)");
        Pair pair5 = new Pair(C4325l.m11786a(strConcat5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strM10796d6), enumC4318f0);
        Pair pair6 = new Pair(C4325l.m11786a("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), EnumC4318f0.MAP_GET_OR_DEFAULT);
        C4312c0 c4312c0M11786a2 = C4325l.m11786a("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        EnumC4318f0 enumC4318f1 = EnumC4318f0.NULL;
        Pair pair7 = new Pair(c4312c0M11786a2, enumC4318f1);
        Pair pair8 = new Pair(C4325l.m11786a("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), enumC4318f1);
        String strConcat6 = "java/util/".concat("List");
        EnumC3577c enumC3577c2 = EnumC3577c.INT;
        String strM10796d7 = enumC3577c2.m10796d();
        AbstractC6405j.m14277e(strM10796d7, "getDesc(...)");
        C4312c0 c4312c0M11786a3 = C4325l.m11786a(strConcat6, "indexOf", "Ljava/lang/Object;", strM10796d7);
        EnumC4318f0 enumC4318f2 = EnumC4318f0.INDEX;
        Pair pair9 = new Pair(c4312c0M11786a3, enumC4318f2);
        String strConcat7 = "java/util/".concat("List");
        String strM10796d8 = enumC3577c2.m10796d();
        AbstractC6405j.m14277e(strM10796d8, "getDesc(...)");
        Map mapM15640g = AbstractC7313b0.m15640g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(C4325l.m11786a(strConcat7, "lastIndexOf", "Ljava/lang/Object;", strM10796d8), enumC4318f2));
        f21599c = mapM15640g;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(mapM15640g.size()));
        for (Map.Entry entry : mapM15640g.entrySet()) {
            linkedHashMap.put(((C4312c0) entry.getKey()).f21583e, entry.getValue());
        }
        f21600d = linkedHashMap;
        LinkedHashSet linkedHashSetM15657e = AbstractC7325h0.m15657e(f21599c.keySet(), f21597a);
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(linkedHashSetM15657e, 10));
        Iterator it3 = linkedHashSetM15657e.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((C4312c0) it3.next()).f21580b);
        }
        f21601e = AbstractC7332o.m15711A0(arrayList5);
        ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(linkedHashSetM15657e, 10));
        Iterator it4 = linkedHashSetM15657e.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((C4312c0) it4.next()).f21583e);
        }
        f21602f = AbstractC7332o.m15711A0(arrayList6);
        EnumC3577c enumC3577c3 = EnumC3577c.INT;
        String strM10796d9 = enumC3577c3.m10796d();
        AbstractC6405j.m14277e(strM10796d9, "getDesc(...)");
        C4312c0 c4312c0M11786a4 = C4325l.m11786a("java/util/List", "removeAt", strM10796d9, "Ljava/lang/Object;");
        f21603g = c4312c0M11786a4;
        String strConcat8 = "java/lang/".concat("Number");
        String strM10796d10 = EnumC3577c.BYTE.m10796d();
        AbstractC6405j.m14277e(strM10796d10, "getDesc(...)");
        Pair pair10 = new Pair(C4325l.m11786a(strConcat8, "toByte", "", strM10796d10), C10473f.m19773e("byteValue"));
        String strConcat9 = "java/lang/".concat("Number");
        String strM10796d11 = EnumC3577c.SHORT.m10796d();
        AbstractC6405j.m14277e(strM10796d11, "getDesc(...)");
        Pair pair11 = new Pair(C4325l.m11786a(strConcat9, "toShort", "", strM10796d11), C10473f.m19773e("shortValue"));
        String strConcat10 = "java/lang/".concat("Number");
        String strM10796d12 = enumC3577c3.m10796d();
        AbstractC6405j.m14277e(strM10796d12, "getDesc(...)");
        Pair pair12 = new Pair(C4325l.m11786a(strConcat10, "toInt", "", strM10796d12), C10473f.m19773e("intValue"));
        String strConcat11 = "java/lang/".concat("Number");
        String strM10796d13 = EnumC3577c.LONG.m10796d();
        AbstractC6405j.m14277e(strM10796d13, "getDesc(...)");
        Pair pair13 = new Pair(C4325l.m11786a(strConcat11, "toLong", "", strM10796d13), C10473f.m19773e("longValue"));
        String strConcat12 = "java/lang/".concat("Number");
        String strM10796d14 = EnumC3577c.FLOAT.m10796d();
        AbstractC6405j.m14277e(strM10796d14, "getDesc(...)");
        Pair pair14 = new Pair(C4325l.m11786a(strConcat12, "toFloat", "", strM10796d14), C10473f.m19773e("floatValue"));
        String strConcat13 = "java/lang/".concat("Number");
        String strM10796d15 = EnumC3577c.DOUBLE.m10796d();
        AbstractC6405j.m14277e(strM10796d15, "getDesc(...)");
        Pair pair15 = new Pair(C4325l.m11786a(strConcat13, "toDouble", "", strM10796d15), C10473f.m19773e("doubleValue"));
        Pair pair16 = new Pair(c4312c0M11786a4, C10473f.m19773e("remove"));
        String strConcat14 = "java/lang/".concat("CharSequence");
        String strM10796d16 = enumC3577c3.m10796d();
        AbstractC6405j.m14277e(strM10796d16, "getDesc(...)");
        String strM10796d17 = EnumC3577c.CHAR.m10796d();
        AbstractC6405j.m14277e(strM10796d17, "getDesc(...)");
        Map mapM15640g2 = AbstractC7313b0.m15640g(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(C4325l.m11786a(strConcat14, "get", strM10796d16, strM10796d17), C10473f.m19773e("charAt")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicInteger"), "load", "", "I"), C10473f.m19773e("get")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicInteger"), "store", "I", "V"), C10473f.m19773e("set")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicInteger"), "exchange", "I", "I"), C10473f.m19773e("getAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicInteger"), "fetchAndAdd", "I", "I"), C10473f.m19773e("getAndAdd")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicInteger"), "addAndFetch", "I", "I"), C10473f.m19773e("addAndGet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLong"), "load", "", "J"), C10473f.m19773e("get")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLong"), "store", "J", "V"), C10473f.m19773e("set")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLong"), "exchange", "J", "J"), C10473f.m19773e("getAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLong"), "fetchAndAdd", "J", "J"), C10473f.m19773e("getAndAdd")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLong"), "addAndFetch", "J", "J"), C10473f.m19773e("addAndGet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicBoolean"), "load", "", "Z"), C10473f.m19773e("get")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicBoolean"), "store", "Z", "V"), C10473f.m19773e("set")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicBoolean"), "exchange", "Z", "Z"), C10473f.m19773e("getAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicReference"), "load", "", "Ljava/lang/Object;"), C10473f.m19773e("get")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicReference"), "store", "Ljava/lang/Object;", "V"), C10473f.m19773e("set")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), C10473f.m19773e("getAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "loadAt", "I", "I"), C10473f.m19773e("get")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "storeAt", "II", "V"), C10473f.m19773e("set")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "exchangeAt", "II", "I"), C10473f.m19773e("getAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), C10473f.m19773e("compareAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), C10473f.m19773e("getAndAdd")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), C10473f.m19773e("addAndGet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "loadAt", "I", "J"), C10473f.m19773e("get")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "storeAt", "IJ", "V"), C10473f.m19773e("set")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "exchangeAt", "IJ", "J"), C10473f.m19773e("getAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), C10473f.m19773e("compareAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), C10473f.m19773e("getAndAdd")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), C10473f.m19773e("addAndGet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), C10473f.m19773e("get")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), C10473f.m19773e("set")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), C10473f.m19773e("getAndSet")), new Pair(C4325l.m11786a("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), C10473f.m19773e("compareAndSet")));
        f21604h = mapM15640g2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7315c0.m15647a(mapM15640g2.size()));
        for (Map.Entry entry2 : mapM15640g2.entrySet()) {
            linkedHashMap2.put(((C4312c0) entry2.getKey()).f21583e, entry2.getValue());
        }
        f21605i = linkedHashMap2;
        ?? r1 = f21604h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r1.entrySet()) {
            C4312c0 c4312c0 = (C4312c0) entry3.getKey();
            C10473f name = (C10473f) entry3.getValue();
            String classInternalName = c4312c0.f21579a;
            String str2 = c4312c0.f21581c;
            String str3 = c4312c0.f21582d;
            AbstractC6405j.m14278f(classInternalName, "classInternalName");
            AbstractC6405j.m14278f(name, "name");
            String jvmDescriptor = name + '(' + str2 + ')' + str3;
            AbstractC6405j.m14278f(jvmDescriptor, "jvmDescriptor");
            linkedHashSet.add(classInternalName + '.' + jvmDescriptor);
        }
        Set setKeySet = f21604h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((C4312c0) it5.next()).f21580b);
        }
        f21606j = hashSet;
        Set<Map.Entry> setEntrySet = f21604h.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(AbstractC7333p.m15774d(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((C4312c0) entry4.getKey()).f21580b, entry4.getValue()));
        }
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList7, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM15647a);
        for (Pair pair17 : arrayList7) {
            linkedHashMap3.put((C10473f) pair17.f28132b, (C10473f) pair17.f28131a);
        }
        f21607k = linkedHashMap3;
    }
}
