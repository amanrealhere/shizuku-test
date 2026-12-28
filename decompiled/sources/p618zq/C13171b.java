package p618zq;

import aq.C0726b0;
import kotlin.jvm.internal.AbstractC6405j;
import np.C7582d;
import np.C7612n0;
import p559xq.C12077q;

/* JADX INFO: renamed from: zq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C13171b {

    /* JADX INFO: renamed from: a */
    public final C12077q f48384a;

    /* JADX INFO: renamed from: b */
    public final C7582d f48385b;

    /* JADX INFO: renamed from: c */
    public final C0726b0 f48386c;

    /* JADX INFO: renamed from: d */
    public final C7612n0 f48387d;

    public C13171b(C12077q c12077q, C7582d c7582d, C0726b0 secureInvocationClient, C7612n0 c7612n0) {
        AbstractC6405j.m14278f(secureInvocationClient, "secureInvocationClient");
        this.f48384a = c12077q;
        this.f48385b = c7582d;
        this.f48386c = secureInvocationClient;
        this.f48387d = c7612n0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13171b)) {
            return false;
        }
        C13171b c13171b = (C13171b) obj;
        return this.f48384a.equals(c13171b.f48384a) && this.f48385b.equals(c13171b.f48385b) && AbstractC6405j.m14274b(this.f48386c, c13171b.f48386c) && this.f48387d.equals(c13171b.f48387d);
    }

    public final int hashCode() {
        return this.f48387d.hashCode() + ((this.f48386c.hashCode() + ((this.f48385b.hashCode() + (this.f48384a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreComponent(userManager=" + this.f48384a + ", attestationRepository=" + this.f48385b + ", secureInvocationClient=" + this.f48386c + ", spacTransparencyReportRepository=" + this.f48387d + ")";
    }
}
