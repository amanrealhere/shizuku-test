package p537x;

import java.util.Map;

/* JADX INFO: renamed from: x.c */
/* JADX INFO: loaded from: classes.dex */
public final class C11578c implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Object f44807a;

    /* JADX INFO: renamed from: b */
    public final Object f44808b;

    /* JADX INFO: renamed from: c */
    public C11578c f44809c;

    /* JADX INFO: renamed from: d */
    public C11578c f44810d;

    public C11578c(Object obj, Object obj2) {
        this.f44807a = obj;
        this.f44808b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11578c)) {
            return false;
        }
        C11578c c11578c = (C11578c) obj;
        return this.f44807a.equals(c11578c.f44807a) && this.f44808b.equals(c11578c.f44808b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f44807a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f44808b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f44808b.hashCode() ^ this.f44807a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f44807a + "=" + this.f44808b;
    }
}
