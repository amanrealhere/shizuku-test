package p129ew;

import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p358ov.AbstractC8046p;
import p358ov.AbstractC8047q;
import p406qv.C8708d;
import p474u9.AbstractC10277u7;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;

/* JADX INFO: renamed from: ew.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4317f {

    /* JADX INFO: renamed from: a */
    public static final Object f21593a;

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f21594b;

    /* JADX INFO: renamed from: c */
    public static final Set f21595c;

    /* JADX INFO: renamed from: d */
    public static final Set f21596d;

    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object, java.util.Map] */
    static {
        C10471d c10471d = AbstractC8046p.f34071j;
        Pair pair = new Pair(c10471d.m19763a(C10473f.m19773e("name")).m19770i(), AbstractC8047q.f34091d);
        Pair pair2 = new Pair(c10471d.m19763a(C10473f.m19773e("ordinal")).m19770i(), C10473f.m19773e("ordinal"));
        Pair pair3 = new Pair(AbstractC10277u7.m19543a(CaptureRoutineContract.Tool.PARAM_SIZE, AbstractC8046p.f34031C), C10473f.m19773e(CaptureRoutineContract.Tool.PARAM_SIZE));
        C10470c c10470c = AbstractC8046p.f34035G;
        Map mapM15640g = AbstractC7313b0.m15640g(pair, pair2, pair3, new Pair(AbstractC10277u7.m19543a(CaptureRoutineContract.Tool.PARAM_SIZE, c10470c), C10473f.m19773e(CaptureRoutineContract.Tool.PARAM_SIZE)), new Pair(AbstractC8046p.f34063e.m19763a(C10473f.m19773e("length")).m19770i(), C10473f.m19773e("length")), new Pair(AbstractC10277u7.m19543a("keys", c10470c), C10473f.m19773e("keySet")), new Pair(AbstractC10277u7.m19543a(StateHandler.VALUES, c10470c), C10473f.m19773e(StateHandler.VALUES)), new Pair(AbstractC10277u7.m19543a("entries", c10470c), C10473f.m19773e("entrySet")), new Pair(AbstractC10277u7.m19543a(CaptureRoutineContract.Tool.PARAM_SIZE, AbstractC8046p.f34056a0), C10473f.m19773e("length")), new Pair(AbstractC10277u7.m19543a(CaptureRoutineContract.Tool.PARAM_SIZE, AbstractC8046p.f34058b0), C10473f.m19773e("length")), new Pair(AbstractC10277u7.m19543a(CaptureRoutineContract.Tool.PARAM_SIZE, AbstractC8046p.f34060c0), C10473f.m19773e("length")));
        f21593a = mapM15640g;
        Set<Map.Entry> setEntrySet = mapM15640g.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(AbstractC7333p.m15774d(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((C10470c) entry.getKey()).f41884a.m19768g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair4 : arrayList) {
            C10473f c10473f = (C10473f) pair4.f28132b;
            Object arrayList2 = linkedHashMap.get(c10473f);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(c10473f, arrayList2);
            }
            ((List) arrayList2).add((C10473f) pair4.f28131a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7315c0.m15647a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), AbstractC7332o.m15712B((Iterable) entry2.getValue()));
        }
        f21594b = linkedHashMap2;
        ?? r1 = f21593a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r1.entrySet()) {
            String str = C8708d.f36538a;
            C10469b c10469bM17865f = C8708d.m17865f(((C10470c) entry3.getKey()).m19761b().f41884a);
            AbstractC6405j.m14275c(c10469bM17865f);
            linkedHashSet.add(c10469bM17865f.m19754a().m19760a((C10473f) entry3.getValue()));
        }
        Set setKeySet = f21593a.keySet();
        f21595c = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C10470c) it.next()).f41884a.m19768g());
        }
        f21596d = AbstractC7332o.m15711A0(arrayList3);
    }
}
