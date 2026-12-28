package ws;

import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ws.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C11473f {

    /* JADX INFO: renamed from: a */
    public final PublicKey f44433a;

    /* JADX INFO: renamed from: b */
    public final PublicKey f44434b;

    /* JADX INFO: renamed from: c */
    public final PrivateKey f44435c;

    public C11473f(PublicKey publicKey, PublicKey publicKey2, PrivateKey privateKey) {
        this.f44433a = publicKey;
        this.f44434b = publicKey2;
        this.f44435c = privateKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11473f)) {
            return false;
        }
        C11473f c11473f = (C11473f) obj;
        return AbstractC6405j.m14274b(this.f44433a, c11473f.f44433a) && AbstractC6405j.m14274b(this.f44434b, c11473f.f44434b) && AbstractC6405j.m14274b(this.f44435c, c11473f.f44435c);
    }

    public final int hashCode() {
        return this.f44435c.hashCode() + ((this.f44434b.hashCode() + (this.f44433a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "EncryptionInfo(serverPublic=" + this.f44433a + ", clientPublic=" + this.f44434b + ", clientPrivate=" + this.f44435c + ')';
    }
}
