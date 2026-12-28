package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/ValidationPolicies;", "", "Lcom/sec/spac/core/domain/model/Policy;", "lttValidationPolicy", "Lcom/sec/spac/core/domain/model/Policy;", "b", "()Lcom/sec/spac/core/domain/model/Policy;", "ottValidationPolicy", "c", "fptValidationPolicy", "a", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class ValidationPolicies {
    private final Policy fptValidationPolicy;
    private final Policy lttValidationPolicy;
    private final Policy ottValidationPolicy;

    public ValidationPolicies(Policy policy, Policy policy2, Policy policy3) {
        this.lttValidationPolicy = policy;
        this.ottValidationPolicy = policy2;
        this.fptValidationPolicy = policy3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Policy getFptValidationPolicy() {
        return this.fptValidationPolicy;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Policy getLttValidationPolicy() {
        return this.lttValidationPolicy;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Policy getOttValidationPolicy() {
        return this.ottValidationPolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValidationPolicies)) {
            return false;
        }
        ValidationPolicies validationPolicies = (ValidationPolicies) obj;
        return AbstractC6405j.m14274b(this.lttValidationPolicy, validationPolicies.lttValidationPolicy) && AbstractC6405j.m14274b(this.ottValidationPolicy, validationPolicies.ottValidationPolicy) && AbstractC6405j.m14274b(this.fptValidationPolicy, validationPolicies.fptValidationPolicy);
    }

    public final int hashCode() {
        return this.fptValidationPolicy.hashCode() + ((this.ottValidationPolicy.hashCode() + (this.lttValidationPolicy.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ValidationPolicies(lttValidationPolicy=" + this.lttValidationPolicy + ", ottValidationPolicy=" + this.ottValidationPolicy + ", fptValidationPolicy=" + this.fptValidationPolicy + ")";
    }
}
