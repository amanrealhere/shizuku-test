package com.sec.spac.core.domain.model;

import com.sec.spac.shaded.google.protobuf.C3479n0;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p616zn.EnumC13154i;
import p616zn.EnumC13159n;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/AttestationPublicKey;", "", "", "keyId", "[B", "c", "()[B", "keyBytes", "b", "Lzn/n;", "format", "Lzn/n;", "a", "()Lzn/n;", "", "Lzn/i;", "usage", "Ljava/util/List;", "d", "()Ljava/util/List;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AttestationPublicKey {
    private final EnumC13159n format;
    private final byte[] keyBytes;
    private final byte[] keyId;
    private final List<EnumC13154i> usage;

    public AttestationPublicKey(byte[] bArr, byte[] bArr2, EnumC13159n enumC13159n, C3479n0 c3479n0) {
        this.keyId = bArr;
        this.keyBytes = bArr2;
        this.format = enumC13159n;
        this.usage = c3479n0;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC13159n getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getKeyBytes() {
        return this.keyBytes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getUsage() {
        return this.usage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AttestationPublicKey.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.AttestationPublicKey");
        AttestationPublicKey attestationPublicKey = (AttestationPublicKey) obj;
        return Arrays.equals(this.keyId, attestationPublicKey.keyId) && Arrays.equals(this.keyBytes, attestationPublicKey.keyBytes) && this.format == attestationPublicKey.format && AbstractC6405j.m14274b(this.usage, attestationPublicKey.usage);
    }

    public final int hashCode() {
        return this.usage.hashCode() + ((this.format.hashCode() + AbstractC0073a.m152d(Arrays.hashCode(this.keyId) * 31, 31, this.keyBytes)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.keyId);
        String string2 = Arrays.toString(this.keyBytes);
        EnumC13159n enumC13159n = this.format;
        List<EnumC13154i> list = this.usage;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("AttestationPublicKey(keyId=", string, ", keyBytes=", string2, ", format=");
        sbM17555p.append(enumC13159n);
        sbM17555p.append(", usage=");
        sbM17555p.append(list);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
