package com.sec.spac.core.infra.transparency.inclusion.model;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14256d2 = {"Lcom/sec/spac/core/infra/transparency/inclusion/model/RekorKey;", "", "", "rekorVk", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "rekorVkAlgo", "c", "origin", "a", "Ljava/time/Instant;", "validFrom", "Ljava/time/Instant;", "d", "()Ljava/time/Instant;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class RekorKey {
    private final String origin;
    private final String rekorVk;
    private final String rekorVkAlgo;
    private final Instant validFrom;

    public RekorKey(String str, String str2, String str3, Instant instant) {
        this.rekorVk = str;
        this.rekorVkAlgo = str2;
        this.origin = str3;
        this.validFrom = instant;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRekorVk() {
        return this.rekorVk;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRekorVkAlgo() {
        return this.rekorVkAlgo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Instant getValidFrom() {
        return this.validFrom;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RekorKey)) {
            return false;
        }
        RekorKey rekorKey = (RekorKey) obj;
        return AbstractC6405j.m14274b(this.rekorVk, rekorKey.rekorVk) && AbstractC6405j.m14274b(this.rekorVkAlgo, rekorKey.rekorVkAlgo) && AbstractC6405j.m14274b(this.origin, rekorKey.origin) && AbstractC6405j.m14274b(this.validFrom, rekorKey.validFrom);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.rekorVk.hashCode() * 31, 31, this.rekorVkAlgo), 31, this.origin);
        Instant instant = this.validFrom;
        return iM14159c + (instant == null ? 0 : instant.hashCode());
    }

    public final String toString() {
        String str = this.rekorVk;
        String str2 = this.rekorVkAlgo;
        String str3 = this.origin;
        Instant instant = this.validFrom;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("RekorKey(rekorVk=", str, ", rekorVkAlgo=", str2, ", origin=");
        sbM17555p.append(str3);
        sbM17555p.append(", validFrom=");
        sbM17555p.append(instant);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
