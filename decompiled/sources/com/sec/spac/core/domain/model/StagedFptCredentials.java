package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/StagedFptCredentials;", "", "", ProactiveRenewalPolicy.TOKEN_FPT, "[B", "b", "()[B", "Lcom/sec/spac/core/domain/model/PublicMetadata;", "metadata", "Lcom/sec/spac/core/domain/model/PublicMetadata;", "e", "()Lcom/sec/spac/core/domain/model/PublicMetadata;", "challengeKeyId", "a", "fraudNonce", "c", "", "lttExpirySeconds", "Ljava/lang/Long;", "d", "()Ljava/lang/Long;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class StagedFptCredentials {
    private final byte[] challengeKeyId;
    private final byte[] fpt;
    private final byte[] fraudNonce;
    private final Long lttExpirySeconds;
    private final PublicMetadata metadata;

    public StagedFptCredentials(byte[] fpt, PublicMetadata metadata, byte[] challengeKeyId, byte[] fraudNonce, Long l11) {
        AbstractC6405j.m14278f(fpt, "fpt");
        AbstractC6405j.m14278f(metadata, "metadata");
        AbstractC6405j.m14278f(challengeKeyId, "challengeKeyId");
        AbstractC6405j.m14278f(fraudNonce, "fraudNonce");
        this.fpt = fpt;
        this.metadata = metadata;
        this.challengeKeyId = challengeKeyId;
        this.fraudNonce = fraudNonce;
        this.lttExpirySeconds = l11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getChallengeKeyId() {
        return this.challengeKeyId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getFpt() {
        return this.fpt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getFraudNonce() {
        return this.fraudNonce;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getLttExpirySeconds() {
        return this.lttExpirySeconds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PublicMetadata getMetadata() {
        return this.metadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StagedFptCredentials)) {
            return false;
        }
        StagedFptCredentials stagedFptCredentials = (StagedFptCredentials) obj;
        return AbstractC6405j.m14274b(this.fpt, stagedFptCredentials.fpt) && AbstractC6405j.m14274b(this.metadata, stagedFptCredentials.metadata) && AbstractC6405j.m14274b(this.challengeKeyId, stagedFptCredentials.challengeKeyId) && AbstractC6405j.m14274b(this.fraudNonce, stagedFptCredentials.fraudNonce) && AbstractC6405j.m14274b(this.lttExpirySeconds, stagedFptCredentials.lttExpirySeconds);
    }

    public final int hashCode() {
        int iM152d = AbstractC0073a.m152d(AbstractC0073a.m152d((this.metadata.hashCode() + (Arrays.hashCode(this.fpt) * 31)) * 31, 31, this.challengeKeyId), 31, this.fraudNonce);
        Long l11 = this.lttExpirySeconds;
        return iM152d + (l11 == null ? 0 : l11.hashCode());
    }

    public final String toString() {
        String string = Arrays.toString(this.fpt);
        PublicMetadata publicMetadata = this.metadata;
        String string2 = Arrays.toString(this.challengeKeyId);
        String string3 = Arrays.toString(this.fraudNonce);
        Long l11 = this.lttExpirySeconds;
        StringBuilder sb2 = new StringBuilder("StagedFptCredentials(fpt=");
        sb2.append(string);
        sb2.append(", metadata=");
        sb2.append(publicMetadata);
        sb2.append(", challengeKeyId=");
        AbstractC0073a.m146B(sb2, string2, ", fraudNonce=", string3, ", lttExpirySeconds=");
        sb2.append(l11);
        sb2.append(")");
        return sb2.toString();
    }
}
