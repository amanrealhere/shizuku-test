package com.sec.spac.core.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/ServiceConfiguration;", "", "", "serviceType", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "endpointAddress", "b", "", "Lcom/sec/spac/core/domain/model/PublicKey;", "publicKeys", "Ljava/util/List;", "f", "()Ljava/util/List;", "oHttpGatewayPublicKeys", "e", "oHttpGatewayEndpoint", "d", "Lcom/sec/spac/core/domain/model/TransparencyProof;", "oHttpGatewayTransparencyProof", "Lcom/sec/spac/core/domain/model/TransparencyProof;", "getOHttpGatewayTransparencyProof", "()Lcom/sec/spac/core/domain/model/TransparencyProof;", "endpointAddresses", "c", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class ServiceConfiguration {
    private final String endpointAddress;
    private final List<String> endpointAddresses;
    private final String oHttpGatewayEndpoint;
    private final List<PublicKey> oHttpGatewayPublicKeys;
    private final TransparencyProof oHttpGatewayTransparencyProof;
    private final List<PublicKey> publicKeys;
    private final String serviceType;

    public ServiceConfiguration(String str, String endpointAddress, List list, List list2, String str2, TransparencyProof transparencyProof, List list3) {
        AbstractC6405j.m14278f(endpointAddress, "endpointAddress");
        this.serviceType = str;
        this.endpointAddress = endpointAddress;
        this.publicKeys = list;
        this.oHttpGatewayPublicKeys = list2;
        this.oHttpGatewayEndpoint = str2;
        this.oHttpGatewayTransparencyProof = transparencyProof;
        this.endpointAddresses = list3;
    }

    /* JADX INFO: renamed from: a */
    public static ServiceConfiguration m10290a(ServiceConfiguration serviceConfiguration, List list, List list2, List list3, int i11) {
        String serviceType = serviceConfiguration.serviceType;
        String endpointAddress = serviceConfiguration.endpointAddress;
        if ((i11 & 4) != 0) {
            list = serviceConfiguration.publicKeys;
        }
        List publicKeys = list;
        if ((i11 & 8) != 0) {
            list2 = serviceConfiguration.oHttpGatewayPublicKeys;
        }
        List oHttpGatewayPublicKeys = list2;
        String oHttpGatewayEndpoint = serviceConfiguration.oHttpGatewayEndpoint;
        TransparencyProof transparencyProof = serviceConfiguration.oHttpGatewayTransparencyProof;
        if ((i11 & 64) != 0) {
            list3 = serviceConfiguration.endpointAddresses;
        }
        List endpointAddresses = list3;
        AbstractC6405j.m14278f(serviceType, "serviceType");
        AbstractC6405j.m14278f(endpointAddress, "endpointAddress");
        AbstractC6405j.m14278f(publicKeys, "publicKeys");
        AbstractC6405j.m14278f(oHttpGatewayPublicKeys, "oHttpGatewayPublicKeys");
        AbstractC6405j.m14278f(oHttpGatewayEndpoint, "oHttpGatewayEndpoint");
        AbstractC6405j.m14278f(endpointAddresses, "endpointAddresses");
        return new ServiceConfiguration(serviceType, endpointAddress, publicKeys, oHttpGatewayPublicKeys, oHttpGatewayEndpoint, transparencyProof, endpointAddresses);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEndpointAddress() {
        return this.endpointAddress;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getEndpointAddresses() {
        return this.endpointAddresses;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOHttpGatewayEndpoint() {
        return this.oHttpGatewayEndpoint;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getOHttpGatewayPublicKeys() {
        return this.oHttpGatewayPublicKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceConfiguration)) {
            return false;
        }
        ServiceConfiguration serviceConfiguration = (ServiceConfiguration) obj;
        return AbstractC6405j.m14274b(this.serviceType, serviceConfiguration.serviceType) && AbstractC6405j.m14274b(this.endpointAddress, serviceConfiguration.endpointAddress) && AbstractC6405j.m14274b(this.publicKeys, serviceConfiguration.publicKeys) && AbstractC6405j.m14274b(this.oHttpGatewayPublicKeys, serviceConfiguration.oHttpGatewayPublicKeys) && AbstractC6405j.m14274b(this.oHttpGatewayEndpoint, serviceConfiguration.oHttpGatewayEndpoint) && AbstractC6405j.m14274b(this.oHttpGatewayTransparencyProof, serviceConfiguration.oHttpGatewayTransparencyProof) && AbstractC6405j.m14274b(this.endpointAddresses, serviceConfiguration.endpointAddresses);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getPublicKeys() {
        return this.publicKeys;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getServiceType() {
        return this.serviceType;
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC6317a.m14159c(this.serviceType.hashCode() * 31, 31, this.endpointAddress), 31, this.publicKeys), 31, this.oHttpGatewayPublicKeys), 31, this.oHttpGatewayEndpoint);
        TransparencyProof transparencyProof = this.oHttpGatewayTransparencyProof;
        return this.endpointAddresses.hashCode() + ((iM14159c + (transparencyProof == null ? 0 : transparencyProof.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.serviceType;
        String str2 = this.endpointAddress;
        List<PublicKey> list = this.publicKeys;
        List<PublicKey> list2 = this.oHttpGatewayPublicKeys;
        String str3 = this.oHttpGatewayEndpoint;
        TransparencyProof transparencyProof = this.oHttpGatewayTransparencyProof;
        List<String> list3 = this.endpointAddresses;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ServiceConfiguration(serviceType=", str, ", endpointAddress=", str2, ", publicKeys=");
        sbM17555p.append(list);
        sbM17555p.append(", oHttpGatewayPublicKeys=");
        sbM17555p.append(list2);
        sbM17555p.append(", oHttpGatewayEndpoint=");
        sbM17555p.append(str3);
        sbM17555p.append(", oHttpGatewayTransparencyProof=");
        sbM17555p.append(transparencyProof);
        sbM17555p.append(", endpointAddresses=");
        sbM17555p.append(list3);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
