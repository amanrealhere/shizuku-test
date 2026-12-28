package u40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.PublicKey;
import java.util.Arrays;
import p410qz.C8783q;
import p578y9.AbstractC12583q0;
import v30.C10681v;

/* JADX INFO: renamed from: u40.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10034d implements PublicKey {

    /* JADX INFO: renamed from: a */
    public transient C10681v f41059a;

    /* JADX INFO: renamed from: b */
    public transient C8783q f41060b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10034d) {
            C10034d c10034d = (C10034d) obj;
            try {
                if (this.f41060b.m18033x(c10034d.f41060b) && Arrays.equals(this.f41059a.getEncoded(), c10034d.f41059a.getEncoded())) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f41059a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        try {
            return (AbstractC1064d.m2664y(this.f41059a.getEncoded()) * 37) + AbstractC1064d.m2664y(this.f41060b.f36700a);
        } catch (IOException unused) {
            return AbstractC1064d.m2664y(this.f41060b.f36700a);
        }
    }
}
