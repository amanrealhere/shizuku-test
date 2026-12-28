package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: androidx.lifecycle.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0534f1 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f2147a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m1503a() {
        LinkedHashMap linkedHashMap = this.f2147a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0522b1) it.next()).m1489b();
        }
        linkedHashMap.clear();
    }
}
