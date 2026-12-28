package p545x9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p490ux.C10482e;

/* JADX INFO: renamed from: x9.ca */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11688ca {
    /* JADX INFO: renamed from: a */
    public static final Collection m20967a(Collection collection, Collection collection2) {
        AbstractC6405j.m14278f(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final C10482e m20968b(ArrayList arrayList) {
        C10482e c10482e = new C10482e();
        for (Object obj : arrayList) {
            InterfaceC4354o interfaceC4354o = (InterfaceC4354o) obj;
            if (interfaceC4354o != null && interfaceC4354o != C4353n.f21720b) {
                c10482e.add(obj);
            }
        }
        return c10482e;
    }
}
