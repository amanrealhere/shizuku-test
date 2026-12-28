package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/TpmEvidence;", "", "", "quote", "[B", "f", "()[B", "signature", "g", "pcrs", "e", "akCertificateDer", "a", "akPublicKey", "b", "caCertificateDer", "c", "ekCertificateDer", "d", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TpmEvidence {
    private final byte[] akCertificateDer;
    private final byte[] akPublicKey;
    private final byte[] caCertificateDer;
    private final byte[] ekCertificateDer;
    private final byte[] pcrs;
    private final byte[] quote;
    private final byte[] signature;

    public TpmEvidence(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        this.quote = bArr;
        this.signature = bArr2;
        this.pcrs = bArr3;
        this.akCertificateDer = bArr4;
        this.akPublicKey = bArr5;
        this.caCertificateDer = bArr6;
        this.ekCertificateDer = bArr7;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getAkCertificateDer() {
        return this.akCertificateDer;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getAkPublicKey() {
        return this.akPublicKey;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getCaCertificateDer() {
        return this.caCertificateDer;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final byte[] getEkCertificateDer() {
        return this.ekCertificateDer;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final byte[] getPcrs() {
        return this.pcrs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!TpmEvidence.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.TpmEvidence");
        TpmEvidence tpmEvidence = (TpmEvidence) obj;
        return Arrays.equals(this.quote, tpmEvidence.quote) && Arrays.equals(this.signature, tpmEvidence.signature) && Arrays.equals(this.pcrs, tpmEvidence.pcrs) && Arrays.equals(this.akCertificateDer, tpmEvidence.akCertificateDer) && Arrays.equals(this.akPublicKey, tpmEvidence.akPublicKey) && Arrays.equals(this.caCertificateDer, tpmEvidence.caCertificateDer) && Arrays.equals(this.ekCertificateDer, tpmEvidence.ekCertificateDer);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final byte[] getQuote() {
        return this.quote;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final byte[] getSignature() {
        return this.signature;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.quote);
    }

    public final String toString() {
        String string = Arrays.toString(this.quote);
        String string2 = Arrays.toString(this.signature);
        String string3 = Arrays.toString(this.pcrs);
        String string4 = Arrays.toString(this.akCertificateDer);
        String string5 = Arrays.toString(this.akPublicKey);
        String string6 = Arrays.toString(this.caCertificateDer);
        String string7 = Arrays.toString(this.ekCertificateDer);
        StringBuilder sbM17555p = AbstractC8471a.m17555p("TpmEvidence(quote=", string, ", signature=", string2, ", pcrs=");
        AbstractC0073a.m146B(sbM17555p, string3, ", akCertificateDer=", string4, ", akPublicKey=");
        AbstractC0073a.m146B(sbM17555p, string5, ", caCertificateDer=", string6, ", ekCertificateDer=");
        return AbstractC0073a.m167s(sbM17555p, string7, ")");
    }
}
