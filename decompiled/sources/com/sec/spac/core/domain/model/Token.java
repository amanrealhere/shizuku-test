package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p004a3.AbstractC0073a;
import p566xx.AbstractC12166p;
import p578y9.AbstractC12345cd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Token;", "", "", "tokenType", "[B", "getTokenType", "()[B", "tokenKeyId", "getTokenKeyId", "nonce", "getNonce", "challengeDigest", "getChallengeDigest", "authenticator", "getAuthenticator", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class Token {
    private final byte[] authenticator;
    private final byte[] challengeDigest;
    private final byte[] nonce;
    private final byte[] tokenKeyId;
    private final byte[] tokenType;

    public Token(byte[] tokenType, byte[] tokenKeyId, byte[] nonce, byte[] challengeDigest, byte[] authenticator) {
        AbstractC6405j.m14278f(tokenType, "tokenType");
        AbstractC6405j.m14278f(tokenKeyId, "tokenKeyId");
        AbstractC6405j.m14278f(nonce, "nonce");
        AbstractC6405j.m14278f(challengeDigest, "challengeDigest");
        AbstractC6405j.m14278f(authenticator, "authenticator");
        this.tokenType = tokenType;
        this.tokenKeyId = tokenKeyId;
        this.nonce = nonce;
        this.challengeDigest = challengeDigest;
        this.authenticator = authenticator;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m10303a() {
        return AbstractC7329l.m15673G(AbstractC7329l.m15673G(AbstractC7329l.m15673G(AbstractC7329l.m15673G(this.tokenType, this.tokenKeyId), this.nonce), this.challengeDigest), this.authenticator);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Token)) {
            return false;
        }
        Token token = (Token) obj;
        return AbstractC6405j.m14274b(this.tokenType, token.tokenType) && AbstractC6405j.m14274b(this.tokenKeyId, token.tokenKeyId) && AbstractC6405j.m14274b(this.nonce, token.nonce) && AbstractC6405j.m14274b(this.challengeDigest, token.challengeDigest) && AbstractC6405j.m14274b(this.authenticator, token.authenticator);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.authenticator) + AbstractC0073a.m152d(AbstractC0073a.m152d(AbstractC0073a.m152d(Arrays.hashCode(this.tokenType) * 31, 31, this.tokenKeyId), 31, this.nonce), 31, this.challengeDigest);
    }

    public final String toString() {
        String strM21879b = AbstractC12345cd.m21879b(this.tokenType);
        String strM21879b2 = AbstractC12345cd.m21879b(this.tokenKeyId);
        String strM21879b3 = AbstractC12345cd.m21879b(this.nonce);
        String strM21879b4 = AbstractC12345cd.m21879b(this.challengeDigest);
        String strM21879b5 = AbstractC12345cd.m21879b(this.authenticator);
        StringBuilder sbM17555p = AbstractC8471a.m17555p("\n                Token{\n                    tokenType=", strM21879b, "\n                    tokenKeyId=", strM21879b2, "\n                    nonce=");
        AbstractC0073a.m146B(sbM17555p, strM21879b3, "\n                    challengeDigest=", strM21879b4, "\n                    authenticator=");
        sbM17555p.append(strM21879b5);
        sbM17555p.append("\n                }\n            ");
        return AbstractC12166p.m21682c(sbM17555p.toString());
    }
}
