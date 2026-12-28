package p408qx;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: qx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8726a {

    /* JADX INFO: renamed from: a */
    public final Object f36606a;

    /* JADX INFO: renamed from: b */
    public final Object f36607b;

    public C8726a(Object obj, Object obj2) {
        this.f36606a = obj;
        this.f36607b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8726a)) {
            return false;
        }
        C8726a c8726a = (C8726a) obj;
        return AbstractC6405j.m14274b(this.f36606a, c8726a.f36606a) && AbstractC6405j.m14274b(this.f36607b, c8726a.f36607b);
    }

    public final int hashCode() {
        Object obj = this.f36606a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f36607b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "ApproximationBounds(lower=" + this.f36606a + ", upper=" + this.f36607b + ')';
    }
}
