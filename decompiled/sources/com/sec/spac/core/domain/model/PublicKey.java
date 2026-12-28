package com.sec.spac.core.domain.model;

import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PublicKey;", "", "", "keyId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "keyValue", "[B", "c", "()[B", "algorithm", "a", "Lcom/sec/spac/shaded/google/protobuf/y1;", "notBefore", "Lcom/sec/spac/shaded/google/protobuf/y1;", "d", "()Lcom/sec/spac/shaded/google/protobuf/y1;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class PublicKey {
    private final String algorithm;
    private final String keyId;
    private final byte[] keyValue;
    private final C3520y1 notBefore;

    public PublicKey(String str, byte[] bArr, String str2, C3520y1 c3520y1) {
        this.keyId = str;
        this.keyValue = bArr;
        this.algorithm = str2;
        this.notBefore = c3520y1;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAlgorithm() {
        return this.algorithm;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getKeyValue() {
        return this.keyValue;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C3520y1 getNotBefore() {
        return this.notBefore;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublicKey)) {
            return false;
        }
        PublicKey publicKey = (PublicKey) obj;
        return AbstractC6405j.m14274b(this.keyId, publicKey.keyId) && AbstractC6405j.m14274b(this.keyValue, publicKey.keyValue) && AbstractC6405j.m14274b(this.algorithm, publicKey.algorithm) && AbstractC6405j.m14274b(this.notBefore, publicKey.notBefore);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC0073a.m152d(this.keyId.hashCode() * 31, 31, this.keyValue), 31, this.algorithm);
        C3520y1 c3520y1 = this.notBefore;
        return iM14159c + (c3520y1 == null ? 0 : c3520y1.hashCode());
    }

    public final String toString() {
        String str = this.keyId;
        String string = Arrays.toString(this.keyValue);
        String str2 = this.algorithm;
        C3520y1 c3520y1 = this.notBefore;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("PublicKey(keyId=", str, ", keyValue=", string, ", algorithm=");
        sbM17555p.append(str2);
        sbM17555p.append(", notBefore=");
        sbM17555p.append(c3520y1);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
