package c40;

import b50.AbstractC1064d;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import y20.C12262d;

/* JADX INFO: renamed from: c40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1547b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C12262d f6312a;

    /* JADX INFO: renamed from: b */
    public transient String f6313b;

    /* JADX INFO: renamed from: c */
    public transient byte[] f6314c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1547b) {
            return Arrays.equals(getEncoded(), ((C1547b) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f6313b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f6314c == null) {
            C12262d c12262d = this.f6312a;
            if (c12262d.f5474a) {
                throw new IllegalArgumentException("private key found");
            }
            byte[] bArrM18007m = null;
            try {
                bArrM18007m = AbstractC12583q0.m22121a(c12262d).m18007m("DER");
            } catch (Exception unused) {
            }
            this.f6314c = bArrM18007m;
        }
        return AbstractC1064d.m2647h(this.f6314c);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(getEncoded());
    }
}
