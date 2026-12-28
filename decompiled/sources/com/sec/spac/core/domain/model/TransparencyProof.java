package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/TransparencyProof;", "", "", "artifactHash", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "logIndex", "J", "e", "()J", "treeKeyId", "f", "Lcom/sec/spac/core/domain/model/InclusionProofData;", "inclusionProof", "Lcom/sec/spac/core/domain/model/InclusionProofData;", "d", "()Lcom/sec/spac/core/domain/model/InclusionProofData;", "canonicalizedLogPayload", "c", "canonicalizedBody", "b", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TransparencyProof {
    private final String artifactHash;
    private final String canonicalizedBody;
    private final String canonicalizedLogPayload;
    private final InclusionProofData inclusionProof;
    private final long logIndex;
    private final String treeKeyId;

    public TransparencyProof(String str, long j11, String str2, InclusionProofData inclusionProofData, String str3, String str4) {
        this.artifactHash = str;
        this.logIndex = j11;
        this.treeKeyId = str2;
        this.inclusionProof = inclusionProofData;
        this.canonicalizedLogPayload = str3;
        this.canonicalizedBody = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getArtifactHash() {
        return this.artifactHash;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCanonicalizedBody() {
        return this.canonicalizedBody;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCanonicalizedLogPayload() {
        return this.canonicalizedLogPayload;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final InclusionProofData getInclusionProof() {
        return this.inclusionProof;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLogIndex() {
        return this.logIndex;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransparencyProof)) {
            return false;
        }
        TransparencyProof transparencyProof = (TransparencyProof) obj;
        return AbstractC6405j.m14274b(this.artifactHash, transparencyProof.artifactHash) && this.logIndex == transparencyProof.logIndex && AbstractC6405j.m14274b(this.treeKeyId, transparencyProof.treeKeyId) && AbstractC6405j.m14274b(this.inclusionProof, transparencyProof.inclusionProof) && AbstractC6405j.m14274b(this.canonicalizedLogPayload, transparencyProof.canonicalizedLogPayload) && AbstractC6405j.m14274b(this.canonicalizedBody, transparencyProof.canonicalizedBody);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTreeKeyId() {
        return this.treeKeyId;
    }

    public final int hashCode() {
        return this.canonicalizedBody.hashCode() + AbstractC6317a.m14159c((this.inclusionProof.hashCode() + AbstractC6317a.m14159c(AbstractC0073a.m153e(this.artifactHash.hashCode() * 31, this.logIndex, 31), 31, this.treeKeyId)) * 31, 31, this.canonicalizedLogPayload);
    }

    public final String toString() {
        String str = this.artifactHash;
        long j11 = this.logIndex;
        String str2 = this.treeKeyId;
        InclusionProofData inclusionProofData = this.inclusionProof;
        String str3 = this.canonicalizedLogPayload;
        String str4 = this.canonicalizedBody;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("TransparencyProof(artifactHash=", str, ", logIndex=", j11);
        sbM19445k.append(", treeKeyId=");
        sbM19445k.append(str2);
        sbM19445k.append(", inclusionProof=");
        sbM19445k.append(inclusionProofData);
        AbstractC0073a.m146B(sbM19445k, ", canonicalizedLogPayload=", str3, ", canonicalizedBody=", str4);
        sbM19445k.append(")");
        return sbM19445k.toString();
    }
}
