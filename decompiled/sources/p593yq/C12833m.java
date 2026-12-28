package p593yq;

import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;

/* JADX INFO: renamed from: yq.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C12833m {

    /* JADX INFO: renamed from: a */
    public final String f47489a;

    /* JADX INFO: renamed from: b */
    public final C0915p1 f47490b;

    public C12833m(String fingerprint, C0915p1 c0915p1) {
        AbstractC6405j.m14278f(fingerprint, "fingerprint");
        this.f47489a = fingerprint;
        this.f47490b = c0915p1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12833m)) {
            return false;
        }
        C12833m c12833m = (C12833m) obj;
        return AbstractC6405j.m14274b(this.f47489a, c12833m.f47489a) && this.f47490b.equals(c12833m.f47490b);
    }

    public final int hashCode() {
        return this.f47490b.hashCode() + (this.f47489a.hashCode() * 31);
    }

    public final String toString() {
        return "InFlightPolicyRefresh(fingerprint=" + this.f47489a + ", job=" + this.f47490b + ")";
    }
}
