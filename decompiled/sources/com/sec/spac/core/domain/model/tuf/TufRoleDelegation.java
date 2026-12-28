package com.sec.spac.core.domain.model.tuf;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufRoleDelegation;", "", "", "", "keyIds", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "threshold", "I", "b", "()I", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TufRoleDelegation {
    private final List<String> keyIds;
    private final int threshold;

    public TufRoleDelegation(int i11, List list) {
        this.keyIds = list;
        this.threshold = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getKeyIds() {
        return this.keyIds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getThreshold() {
        return this.threshold;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TufRoleDelegation)) {
            return false;
        }
        TufRoleDelegation tufRoleDelegation = (TufRoleDelegation) obj;
        return AbstractC6405j.m14274b(this.keyIds, tufRoleDelegation.keyIds) && this.threshold == tufRoleDelegation.threshold;
    }

    public final int hashCode() {
        return Integer.hashCode(this.threshold) + (this.keyIds.hashCode() * 31);
    }

    public final String toString() {
        return "TufRoleDelegation(keyIds=" + this.keyIds + ", threshold=" + this.threshold + ")";
    }
}
