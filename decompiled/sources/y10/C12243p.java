package y10;

import b50.AbstractC1064d;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: y10.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C12243p implements SecretKey {

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f46443a;

    /* JADX INFO: renamed from: b */
    public final byte[] f46444b;

    public C12243p(SecretKeySpec secretKeySpec, byte[] bArr) {
        this.f46443a = secretKeySpec;
        this.f46444b = AbstractC1064d.m2647h(bArr);
    }

    public final boolean equals(Object obj) {
        return this.f46443a.equals(obj);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f46443a.getAlgorithm();
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        return this.f46443a.getEncoded();
    }

    @Override // java.security.Key
    public final String getFormat() {
        return this.f46443a.getFormat();
    }

    public final int hashCode() {
        return this.f46443a.hashCode();
    }
}
