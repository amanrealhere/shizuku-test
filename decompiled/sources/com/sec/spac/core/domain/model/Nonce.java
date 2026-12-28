package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Nonce;", "", "", "value", "[B", "b", "()[B", "iat", "a", "signature", "getSignature", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class Nonce {
    private final byte[] iat;
    private final byte[] signature;
    private final byte[] value;

    public Nonce(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.value = bArr;
        this.iat = bArr2;
        this.signature = bArr3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getIat() {
        return this.iat;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getValue() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Nonce.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.Nonce");
        Nonce nonce = (Nonce) obj;
        if (!Arrays.equals(this.value, nonce.value) || !Arrays.equals(this.iat, nonce.iat)) {
            return false;
        }
        byte[] bArr = this.signature;
        if (bArr != null) {
            byte[] bArr2 = nonce.signature;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (nonce.signature != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iM152d = AbstractC0073a.m152d(Arrays.hashCode(this.value) * 31, 31, this.iat);
        byte[] bArr = this.signature;
        return iM152d + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final String toString() {
        String string = Arrays.toString(this.value);
        String string2 = Arrays.toString(this.iat);
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("Nonce(value=", string, ", iat=", string2, ", signature="), Arrays.toString(this.signature), ")");
    }
}
