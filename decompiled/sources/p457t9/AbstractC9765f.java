package p457t9;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: t9.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9765f extends AbstractC9760a implements Set {

    /* JADX INFO: renamed from: b */
    public transient AbstractC9763d f40146b;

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
}
