package com.sec.spac.core.infra.transparency.consistency.tlog;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/sec/spac/core/infra/transparency/consistency/tlog/PendingCheckpointBinding;", "", "", "checkpointDigest", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "checkpointNoteUtf8", "c", "", "firstSeenEpochMs", "J", "d", "()J", "", "sourceTypes", "Ljava/util/Set;", "e", "()Ljava/util/Set;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class PendingCheckpointBinding {
    private final String checkpointDigest;
    private final String checkpointNoteUtf8;
    private final long firstSeenEpochMs;
    private final Set<String> sourceTypes;

    public PendingCheckpointBinding(String checkpointDigest, String str, long j11, Set set) {
        AbstractC6405j.m14278f(checkpointDigest, "checkpointDigest");
        this.checkpointDigest = checkpointDigest;
        this.checkpointNoteUtf8 = str;
        this.firstSeenEpochMs = j11;
        this.sourceTypes = set;
    }

    /* JADX INFO: renamed from: a */
    public static PendingCheckpointBinding m10413a(PendingCheckpointBinding pendingCheckpointBinding, String str, Set sourceTypes, int i11) {
        if ((i11 & 1) != 0) {
            str = pendingCheckpointBinding.checkpointDigest;
        }
        String checkpointDigest = str;
        String checkpointNoteUtf8 = pendingCheckpointBinding.checkpointNoteUtf8;
        long j11 = pendingCheckpointBinding.firstSeenEpochMs;
        pendingCheckpointBinding.getClass();
        AbstractC6405j.m14278f(checkpointDigest, "checkpointDigest");
        AbstractC6405j.m14278f(checkpointNoteUtf8, "checkpointNoteUtf8");
        AbstractC6405j.m14278f(sourceTypes, "sourceTypes");
        return new PendingCheckpointBinding(checkpointDigest, checkpointNoteUtf8, j11, sourceTypes);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCheckpointDigest() {
        return this.checkpointDigest;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCheckpointNoteUtf8() {
        return this.checkpointNoteUtf8;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getFirstSeenEpochMs() {
        return this.firstSeenEpochMs;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Set getSourceTypes() {
        return this.sourceTypes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendingCheckpointBinding)) {
            return false;
        }
        PendingCheckpointBinding pendingCheckpointBinding = (PendingCheckpointBinding) obj;
        return AbstractC6405j.m14274b(this.checkpointDigest, pendingCheckpointBinding.checkpointDigest) && AbstractC6405j.m14274b(this.checkpointNoteUtf8, pendingCheckpointBinding.checkpointNoteUtf8) && this.firstSeenEpochMs == pendingCheckpointBinding.firstSeenEpochMs && AbstractC6405j.m14274b(this.sourceTypes, pendingCheckpointBinding.sourceTypes);
    }

    public final int hashCode() {
        return this.sourceTypes.hashCode() + AbstractC0073a.m153e(AbstractC6317a.m14159c(this.checkpointDigest.hashCode() * 31, 31, this.checkpointNoteUtf8), this.firstSeenEpochMs, 31);
    }

    public final String toString() {
        String str = this.checkpointDigest;
        String str2 = this.checkpointNoteUtf8;
        long j11 = this.firstSeenEpochMs;
        Set<String> set = this.sourceTypes;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("PendingCheckpointBinding(checkpointDigest=", str, ", checkpointNoteUtf8=", str2, ", firstSeenEpochMs=");
        sbM17555p.append(j11);
        sbM17555p.append(", sourceTypes=");
        sbM17555p.append(set);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
