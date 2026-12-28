package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/CertificateContents;", "", "", "rootCertificateBase64", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "intermediateCertificateBase64", "a", "intermediatePrivateKeyBase64", "b", "Companion", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class CertificateContents {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final String rootCertificateBase64 = "";
    private final String intermediateCertificateBase64 = "";
    private final String intermediatePrivateKeyBase64 = "";

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/CertificateContents$Companion;", "", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIntermediateCertificateBase64() {
        return this.intermediateCertificateBase64;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIntermediatePrivateKeyBase64() {
        return this.intermediatePrivateKeyBase64;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRootCertificateBase64() {
        return this.rootCertificateBase64;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10225d() {
        return this.rootCertificateBase64.length() > 0 && this.intermediateCertificateBase64.length() > 0 && this.intermediatePrivateKeyBase64.length() > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CertificateContents)) {
            return false;
        }
        CertificateContents certificateContents = (CertificateContents) obj;
        return AbstractC6405j.m14274b(this.rootCertificateBase64, certificateContents.rootCertificateBase64) && AbstractC6405j.m14274b(this.intermediateCertificateBase64, certificateContents.intermediateCertificateBase64) && AbstractC6405j.m14274b(this.intermediatePrivateKeyBase64, certificateContents.intermediatePrivateKeyBase64);
    }

    public final int hashCode() {
        return this.intermediatePrivateKeyBase64.hashCode() + AbstractC6317a.m14159c(this.rootCertificateBase64.hashCode() * 31, 31, this.intermediateCertificateBase64);
    }

    public final String toString() {
        String str = this.rootCertificateBase64;
        String str2 = this.intermediateCertificateBase64;
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("CertificateContents(rootCertificateBase64=", str, ", intermediateCertificateBase64=", str2, ", intermediatePrivateKeyBase64="), this.intermediatePrivateKeyBase64, ")");
    }
}
