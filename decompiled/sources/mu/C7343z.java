package mu;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mu.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C7343z {

    /* JADX INFO: renamed from: a */
    public final int f30924a;

    /* JADX INFO: renamed from: b */
    public final Object f30925b;

    public C7343z(int i11, Object obj) {
        this.f30924a = i11;
        this.f30925b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7343z)) {
            return false;
        }
        C7343z c7343z = (C7343z) obj;
        return this.f30924a == c7343z.f30924a && AbstractC6405j.m14274b(this.f30925b, c7343z.f30925b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f30924a) * 31;
        Object obj = this.f30925b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f30924a + ", value=" + this.f30925b + ')';
    }
}
