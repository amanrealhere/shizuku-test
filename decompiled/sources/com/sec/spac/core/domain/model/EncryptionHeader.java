package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;
import r00.C8822e;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/EncryptionHeader;", "", "", "keyId", "[B", "b", "()[B", "nodeId", "c", "header", "a", "Lr00/e;", "sender", "Lr00/e;", "d", "()Lr00/e;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class EncryptionHeader {
    private final byte[] header;
    private final byte[] keyId;
    private final byte[] nodeId;
    private final C8822e sender;

    public EncryptionHeader(byte[] keyId, byte[] nodeId, byte[] header, C8822e sender) {
        AbstractC6405j.m14278f(keyId, "keyId");
        AbstractC6405j.m14278f(nodeId, "nodeId");
        AbstractC6405j.m14278f(header, "header");
        AbstractC6405j.m14278f(sender, "sender");
        this.keyId = keyId;
        this.nodeId = nodeId;
        this.header = header;
        this.sender = sender;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getNodeId() {
        return this.nodeId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C8822e getSender() {
        return this.sender;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!EncryptionHeader.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.EncryptionHeader");
        EncryptionHeader encryptionHeader = (EncryptionHeader) obj;
        return Arrays.equals(this.keyId, encryptionHeader.keyId) && Arrays.equals(this.nodeId, encryptionHeader.nodeId) && Arrays.equals(this.header, encryptionHeader.header) && AbstractC6405j.m14274b(this.sender, encryptionHeader.sender);
    }

    public final int hashCode() {
        return this.sender.hashCode() + AbstractC0073a.m152d(AbstractC0073a.m152d(Arrays.hashCode(this.keyId) * 31, 31, this.nodeId), 31, this.header);
    }

    public final String toString() {
        String string = Arrays.toString(this.keyId);
        String string2 = Arrays.toString(this.nodeId);
        String string3 = Arrays.toString(this.header);
        C8822e c8822e = this.sender;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("EncryptionHeader(keyId=", string, ", nodeId=", string2, ", header=");
        sbM17555p.append(string3);
        sbM17555p.append(", sender=");
        sbM17555p.append(c8822e);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
