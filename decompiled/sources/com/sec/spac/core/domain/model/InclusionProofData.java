package com.sec.spac.core.domain.model;

import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/InclusionProofData;", "", "", "rootHash", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "", "treeSize", "J", "d", "()J", "", "hashes", "Ljava/util/List;", "b", "()Ljava/util/List;", "checkpoint", "a", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class InclusionProofData {
    private final String checkpoint;
    private final List<String> hashes;
    private final String rootHash;
    private final long treeSize;

    public InclusionProofData(String str, long j11, InterfaceC3483o0 interfaceC3483o0, String str2) {
        this.rootHash = str;
        this.treeSize = j11;
        this.hashes = interfaceC3483o0;
        this.checkpoint = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCheckpoint() {
        return this.checkpoint;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getHashes() {
        return this.hashes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRootHash() {
        return this.rootHash;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTreeSize() {
        return this.treeSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InclusionProofData)) {
            return false;
        }
        InclusionProofData inclusionProofData = (InclusionProofData) obj;
        return AbstractC6405j.m14274b(this.rootHash, inclusionProofData.rootHash) && this.treeSize == inclusionProofData.treeSize && AbstractC6405j.m14274b(this.hashes, inclusionProofData.hashes) && AbstractC6405j.m14274b(this.checkpoint, inclusionProofData.checkpoint);
    }

    public final int hashCode() {
        return this.checkpoint.hashCode() + AbstractC8471a.m17541b(AbstractC0073a.m153e(this.rootHash.hashCode() * 31, this.treeSize, 31), 31, this.hashes);
    }

    public final String toString() {
        String str = this.rootHash;
        long j11 = this.treeSize;
        List<String> list = this.hashes;
        String str2 = this.checkpoint;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("InclusionProofData(rootHash=", str, ", treeSize=", j11);
        sbM19445k.append(", hashes=");
        sbM19445k.append(list);
        sbM19445k.append(", checkpoint=");
        sbM19445k.append(str2);
        sbM19445k.append(")");
        return sbM19445k.toString();
    }
}
