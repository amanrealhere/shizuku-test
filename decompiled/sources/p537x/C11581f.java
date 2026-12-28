package p537x;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: x.f */
/* JADX INFO: loaded from: classes.dex */
public class C11581f implements Iterable {

    /* JADX INFO: renamed from: a */
    public C11578c f44814a;

    /* JADX INFO: renamed from: b */
    public C11578c f44815b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f44816c = new WeakHashMap();

    /* JADX INFO: renamed from: d */
    public int f44817d = 0;

    /* JADX INFO: renamed from: e */
    public C11578c mo20849e(Object obj) {
        C11578c c11578c = this.f44814a;
        while (c11578c != null && !c11578c.f44807a.equals(obj)) {
            c11578c = c11578c.f44809c;
        }
        return c11578c;
    }

    public final boolean equals(Object obj) {
        C11577b c11577b;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11581f)) {
            return false;
        }
        C11581f c11581f = (C11581f) obj;
        if (this.f44817d != c11581f.f44817d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c11581f.iterator();
        while (true) {
            c11577b = (C11577b) it;
            if (!c11577b.hasNext()) {
                break;
            }
            C11577b c11577b2 = (C11577b) it2;
            if (!c11577b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c11577b.next();
            Object next = c11577b2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (c11577b.hasNext() || ((C11577b) it2).hasNext()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public Object mo20850f(Object obj) {
        C11578c c11578cMo20849e = mo20849e(obj);
        if (c11578cMo20849e == null) {
            return null;
        }
        this.f44817d--;
        WeakHashMap weakHashMap = this.f44816c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC11580e) it.next()).mo20851a(c11578cMo20849e);
            }
        }
        C11578c c11578c = c11578cMo20849e.f44810d;
        if (c11578c != null) {
            c11578c.f44809c = c11578cMo20849e.f44809c;
        } else {
            this.f44814a = c11578cMo20849e.f44809c;
        }
        C11578c c11578c2 = c11578cMo20849e.f44809c;
        if (c11578c2 != null) {
            c11578c2.f44810d = c11578c;
        } else {
            this.f44815b = c11578c;
        }
        c11578cMo20849e.f44809c = null;
        c11578cMo20849e.f44810d = null;
        return c11578cMo20849e.f44808b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C11577b c11577b = (C11577b) it;
            if (!c11577b.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c11577b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C11577b c11577b = new C11577b(this.f44814a, this.f44815b, 0);
        this.f44816c.put(c11577b, Boolean.FALSE);
        return c11577b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C11577b c11577b = (C11577b) it;
            if (!c11577b.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) c11577b.next()).toString());
            if (c11577b.hasNext()) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
    }
}
