package mw;

import java.util.LinkedHashMap;
import java.util.Map;
import mu.AbstractC7315c0;

/* JADX INFO: renamed from: mw.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C7390r {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f31010a;

    public C7390r(LinkedHashMap linkedHashMap) {
        this.f31010a = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final C7390r m15808a() {
        LinkedHashMap linkedHashMap = this.f31010a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7315c0.m15647a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            C7377e c7377e = (C7377e) entry.getValue();
            linkedHashMap2.put(key, new C7377e(c7377e.f30980a, c7377e.f30981b, c7377e.f30982c, true));
        }
        return new C7390r(linkedHashMap2);
    }
}
