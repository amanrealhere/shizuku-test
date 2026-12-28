package p578y9;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p522w9.AbstractC11139k0;
import p522w9.InterfaceC11026e0;

/* JADX INFO: renamed from: y9.xb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12720xb {
    /* JADX INFO: renamed from: a */
    public static int m22235a(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m22236b(AbstractC11139k0 abstractC11139k0, Collection collection) {
        collection.getClass();
        if (collection instanceof InterfaceC11026e0) {
            collection = ((InterfaceC11026e0) collection).m20365a();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= abstractC11139k0.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= abstractC11139k0.remove(it.next());
            }
            return zRemove;
        }
        Iterator<E> it2 = abstractC11139k0.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }
}
