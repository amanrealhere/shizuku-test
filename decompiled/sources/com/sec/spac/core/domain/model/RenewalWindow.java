package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0080\b\u0018\u0000 \t2\u00020\u0001:\u0001\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/RenewalWindow;", "", "", "startBeforeExpirySeconds", "J", "c", "()J", "endBeforeExpirySeconds", "b", "Companion", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class RenewalWindow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final RenewalWindow DISABLED = new RenewalWindow(0, 0);
    private final long endBeforeExpirySeconds;
    private final long startBeforeExpirySeconds;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/RenewalWindow$Companion;", "", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
    }

    public RenewalWindow(long j11, long j12) {
        this.startBeforeExpirySeconds = j11;
        this.endBeforeExpirySeconds = j12;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getEndBeforeExpirySeconds() {
        return this.endBeforeExpirySeconds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getStartBeforeExpirySeconds() {
        return this.startBeforeExpirySeconds;
    }

    /* JADX INFO: renamed from: d */
    public final long m10280d() {
        if (m10281e()) {
            return this.startBeforeExpirySeconds - this.endBeforeExpirySeconds;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10281e() {
        long j11 = this.endBeforeExpirySeconds;
        return j11 > 0 && this.startBeforeExpirySeconds > j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenewalWindow)) {
            return false;
        }
        RenewalWindow renewalWindow = (RenewalWindow) obj;
        return this.startBeforeExpirySeconds == renewalWindow.startBeforeExpirySeconds && this.endBeforeExpirySeconds == renewalWindow.endBeforeExpirySeconds;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10282f() {
        return this.startBeforeExpirySeconds == 0 && this.endBeforeExpirySeconds == 0;
    }

    public final int hashCode() {
        return Long.hashCode(this.endBeforeExpirySeconds) + (Long.hashCode(this.startBeforeExpirySeconds) * 31);
    }

    public final String toString() {
        return AbstractC0073a.m157i(this.endBeforeExpirySeconds, ")", AbstractC0073a.m169u(this.startBeforeExpirySeconds, "RenewalWindow(startBeforeExpirySeconds=", ", endBeforeExpirySeconds="));
    }
}
