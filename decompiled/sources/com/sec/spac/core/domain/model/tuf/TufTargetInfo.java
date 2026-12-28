package com.sec.spac.core.domain.model.tuf;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetInfo;", "", "", "length", "J", "b", "()J", "", "", "hashes", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TufTargetInfo {
    private final Map<String, String> hashes;
    private final long length;

    public TufTargetInfo(long j11, Map map) {
        this.length = j11;
        this.hashes = map;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getHashes() {
        return this.hashes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getLength() {
        return this.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TufTargetInfo)) {
            return false;
        }
        TufTargetInfo tufTargetInfo = (TufTargetInfo) obj;
        return this.length == tufTargetInfo.length && AbstractC6405j.m14274b(this.hashes, tufTargetInfo.hashes);
    }

    public final int hashCode() {
        return this.hashes.hashCode() + (Long.hashCode(this.length) * 31);
    }

    public final String toString() {
        return "TufTargetInfo(length=" + this.length + ", hashes=" + this.hashes + ")";
    }
}
