package p580yb;

import ac.AbstractC0223i;
import ac.C0236v;
import ac.C0237w;
import androidx.datastore.preferences.protobuf.C0374l;
import androidx.fragment.app.C0468m0;
import ec.C4223b;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p088d9.C3977g;
import p115e8.C4206c;
import p271kx.C6455o;
import p312n1.C7441d;
import p341ob.C7839c;
import p341ob.C7844h;
import p341ob.C7847k;
import p341ob.C7851o;
import p372pb.C8215c;
import p459tb.C9783a;
import p459tb.C9785c;
import p475ub.C10346g;
import p475ub.C10352m;
import p475ub.C10353n;
import p475ub.C10358s;
import p545x9.AbstractC11939x9;
import p547xb.InterfaceC12014b;
import p578y9.AbstractC12544nf;
import q00.C8473c;

/* JADX INFO: renamed from: yb.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12778i0 extends AbstractC12787o {

    /* JADX INFO: renamed from: M */
    public final String f47266M;

    /* JADX INFO: renamed from: Q */
    public final String f47267Q;

    /* JADX INFO: renamed from: V1 */
    public final String f47268V1;

    /* JADX INFO: renamed from: X */
    public final PrivateKey f47269X;

    /* JADX INFO: renamed from: Y */
    public final String f47270Y;

    /* JADX INFO: renamed from: Z */
    public final String f47271Z;

    /* JADX INFO: renamed from: h2 */
    public final URI f47272h2;

    /* JADX INFO: renamed from: i2 */
    public final AbstractC0223i f47273i2;

    /* JADX INFO: renamed from: j2 */
    public final AbstractC0223i f47274j2;

    /* JADX INFO: renamed from: k2 */
    public final int f47275k2;

    /* JADX INFO: renamed from: l2 */
    public final boolean f47276l2;

    /* JADX INFO: renamed from: m2 */
    public final transient InterfaceC12014b f47277m2;

    public C12778i0(C12776h0 c12776h0) {
        AbstractC0223i abstractC0223iM551s;
        super(c12776h0);
        this.f47266M = c12776h0.f47248d;
        String str = c12776h0.f47249e;
        str.getClass();
        this.f47267Q = str;
        PrivateKey privateKey = c12776h0.f47250f;
        privateKey.getClass();
        this.f47269X = privateKey;
        this.f47270Y = c12776h0.f47251s;
        Collection collection = c12776h0.f47244M;
        if (collection == null) {
            int i11 = AbstractC0223i.f679c;
            abstractC0223iM551s = C0237w.f721M;
        } else {
            abstractC0223iM551s = AbstractC0223i.m551s(collection);
        }
        this.f47273i2 = abstractC0223iM551s;
        this.f47274j2 = C0237w.f721M;
        InterfaceC12014b interfaceC12014b = (InterfaceC12014b) AbstractC12544nf.m22072a(c12776h0.f47245Q, AbstractC12798z.m22294e(AbstractC12764b0.f47206c));
        this.f47277m2 = interfaceC12014b;
        this.f47268V1 = interfaceC12014b.getClass().getName();
        URI uri = c12776h0.f47243L;
        this.f47272h2 = uri == null ? AbstractC12764b0.f47204a : uri;
        this.f47271Z = c12776h0.f47242H;
        int i12 = c12776h0.f47246X;
        if (i12 > 43200) {
            throw new IllegalStateException("lifetime must be less than or equal to 43200");
        }
        this.f47275k2 = i12;
        this.f47276l2 = c12776h0.f47247Y;
    }

    /* JADX INFO: renamed from: o */
    public static C12778i0 m22282o(Map map, InterfaceC12014b interfaceC12014b) {
        URI uri;
        String str = (String) map.get("client_id");
        String str2 = (String) map.get("client_email");
        String str3 = (String) map.get("private_key");
        String str4 = (String) map.get("private_key_id");
        String str5 = (String) map.get("project_id");
        String str6 = (String) map.get("token_uri");
        String str7 = (String) map.get("quota_project_id");
        if (str6 != null) {
            try {
                uri = new URI(str6);
            } catch (URISyntaxException unused) {
                throw new IOException("Token server URI specified in 'token_uri' could not be parsed.");
            }
        } else {
            uri = null;
        }
        if (str == null || str2 == null || str3 == null || str4 == null) {
            throw new IOException("Error reading service account credential from JSON, expecting  'client_id', 'client_email', 'private_key' and 'private_key_id'.");
        }
        C12776h0 c12776h0 = new C12776h0(0);
        c12776h0.f47246X = 3600;
        c12776h0.f47247Y = true;
        c12776h0.f47248d = str;
        c12776h0.f47249e = str2;
        c12776h0.f47251s = str4;
        c12776h0.f47245Q = interfaceC12014b;
        c12776h0.f47243L = uri;
        c12776h0.f47242H = str5;
        c12776h0.f40027c = str7;
        c12776h0.f47250f = AbstractC12764b0.m22269a(str3);
        return new C12778i0(c12776h0);
    }

    @Override // p580yb.AbstractC12798z, p523wb.AbstractC11434a
    /* JADX INFO: renamed from: a */
    public final Map mo20693a(URI uri) throws IOException {
        String string;
        Map mapSingletonMap;
        if (m22283n() && uri == null) {
            throw new IOException("Scopes and uri are not configured for service account. Specify the scopes by calling createScoped or passing scopes to constructor or providing uri to getRequestMetadata.");
        }
        if (!m22283n()) {
            return super.mo20693a(uri);
        }
        m22283n();
        if (uri == null) {
            AbstractC0223i abstractC0223i = this.f47273i2;
            mapSingletonMap = Collections.singletonMap("scope", !abstractC0223i.isEmpty() ? new C4223b(String.valueOf(' ')).m11691a(abstractC0223i) : new C4223b(String.valueOf(' ')).m11691a(this.f47274j2));
            if (mapSingletonMap == null) {
                throw new NullPointerException("Null additionalClaims");
            }
            string = null;
        } else {
            if (uri.getScheme() != null && uri.getHost() != null) {
                try {
                    uri = new URI(uri.getScheme(), uri.getHost(), "/", null);
                } catch (URISyntaxException unused) {
                }
            }
            string = uri.toString();
            mapSingletonMap = C0236v.f713s;
        }
        int i11 = C12794v.f47347M;
        C0179d c0179d = new C0179d(21, false);
        C10346g c10346g = C10346g.f41492a;
        c0179d.f526e = c10346g;
        c0179d.f527f = Long.valueOf(TimeUnit.HOURS.toSeconds(1L));
        PrivateKey privateKey = this.f47269X;
        privateKey.getClass();
        c0179d.f523b = privateKey;
        c0179d.f524c = this.f47270Y;
        String str = this.f47267Q;
        c0179d.f525d = new C12763b(string, str, str, mapSingletonMap);
        c0179d.f526e = c10346g;
        return AbstractC12787o.m22289j(this.f47322L, new C12794v(c0179d).mo20693a(null));
    }

    @Override // p580yb.AbstractC12798z
    public final boolean equals(Object obj) {
        if (!(obj instanceof C12778i0)) {
            return false;
        }
        C12778i0 c12778i0 = (C12778i0) obj;
        if (!Objects.equals(this.f47266M, c12778i0.f47266M) || !Objects.equals(this.f47267Q, c12778i0.f47267Q) || !Objects.equals(this.f47269X, c12778i0.f47269X) || !Objects.equals(this.f47270Y, c12778i0.f47270Y) || !Objects.equals(this.f47268V1, c12778i0.f47268V1) || !Objects.equals(this.f47272h2, c12778i0.f47272h2) || !Objects.equals(this.f47273i2, c12778i0.f47273i2) || !Objects.equals(this.f47274j2, c12778i0.f47274j2) || !Objects.equals(this.f47322L, c12778i0.f47322L) || !Integer.valueOf(this.f47275k2).equals(Integer.valueOf(c12778i0.f47275k2))) {
            return false;
        }
        Object obj2 = Boolean.FALSE;
        return obj2.equals(obj2) && Boolean.valueOf(this.f47276l2).equals(Boolean.valueOf(c12778i0.f47276l2));
    }

    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() throws IOException {
        C3977g c3977g = AbstractC12764b0.f47207d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C9783a c9783a = new C9783a();
        c9783a.m19017k();
        c9783a.m19021i();
        c9783a.m19018m(this.f47270Y);
        C9785c c9785c = new C9785c();
        String str = this.f47267Q;
        c9785c.m19026m(str);
        long j11 = jCurrentTimeMillis / 1000;
        c9785c.m19025k(Long.valueOf(j11));
        c9785c.m19024i(Long.valueOf(j11 + ((long) this.f47275k2)));
        c9785c.m19027n(null);
        AbstractC0223i abstractC0223i = this.f47273i2;
        if (abstractC0223i.isEmpty()) {
            c9785c.put(new C4223b(String.valueOf(' ')).m11691a(this.f47274j2), "scope");
        } else {
            c9785c.put(new C4223b(String.valueOf(' ')).m11691a(abstractC0223i), "scope");
        }
        c9785c.m19023g(AbstractC12764b0.f47204a.toString());
        try {
            String strM21326a = AbstractC11939x9.m21326a(this.f47269X, c3977g, c9783a, c9785c);
            C10358s c10358s = new C10358s();
            c10358s.mo18237c("grant_type", "urn:ietf:params:oauth:grant-type:jwt-bearer");
            c10358s.mo18237c("assertion", strM21326a);
            C7851o c7851o = new C7851o(c10358s);
            C8215c c8215cCreate = this.f47277m2.create();
            c8215cCreate.getClass();
            C7839c c7839c = new C7839c(this.f47272h2);
            C7844h c7844h = new C7844h(c8215cCreate);
            c7844h.f32689j = c7839c;
            c7844h.m16594d("POST");
            c7844h.f32686g = c7851o;
            if (this.f47276l2) {
                c7844h.f32682c = 3;
            } else {
                c7844h.f32682c = 0;
            }
            c7844h.f32694o = new C8473c(c3977g);
            C10352m c10352m = new C10352m();
            c10352m.f41513a = 1000;
            c10352m.f41514b = 0.1d;
            c10352m.f41515c = 2.0d;
            C10353n c10353n = new C10353n(c10352m);
            C6455o c6455o = new C6455o(c10353n);
            c6455o.f28243c = new C7441d(29);
            c7844h.f32692m = c6455o;
            c7844h.f32693n = new C4206c(24, c10353n);
            try {
                C10358s c10358s2 = (C10358s) c7844h.m16592b().m16598d();
                return new C12761a(AbstractC12764b0.m22272d(c10358s2, "access_token", "Error parsing token refresh response. "), new Date((((long) AbstractC12764b0.m22270b(c10358s2)) * 1000) + System.currentTimeMillis()));
            } catch (C7847k e2) {
                String strM162n = AbstractC0073a.m162n("Error getting access token for service account: ", e2.getMessage(), ", iss: ", str);
                int i11 = C0374l.f1686a;
                AbstractC12764b0.f47210g.contains(Integer.valueOf(e2.f32713a));
                if (strM162n == null) {
                    throw new C0374l(e2);
                }
                throw new C0374l(strM162n, e2);
            } catch (IOException e11) {
                String strM162n2 = AbstractC0073a.m162n("Error getting access token for service account: ", e11.getMessage(), ", iss: ", str);
                if (strM162n2 == null) {
                    throw new C0374l(e11);
                }
                throw new C0374l(strM162n2, e11);
            }
        } catch (GeneralSecurityException e12) {
            throw new IOException("Error signing service account access token request with private key.", e12);
        }
    }

    @Override // p580yb.AbstractC12798z
    public final int hashCode() {
        return Objects.hash(this.f47266M, this.f47267Q, this.f47269X, this.f47270Y, this.f47268V1, this.f47272h2, this.f47273i2, this.f47274j2, this.f47322L, Integer.valueOf(this.f47275k2), Boolean.FALSE, Boolean.valueOf(this.f47276l2));
    }

    @Override // p580yb.AbstractC12787o
    /* JADX INFO: renamed from: k */
    public final AbstractC12787o mo22276k(List list) {
        C12776h0 c12776h0 = new C12776h0(this);
        c12776h0.f47248d = this.f47266M;
        c12776h0.f47249e = this.f47267Q;
        c12776h0.f47250f = this.f47269X;
        c12776h0.f47251s = this.f47270Y;
        c12776h0.f47245Q = this.f47277m2;
        c12776h0.f47243L = this.f47272h2;
        c12776h0.f47242H = this.f47271Z;
        c12776h0.f47246X = this.f47275k2;
        c12776h0.f47247Y = this.f47276l2;
        c12776h0.f47244M = list;
        return new C12778i0(c12776h0);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m22283n() {
        return this.f47273i2.isEmpty() && this.f47274j2.isEmpty();
    }

    @Override // p580yb.AbstractC12798z
    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f47266M, "clientId");
        c0468m0M22073b.m1372j(this.f47267Q, "clientEmail");
        c0468m0M22073b.m1372j(this.f47270Y, "privateKeyId");
        c0468m0M22073b.m1372j(this.f47268V1, "transportFactoryClassName");
        c0468m0M22073b.m1372j(this.f47272h2, "tokenServerUri");
        c0468m0M22073b.m1372j(this.f47273i2, "scopes");
        c0468m0M22073b.m1372j(this.f47274j2, "defaultScopes");
        c0468m0M22073b.m1372j(null, "serviceAccountUser");
        c0468m0M22073b.m1372j(this.f47322L, "quotaProjectId");
        c0468m0M22073b.m1364b(this.f47275k2, "lifetime");
        c0468m0M22073b.m1374l("useJwtAccessWithScope", false);
        c0468m0M22073b.m1374l("defaultRetriesEnabled", this.f47276l2);
        return c0468m0M22073b.toString();
    }
}
