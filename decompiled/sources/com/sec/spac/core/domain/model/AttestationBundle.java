package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p616zn.EnumC13150e;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/AttestationBundle;", "", "Lzn/e;", "mode", "Lzn/e;", "b", "()Lzn/e;", "Lcom/sec/spac/core/domain/model/ReportData;", "reportData", "Lcom/sec/spac/core/domain/model/ReportData;", "c", "()Lcom/sec/spac/core/domain/model/ReportData;", "Lcom/sec/spac/core/domain/model/AttestationEvidence;", "attestationEvidence", "Lcom/sec/spac/core/domain/model/AttestationEvidence;", "a", "()Lcom/sec/spac/core/domain/model/AttestationEvidence;", "Lcom/sec/spac/core/domain/model/TransparencyProof;", "transparencyProof", "Lcom/sec/spac/core/domain/model/TransparencyProof;", "e", "()Lcom/sec/spac/core/domain/model/TransparencyProof;", "", "reportDataProtoBytes", "[B", "d", "()[B", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AttestationBundle {
    private final AttestationEvidence attestationEvidence;
    private final EnumC13150e mode;
    private final ReportData reportData;
    private final byte[] reportDataProtoBytes;
    private final TransparencyProof transparencyProof;

    public AttestationBundle(EnumC13150e enumC13150e, ReportData reportData, AttestationEvidence attestationEvidence, TransparencyProof transparencyProof, byte[] bArr) {
        this.mode = enumC13150e;
        this.reportData = reportData;
        this.attestationEvidence = attestationEvidence;
        this.transparencyProof = transparencyProof;
        this.reportDataProtoBytes = bArr;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AttestationEvidence getAttestationEvidence() {
        return this.attestationEvidence;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC13150e getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ReportData getReportData() {
        return this.reportData;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final byte[] getReportDataProtoBytes() {
        return this.reportDataProtoBytes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TransparencyProof getTransparencyProof() {
        return this.transparencyProof;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AttestationBundle.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.AttestationBundle");
        AttestationBundle attestationBundle = (AttestationBundle) obj;
        return this.mode == attestationBundle.mode && AbstractC6405j.m14274b(this.reportData, attestationBundle.reportData) && AbstractC6405j.m14274b(this.attestationEvidence, attestationBundle.attestationEvidence) && AbstractC6405j.m14274b(this.transparencyProof, attestationBundle.transparencyProof) && Arrays.equals(this.reportDataProtoBytes, attestationBundle.reportDataProtoBytes);
    }

    public final int hashCode() {
        int iHashCode = (this.reportData.hashCode() + (this.mode.hashCode() * 31)) * 31;
        AttestationEvidence attestationEvidence = this.attestationEvidence;
        int iHashCode2 = (iHashCode + (attestationEvidence != null ? attestationEvidence.hashCode() : 0)) * 31;
        TransparencyProof transparencyProof = this.transparencyProof;
        return Arrays.hashCode(this.reportDataProtoBytes) + ((iHashCode2 + (transparencyProof != null ? transparencyProof.hashCode() : 0)) * 31);
    }

    public final String toString() {
        EnumC13150e enumC13150e = this.mode;
        ReportData reportData = this.reportData;
        AttestationEvidence attestationEvidence = this.attestationEvidence;
        TransparencyProof transparencyProof = this.transparencyProof;
        String string = Arrays.toString(this.reportDataProtoBytes);
        StringBuilder sb2 = new StringBuilder("AttestationBundle(mode=");
        sb2.append(enumC13150e);
        sb2.append(", reportData=");
        sb2.append(reportData);
        sb2.append(", attestationEvidence=");
        sb2.append(attestationEvidence);
        sb2.append(", transparencyProof=");
        sb2.append(transparencyProof);
        sb2.append(", reportDataProtoBytes=");
        return AbstractC0073a.m167s(sb2, string, ")");
    }
}
