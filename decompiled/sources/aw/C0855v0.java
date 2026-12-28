package aw;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aw.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0855v0 {

    /* JADX INFO: renamed from: a */
    public C0863z0 f3855a;

    /* JADX INFO: renamed from: b */
    public String f3856b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0855v0)) {
            return false;
        }
        C0855v0 c0855v0 = (C0855v0) obj;
        return AbstractC6405j.m14274b(this.f3855a, c0855v0.f3855a) && AbstractC6405j.m14274b(this.f3856b, c0855v0.f3856b);
    }

    public final int hashCode() {
        int iHashCode = this.f3855a.hashCode() * 31;
        String str = this.f3856b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KmFlexibleTypeUpperBound(type=");
        sb2.append(this.f3855a);
        sb2.append(", typeFlexibilityId=");
        return AbstractC8471a.m17550k(sb2, this.f3856b, ')');
    }
}
