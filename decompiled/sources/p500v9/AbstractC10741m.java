package p500v9;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: v9.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10741m extends AbstractC10737i implements Set {

    /* JADX INFO: renamed from: b */
    public transient AbstractC10740l f42873b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC10740l m20076k() {
        AbstractC10740l abstractC10740l = this.f42873b;
        if (abstractC10740l != null) {
            return abstractC10740l;
        }
        C10743o c10743o = new C10743o((C10729a) this);
        this.f42873b = c10743o;
        return c10743o;
    }
}
