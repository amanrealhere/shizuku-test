package u40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.PublicKey;
import java.util.Arrays;
import p410qz.C8783q;
import p578y9.AbstractC12583q0;
import v30.C10676q;

/* JADX INFO: renamed from: u40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10032b implements PublicKey {

    /* JADX INFO: renamed from: a */
    public transient C8783q f41054a;

    /* JADX INFO: renamed from: b */
    public transient C10676q f41055b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10032b) {
            C10032b c10032b = (C10032b) obj;
            if (this.f41054a.m18033x(c10032b.f41054a) && Arrays.equals(this.f41055b.m20017a(), c10032b.f41055b.m20017a())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f41055b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return (AbstractC1064d.m2664y(this.f41055b.m20017a()) * 37) + AbstractC1064d.m2664y(this.f41054a.f36700a);
    }
}
