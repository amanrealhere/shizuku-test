package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10306x6;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/TokenRequest;", "", "", "tokenType", "[B", "e", "()[B", "tokenKeyId", "d", "nonce", "c", "challengeDigest", "b", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TokenRequest {
    private final byte[] challengeDigest;
    private final byte[] nonce;
    private final byte[] tokenKeyId;
    private final byte[] tokenType;

    public TokenRequest(byte[] bArr, byte[] tokenKeyId, byte[] bArr2, byte[] bArr3) {
        AbstractC6405j.m14278f(tokenKeyId, "tokenKeyId");
        this.tokenType = bArr;
        this.tokenKeyId = tokenKeyId;
        this.nonce = bArr2;
        this.challengeDigest = bArr3;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m10304a() {
        return AbstractC7329l.m15673G(AbstractC7329l.m15673G(AbstractC7329l.m15673G(this.tokenType, this.tokenKeyId), this.nonce), this.challengeDigest);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getChallengeDigest() {
        return this.challengeDigest;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final byte[] getTokenKeyId() {
        return this.tokenKeyId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final byte[] getTokenType() {
        return this.tokenType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenRequest)) {
            return false;
        }
        TokenRequest tokenRequest = (TokenRequest) obj;
        return AbstractC6405j.m14274b(this.tokenType, tokenRequest.tokenType) && AbstractC6405j.m14274b(this.tokenKeyId, tokenRequest.tokenKeyId) && AbstractC6405j.m14274b(this.nonce, tokenRequest.nonce) && AbstractC6405j.m14274b(this.challengeDigest, tokenRequest.challengeDigest);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.challengeDigest) + AbstractC0073a.m152d(AbstractC0073a.m152d(Arrays.hashCode(this.tokenType) * 31, 31, this.tokenKeyId), 31, this.nonce);
    }

    public final String toString() {
        String strM19560a = AbstractC10306x6.m19560a(this.tokenType);
        String strM19560a2 = AbstractC10306x6.m19560a(this.tokenKeyId);
        return AbstractC0073a.m168t(AbstractC8471a.m17555p("TokenRequest(tokenType=", strM19560a, ", tokenKeyId=", strM19560a2, ", nonce="), AbstractC10306x6.m19560a(this.nonce), ", challengeDigest=", AbstractC10306x6.m19560a(this.challengeDigest), ")");
    }
}
