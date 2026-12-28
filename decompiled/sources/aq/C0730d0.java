package aq;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aq.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0730d0 extends AbstractC0738h0 {

    /* JADX INFO: renamed from: a */
    public final String f3528a;

    /* JADX INFO: renamed from: b */
    public final String f3529b;

    /* JADX INFO: renamed from: c */
    public final Integer f3530c;

    public C0730d0(String requestId, String str, Integer num) {
        AbstractC6405j.m14278f(requestId, "requestId");
        this.f3528a = requestId;
        this.f3529b = str;
        this.f3530c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0730d0)) {
            return false;
        }
        C0730d0 c0730d0 = (C0730d0) obj;
        return AbstractC6405j.m14274b(this.f3528a, c0730d0.f3528a) && AbstractC6405j.m14274b(this.f3529b, c0730d0.f3529b) && AbstractC6405j.m14274b(this.f3530c, c0730d0.f3530c);
    }

    public final int hashCode() {
        int iHashCode = this.f3528a.hashCode() * 31;
        String str = this.f3529b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f3530c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("RecordFailed(requestId=", this.f3528a, ", errorMessage=", this.f3529b, ", errorCode=");
        sbM17555p.append(this.f3530c);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
