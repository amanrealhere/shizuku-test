package p580yb;

import androidx.datastore.preferences.protobuf.C0374l;
import androidx.fragment.app.C0468m0;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import p341ob.C7839c;
import p341ob.C7844h;
import p341ob.C7847k;
import p341ob.C7851o;
import p372pb.C8215c;
import p475ub.C10358s;
import p499v8.C10725d;
import p547xb.InterfaceC12014b;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: yb.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12784l0 extends AbstractC12787o {

    /* JADX INFO: renamed from: M */
    public final String f47307M;

    /* JADX INFO: renamed from: Q */
    public final String f47308Q;

    /* JADX INFO: renamed from: V1 */
    public final transient InterfaceC12014b f47309V1;

    /* JADX INFO: renamed from: X */
    public final String f47310X;

    /* JADX INFO: renamed from: Y */
    public final URI f47311Y;

    /* JADX INFO: renamed from: Z */
    public final String f47312Z;

    public C12784l0(C12782k0 c12782k0) {
        super(c12782k0);
        String str = c12782k0.f47296d;
        str.getClass();
        this.f47307M = str;
        String str2 = c12782k0.f47297e;
        str2.getClass();
        this.f47308Q = str2;
        this.f47310X = c12782k0.f47298f;
        InterfaceC12014b interfaceC12014b = (InterfaceC12014b) AbstractC12544nf.m22072a(c12782k0.f47299s, AbstractC12798z.m22294e(AbstractC12764b0.f47206c));
        this.f47309V1 = interfaceC12014b;
        this.f47311Y = AbstractC12764b0.f47204a;
        this.f47312Z = interfaceC12014b.getClass().getName();
        AbstractC12580pf.m22117n("Either accessToken or refreshToken must not be null", (((C12761a) c12782k0.f40026b) == null && c12782k0.f47298f == null) ? false : true);
    }

    /* JADX INFO: renamed from: n */
    public static C12784l0 m22287n(Map map, InterfaceC12014b interfaceC12014b) {
        String str = (String) map.get("client_id");
        String str2 = (String) map.get("client_secret");
        String str3 = (String) map.get("refresh_token");
        String str4 = (String) map.get("quota_project_id");
        if (str == null || str2 == null || str3 == null) {
            throw new IOException("Error reading user credential from JSON,  expecting 'client_id', 'client_secret' and 'refresh_token'.");
        }
        C12782k0 c12782k0 = new C12782k0(0);
        c12782k0.f47296d = str;
        c12782k0.f47297e = str2;
        c12782k0.f47298f = str3;
        c12782k0.f40026b = null;
        c12782k0.f47299s = interfaceC12014b;
        c12782k0.f40027c = str4;
        return new C12784l0(c12782k0);
    }

    @Override // p580yb.AbstractC12798z
    public final boolean equals(Object obj) {
        if (!(obj instanceof C12784l0)) {
            return false;
        }
        C12784l0 c12784l0 = (C12784l0) obj;
        return super.equals(c12784l0) && Objects.equals(this.f47307M, c12784l0.f47307M) && Objects.equals(this.f47308Q, c12784l0.f47308Q) && Objects.equals(this.f47310X, c12784l0.f47310X) && Objects.equals(this.f47311Y, c12784l0.f47311Y) && Objects.equals(this.f47312Z, c12784l0.f47312Z) && Objects.equals(this.f47322L, c12784l0.f47322L);
    }

    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() throws IOException {
        String str = this.f47310X;
        if (str == null) {
            throw new IllegalStateException("UserCredentials instance cannot refresh because there is no refresh token.");
        }
        C10358s c10358s = new C10358s();
        c10358s.mo18237c("client_id", this.f47307M);
        c10358s.mo18237c("client_secret", this.f47308Q);
        c10358s.mo18237c("refresh_token", str);
        c10358s.mo18237c("grant_type", "refresh_token");
        C7851o c7851o = new C7851o(c10358s);
        C8215c c8215cCreate = this.f47309V1.create();
        c8215cCreate.getClass();
        C7839c c7839c = new C7839c(this.f47311Y);
        C7844h c7844h = new C7844h(c8215cCreate);
        c7844h.f32689j = c7839c;
        c7844h.m16594d("POST");
        c7844h.f32686g = c7851o;
        c7844h.f32694o = new C8473c(AbstractC12764b0.f47207d);
        try {
            C10358s c10358s2 = (C10358s) c7844h.m16592b().m16598d();
            String strM22272d = AbstractC12764b0.m22272d(c10358s2, "access_token", "Error parsing token refresh response. ");
            long jCurrentTimeMillis = System.currentTimeMillis() + ((long) (AbstractC12764b0.m22270b(c10358s2) * 1000));
            String strM22271c = AbstractC12764b0.m22271c(c10358s2, "scope");
            C10725d c10725d = new C10725d(13, false);
            c10725d.f42841d = new ArrayList();
            c10725d.f42840c = new Date(jCurrentTimeMillis);
            c10725d.f42839b = strM22272d;
            if (strM22271c != null && strM22271c.trim().length() > 0) {
                c10725d.f42841d = Arrays.asList(strM22271c.split(" "));
            }
            return new C12761a(c10725d);
        } catch (C7847k e2) {
            int i11 = C0374l.f1686a;
            AbstractC12764b0.f47210g.contains(Integer.valueOf(e2.f32713a));
            throw new C0374l(e2);
        } catch (IOException e11) {
            throw new C0374l(e11);
        }
    }

    @Override // p580yb.AbstractC12798z
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(Objects.hashCode(this.f47365d)), this.f47307M, this.f47308Q, this.f47310X, this.f47311Y, this.f47312Z, this.f47322L);
    }

    @Override // p580yb.AbstractC12798z
    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        C12796x c12796x = this.f47365d;
        c0468m0M22073b.m1372j(c12796x != null ? c12796x.f47357b : null, "requestMetadata");
        c0468m0M22073b.m1372j(m22297d(), "temporaryAccess");
        c0468m0M22073b.m1372j(this.f47307M, "clientId");
        c0468m0M22073b.m1372j(this.f47310X, "refreshToken");
        c0468m0M22073b.m1372j(this.f47311Y, "tokenServerUri");
        c0468m0M22073b.m1372j(this.f47312Z, "transportFactoryClassName");
        c0468m0M22073b.m1372j(this.f47322L, "quotaProjectId");
        return c0468m0M22073b.toString();
    }
}
