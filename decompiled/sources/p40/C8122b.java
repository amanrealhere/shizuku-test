package p40;

import b50.AbstractC1064d;
import f00.C4469b;
import f00.C4478f0;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p410qz.C8783q;
import p578y9.AbstractC12583q0;
import r30.C8837c;
import s20.C9396f;
import s20.InterfaceC9395e;

/* JADX INFO: renamed from: p40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8122b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C8783q f34370a;

    /* JADX INFO: renamed from: b */
    public transient C8837c f34371b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8122b) {
            C8122b c8122b = (C8122b) obj;
            if (this.f34370a.m18033x(c8122b.f34370a) && Arrays.equals(AbstractC1064d.m2647h(this.f34371b.f36845c), AbstractC1064d.m2647h(c8122b.f34371b.f36845c))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C8837c c8837c = this.f34371b;
            return (c8837c.f36843b != null ? AbstractC12583q0.m22121a(c8837c) : new C4478f0(new C4469b(InterfaceC9395e.f38713a, new C9396f(new C4469b(this.f34370a))), AbstractC1064d.m2647h(this.f34371b.f36845c))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return (AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f34371b.f36845c)) * 37) + AbstractC1064d.m2664y(this.f34370a.f36700a);
    }
}
