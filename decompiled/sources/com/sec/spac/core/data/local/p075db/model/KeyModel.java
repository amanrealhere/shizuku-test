package com.sec.spac.core.data.local.p075db.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012JB\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/KeyModel;", "", "keyId", "", "policyId", "", "publicKey", "algorithm", "notBefore", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getKeyId", "()Ljava/lang/String;", "getPolicyId", "()J", "getPublicKey", "getAlgorithm", "getNotBefore", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/sec/spac/core/data/local/db/model/KeyModel;", "equals", "", "other", "hashCode", "", "toString", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class KeyModel {
    private final String algorithm;
    private final String keyId;
    private final Long notBefore;
    private final long policyId;
    private final String publicKey;

    public KeyModel(String keyId, long j11, String publicKey, String algorithm, Long l11) {
        AbstractC6405j.m14278f(keyId, "keyId");
        AbstractC6405j.m14278f(publicKey, "publicKey");
        AbstractC6405j.m14278f(algorithm, "algorithm");
        this.keyId = keyId;
        this.policyId = j11;
        this.publicKey = publicKey;
        this.algorithm = algorithm;
        this.notBefore = l11;
    }

    public static /* synthetic */ KeyModel copy$default(KeyModel keyModel, String str, long j11, String str2, String str3, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = keyModel.keyId;
        }
        if ((i11 & 2) != 0) {
            j11 = keyModel.policyId;
        }
        if ((i11 & 4) != 0) {
            str2 = keyModel.publicKey;
        }
        if ((i11 & 8) != 0) {
            str3 = keyModel.algorithm;
        }
        if ((i11 & 16) != 0) {
            l11 = keyModel.notBefore;
        }
        Long l12 = l11;
        String str4 = str2;
        return keyModel.copy(str, j11, str4, str3, l12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPolicyId() {
        return this.policyId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAlgorithm() {
        return this.algorithm;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getNotBefore() {
        return this.notBefore;
    }

    public final KeyModel copy(String keyId, long policyId, String publicKey, String algorithm, Long notBefore) {
        AbstractC6405j.m14278f(keyId, "keyId");
        AbstractC6405j.m14278f(publicKey, "publicKey");
        AbstractC6405j.m14278f(algorithm, "algorithm");
        return new KeyModel(keyId, policyId, publicKey, algorithm, notBefore);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyModel)) {
            return false;
        }
        KeyModel keyModel = (KeyModel) other;
        return AbstractC6405j.m14274b(this.keyId, keyModel.keyId) && this.policyId == keyModel.policyId && AbstractC6405j.m14274b(this.publicKey, keyModel.publicKey) && AbstractC6405j.m14274b(this.algorithm, keyModel.algorithm) && AbstractC6405j.m14274b(this.notBefore, keyModel.notBefore);
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final Long getNotBefore() {
        return this.notBefore;
    }

    public final long getPolicyId() {
        return this.policyId;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC0073a.m153e(this.keyId.hashCode() * 31, this.policyId, 31), 31, this.publicKey), 31, this.algorithm);
        Long l11 = this.notBefore;
        return iM14159c + (l11 == null ? 0 : l11.hashCode());
    }

    public String toString() {
        String str = this.keyId;
        long j11 = this.policyId;
        String str2 = this.publicKey;
        String str3 = this.algorithm;
        Long l11 = this.notBefore;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("KeyModel(keyId=", str, ", policyId=", j11);
        AbstractC0073a.m146B(sbM19445k, ", publicKey=", str2, ", algorithm=", str3);
        sbM19445k.append(", notBefore=");
        sbM19445k.append(l11);
        sbM19445k.append(")");
        return sbM19445k.toString();
    }
}
