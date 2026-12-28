package p578y9;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p522w9.AbstractC11139k0;

/* JADX INFO: renamed from: y9.be */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12328be {
    /* JADX INFO: renamed from: a */
    public static boolean m21858a(AbstractC11139k0 abstractC11139k0, Collection collection) {
        collection.getClass();
        if (collection instanceof InterfaceC12654u) {
            collection = ((InterfaceC12654u) collection).m22175a();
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
