package a40;

import b50.AbstractC1064d;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import w20.C10926c;

/* JADX INFO: renamed from: a40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0106b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10926c f287a;

    /* JADX INFO: renamed from: b */
    public transient String f288b;

    /* JADX INFO: renamed from: c */
    public transient byte[] f289c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0106b) {
            return Arrays.equals(getEncoded(), ((C0106b) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f288b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f289c == null) {
            C10926c c10926c = this.f287a;
            if (c10926c.f5474a) {
                throw new IllegalArgumentException("private key found");
            }
            byte[] bArrM18007m = null;
            try {
                bArrM18007m = AbstractC12583q0.m22121a(c10926c).m18007m("DER");
            } catch (Exception unused) {
            }
            this.f289c = bArrM18007m;
        }
        return AbstractC1064d.m2647h(this.f289c);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(getEncoded());
    }
}
