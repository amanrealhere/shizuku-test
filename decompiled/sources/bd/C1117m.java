package bd;

import java.util.Map;

/* JADX INFO: renamed from: bd.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1117m implements Map.Entry {

    /* JADX INFO: renamed from: H */
    public Object f4963H;

    /* JADX INFO: renamed from: L */
    public int f4964L;

    /* JADX INFO: renamed from: a */
    public C1117m f4965a;

    /* JADX INFO: renamed from: b */
    public C1117m f4966b;

    /* JADX INFO: renamed from: c */
    public C1117m f4967c;

    /* JADX INFO: renamed from: d */
    public C1117m f4968d;

    /* JADX INFO: renamed from: e */
    public C1117m f4969e;

    /* JADX INFO: renamed from: f */
    public final Object f4970f;

    /* JADX INFO: renamed from: s */
    public final boolean f4971s;

    public C1117m(boolean z9) {
        this.f4970f = null;
        this.f4971s = z9;
        this.f4969e = this;
        this.f4968d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f4970f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f4963H;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4970f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4963H;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f4970f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f4963H;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f4971s) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f4963H;
        this.f4963H = obj;
        return obj2;
    }

    public final String toString() {
        return this.f4970f + "=" + this.f4963H;
    }

    public C1117m(boolean z9, C1117m c1117m, Object obj, C1117m c1117m2, C1117m c1117m3) {
        this.f4965a = c1117m;
        this.f4970f = obj;
        this.f4971s = z9;
        this.f4964L = 1;
        this.f4968d = c1117m2;
        this.f4969e = c1117m3;
        c1117m3.f4968d = this;
        c1117m2.f4969e = this;
    }
}
