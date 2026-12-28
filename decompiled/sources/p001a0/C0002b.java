package p001a0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p008a7.C0143m;
import p187h7.C5342k;

/* JADX INFO: renamed from: a0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0002b {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f3a;

    public C0002b(int i11) {
        switch (i11) {
            case 1:
                this.f3a = new LinkedHashMap();
                break;
            default:
                this.f3a = new LinkedHashMap(0, 0.75f, true);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public C0143m m6a(C5342k id2) {
        AbstractC6405j.m14278f(id2, "id");
        return (C0143m) this.f3a.remove(id2);
    }

    /* JADX INFO: renamed from: b */
    public List m7b(String workSpecId) {
        AbstractC6405j.m14278f(workSpecId, "workSpecId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f3a;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (AbstractC6405j.m14274b(((C5342k) entry.getKey()).f24739a, workSpecId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap2.remove((C5342k) it.next());
        }
        return AbstractC7332o.m15762v0(linkedHashMap.values());
    }

    /* JADX INFO: renamed from: c */
    public C0143m m8c(C5342k c5342k) {
        LinkedHashMap linkedHashMap = this.f3a;
        Object c0143m = linkedHashMap.get(c5342k);
        if (c0143m == null) {
            c0143m = new C0143m(c5342k);
            linkedHashMap.put(c5342k, c0143m);
        }
        return (C0143m) c0143m;
    }
}
