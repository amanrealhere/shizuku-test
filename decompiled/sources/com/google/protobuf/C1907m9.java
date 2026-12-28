package com.google.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.m9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1907m9 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f7819a;

    /* JADX INFO: renamed from: b */
    public Object f7820b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1871j9 f7821c;

    public C1907m9(C1871j9 c1871j9, Comparable comparable, Object obj) {
        this.f7821c = c1871j9;
        this.f7819a = comparable;
        this.f7820b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f7819a.compareTo(((C1907m9) obj).f7819a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f7819a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f7820b;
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
        return this.f7819a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7820b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f7819a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f7820b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f7821c.m4168b();
        Object obj2 = this.f7820b;
        this.f7820b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f7819a + "=" + this.f7820b;
    }
}
