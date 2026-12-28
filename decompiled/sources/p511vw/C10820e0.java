package p511vw;

import java.util.Map;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: vw.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10820e0 implements Comparable, Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Comparable f43140a;

    /* JADX INFO: renamed from: b */
    public Object f43141b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10812a0 f43142c;

    public C10820e0(C10812a0 c10812a0, Comparable comparable, Object obj) {
        this.f43142c = c10812a0;
        this.f43140a = comparable;
        this.f43141b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f43140a.compareTo(((C10820e0) obj).f43140a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f43140a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f43141b;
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
        return this.f43140a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f43141b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f43140a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f43141b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f43142c.m20146b();
        Object obj2 = this.f43141b;
        this.f43141b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f43140a);
        String strValueOf2 = String.valueOf(this.f43141b);
        return AbstractC6317a.m14170n(new StringBuilder(strValueOf2.length() + strValueOf.length() + 1), strValueOf, "=", strValueOf2);
    }
}
