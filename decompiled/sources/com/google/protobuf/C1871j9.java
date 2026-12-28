package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0367i1;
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

/* JADX INFO: renamed from: com.google.protobuf.j9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1871j9 extends AbstractMap {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f7678s = 0;

    /* JADX INFO: renamed from: a */
    public List f7679a;

    /* JADX INFO: renamed from: b */
    public Map f7680b;

    /* JADX INFO: renamed from: c */
    public boolean f7681c;

    /* JADX INFO: renamed from: d */
    public volatile C0367i1 f7682d;

    /* JADX INFO: renamed from: e */
    public Map f7683e;

    /* JADX INFO: renamed from: f */
    public volatile C1895l9 f7684f;

    /* JADX INFO: renamed from: g */
    public static C1871j9 m4166g() {
        C1871j9 c1871j9 = new C1871j9();
        c1871j9.f7679a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        c1871j9.f7680b = map;
        c1871j9.f7683e = map;
        return c1871j9;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m4167a(Comparable comparable) {
        int i11;
        int i12;
        int i13;
        int iCompareTo;
        int size = this.f7679a.size();
        int i14 = size - 1;
        if (i14 < 0) {
            i11 = 0;
            while (i11 <= i14) {
                i13 = (i11 + i14) / 2;
                iCompareTo = comparable.compareTo(((C1907m9) this.f7679a.get(i13)).f7819a);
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
            int iCompareTo2 = comparable.compareTo(((C1907m9) this.f7679a.get(i14)).f7819a);
            if (iCompareTo2 > 0) {
                i12 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i14;
                }
                i11 = 0;
                while (i11 <= i14) {
                    i13 = (i11 + i14) / 2;
                    iCompareTo = comparable.compareTo(((C1907m9) this.f7679a.get(i13)).f7819a);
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
    public final void m4168b() {
        if (this.f7681c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry m4169c(int i11) {
        return (Map.Entry) this.f7679a.get(i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m4168b();
        if (!this.f7679a.isEmpty()) {
            this.f7679a.clear();
        }
        if (this.f7680b.isEmpty()) {
            return;
        }
        this.f7680b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m4167a(comparable) >= 0 || this.f7680b.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Set m4170d() {
        return this.f7680b.isEmpty() ? Collections.EMPTY_SET : this.f7680b.entrySet();
    }

    /* JADX INFO: renamed from: e */
    public final SortedMap m4171e() {
        m4168b();
        if (this.f7680b.isEmpty() && !(this.f7680b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f7680b = treeMap;
            this.f7683e = treeMap.descendingMap();
        }
        return (SortedMap) this.f7680b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f7682d == null) {
            this.f7682d = new C0367i1(1, this);
        }
        return this.f7682d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1871j9)) {
            return super.equals(obj);
        }
        C1871j9 c1871j9 = (C1871j9) obj;
        int size = size();
        if (size == c1871j9.size()) {
            int size2 = this.f7679a.size();
            if (size2 != c1871j9.f7679a.size()) {
                return ((AbstractSet) entrySet()).equals(c1871j9.entrySet());
            }
            for (int i11 = 0; i11 < size2; i11++) {
                if (m4169c(i11).equals(c1871j9.m4169c(i11))) {
                }
            }
            if (size2 != size) {
                return this.f7680b.equals(c1871j9.f7680b);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m4172f() {
        if (!this.f7681c) {
            for (int i11 = 0; i11 < this.f7679a.size(); i11++) {
                Map.Entry entryM4169c = m4169c(i11);
                if (((C1878k4) ((InterfaceC1903m5) entryM4169c.getKey())).m4213y()) {
                    entryM4169c.setValue(Collections.unmodifiableList((List) entryM4169c.getValue()));
                }
            }
            for (Map.Entry entry : m4170d()) {
                if (((C1878k4) ((InterfaceC1903m5) entry.getKey())).m4213y()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (this.f7681c) {
            return;
        }
        this.f7680b = this.f7680b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f7680b);
        this.f7683e = this.f7683e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f7683e);
        this.f7681c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM4167a = m4167a(comparable);
        return iM4167a >= 0 ? ((C1907m9) this.f7679a.get(iM4167a)).f7820b : this.f7680b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m4168b();
        int iM4167a = m4167a(comparable);
        if (iM4167a >= 0) {
            return ((C1907m9) this.f7679a.get(iM4167a)).setValue(obj);
        }
        m4168b();
        if (this.f7679a.isEmpty() && !(this.f7679a instanceof ArrayList)) {
            this.f7679a = new ArrayList(16);
        }
        int i11 = -(iM4167a + 1);
        if (i11 >= 16) {
            return m4171e().put(comparable, obj);
        }
        if (this.f7679a.size() == 16) {
            C1907m9 c1907m9 = (C1907m9) this.f7679a.remove(15);
            m4171e().put(c1907m9.f7819a, c1907m9.f7820b);
        }
        this.f7679a.add(i11, new C1907m9(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f7679a.size();
        int iHashCode = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iHashCode += ((C1907m9) this.f7679a.get(i11)).hashCode();
        }
        return this.f7680b.size() > 0 ? this.f7680b.hashCode() + iHashCode : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m4174i(int i11) {
        m4168b();
        Object obj = ((C1907m9) this.f7679a.remove(i11)).f7820b;
        if (!this.f7680b.isEmpty()) {
            Iterator it = m4171e().entrySet().iterator();
            List list = this.f7679a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C1907m9(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m4168b();
        Comparable comparable = (Comparable) obj;
        int iM4167a = m4167a(comparable);
        if (iM4167a >= 0) {
            return m4174i(iM4167a);
        }
        if (this.f7680b.isEmpty()) {
            return null;
        }
        return this.f7680b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f7680b.size() + this.f7679a.size();
    }
}
