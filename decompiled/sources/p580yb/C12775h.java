package p580yb;

import androidx.fragment.app.C0468m0;
import cc.C1623e;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;
import p341ob.C7839c;
import p341ob.C7844h;
import p341ob.C7845i;
import p341ob.C7847k;
import p341ob.C7851o;
import p372pb.C8215c;
import p474u9.AbstractC10177l0;
import p475ub.C10358s;
import p499v8.C10725d;
import p547xb.InterfaceC12014b;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: yb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C12775h extends AbstractC12787o {

    /* JADX INFO: renamed from: M */
    public final String f47233M;

    /* JADX INFO: renamed from: Q */
    public final String f47234Q;

    /* JADX INFO: renamed from: V1 */
    public final String f47235V1;

    /* JADX INFO: renamed from: X */
    public final String f47236X;

    /* JADX INFO: renamed from: Y */
    public final String f47237Y;

    /* JADX INFO: renamed from: Z */
    public final String f47238Z;

    /* JADX INFO: renamed from: h2 */
    public final String f47239h2;

    /* JADX INFO: renamed from: i2 */
    public String f47240i2;

    /* JADX INFO: renamed from: j2 */
    public final transient InterfaceC12014b f47241j2;

    public C12775h(C12773g c12773g) {
        super(c12773g);
        InterfaceC12014b interfaceC12014b = (InterfaceC12014b) AbstractC12544nf.m22072a(c12773g.f47229d, AbstractC12798z.m22294e(AbstractC12764b0.f47206c));
        this.f47241j2 = interfaceC12014b;
        this.f47233M = interfaceC12014b.getClass().getName();
        this.f47234Q = c12773g.f47230e;
        this.f47240i2 = c12773g.f47231f;
        this.f47236X = c12773g.f47232s;
        this.f47237Y = c12773g.f47225H;
        this.f47238Z = c12773g.f47226L;
        this.f47235V1 = c12773g.f47227M;
        this.f47239h2 = c12773g.f47228Q;
        AbstractC12580pf.m22117n("ExternalAccountAuthorizedUserCredentials must be initialized with an access token or fields to enable refresh: ('refresh_token', 'token_url', 'client_id', 'client_secret').", m22297d() != null || m22281o());
    }

    @Override // p580yb.AbstractC12798z
    public final boolean equals(Object obj) {
        if (!(obj instanceof C12775h)) {
            return false;
        }
        C12775h c12775h = (C12775h) obj;
        return super.equals(c12775h) && Objects.equals(this.f47235V1, c12775h.f47235V1) && Objects.equals(this.f47239h2, c12775h.f47239h2) && Objects.equals(this.f47240i2, c12775h.f47240i2) && Objects.equals(this.f47236X, c12775h.f47236X) && Objects.equals(this.f47237Y, c12775h.f47237Y) && Objects.equals(this.f47238Z, c12775h.f47238Z) && Objects.equals(this.f47234Q, c12775h.f47234Q) && Objects.equals(this.f47233M, c12775h.f47233M) && Objects.equals(this.f47322L, c12775h.f47322L);
    }

    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() throws IOException {
        if (!m22281o()) {
            throw new IllegalStateException("Unable to refresh ExternalAccountAuthorizedUserCredentials. All of 'refresh_token','token_url', 'client_id', 'client_secret' are required to refresh.");
        }
        try {
            C7845i c7845iM16592b = m22280n().m16592b();
            C10358s c10358s = (C10358s) c7845iM16592b.m16598d();
            c7845iM16592b.m16597c();
            ((HttpURLConnection) c7845iM16592b.f32701d.f23747c).disconnect();
            String strM22272d = AbstractC12764b0.m22272d(c10358s, "access_token", "Error parsing token refresh response. ");
            Date date = new Date((((long) AbstractC12764b0.m22270b(c10358s)) * 1000) + System.currentTimeMillis());
            String strM22271c = AbstractC12764b0.m22271c(c10358s, "refresh_token");
            if (strM22271c != null && strM22271c.trim().length() > 0) {
                this.f47240i2 = strM22271c;
            }
            C10725d c10725d = new C10725d(13, false);
            c10725d.f42841d = new ArrayList();
            c10725d.f42840c = date;
            c10725d.f42839b = strM22272d;
            return new C12761a(c10725d);
        } catch (C7847k e2) {
            throw C12766c0.m22273a(e2);
        }
    }

    @Override // p580yb.AbstractC12798z
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(Objects.hashCode(this.f47365d)), this.f47235V1, this.f47239h2, this.f47240i2, this.f47236X, this.f47237Y, this.f47238Z, this.f47234Q, this.f47233M, this.f47322L);
    }

    /* JADX INFO: renamed from: n */
    public final C7844h m22280n() {
        C10358s c10358s = new C10358s();
        c10358s.mo18237c("grant_type", "refresh_token");
        c10358s.mo18237c("refresh_token", this.f47240i2);
        C8215c c8215cCreate = this.f47241j2.create();
        c8215cCreate.getClass();
        C7839c c7839c = new C7839c(this.f47236X);
        C7851o c7851o = new C7851o(c10358s);
        C7844h c7844h = new C7844h(c8215cCreate);
        c7844h.f32689j = c7839c;
        c7844h.m16594d("POST");
        c7844h.f32686g = c7851o;
        c7844h.f32694o = new C8473c(AbstractC12764b0.f47207d);
        c7844h.f32680a.m16581o("Basic " + C1623e.f6569d.m3473c(AbstractC10177l0.m19442h(this.f47235V1, ":", this.f47239h2).getBytes(StandardCharsets.UTF_8)));
        return c7844h;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m22281o() {
        String str;
        String str2;
        String str3;
        String str4 = this.f47240i2;
        return str4 != null && str4.trim().length() > 0 && (str = this.f47236X) != null && str.trim().length() > 0 && (str2 = this.f47235V1) != null && str2.trim().length() > 0 && (str3 = this.f47239h2) != null && str3.trim().length() > 0;
    }

    @Override // p580yb.AbstractC12798z
    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        C12796x c12796x = this.f47365d;
        c0468m0M22073b.m1372j(c12796x != null ? c12796x.f47357b : null, "requestMetadata");
        c0468m0M22073b.m1372j(m22297d(), "temporaryAccess");
        c0468m0M22073b.m1372j(this.f47235V1, "clientId");
        c0468m0M22073b.m1372j(this.f47239h2, "clientSecret");
        c0468m0M22073b.m1372j(this.f47240i2, "refreshToken");
        c0468m0M22073b.m1372j(this.f47236X, "tokenUrl");
        c0468m0M22073b.m1372j(this.f47237Y, "tokenInfoUrl");
        c0468m0M22073b.m1372j(this.f47238Z, "revokeUrl");
        c0468m0M22073b.m1372j(this.f47234Q, "audience");
        c0468m0M22073b.m1372j(this.f47233M, "transportFactoryClassName");
        c0468m0M22073b.m1372j(this.f47322L, "quotaProjectId");
        return c0468m0M22073b.toString();
    }
}
