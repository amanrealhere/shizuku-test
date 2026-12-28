package com.sec.spac.core.data.local.p075db.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010(\u001a\u00020\u0003H\u0016J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010,\u001a\u00020\nH\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00107R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0011¨\u00068"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/AttestationModel;", "", "nodeId", "", "model", "bundle", "keyId", "expiredAt", "", "reuseCount", "", "firstUsedAt", "lastUsedAt", "checkpointDigest", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getNodeId", "()Ljava/lang/String;", "getModel", "getBundle", "setBundle", "(Ljava/lang/String;)V", "getKeyId", "setKeyId", "getExpiredAt", "()J", "setExpiredAt", "(J)V", "getReuseCount", "()I", "setReuseCount", "(I)V", "getFirstUsedAt", "()Ljava/lang/Long;", "setFirstUsedAt", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getLastUsedAt", "setLastUsedAt", "getCheckpointDigest", "toString", "equals", "", "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/sec/spac/core/data/local/db/model/AttestationModel;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AttestationModel {
    private String bundle;
    private final String checkpointDigest;
    private long expiredAt;
    private Long firstUsedAt;
    private String keyId;
    private Long lastUsedAt;
    private final String model;
    private final String nodeId;
    private int reuseCount;

    public AttestationModel(String nodeId, String model, String bundle, String keyId, long j11, int i11, Long l11, Long l12, String str) {
        AbstractC6405j.m14278f(nodeId, "nodeId");
        AbstractC6405j.m14278f(model, "model");
        AbstractC6405j.m14278f(bundle, "bundle");
        AbstractC6405j.m14278f(keyId, "keyId");
        this.nodeId = nodeId;
        this.model = model;
        this.bundle = bundle;
        this.keyId = keyId;
        this.expiredAt = j11;
        this.reuseCount = i11;
        this.firstUsedAt = l11;
        this.lastUsedAt = l12;
        this.checkpointDigest = str;
    }

    public static /* synthetic */ AttestationModel copy$default(AttestationModel attestationModel, String str, String str2, String str3, String str4, long j11, int i11, Long l11, Long l12, String str5, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = attestationModel.nodeId;
        }
        if ((i12 & 2) != 0) {
            str2 = attestationModel.model;
        }
        if ((i12 & 4) != 0) {
            str3 = attestationModel.bundle;
        }
        if ((i12 & 8) != 0) {
            str4 = attestationModel.keyId;
        }
        if ((i12 & 16) != 0) {
            j11 = attestationModel.expiredAt;
        }
        if ((i12 & 32) != 0) {
            i11 = attestationModel.reuseCount;
        }
        if ((i12 & 64) != 0) {
            l11 = attestationModel.firstUsedAt;
        }
        if ((i12 & 128) != 0) {
            l12 = attestationModel.lastUsedAt;
        }
        if ((i12 & 256) != 0) {
            str5 = attestationModel.checkpointDigest;
        }
        long j12 = j11;
        String str6 = str3;
        String str7 = str4;
        return attestationModel.copy(str, str2, str6, str7, j12, i11, l11, l12, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNodeId() {
        return this.nodeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBundle() {
        return this.bundle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExpiredAt() {
        return this.expiredAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getReuseCount() {
        return this.reuseCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getFirstUsedAt() {
        return this.firstUsedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getLastUsedAt() {
        return this.lastUsedAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCheckpointDigest() {
        return this.checkpointDigest;
    }

    public final AttestationModel copy(String nodeId, String model, String bundle, String keyId, long expiredAt, int reuseCount, Long firstUsedAt, Long lastUsedAt, String checkpointDigest) {
        AbstractC6405j.m14278f(nodeId, "nodeId");
        AbstractC6405j.m14278f(model, "model");
        AbstractC6405j.m14278f(bundle, "bundle");
        AbstractC6405j.m14278f(keyId, "keyId");
        return new AttestationModel(nodeId, model, bundle, keyId, expiredAt, reuseCount, firstUsedAt, lastUsedAt, checkpointDigest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AttestationModel.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(other, "null cannot be cast to non-null type com.sec.spac.core.data.local.db.model.AttestationModel");
        AttestationModel attestationModel = (AttestationModel) other;
        return AbstractC6405j.m14274b(this.nodeId, attestationModel.nodeId) && AbstractC6405j.m14274b(this.bundle, attestationModel.bundle) && AbstractC6405j.m14274b(this.model, attestationModel.model) && AbstractC6405j.m14274b(this.keyId, attestationModel.keyId) && this.expiredAt == attestationModel.expiredAt;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getCheckpointDigest() {
        return this.checkpointDigest;
    }

    public final long getExpiredAt() {
        return this.expiredAt;
    }

    public final Long getFirstUsedAt() {
        return this.firstUsedAt;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final Long getLastUsedAt() {
        return this.lastUsedAt;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final int getReuseCount() {
        return this.reuseCount;
    }

    public int hashCode() {
        return Long.hashCode(this.expiredAt) + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.nodeId.hashCode() * 31, 31, this.bundle), 31, this.model), 31, this.keyId);
    }

    public final void setBundle(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.bundle = str;
    }

    public final void setExpiredAt(long j11) {
        this.expiredAt = j11;
    }

    public final void setFirstUsedAt(Long l11) {
        this.firstUsedAt = l11;
    }

    public final void setKeyId(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.keyId = str;
    }

    public final void setLastUsedAt(Long l11) {
        this.lastUsedAt = l11;
    }

    public final void setReuseCount(int i11) {
        this.reuseCount = i11;
    }

    public String toString() {
        String str = this.nodeId;
        String str2 = this.model;
        String str3 = this.keyId;
        long j11 = this.expiredAt;
        int i11 = this.reuseCount;
        Long l11 = this.firstUsedAt;
        Long l12 = this.lastUsedAt;
        String str4 = this.checkpointDigest;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("AttestationModel(nodeId='", str, "', model='", str2, "', keyId='");
        sbM17555p.append(str3);
        sbM17555p.append("', expiredAt=");
        sbM17555p.append(j11);
        sbM17555p.append(", reuseCount=");
        sbM17555p.append(i11);
        sbM17555p.append(", firstUsedAt=");
        sbM17555p.append(l11);
        sbM17555p.append(", lastUsedAt=");
        sbM17555p.append(l12);
        sbM17555p.append(", checkpointDigest=");
        sbM17555p.append(str4);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    public /* synthetic */ AttestationModel(String str, String str2, String str3, String str4, long j11, int i11, Long l11, Long l12, String str5, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i12 & 4) != 0 ? "" : str3, str4, j11, (i12 & 32) != 0 ? 0 : i11, (i12 & 64) != 0 ? null : l11, (i12 & 128) != 0 ? null : l12, (i12 & 256) != 0 ? null : str5);
    }
}
