package p522w9;

import bv.InterfaceC1205a;
import bv.InterfaceC1208d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlin.jvm.internal.C6413r;
import mu.InterfaceC7342y;

/* JADX INFO: renamed from: w9.tf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11324tf {
    /* JADX INFO: renamed from: a */
    public static Map m20571a(InterfaceC7342y interfaceC7342y) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itSourceIterator = interfaceC7342y.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object objKeyOf = interfaceC7342y.keyOf(itSourceIterator.next());
            Object c6413r = linkedHashMap.get(objKeyOf);
            if (c6413r == null && !linkedHashMap.containsKey(objKeyOf)) {
                c6413r = new C6413r();
            }
            C6413r c6413r2 = (C6413r) c6413r;
            c6413r2.f28153a++;
            linkedHashMap.put(objKeyOf, c6413r2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            AbstractC6405j.m14276d(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
            if ((entry instanceof InterfaceC1205a) && !(entry instanceof InterfaceC1208d)) {
                AbstractC6419x.m14305j(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((C6413r) entry.getValue()).f28153a));
        }
        return AbstractC6419x.m14298c(linkedHashMap);
    }
}
