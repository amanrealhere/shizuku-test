package com.sec.spac.core.domain.model.tuf;

import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.RevocationList;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "", "", "tufRepositoryUrl", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "", "tufEndpoints", "Ljava/util/List;", "g", "()Ljava/util/List;", "tlogEndpoints", "f", "Lcom/sec/spac/core/infra/transparency/inclusion/model/RekorConfig;", "rekorConfig", "Lcom/sec/spac/core/infra/transparency/inclusion/model/RekorConfig;", "d", "()Lcom/sec/spac/core/infra/transparency/inclusion/model/RekorConfig;", "Lcom/sec/spac/core/infra/transparency/inclusion/model/DsseConfig;", "dsseConfig", "Lcom/sec/spac/core/infra/transparency/inclusion/model/DsseConfig;", "b", "()Lcom/sec/spac/core/infra/transparency/inclusion/model/DsseConfig;", "Lcom/sec/spac/core/domain/model/Policies;", "policies", "Lcom/sec/spac/core/domain/model/Policies;", "c", "()Lcom/sec/spac/core/domain/model/Policies;", "Lcom/sec/spac/core/domain/model/RevocationList;", "revocationList", "Lcom/sec/spac/core/domain/model/RevocationList;", "e", "()Lcom/sec/spac/core/domain/model/RevocationList;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TufConfiguration {
    private final DsseConfig dsseConfig;
    private final Policies policies;
    private final RekorConfig rekorConfig;
    private final RevocationList revocationList;
    private final List<String> tlogEndpoints;
    private final List<String> tufEndpoints;
    private final String tufRepositoryUrl;

    public TufConfiguration(String tufRepositoryUrl, List tufEndpoints, List tlogEndpoints, RekorConfig rekorConfig, DsseConfig dsseConfig, Policies policies, RevocationList revocationList) {
        AbstractC6405j.m14278f(tufRepositoryUrl, "tufRepositoryUrl");
        AbstractC6405j.m14278f(tufEndpoints, "tufEndpoints");
        AbstractC6405j.m14278f(tlogEndpoints, "tlogEndpoints");
        AbstractC6405j.m14278f(policies, "policies");
        AbstractC6405j.m14278f(revocationList, "revocationList");
        this.tufRepositoryUrl = tufRepositoryUrl;
        this.tufEndpoints = tufEndpoints;
        this.tlogEndpoints = tlogEndpoints;
        this.rekorConfig = rekorConfig;
        this.dsseConfig = dsseConfig;
        this.policies = policies;
        this.revocationList = revocationList;
    }

    /* JADX INFO: renamed from: a */
    public static TufConfiguration m10333a(TufConfiguration tufConfiguration, RekorConfig rekorConfig, DsseConfig dsseConfig) {
        String tufRepositoryUrl = tufConfiguration.tufRepositoryUrl;
        List<String> tufEndpoints = tufConfiguration.tufEndpoints;
        List<String> tlogEndpoints = tufConfiguration.tlogEndpoints;
        Policies policies = tufConfiguration.policies;
        RevocationList revocationList = tufConfiguration.revocationList;
        tufConfiguration.getClass();
        AbstractC6405j.m14278f(tufRepositoryUrl, "tufRepositoryUrl");
        AbstractC6405j.m14278f(tufEndpoints, "tufEndpoints");
        AbstractC6405j.m14278f(tlogEndpoints, "tlogEndpoints");
        AbstractC6405j.m14278f(policies, "policies");
        AbstractC6405j.m14278f(revocationList, "revocationList");
        return new TufConfiguration(tufRepositoryUrl, tufEndpoints, tlogEndpoints, rekorConfig, dsseConfig, policies, revocationList);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DsseConfig getDsseConfig() {
        return this.dsseConfig;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Policies getPolicies() {
        return this.policies;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final RekorConfig getRekorConfig() {
        return this.rekorConfig;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final RevocationList getRevocationList() {
        return this.revocationList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TufConfiguration)) {
            return false;
        }
        TufConfiguration tufConfiguration = (TufConfiguration) obj;
        return AbstractC6405j.m14274b(this.tufRepositoryUrl, tufConfiguration.tufRepositoryUrl) && AbstractC6405j.m14274b(this.tufEndpoints, tufConfiguration.tufEndpoints) && AbstractC6405j.m14274b(this.tlogEndpoints, tufConfiguration.tlogEndpoints) && AbstractC6405j.m14274b(this.rekorConfig, tufConfiguration.rekorConfig) && AbstractC6405j.m14274b(this.dsseConfig, tufConfiguration.dsseConfig) && AbstractC6405j.m14274b(this.policies, tufConfiguration.policies) && AbstractC6405j.m14274b(this.revocationList, tufConfiguration.revocationList);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getTlogEndpoints() {
        return this.tlogEndpoints;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getTufEndpoints() {
        return this.tufEndpoints;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTufRepositoryUrl() {
        return this.tufRepositoryUrl;
    }

    public final int hashCode() {
        int iM17541b = AbstractC8471a.m17541b(AbstractC8471a.m17541b(this.tufRepositoryUrl.hashCode() * 31, 31, this.tufEndpoints), 31, this.tlogEndpoints);
        RekorConfig rekorConfig = this.rekorConfig;
        int iHashCode = (iM17541b + (rekorConfig == null ? 0 : rekorConfig.hashCode())) * 31;
        DsseConfig dsseConfig = this.dsseConfig;
        int iHashCode2 = dsseConfig != null ? dsseConfig.hashCode() : 0;
        return this.revocationList.hashCode() + ((this.policies.hashCode() + ((iHashCode + iHashCode2) * 31)) * 31);
    }

    public final String toString() {
        return "TufConfiguration(tufRepositoryUrl=" + this.tufRepositoryUrl + ", tufEndpoints=" + this.tufEndpoints + ", tlogEndpoints=" + this.tlogEndpoints + ", rekorConfig=" + this.rekorConfig + ", dsseConfig=" + this.dsseConfig + ", policies=" + this.policies + ", revocationList=" + this.revocationList + ")";
    }
}
