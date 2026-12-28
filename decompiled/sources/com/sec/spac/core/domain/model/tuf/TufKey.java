package com.sec.spac.core.domain.model.tuf;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufKey;", "", "", "keyId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "keyType", "b", "scheme", "d", "publicKey", "c", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TufKey {
    private final String keyId;
    private final String keyType;
    private final String publicKey;
    private final String scheme;

    public TufKey(String str, String str2, String str3, String str4) {
        this.keyId = str;
        this.keyType = str2;
        this.scheme = str3;
        this.publicKey = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getKeyType() {
        return this.keyType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TufKey)) {
            return false;
        }
        TufKey tufKey = (TufKey) obj;
        return AbstractC6405j.m14274b(this.keyId, tufKey.keyId) && AbstractC6405j.m14274b(this.keyType, tufKey.keyType) && AbstractC6405j.m14274b(this.scheme, tufKey.scheme) && AbstractC6405j.m14274b(this.publicKey, tufKey.publicKey);
    }

    public final int hashCode() {
        return this.publicKey.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.keyId.hashCode() * 31, 31, this.keyType), 31, this.scheme);
    }

    public final String toString() {
        String str = this.keyId;
        String str2 = this.keyType;
        return AbstractC0073a.m168t(AbstractC8471a.m17555p("TufKey(keyId=", str, ", keyType=", str2, ", scheme="), this.scheme, ", publicKey=", this.publicKey, ")");
    }
}
