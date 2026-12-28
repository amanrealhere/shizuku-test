package com.sec.spac.core.domain.model;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/RevocationItem;", "", "", "artifactType", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "artifactHash", "a", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class RevocationItem {
    private final String artifactHash;
    private final String artifactType;

    public RevocationItem(String artifactType, String str) {
        AbstractC6405j.m14278f(artifactType, "artifactType");
        this.artifactType = artifactType;
        this.artifactHash = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getArtifactHash() {
        return this.artifactHash;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getArtifactType() {
        return this.artifactType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RevocationItem)) {
            return false;
        }
        RevocationItem revocationItem = (RevocationItem) obj;
        return AbstractC6405j.m14274b(this.artifactType, revocationItem.artifactType) && AbstractC6405j.m14274b(this.artifactHash, revocationItem.artifactHash);
    }

    public final int hashCode() {
        return this.artifactHash.hashCode() + (this.artifactType.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC2834b.m8494k("RevocationItem(artifactType=", this.artifactType, ", artifactHash=", this.artifactHash, ")");
    }
}
