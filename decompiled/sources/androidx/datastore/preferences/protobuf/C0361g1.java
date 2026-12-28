package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0361g1 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f1650a;

    /* JADX INFO: renamed from: b */
    public Object f1651b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0358f1 f1652c;

    public C0361g1(C0358f1 c0358f1, Comparable comparable, Object obj) {
        this.f1652c = c0358f1;
        this.f1650a = comparable;
        this.f1651b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f1650a.compareTo(((C0361g1) obj).f1650a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f1650a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f1651b;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f1650a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f1651b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f1650a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f1651b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f1652c.m958b();
        Object obj2 = this.f1651b;
        this.f1651b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f1650a + "=" + this.f1651b;
    }
}
