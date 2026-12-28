package p606z6;

import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: z6.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13049m0 {

    /* JADX INFO: renamed from: a */
    public final UUID f48192a;

    /* JADX INFO: renamed from: b */
    public final EnumC13047l0 f48193b;

    /* JADX INFO: renamed from: c */
    public final HashSet f48194c;

    /* JADX INFO: renamed from: d */
    public final C13038h f48195d;

    /* JADX INFO: renamed from: e */
    public final C13038h f48196e;

    /* JADX INFO: renamed from: f */
    public final int f48197f;

    /* JADX INFO: renamed from: g */
    public final int f48198g;

    /* JADX INFO: renamed from: h */
    public final C13032e f48199h;

    /* JADX INFO: renamed from: i */
    public final long f48200i;

    /* JADX INFO: renamed from: j */
    public final C13045k0 f48201j;

    /* JADX INFO: renamed from: k */
    public final long f48202k;

    /* JADX INFO: renamed from: l */
    public final int f48203l;

    public C13049m0(UUID id2, EnumC13047l0 state, HashSet hashSet, C13038h outputData, C13038h progress, int i11, int i12, C13032e c13032e, long j11, C13045k0 c13045k0, long j12, int i13) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(outputData, "outputData");
        AbstractC6405j.m14278f(progress, "progress");
        this.f48192a = id2;
        this.f48193b = state;
        this.f48194c = hashSet;
        this.f48195d = outputData;
        this.f48196e = progress;
        this.f48197f = i11;
        this.f48198g = i12;
        this.f48199h = c13032e;
        this.f48200i = j11;
        this.f48201j = c13045k0;
        this.f48202k = j12;
        this.f48203l = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C13049m0.class.equals(obj.getClass())) {
            return false;
        }
        C13049m0 c13049m0 = (C13049m0) obj;
        if (this.f48197f == c13049m0.f48197f && this.f48198g == c13049m0.f48198g && AbstractC6405j.m14274b(this.f48192a, c13049m0.f48192a) && this.f48193b == c13049m0.f48193b && AbstractC6405j.m14274b(this.f48195d, c13049m0.f48195d) && this.f48199h.equals(c13049m0.f48199h) && this.f48200i == c13049m0.f48200i && AbstractC6405j.m14274b(this.f48201j, c13049m0.f48201j) && this.f48202k == c13049m0.f48202k && this.f48203l == c13049m0.f48203l && this.f48194c.equals(c13049m0.f48194c)) {
            return AbstractC6405j.m14274b(this.f48196e, c13049m0.f48196e);
        }
        return false;
    }

    public final int hashCode() {
        int iM153e = AbstractC0073a.m153e((this.f48199h.hashCode() + ((((((this.f48196e.hashCode() + ((this.f48194c.hashCode() + ((this.f48195d.hashCode() + ((this.f48193b.hashCode() + (this.f48192a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f48197f) * 31) + this.f48198g) * 31)) * 31, this.f48200i, 31);
        C13045k0 c13045k0 = this.f48201j;
        return Integer.hashCode(this.f48203l) + AbstractC0073a.m153e((iM153e + (c13045k0 != null ? c13045k0.hashCode() : 0)) * 31, this.f48202k, 31);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f48192a + "', state=" + this.f48193b + ", outputData=" + this.f48195d + ", tags=" + this.f48194c + ", progress=" + this.f48196e + ", runAttemptCount=" + this.f48197f + ", generation=" + this.f48198g + ", constraints=" + this.f48199h + ", initialDelayMillis=" + this.f48200i + ", periodicityInfo=" + this.f48201j + ", nextScheduleTimeMillis=" + this.f48202k + "}, stopReason=" + this.f48203l;
    }
}
