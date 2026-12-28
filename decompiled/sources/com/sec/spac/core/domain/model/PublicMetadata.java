package com.sec.spac.core.domain.model;

import ao.C0714t;
import ao.C0715u;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PublicMetadata;", "", "", "tokenValidationPolicyId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lcom/sec/spac/shaded/google/protobuf/y1;", "expiresAtSeconds", "Lcom/sec/spac/shaded/google/protobuf/y1;", "b", "()Lcom/sec/spac/shaded/google/protobuf/y1;", "appId", "a", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class PublicMetadata {
    private final String appId;
    private final C3520y1 expiresAtSeconds;
    private final String tokenValidationPolicyId;

    public PublicMetadata(String tokenValidationPolicyId, C3520y1 expiresAtSeconds, String appId) {
        AbstractC6405j.m14278f(tokenValidationPolicyId, "tokenValidationPolicyId");
        AbstractC6405j.m14278f(expiresAtSeconds, "expiresAtSeconds");
        AbstractC6405j.m14278f(appId, "appId");
        this.tokenValidationPolicyId = tokenValidationPolicyId;
        this.expiresAtSeconds = expiresAtSeconds;
        this.appId = appId;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C3520y1 getExpiresAtSeconds() {
        return this.expiresAtSeconds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTokenValidationPolicyId() {
        return this.tokenValidationPolicyId;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m10276d() {
        C0714t c0714tM2199y = C0715u.m2199y();
        c0714tM2199y.m2195i(this.tokenValidationPolicyId);
        c0714tM2199y.m2194g(this.expiresAtSeconds);
        c0714tM2199y.m2193f(this.appId);
        return ((C0715u) c0714tM2199y.m10466a()).m10433c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublicMetadata)) {
            return false;
        }
        PublicMetadata publicMetadata = (PublicMetadata) obj;
        return AbstractC6405j.m14274b(this.tokenValidationPolicyId, publicMetadata.tokenValidationPolicyId) && AbstractC6405j.m14274b(this.expiresAtSeconds, publicMetadata.expiresAtSeconds) && AbstractC6405j.m14274b(this.appId, publicMetadata.appId);
    }

    public final int hashCode() {
        return this.appId.hashCode() + ((this.expiresAtSeconds.hashCode() + (this.tokenValidationPolicyId.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.tokenValidationPolicyId;
        long jM10764w = this.expiresAtSeconds.m10764w();
        return AbstractC0073a.m167s(AbstractC10177l0.m19445k("tokenValidationPolicyId: ", str, "\nexpiresAtSeconds: ", jM10764w), "\nappId: ", this.appId);
    }
}
