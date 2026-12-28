package com.sec.spac.core.data.local.p075db.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ:\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/PolicyModel;", "", "serviceName", "", "endpointAddress", "ohttpGatewayEndpoint", "pollingIntervalSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getServiceName", "()Ljava/lang/String;", "getEndpointAddress", "getOhttpGatewayEndpoint", "getPollingIntervalSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "policyId", "getPolicyId", "()J", "setPolicyId", "(J)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/sec/spac/core/data/local/db/model/PolicyModel;", "equals", "", "other", "hashCode", "", "toString", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class PolicyModel {
    private final String endpointAddress;
    private final String ohttpGatewayEndpoint;
    private long policyId;
    private final Long pollingIntervalSeconds;
    private final String serviceName;

    public PolicyModel(String serviceName, String endpointAddress, String str, Long l11) {
        AbstractC6405j.m14278f(serviceName, "serviceName");
        AbstractC6405j.m14278f(endpointAddress, "endpointAddress");
        this.serviceName = serviceName;
        this.endpointAddress = endpointAddress;
        this.ohttpGatewayEndpoint = str;
        this.pollingIntervalSeconds = l11;
    }

    public static /* synthetic */ PolicyModel copy$default(PolicyModel policyModel, String str, String str2, String str3, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = policyModel.serviceName;
        }
        if ((i11 & 2) != 0) {
            str2 = policyModel.endpointAddress;
        }
        if ((i11 & 4) != 0) {
            str3 = policyModel.ohttpGatewayEndpoint;
        }
        if ((i11 & 8) != 0) {
            l11 = policyModel.pollingIntervalSeconds;
        }
        return policyModel.copy(str, str2, str3, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceName() {
        return this.serviceName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndpointAddress() {
        return this.endpointAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOhttpGatewayEndpoint() {
        return this.ohttpGatewayEndpoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getPollingIntervalSeconds() {
        return this.pollingIntervalSeconds;
    }

    public final PolicyModel copy(String serviceName, String endpointAddress, String ohttpGatewayEndpoint, Long pollingIntervalSeconds) {
        AbstractC6405j.m14278f(serviceName, "serviceName");
        AbstractC6405j.m14278f(endpointAddress, "endpointAddress");
        return new PolicyModel(serviceName, endpointAddress, ohttpGatewayEndpoint, pollingIntervalSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolicyModel)) {
            return false;
        }
        PolicyModel policyModel = (PolicyModel) other;
        return AbstractC6405j.m14274b(this.serviceName, policyModel.serviceName) && AbstractC6405j.m14274b(this.endpointAddress, policyModel.endpointAddress) && AbstractC6405j.m14274b(this.ohttpGatewayEndpoint, policyModel.ohttpGatewayEndpoint) && AbstractC6405j.m14274b(this.pollingIntervalSeconds, policyModel.pollingIntervalSeconds);
    }

    public final String getEndpointAddress() {
        return this.endpointAddress;
    }

    public final String getOhttpGatewayEndpoint() {
        return this.ohttpGatewayEndpoint;
    }

    public final long getPolicyId() {
        return this.policyId;
    }

    public final Long getPollingIntervalSeconds() {
        return this.pollingIntervalSeconds;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.serviceName.hashCode() * 31, 31, this.endpointAddress);
        String str = this.ohttpGatewayEndpoint;
        int iHashCode = (iM14159c + (str == null ? 0 : str.hashCode())) * 31;
        Long l11 = this.pollingIntervalSeconds;
        return iHashCode + (l11 != null ? l11.hashCode() : 0);
    }

    public final void setPolicyId(long j11) {
        this.policyId = j11;
    }

    public String toString() {
        String str = this.serviceName;
        String str2 = this.endpointAddress;
        String str3 = this.ohttpGatewayEndpoint;
        Long l11 = this.pollingIntervalSeconds;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("PolicyModel(serviceName=", str, ", endpointAddress=", str2, ", ohttpGatewayEndpoint=");
        sbM17555p.append(str3);
        sbM17555p.append(", pollingIntervalSeconds=");
        sbM17555p.append(l11);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    public /* synthetic */ PolicyModel(String str, String str2, String str3, Long l11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : l11);
    }
}
