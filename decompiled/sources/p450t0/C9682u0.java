package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: t0.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9682u0 {

    /* JADX INFO: renamed from: a */
    public final String f40002a;

    public C9682u0(String str) {
        this.f40002a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9682u0) && AbstractC6405j.m14274b(this.f40002a, ((C9682u0) obj).f40002a);
    }

    public final int hashCode() {
        return this.f40002a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("OpaqueKey(key="), this.f40002a, ')');
    }
}
