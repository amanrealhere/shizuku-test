package p511vw;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: vw.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10812a0 extends AbstractMap {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f43116f = 0;

    /* JADX INFO: renamed from: a */
    public final int f43117a;

    /* JADX INFO: renamed from: b */
    public List f43118b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c */
    public Map f43119c = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: d */
    public boolean f43120d;

    /* JADX INFO: renamed from: e */
    public volatile C0367i1 f43121e;

    public C10812a0(int i11) {
        this.f43117a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m20145a(Comparable comparable) {
        int i11;
        int i12;
        int i13;
        int iCompareTo;
        int size = this.f43118b.size();
        int i14 = size - 1;
        if (i14 < 0) {
            i11 = 0;
            while (i11 <= i14) {
                i13 = (i11 + i14) / 2;
                iCompareTo = comparable.compareTo(((C10820e0) this.f43118b.get(i13)).f43140a);
                if (iCompareTo < 0) {
                    i14 = i13 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i13;
                    }
                    i11 = i13 + 1;
                }
            }
            i12 = i11 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((C10820e0) this.f43118b.get(i14)).f43140a);
            if (iCompareTo2 > 0) {
                i12 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i14;
                }
                i11 = 0;
                while (i11 <= i14) {
                    i13 = (i11 + i14) / 2;
                    iCompareTo = comparable.compareTo(((C10820e0) this.f43118b.get(i13)).f43140a);
                    if (iCompareTo < 0) {
                        i14 = i13 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i13;
                        }
                        i11 = i13 + 1;
                    }
                }
                i12 = i11 + 1;
            }
        }
        return -i12;
    }

    /* JADX INFO: renamed from: b */
    public final void m20146b() {
        if (this.f43120d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Iterable m20147c() {
        return this.f43119c.isEmpty() ? AbstractC10818d0.f43130b : this.f43119c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m20146b();
        if (!this.f43118b.isEmpty()) {
            this.f43118b.clear();
        }
        if (this.f43119c.isEmpty()) {
            return;
        }
        this.f43119c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m20145a(comparable) >= 0 || this.f43119c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final SortedMap m20148d() {
        m20146b();
        if (this.f43119c.isEmpty() && !(this.f43119c instanceof TreeMap)) {
            this.f43119c = new TreeMap();
        }
        return (SortedMap) this.f43119c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m20146b();
        int iM20145a = m20145a(comparable);
        if (iM20145a >= 0) {
            return ((C10820e0) this.f43118b.get(iM20145a)).setValue(obj);
        }
        m20146b();
        boolean zIsEmpty = this.f43118b.isEmpty();
        int i11 = this.f43117a;
        if (zIsEmpty && !(this.f43118b instanceof ArrayList)) {
            this.f43118b = new ArrayList(i11);
        }
        int i12 = -(iM20145a + 1);
        if (i12 >= i11) {
            return m20148d().put(comparable, obj);
        }
        if (this.f43118b.size() == i11) {
            C10820e0 c10820e0 = (C10820e0) this.f43118b.remove(i11 - 1);
            m20148d().put(c10820e0.f43140a, c10820e0.f43141b);
        }
        this.f43118b.add(i12, new C10820e0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f43121e == null) {
            this.f43121e = new C0367i1(5, this);
        }
        return this.f43121e;
    }

    /* JADX INFO: renamed from: f */
    public final Object m20150f(int i11) {
        m20146b();
        Object obj = ((C10820e0) this.f43118b.remove(i11)).f43141b;
        if (!this.f43119c.isEmpty()) {
            Iterator it = m20148d().entrySet().iterator();
            List list = this.f43118b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C10820e0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM20145a = m20145a(comparable);
        return iM20145a >= 0 ? ((C10820e0) this.f43118b.get(iM20145a)).f43141b : this.f43119c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m20146b();
        Comparable comparable = (Comparable) obj;
        int iM20145a = m20145a(comparable);
        if (iM20145a >= 0) {
            return m20150f(iM20145a);
        }
        if (this.f43119c.isEmpty()) {
            return null;
        }
        return this.f43119c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f43119c.size() + this.f43118b.size();
    }
}
