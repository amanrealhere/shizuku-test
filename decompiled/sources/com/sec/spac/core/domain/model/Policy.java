package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Policy;", "", "", "tokenValidationPolicyId", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "validitySeconds", "J", "e", "()J", "windowSizeSeconds", "f", "renewalWindowStartBeforeExpirySeconds", "c", "renewalWindowEndBeforeExpirySeconds", "b", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class Policy {
    private final long renewalWindowEndBeforeExpirySeconds;
    private final long renewalWindowStartBeforeExpirySeconds;
    private final String tokenValidationPolicyId;
    private final long validitySeconds;
    private final long windowSizeSeconds;

    public Policy(String str, long j11, long j12, long j13, long j14) {
        this.tokenValidationPolicyId = str;
        this.validitySeconds = j11;
        this.windowSizeSeconds = j12;
        this.renewalWindowStartBeforeExpirySeconds = j13;
        this.renewalWindowEndBeforeExpirySeconds = j14;
    }

    /* JADX INFO: renamed from: a */
    public final RenewalWindow m10246a() {
        return new RenewalWindow(this.renewalWindowStartBeforeExpirySeconds, this.renewalWindowEndBeforeExpirySeconds);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getRenewalWindowEndBeforeExpirySeconds() {
        return this.renewalWindowEndBeforeExpirySeconds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getRenewalWindowStartBeforeExpirySeconds() {
        return this.renewalWindowStartBeforeExpirySeconds;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTokenValidationPolicyId() {
        return this.tokenValidationPolicyId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getValiditySeconds() {
        return this.validitySeconds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Policy)) {
            return false;
        }
        Policy policy = (Policy) obj;
        return AbstractC6405j.m14274b(this.tokenValidationPolicyId, policy.tokenValidationPolicyId) && this.validitySeconds == policy.validitySeconds && this.windowSizeSeconds == policy.windowSizeSeconds && this.renewalWindowStartBeforeExpirySeconds == policy.renewalWindowStartBeforeExpirySeconds && this.renewalWindowEndBeforeExpirySeconds == policy.renewalWindowEndBeforeExpirySeconds;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getWindowSizeSeconds() {
        return this.windowSizeSeconds;
    }

    public final int hashCode() {
        return Long.hashCode(this.renewalWindowEndBeforeExpirySeconds) + AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(this.tokenValidationPolicyId.hashCode() * 31, this.validitySeconds, 31), this.windowSizeSeconds, 31), this.renewalWindowStartBeforeExpirySeconds, 31);
    }

    public final String toString() {
        String str = this.tokenValidationPolicyId;
        long j11 = this.validitySeconds;
        long j12 = this.windowSizeSeconds;
        long j13 = this.renewalWindowStartBeforeExpirySeconds;
        long j14 = this.renewalWindowEndBeforeExpirySeconds;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("Policy(tokenValidationPolicyId=", str, ", validitySeconds=", j11);
        sbM19445k.append(", windowSizeSeconds=");
        sbM19445k.append(j12);
        sbM19445k.append(", renewalWindowStartBeforeExpirySeconds=");
        sbM19445k.append(j13);
        sbM19445k.append(", renewalWindowEndBeforeExpirySeconds=");
        sbM19445k.append(j14);
        sbM19445k.append(")");
        return sbM19445k.toString();
    }
}
