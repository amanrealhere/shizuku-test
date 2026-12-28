package p098dp;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: dp.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4009c {
    private final String artifactHash;
    private final Long bindingCheckedAtMillis;
    private final EnumC4007a bindingStatus;
    private final String canonicalizedBody;
    private final String canonicalizedLogPayload;
    private final String checkpoint;
    private final List<String> hashes;
    private final long logIndex;
    private final String rootHash;
    private final String treeKeyId;
    private final long treeSize;

    public C4009c(String artifactHash, long j11, String treeKeyId, String rootHash, long j12, List hashes, String checkpoint, String canonicalizedLogPayload, String canonicalizedBody) {
        EnumC4007a bindingStatus = EnumC4007a.UNKNOWN;
        AbstractC6405j.m14278f(artifactHash, "artifactHash");
        AbstractC6405j.m14278f(treeKeyId, "treeKeyId");
        AbstractC6405j.m14278f(rootHash, "rootHash");
        AbstractC6405j.m14278f(hashes, "hashes");
        AbstractC6405j.m14278f(checkpoint, "checkpoint");
        AbstractC6405j.m14278f(canonicalizedLogPayload, "canonicalizedLogPayload");
        AbstractC6405j.m14278f(canonicalizedBody, "canonicalizedBody");
        AbstractC6405j.m14278f(bindingStatus, "bindingStatus");
        this.artifactHash = artifactHash;
        this.logIndex = j11;
        this.treeKeyId = treeKeyId;
        this.rootHash = rootHash;
        this.treeSize = j12;
        this.hashes = hashes;
        this.checkpoint = checkpoint;
        this.canonicalizedLogPayload = canonicalizedLogPayload;
        this.canonicalizedBody = canonicalizedBody;
        this.bindingStatus = bindingStatus;
        this.bindingCheckedAtMillis = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4009c)) {
            return false;
        }
        C4009c c4009c = (C4009c) obj;
        return AbstractC6405j.m14274b(this.artifactHash, c4009c.artifactHash) && this.logIndex == c4009c.logIndex && AbstractC6405j.m14274b(this.treeKeyId, c4009c.treeKeyId) && AbstractC6405j.m14274b(this.rootHash, c4009c.rootHash) && this.treeSize == c4009c.treeSize && AbstractC6405j.m14274b(this.hashes, c4009c.hashes) && AbstractC6405j.m14274b(this.checkpoint, c4009c.checkpoint) && AbstractC6405j.m14274b(this.canonicalizedLogPayload, c4009c.canonicalizedLogPayload) && AbstractC6405j.m14274b(this.canonicalizedBody, c4009c.canonicalizedBody) && this.bindingStatus == c4009c.bindingStatus && AbstractC6405j.m14274b(this.bindingCheckedAtMillis, c4009c.bindingCheckedAtMillis);
    }

    public final int hashCode() {
        int iHashCode = (this.bindingStatus.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC8471a.m17541b(AbstractC0073a.m153e(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC0073a.m153e(this.artifactHash.hashCode() * 31, this.logIndex, 31), 31, this.treeKeyId), 31, this.rootHash), this.treeSize, 31), 31, this.hashes), 31, this.checkpoint), 31, this.canonicalizedLogPayload), 31, this.canonicalizedBody)) * 31;
        Long l11 = this.bindingCheckedAtMillis;
        return iHashCode + (l11 == null ? 0 : l11.hashCode());
    }

    public final String toString() {
        String str = this.artifactHash;
        long j11 = this.logIndex;
        String str2 = this.treeKeyId;
        String str3 = this.rootHash;
        long j12 = this.treeSize;
        List<String> list = this.hashes;
        String str4 = this.checkpoint;
        String str5 = this.canonicalizedLogPayload;
        String str6 = this.canonicalizedBody;
        EnumC4007a enumC4007a = this.bindingStatus;
        Long l11 = this.bindingCheckedAtMillis;
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("SpacTransparencyProofRecord(artifactHash=", str, ", logIndex=", j11);
        AbstractC0073a.m146B(sbM19445k, ", treeKeyId=", str2, ", rootHash=", str3);
        sbM19445k.append(", treeSize=");
        sbM19445k.append(j12);
        sbM19445k.append(", hashes=");
        sbM19445k.append(list);
        sbM19445k.append(", checkpoint=");
        sbM19445k.append(str4);
        sbM19445k.append(", canonicalizedLogPayload=");
        AbstractC0073a.m146B(sbM19445k, str5, ", canonicalizedBody=", str6, ", bindingStatus=");
        sbM19445k.append(enumC4007a);
        sbM19445k.append(", bindingCheckedAtMillis=");
        sbM19445k.append(l11);
        sbM19445k.append(")");
        return sbM19445k.toString();
    }
}
