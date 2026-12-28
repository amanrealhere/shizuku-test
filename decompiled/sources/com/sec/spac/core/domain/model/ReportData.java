package com.sec.spac.core.domain.model;

import com.sec.spac.shaded.google.protobuf.C3520y1;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/ReportData;", "", "Lcom/sec/spac/shaded/google/protobuf/y1;", "createdAt", "Lcom/sec/spac/shaded/google/protobuf/y1;", "a", "()Lcom/sec/spac/shaded/google/protobuf/y1;", "expiredAt", "c", "Lcom/sec/spac/core/domain/model/AttestationPublicKey;", "encapsulationKey", "Lcom/sec/spac/core/domain/model/AttestationPublicKey;", "b", "()Lcom/sec/spac/core/domain/model/AttestationPublicKey;", "", "modelName", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "modelVersion", "getModelVersion", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class ReportData {
    private final C3520y1 createdAt;
    private final AttestationPublicKey encapsulationKey;
    private final C3520y1 expiredAt;
    private final String modelName;
    private final String modelVersion;

    public ReportData(C3520y1 c3520y1, C3520y1 c3520y2, AttestationPublicKey attestationPublicKey, String str, String str2) {
        this.createdAt = c3520y1;
        this.expiredAt = c3520y2;
        this.encapsulationKey = attestationPublicKey;
        this.modelName = str;
        this.modelVersion = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C3520y1 getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AttestationPublicKey getEncapsulationKey() {
        return this.encapsulationKey;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C3520y1 getExpiredAt() {
        return this.expiredAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportData)) {
            return false;
        }
        ReportData reportData = (ReportData) obj;
        return AbstractC6405j.m14274b(this.createdAt, reportData.createdAt) && AbstractC6405j.m14274b(this.expiredAt, reportData.expiredAt) && AbstractC6405j.m14274b(this.encapsulationKey, reportData.encapsulationKey) && AbstractC6405j.m14274b(this.modelName, reportData.modelName) && AbstractC6405j.m14274b(this.modelVersion, reportData.modelVersion);
    }

    public final int hashCode() {
        C3520y1 c3520y1 = this.createdAt;
        int iHashCode = (c3520y1 == null ? 0 : c3520y1.hashCode()) * 31;
        C3520y1 c3520y2 = this.expiredAt;
        int iHashCode2 = (iHashCode + (c3520y2 == null ? 0 : c3520y2.hashCode())) * 31;
        AttestationPublicKey attestationPublicKey = this.encapsulationKey;
        return this.modelVersion.hashCode() + AbstractC6317a.m14159c((iHashCode2 + (attestationPublicKey != null ? attestationPublicKey.hashCode() : 0)) * 31, 31, this.modelName);
    }

    public final String toString() {
        C3520y1 c3520y1 = this.createdAt;
        C3520y1 c3520y2 = this.expiredAt;
        AttestationPublicKey attestationPublicKey = this.encapsulationKey;
        String str = this.modelName;
        String str2 = this.modelVersion;
        StringBuilder sb2 = new StringBuilder("ReportData(createdAt=");
        sb2.append(c3520y1);
        sb2.append(", expiredAt=");
        sb2.append(c3520y2);
        sb2.append(", encapsulationKey=");
        sb2.append(attestationPublicKey);
        sb2.append(", modelName=");
        sb2.append(str);
        sb2.append(", modelVersion=");
        return AbstractC0073a.m167s(sb2, str2, ")");
    }
}
