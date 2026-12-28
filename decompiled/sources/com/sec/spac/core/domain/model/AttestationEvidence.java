package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p616zn.EnumC13162q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/AttestationEvidence;", "", "Lzn/q;", "teePlatform", "Lzn/q;", "c", "()Lzn/q;", "Lcom/sec/spac/core/domain/model/Nonce;", "nonce", "Lcom/sec/spac/core/domain/model/Nonce;", "a", "()Lcom/sec/spac/core/domain/model/Nonce;", "", "tdxQuote", "[B", "b", "()[B", "Lcom/sec/spac/core/domain/model/TpmEvidence;", "tpm", "Lcom/sec/spac/core/domain/model/TpmEvidence;", "d", "()Lcom/sec/spac/core/domain/model/TpmEvidence;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AttestationEvidence {
    private final Nonce nonce;
    private final byte[] tdxQuote;
    private final EnumC13162q teePlatform;
    private final TpmEvidence tpm;

    public AttestationEvidence(EnumC13162q enumC13162q, Nonce nonce, byte[] bArr, TpmEvidence tpmEvidence) {
        this.teePlatform = enumC13162q;
        this.nonce = nonce;
        this.tdxQuote = bArr;
        this.tpm = tpmEvidence;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Nonce getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getTdxQuote() {
        return this.tdxQuote;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnumC13162q getTeePlatform() {
        return this.teePlatform;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TpmEvidence getTpm() {
        return this.tpm;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AttestationEvidence.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.AttestationEvidence");
        AttestationEvidence attestationEvidence = (AttestationEvidence) obj;
        if (this.teePlatform != attestationEvidence.teePlatform || !AbstractC6405j.m14274b(this.nonce, attestationEvidence.nonce)) {
            return false;
        }
        byte[] bArr = this.tdxQuote;
        if (bArr != null) {
            byte[] bArr2 = attestationEvidence.tdxQuote;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (attestationEvidence.tdxQuote != null) {
            return false;
        }
        return AbstractC6405j.m14274b(this.tpm, attestationEvidence.tpm);
    }

    public final int hashCode() {
        int iHashCode = this.teePlatform.hashCode() * 31;
        Nonce nonce = this.nonce;
        int iHashCode2 = (iHashCode + (nonce != null ? nonce.hashCode() : 0)) * 31;
        byte[] bArr = this.tdxQuote;
        int iHashCode3 = (iHashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        TpmEvidence tpmEvidence = this.tpm;
        return iHashCode3 + (tpmEvidence != null ? tpmEvidence.hashCode() : 0);
    }

    public final String toString() {
        return "AttestationEvidence(teePlatform=" + this.teePlatform + ", nonce=" + this.nonce + ", tdxQuote=" + Arrays.toString(this.tdxQuote) + ", tpm=" + this.tpm + ")";
    }
}
