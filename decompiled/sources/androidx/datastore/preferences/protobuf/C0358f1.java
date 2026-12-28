package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0358f1 extends AbstractMap {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f1637f = 0;

    /* JADX INFO: renamed from: a */
    public List f1638a;

    /* JADX INFO: renamed from: b */
    public Map f1639b;

    /* JADX INFO: renamed from: c */
    public boolean f1640c;

    /* JADX INFO: renamed from: d */
    public volatile C0367i1 f1641d;

    /* JADX INFO: renamed from: e */
    public Map f1642e;

    /* JADX INFO: renamed from: f */
    public static C0358f1 m956f() {
        C0358f1 c0358f1 = new C0358f1();
        c0358f1.f1638a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        c0358f1.f1639b = map;
        c0358f1.f1642e = map;
        return c0358f1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m957a(Comparable comparable) {
        int i11;
        int i12;
        int i13;
        int iCompareTo;
        int size = this.f1638a.size();
        int i14 = size - 1;
        if (i14 < 0) {
            i11 = 0;
            while (i11 <= i14) {
                i13 = (i11 + i14) / 2;
                iCompareTo = comparable.compareTo(((C0361g1) this.f1638a.get(i13)).f1650a);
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
            int iCompareTo2 = comparable.compareTo(((C0361g1) this.f1638a.get(i14)).f1650a);
            if (iCompareTo2 > 0) {
                i12 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i14;
                }
                i11 = 0;
                while (i11 <= i14) {
                    i13 = (i11 + i14) / 2;
                    iCompareTo = comparable.compareTo(((C0361g1) this.f1638a.get(i13)).f1650a);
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
    public final void m958b() {
        if (this.f1640c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry m959c(int i11) {
        return (Map.Entry) this.f1638a.get(i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m958b();
        if (!this.f1638a.isEmpty()) {
            this.f1638a.clear();
        }
        if (this.f1639b.isEmpty()) {
            return;
        }
        this.f1639b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m957a(comparable) >= 0 || this.f1639b.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Set m960d() {
        return this.f1639b.isEmpty() ? Collections.EMPTY_SET : this.f1639b.entrySet();
    }

    /* JADX INFO: renamed from: e */
    public final SortedMap m961e() {
        m958b();
        if (this.f1639b.isEmpty() && !(this.f1639b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f1639b = treeMap;
            this.f1642e = treeMap.descendingMap();
        }
        return (SortedMap) this.f1639b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f1641d == null) {
            this.f1641d = new C0367i1(0, this);
        }
        return this.f1641d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0358f1)) {
            return super.equals(obj);
        }
        C0358f1 c0358f1 = (C0358f1) obj;
        int size = size();
        if (size == c0358f1.size()) {
            int size2 = this.f1638a.size();
            if (size2 != c0358f1.f1638a.size()) {
                return ((AbstractSet) entrySet()).equals(c0358f1.entrySet());
            }
            for (int i11 = 0; i11 < size2; i11++) {
                if (m959c(i11).equals(c0358f1.m959c(i11))) {
                }
            }
            if (size2 != size) {
                return this.f1639b.equals(c0358f1.f1639b);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m958b();
        int iM957a = m957a(comparable);
        if (iM957a >= 0) {
            return ((C0361g1) this.f1638a.get(iM957a)).setValue(obj);
        }
        m958b();
        if (this.f1638a.isEmpty() && !(this.f1638a instanceof ArrayList)) {
            this.f1638a = new ArrayList(16);
        }
        int i11 = -(iM957a + 1);
        if (i11 >= 16) {
            return m961e().put(comparable, obj);
        }
        if (this.f1638a.size() == 16) {
            C0361g1 c0361g1 = (C0361g1) this.f1638a.remove(15);
            m961e().put(c0361g1.f1650a, c0361g1.f1651b);
        }
        this.f1638a.add(i11, new C0361g1(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM957a = m957a(comparable);
        return iM957a >= 0 ? ((C0361g1) this.f1638a.get(iM957a)).f1651b : this.f1639b.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public final Object m963h(int i11) {
        m958b();
        Object obj = ((C0361g1) this.f1638a.remove(i11)).f1651b;
        if (!this.f1639b.isEmpty()) {
            Iterator it = m961e().entrySet().iterator();
            List list = this.f1638a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C0361g1(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f1638a.size();
        int iHashCode = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iHashCode += ((C0361g1) this.f1638a.get(i11)).hashCode();
        }
        return this.f1639b.size() > 0 ? this.f1639b.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m958b();
        Comparable comparable = (Comparable) obj;
        int iM957a = m957a(comparable);
        if (iM957a >= 0) {
            return m963h(iM957a);
        }
        if (this.f1639b.isEmpty()) {
            return null;
        }
        return this.f1639b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f1639b.size() + this.f1638a.size();
    }
}
