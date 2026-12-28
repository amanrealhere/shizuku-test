package p098dp;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: dp.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4008b {
    private final long createdAtEpochSeconds;
    private final String evidenceBase64;
    private final long expiredAtEpochSeconds;
    private final String keyId;
    private final List<String> keyUsage;
    private final String model;
    private final String nodeId;
    private final String nonceBase64;
    private final String publicKeyBase64;
    private final String publicKeyFormat;
    private final String publicKeyIdHex;
    private final String teePlatform;
    private final C4009c transparencyProof;

    public C4008b(String nodeId, String keyId, String model, long j11, long j12, String str, String str2, String str3, String publicKeyIdHex, String str4, String str5, List list, C4009c c4009c) {
        AbstractC6405j.m14278f(nodeId, "nodeId");
        AbstractC6405j.m14278f(keyId, "keyId");
        AbstractC6405j.m14278f(model, "model");
        AbstractC6405j.m14278f(publicKeyIdHex, "publicKeyIdHex");
        this.nodeId = nodeId;
        this.keyId = keyId;
        this.model = model;
        this.createdAtEpochSeconds = j11;
        this.expiredAtEpochSeconds = j12;
        this.teePlatform = str;
        this.nonceBase64 = str2;
        this.evidenceBase64 = str3;
        this.publicKeyIdHex = publicKeyIdHex;
        this.publicKeyBase64 = str4;
        this.publicKeyFormat = str5;
        this.keyUsage = list;
        this.transparencyProof = c4009c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4008b)) {
            return false;
        }
        C4008b c4008b = (C4008b) obj;
        return AbstractC6405j.m14274b(this.nodeId, c4008b.nodeId) && AbstractC6405j.m14274b(this.keyId, c4008b.keyId) && AbstractC6405j.m14274b(this.model, c4008b.model) && this.createdAtEpochSeconds == c4008b.createdAtEpochSeconds && this.expiredAtEpochSeconds == c4008b.expiredAtEpochSeconds && AbstractC6405j.m14274b(this.teePlatform, c4008b.teePlatform) && AbstractC6405j.m14274b(this.nonceBase64, c4008b.nonceBase64) && AbstractC6405j.m14274b(this.evidenceBase64, c4008b.evidenceBase64) && AbstractC6405j.m14274b(this.publicKeyIdHex, c4008b.publicKeyIdHex) && AbstractC6405j.m14274b(this.publicKeyBase64, c4008b.publicKeyBase64) && AbstractC6405j.m14274b(this.publicKeyFormat, c4008b.publicKeyFormat) && AbstractC6405j.m14274b(this.keyUsage, c4008b.keyUsage) && AbstractC6405j.m14274b(this.transparencyProof, c4008b.transparencyProof);
    }

    public final int hashCode() {
        return this.transparencyProof.hashCode() + AbstractC8471a.m17541b(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.nodeId.hashCode() * 31, 31, this.keyId), 31, this.model), this.createdAtEpochSeconds, 31), this.expiredAtEpochSeconds, 31), 31, this.teePlatform), 31, this.nonceBase64), 31, this.evidenceBase64), 31, this.publicKeyIdHex), 31, this.publicKeyBase64), 31, this.publicKeyFormat), 31, this.keyUsage);
    }

    public final String toString() {
        String str = this.nodeId;
        String str2 = this.keyId;
        String str3 = this.model;
        long j11 = this.createdAtEpochSeconds;
        long j12 = this.expiredAtEpochSeconds;
        String str4 = this.teePlatform;
        String str5 = this.nonceBase64;
        String str6 = this.evidenceBase64;
        String str7 = this.publicKeyIdHex;
        String str8 = this.publicKeyBase64;
        String str9 = this.publicKeyFormat;
        List<String> list = this.keyUsage;
        C4009c c4009c = this.transparencyProof;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("SpacAttestationRecord(nodeId=", str, ", keyId=", str2, ", model=");
        sbM17555p.append(str3);
        sbM17555p.append(", createdAtEpochSeconds=");
        sbM17555p.append(j11);
        sbM17555p.append(", expiredAtEpochSeconds=");
        sbM17555p.append(j12);
        sbM17555p.append(", teePlatform=");
        AbstractC0073a.m146B(sbM17555p, str4, ", nonceBase64=", str5, ", evidenceBase64=");
        AbstractC0073a.m146B(sbM17555p, str6, ", publicKeyIdHex=", str7, ", publicKeyBase64=");
        AbstractC0073a.m146B(sbM17555p, str8, ", publicKeyFormat=", str9, ", keyUsage=");
        sbM17555p.append(list);
        sbM17555p.append(", transparencyProof=");
        sbM17555p.append(c4009c);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
