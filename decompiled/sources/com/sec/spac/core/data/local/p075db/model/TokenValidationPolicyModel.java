package com.sec.spac.core.data.local.p075db.model;

import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.RenewalWindow;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/TokenValidationPolicyModel;", "", "tokenName", "", "tokenValidationPolicyId", "validitySeconds", "", "windowSizeSeconds", "renewalWindowStartBeforeExpirySeconds", "renewalWindowEndBeforeExpirySeconds", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJJ)V", "getTokenName", "()Ljava/lang/String;", "getTokenValidationPolicyId", "getValiditySeconds", "()J", "getWindowSizeSeconds", "getRenewalWindowStartBeforeExpirySeconds", "getRenewalWindowEndBeforeExpirySeconds", "renewalWindow", "Lcom/sec/spac/core/domain/model/RenewalWindow;", "getRenewalWindow", "()Lcom/sec/spac/core/domain/model/RenewalWindow;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TokenValidationPolicyModel {
    private final long renewalWindowEndBeforeExpirySeconds;
    private final long renewalWindowStartBeforeExpirySeconds;
    private final String tokenName;
    private final String tokenValidationPolicyId;
    private final long validitySeconds;
    private final long windowSizeSeconds;

    public TokenValidationPolicyModel(String tokenName, String tokenValidationPolicyId, long j11, long j12, long j13, long j14) {
        AbstractC6405j.m14278f(tokenName, "tokenName");
        AbstractC6405j.m14278f(tokenValidationPolicyId, "tokenValidationPolicyId");
        this.tokenName = tokenName;
        this.tokenValidationPolicyId = tokenValidationPolicyId;
        this.validitySeconds = j11;
        this.windowSizeSeconds = j12;
        this.renewalWindowStartBeforeExpirySeconds = j13;
        this.renewalWindowEndBeforeExpirySeconds = j14;
    }

    public static /* synthetic */ TokenValidationPolicyModel copy$default(TokenValidationPolicyModel tokenValidationPolicyModel, String str, String str2, long j11, long j12, long j13, long j14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tokenValidationPolicyModel.tokenName;
        }
        if ((i11 & 2) != 0) {
            str2 = tokenValidationPolicyModel.tokenValidationPolicyId;
        }
        if ((i11 & 4) != 0) {
            j11 = tokenValidationPolicyModel.validitySeconds;
        }
        if ((i11 & 8) != 0) {
            j12 = tokenValidationPolicyModel.windowSizeSeconds;
        }
        if ((i11 & 16) != 0) {
            j13 = tokenValidationPolicyModel.renewalWindowStartBeforeExpirySeconds;
        }
        if ((i11 & 32) != 0) {
            j14 = tokenValidationPolicyModel.renewalWindowEndBeforeExpirySeconds;
        }
        long j15 = j14;
        long j16 = j13;
        long j17 = j12;
        return tokenValidationPolicyModel.copy(str, str2, j11, j17, j16, j15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTokenName() {
        return this.tokenName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTokenValidationPolicyId() {
        return this.tokenValidationPolicyId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getValiditySeconds() {
        return this.validitySeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getWindowSizeSeconds() {
        return this.windowSizeSeconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRenewalWindowStartBeforeExpirySeconds() {
        return this.renewalWindowStartBeforeExpirySeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRenewalWindowEndBeforeExpirySeconds() {
        return this.renewalWindowEndBeforeExpirySeconds;
    }

    public final TokenValidationPolicyModel copy(String tokenName, String tokenValidationPolicyId, long validitySeconds, long windowSizeSeconds, long renewalWindowStartBeforeExpirySeconds, long renewalWindowEndBeforeExpirySeconds) {
        AbstractC6405j.m14278f(tokenName, "tokenName");
        AbstractC6405j.m14278f(tokenValidationPolicyId, "tokenValidationPolicyId");
        return new TokenValidationPolicyModel(tokenName, tokenValidationPolicyId, validitySeconds, windowSizeSeconds, renewalWindowStartBeforeExpirySeconds, renewalWindowEndBeforeExpirySeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenValidationPolicyModel)) {
            return false;
        }
        TokenValidationPolicyModel tokenValidationPolicyModel = (TokenValidationPolicyModel) other;
        return AbstractC6405j.m14274b(this.tokenName, tokenValidationPolicyModel.tokenName) && AbstractC6405j.m14274b(this.tokenValidationPolicyId, tokenValidationPolicyModel.tokenValidationPolicyId) && this.validitySeconds == tokenValidationPolicyModel.validitySeconds && this.windowSizeSeconds == tokenValidationPolicyModel.windowSizeSeconds && this.renewalWindowStartBeforeExpirySeconds == tokenValidationPolicyModel.renewalWindowStartBeforeExpirySeconds && this.renewalWindowEndBeforeExpirySeconds == tokenValidationPolicyModel.renewalWindowEndBeforeExpirySeconds;
    }

    public final RenewalWindow getRenewalWindow() {
        ProactiveRenewalPolicy proactiveRenewalPolicy = ProactiveRenewalPolicy.INSTANCE;
        RenewalWindow renewalWindow = new RenewalWindow(this.renewalWindowStartBeforeExpirySeconds, this.renewalWindowEndBeforeExpirySeconds);
        long j11 = this.validitySeconds;
        long j12 = this.windowSizeSeconds;
        proactiveRenewalPolicy.getClass();
        return ProactiveRenewalPolicy.m10263b(renewalWindow, j11, j12);
    }

    public final long getRenewalWindowEndBeforeExpirySeconds() {
        return this.renewalWindowEndBeforeExpirySeconds;
    }

    public final long getRenewalWindowStartBeforeExpirySeconds() {
        return this.renewalWindowStartBeforeExpirySeconds;
    }

    public final String getTokenName() {
        return this.tokenName;
    }

    public final String getTokenValidationPolicyId() {
        return this.tokenValidationPolicyId;
    }

    public final long getValiditySeconds() {
        return this.validitySeconds;
    }

    public final long getWindowSizeSeconds() {
        return this.windowSizeSeconds;
    }

    public int hashCode() {
        return Long.hashCode(this.renewalWindowEndBeforeExpirySeconds) + AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC6317a.m14159c(this.tokenName.hashCode() * 31, 31, this.tokenValidationPolicyId), this.validitySeconds, 31), this.windowSizeSeconds, 31), this.renewalWindowStartBeforeExpirySeconds, 31);
    }

    public String toString() {
        String str = this.tokenName;
        String str2 = this.tokenValidationPolicyId;
        long j11 = this.validitySeconds;
        long j12 = this.windowSizeSeconds;
        long j13 = this.renewalWindowStartBeforeExpirySeconds;
        long j14 = this.renewalWindowEndBeforeExpirySeconds;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("TokenValidationPolicyModel(tokenName=", str, ", tokenValidationPolicyId=", str2, ", validitySeconds=");
        sbM17555p.append(j11);
        sbM17555p.append(", windowSizeSeconds=");
        sbM17555p.append(j12);
        sbM17555p.append(", renewalWindowStartBeforeExpirySeconds=");
        sbM17555p.append(j13);
        sbM17555p.append(", renewalWindowEndBeforeExpirySeconds=");
        sbM17555p.append(j14);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    public /* synthetic */ TokenValidationPolicyModel(String str, String str2, long j11, long j12, long j13, long j14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j11, j12, (i11 & 16) != 0 ? 0L : j13, (i11 & 32) != 0 ? 0L : j14);
    }
}
