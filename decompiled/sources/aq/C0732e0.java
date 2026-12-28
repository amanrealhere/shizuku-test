package aq;

import com.sec.spac.core.domain.model.Attestation;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: aq.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0732e0 extends AbstractC0738h0 {

    /* JADX INFO: renamed from: a */
    public final String f3533a;

    /* JADX INFO: renamed from: b */
    public final Attestation f3534b;

    public C0732e0(String requestId, Attestation attestation) {
        AbstractC6405j.m14278f(requestId, "requestId");
        this.f3533a = requestId;
        this.f3534b = attestation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0732e0)) {
            return false;
        }
        C0732e0 c0732e0 = (C0732e0) obj;
        return AbstractC6405j.m14274b(this.f3533a, c0732e0.f3533a) && AbstractC6405j.m14274b(this.f3534b, c0732e0.f3534b);
    }

    public final int hashCode() {
        return this.f3534b.hashCode() + (this.f3533a.hashCode() * 31);
    }

    public final String toString() {
        return "RecordServedAttestation(requestId=" + this.f3533a + ", attestation=" + this.f3534b + ")";
    }
}
