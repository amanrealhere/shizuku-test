package p580yb;

import androidx.fragment.app.C0468m0;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.net.URI;
import java.security.PrivateKey;
import java.util.Objects;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import t00.C9699a;

/* JADX INFO: renamed from: yb.n */
/* JADX INFO: loaded from: classes.dex */
public final class C12786n extends AbstractC12787o {

    /* JADX INFO: renamed from: M */
    public final PrivateKey f47314M;

    /* JADX INFO: renamed from: Q */
    public final String f47315Q;

    /* JADX INFO: renamed from: V1 */
    public final int f47316V1;

    /* JADX INFO: renamed from: X */
    public final String f47317X;

    /* JADX INFO: renamed from: Y */
    public final String f47318Y;

    /* JADX INFO: renamed from: Z */
    public final URI f47319Z;

    /* JADX INFO: renamed from: h2 */
    public final String f47320h2;

    /* JADX INFO: renamed from: i2 */
    public final String f47321i2;

    public C12786n(C12783l c12783l) {
        super(new C9699a(0));
        String str = c12783l.f47303d;
        str.getClass();
        this.f47317X = str;
        String str2 = c12783l.f47304e;
        str2.getClass();
        this.f47315Q = str2;
        PrivateKey privateKey = c12783l.f47305f;
        privateKey.getClass();
        this.f47314M = privateKey;
        String str3 = c12783l.f47306s;
        str3.getClass();
        this.f47318Y = str3;
        URI uri = c12783l.f47300H;
        uri.getClass();
        this.f47319Z = uri;
        c12783l.f47301L.getClass();
        this.f47320h2 = C12785m.class.getName();
        this.f47321i2 = c12783l.f47302M;
        this.f47316V1 = 3600;
    }

    /* JADX INFO: renamed from: n */
    public static void m22288n(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new IOException(AbstractC2834b.m8493j("Error reading GDCH service account credential from JSON, ", str2, " is misconfigured."));
        }
    }

    @Override // p580yb.AbstractC12798z
    public final boolean equals(Object obj) {
        if (!(obj instanceof C12786n)) {
            return false;
        }
        C12786n c12786n = (C12786n) obj;
        return Objects.equals(this.f47317X, c12786n.f47317X) && Objects.equals(this.f47315Q, c12786n.f47315Q) && Objects.equals(this.f47314M, c12786n.f47314M) && Objects.equals(this.f47318Y, c12786n.f47318Y) && Objects.equals(this.f47319Z, c12786n.f47319Z) && Objects.equals(this.f47320h2, c12786n.f47320h2) && Objects.equals(this.f47321i2, c12786n.f47321i2) && Integer.valueOf(this.f47316V1).equals(Integer.valueOf(c12786n.f47316V1));
    }

    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() {
        AbstractC12580pf.m22112i(null, "Audience are not configured for GDCH service account. Specify the audience by calling createWithGDCHAudience.");
        throw null;
    }

    @Override // p580yb.AbstractC12798z
    public final int hashCode() {
        return Objects.hash(this.f47317X, this.f47315Q, this.f47314M, this.f47318Y, this.f47319Z, this.f47320h2, null, this.f47321i2, Integer.valueOf(this.f47316V1));
    }

    @Override // p580yb.AbstractC12798z
    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f47317X, "projectId");
        c0468m0M22073b.m1372j(this.f47315Q, "privateKeyId");
        c0468m0M22073b.m1372j(this.f47318Y, "serviceIdentityName");
        c0468m0M22073b.m1372j(this.f47319Z, "tokenServerUri");
        c0468m0M22073b.m1372j(this.f47320h2, "transportFactoryClassName");
        c0468m0M22073b.m1372j(this.f47321i2, "caCertPath");
        c0468m0M22073b.m1372j(null, "apiAudience");
        c0468m0M22073b.m1364b(this.f47316V1, "lifetime");
        return c0468m0M22073b.toString();
    }
}
