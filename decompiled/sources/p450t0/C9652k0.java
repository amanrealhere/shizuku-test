package p450t0;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: t0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9652k0 {

    /* JADX INFO: renamed from: a */
    public final Integer f39833a;

    /* JADX INFO: renamed from: b */
    public final Object f39834b;

    public C9652k0(Integer num, Object obj) {
        this.f39833a = num;
        this.f39834b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9652k0)) {
            return false;
        }
        C9652k0 c9652k0 = (C9652k0) obj;
        return this.f39833a.equals(c9652k0.f39833a) && AbstractC6405j.m14274b(this.f39834b, c9652k0.f39834b);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.f39833a.hashCode() * 31;
        Object obj = this.f39834b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f39833a + ", right=" + this.f39834b + ')';
    }
}
