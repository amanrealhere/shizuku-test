package p434ry;

import bv.InterfaceC1205a;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ry.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9327q0 implements Map.Entry, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final Object f38326a;

    /* JADX INFO: renamed from: b */
    public final Object f38327b;

    public C9327q0(Object obj, Object obj2) {
        this.f38326a = obj;
        this.f38327b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9327q0)) {
            return false;
        }
        C9327q0 c9327q0 = (C9327q0) obj;
        return AbstractC6405j.m14274b(this.f38326a, c9327q0.f38326a) && AbstractC6405j.m14274b(this.f38327b, c9327q0.f38327b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f38326a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f38327b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f38326a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f38327b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.f38326a + ", value=" + this.f38327b + ')';
    }
}
