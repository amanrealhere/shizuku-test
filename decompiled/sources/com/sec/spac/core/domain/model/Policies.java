package com.sec.spac.core.domain.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0005\u001a\u0004\b\u0014\u0010\u0007R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0016\u0010\u0007R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Policies;", "", "", "Lcom/sec/spac/core/domain/model/ServiceConfiguration;", "configurations", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lcom/sec/spac/core/domain/model/ValidationPolicies;", "policy", "Lcom/sec/spac/core/domain/model/ValidationPolicies;", "c", "()Lcom/sec/spac/core/domain/model/ValidationPolicies;", "Lcom/sec/spac/core/domain/model/RevocationList;", "revocationList", "Lcom/sec/spac/core/domain/model/RevocationList;", "e", "()Lcom/sec/spac/core/domain/model/RevocationList;", "", "tufEndpoints", "g", "tlogEndpoints", "f", "", "pollingIntervalSeconds", "Ljava/lang/Long;", "d", "()Ljava/lang/Long;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class Policies {
    private final List<ServiceConfiguration> configurations;
    private final ValidationPolicies policy;
    private final Long pollingIntervalSeconds;
    private final RevocationList revocationList;
    private final List<String> tlogEndpoints;
    private final List<String> tufEndpoints;

    public Policies(List list, ValidationPolicies validationPolicies, RevocationList revocationList, List list2, List list3, Long l11) {
        this.configurations = list;
        this.policy = validationPolicies;
        this.revocationList = revocationList;
        this.tufEndpoints = list2;
        this.tlogEndpoints = list3;
        this.pollingIntervalSeconds = l11;
    }

    /* JADX INFO: renamed from: a */
    public static Policies m10239a(Policies policies, ArrayList arrayList) {
        ValidationPolicies policy = policies.policy;
        RevocationList revocationList = policies.revocationList;
        List<String> tufEndpoints = policies.tufEndpoints;
        List<String> tlogEndpoints = policies.tlogEndpoints;
        Long l11 = policies.pollingIntervalSeconds;
        policies.getClass();
        AbstractC6405j.m14278f(policy, "policy");
        AbstractC6405j.m14278f(revocationList, "revocationList");
        AbstractC6405j.m14278f(tufEndpoints, "tufEndpoints");
        AbstractC6405j.m14278f(tlogEndpoints, "tlogEndpoints");
        return new Policies(arrayList, policy, revocationList, tufEndpoints, tlogEndpoints, l11);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getConfigurations() {
        return this.configurations;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ValidationPolicies getPolicy() {
        return this.policy;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getPollingIntervalSeconds() {
        return this.pollingIntervalSeconds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final RevocationList getRevocationList() {
        return this.revocationList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Policies)) {
            return false;
        }
        Policies policies = (Policies) obj;
        return AbstractC6405j.m14274b(this.configurations, policies.configurations) && AbstractC6405j.m14274b(this.policy, policies.policy) && AbstractC6405j.m14274b(this.revocationList, policies.revocationList) && AbstractC6405j.m14274b(this.tufEndpoints, policies.tufEndpoints) && AbstractC6405j.m14274b(this.tlogEndpoints, policies.tlogEndpoints) && AbstractC6405j.m14274b(this.pollingIntervalSeconds, policies.pollingIntervalSeconds);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getTlogEndpoints() {
        return this.tlogEndpoints;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getTufEndpoints() {
        return this.tufEndpoints;
    }

    public final int hashCode() {
        int iM17541b = AbstractC8471a.m17541b(AbstractC8471a.m17541b((this.revocationList.hashCode() + ((this.policy.hashCode() + (this.configurations.hashCode() * 31)) * 31)) * 31, 31, this.tufEndpoints), 31, this.tlogEndpoints);
        Long l11 = this.pollingIntervalSeconds;
        return iM17541b + (l11 == null ? 0 : l11.hashCode());
    }

    public final String toString() {
        return "Policies(configurations=" + this.configurations + ", policy=" + this.policy + ", revocationList=" + this.revocationList + ", tufEndpoints=" + this.tufEndpoints + ", tlogEndpoints=" + this.tlogEndpoints + ", pollingIntervalSeconds=" + this.pollingIntervalSeconds + ")";
    }
}
