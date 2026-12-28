package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0005\u0010\u001d¨\u0006\u001e"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Attestation;", "", "", "nodeId", "[B", "f", "()[B", "", "model", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Lcom/sec/spac/core/domain/model/AttestationBundle;", "bundle", "Lcom/sec/spac/core/domain/model/AttestationBundle;", "b", "()Lcom/sec/spac/core/domain/model/AttestationBundle;", "setBundle", "(Lcom/sec/spac/core/domain/model/AttestationBundle;)V", "keyId", "d", "", "expiredAt", "J", "c", "()J", "", "preferredForAffinity", "Z", "()Z", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class Attestation {
    private AttestationBundle bundle;
    private final long expiredAt;
    private final byte[] keyId;
    private final String model;
    private final byte[] nodeId;
    private final boolean preferredForAffinity;

    public Attestation(byte[] bArr, String model, AttestationBundle attestationBundle, byte[] bArr2, long j11, boolean z9) {
        AbstractC6405j.m14278f(model, "model");
        this.nodeId = bArr;
        this.model = model;
        this.bundle = attestationBundle;
        this.keyId = bArr2;
        this.expiredAt = j11;
        this.preferredForAffinity = z9;
    }

    /* JADX INFO: renamed from: a */
    public static Attestation m10200a(Attestation attestation) {
        byte[] nodeId = attestation.nodeId;
        String model = attestation.model;
        AttestationBundle bundle = attestation.bundle;
        byte[] keyId = attestation.keyId;
        long j11 = attestation.expiredAt;
        AbstractC6405j.m14278f(nodeId, "nodeId");
        AbstractC6405j.m14278f(model, "model");
        AbstractC6405j.m14278f(bundle, "bundle");
        AbstractC6405j.m14278f(keyId, "keyId");
        return new Attestation(nodeId, model, bundle, keyId, j11, true);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AttestationBundle getBundle() {
        return this.bundle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getExpiredAt() {
        return this.expiredAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final byte[] getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Attestation.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.Attestation");
        Attestation attestation = (Attestation) obj;
        return this.expiredAt == attestation.expiredAt && Arrays.equals(this.nodeId, attestation.nodeId) && AbstractC6405j.m14274b(this.model, attestation.model) && this.bundle.equals(attestation.bundle) && Arrays.equals(this.keyId, attestation.keyId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final byte[] getNodeId() {
        return this.nodeId;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.keyId) + ((this.bundle.hashCode() + AbstractC6317a.m14159c(AbstractC0073a.m152d(Long.hashCode(this.expiredAt) * 31, 31, this.nodeId), 31, this.model)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.nodeId);
        String str = this.model;
        AttestationBundle attestationBundle = this.bundle;
        String string2 = Arrays.toString(this.keyId);
        long j11 = this.expiredAt;
        boolean z9 = this.preferredForAffinity;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Attestation(nodeId=", string, ", model=", str, ", bundle=");
        sbM17555p.append(attestationBundle);
        sbM17555p.append(", keyId=");
        sbM17555p.append(string2);
        sbM17555p.append(", expiredAt=");
        sbM17555p.append(j11);
        sbM17555p.append(", preferredForAffinity=");
        sbM17555p.append(z9);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
