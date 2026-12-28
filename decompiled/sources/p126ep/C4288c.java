package p126ep;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: ep.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4288c {
    private final EnumC4286a failureKind;
    private final Long failureSinceMillis;
    private final Long graceEndsAtMillis;
    private final long gracePeriodMillis;
    private final EnumC4287b health;
    private final Long lastVerifiedAtMillis;

    public C4288c(EnumC4287b health, Long l11, Long l12, long j11, Long l13, EnumC4286a failureKind) {
        AbstractC6405j.m14278f(health, "health");
        AbstractC6405j.m14278f(failureKind, "failureKind");
        this.health = health;
        this.lastVerifiedAtMillis = l11;
        this.failureSinceMillis = l12;
        this.gracePeriodMillis = j11;
        this.graceEndsAtMillis = l13;
        this.failureKind = failureKind;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC4286a m11756a() {
        return this.failureKind;
    }

    /* JADX INFO: renamed from: b */
    public final Long m11757b() {
        return this.graceEndsAtMillis;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC4287b m11758c() {
        return this.health;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4288c)) {
            return false;
        }
        C4288c c4288c = (C4288c) obj;
        return this.health == c4288c.health && AbstractC6405j.m14274b(this.lastVerifiedAtMillis, c4288c.lastVerifiedAtMillis) && AbstractC6405j.m14274b(this.failureSinceMillis, c4288c.failureSinceMillis) && this.gracePeriodMillis == c4288c.gracePeriodMillis && AbstractC6405j.m14274b(this.graceEndsAtMillis, c4288c.graceEndsAtMillis) && this.failureKind == c4288c.failureKind;
    }

    public final int hashCode() {
        int iHashCode = this.health.hashCode() * 31;
        Long l11 = this.lastVerifiedAtMillis;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.failureSinceMillis;
        int iM153e = AbstractC0073a.m153e((iHashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31, this.gracePeriodMillis, 31);
        Long l13 = this.graceEndsAtMillis;
        return this.failureKind.hashCode() + ((iM153e + (l13 != null ? l13.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TiledLogConsistencyStatus(health=" + this.health + ", lastVerifiedAtMillis=" + this.lastVerifiedAtMillis + ", failureSinceMillis=" + this.failureSinceMillis + ", gracePeriodMillis=" + this.gracePeriodMillis + ", graceEndsAtMillis=" + this.graceEndsAtMillis + ", failureKind=" + this.failureKind + ")";
    }
}
