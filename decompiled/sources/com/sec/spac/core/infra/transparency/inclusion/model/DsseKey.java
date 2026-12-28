package com.sec.spac.core.infra.transparency.inclusion.model;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/sec/spac/core/infra/transparency/inclusion/model/DsseKey;", "", "", "publicKey", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "algorithm", "a", "Ljava/time/Instant;", "validFrom", "Ljava/time/Instant;", "c", "()Ljava/time/Instant;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class DsseKey {
    private final String algorithm;
    private final String publicKey;
    private final Instant validFrom;

    public DsseKey(String str, String str2, Instant instant) {
        this.publicKey = str;
        this.algorithm = str2;
        this.validFrom = instant;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAlgorithm() {
        return this.algorithm;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Instant getValidFrom() {
        return this.validFrom;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DsseKey)) {
            return false;
        }
        DsseKey dsseKey = (DsseKey) obj;
        return AbstractC6405j.m14274b(this.publicKey, dsseKey.publicKey) && AbstractC6405j.m14274b(this.algorithm, dsseKey.algorithm) && AbstractC6405j.m14274b(this.validFrom, dsseKey.validFrom);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.publicKey.hashCode() * 31, 31, this.algorithm);
        Instant instant = this.validFrom;
        return iM14159c + (instant == null ? 0 : instant.hashCode());
    }

    public final String toString() {
        String str = this.publicKey;
        String str2 = this.algorithm;
        Instant instant = this.validFrom;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("DsseKey(publicKey=", str, ", algorithm=", str2, ", validFrom=");
        sbM17555p.append(instant);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
