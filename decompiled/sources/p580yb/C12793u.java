package p580yb;

import ac.C0236v;
import androidx.fragment.app.C0468m0;
import co.AbstractC1708a;
import com.google.common.util.concurrent.EnumC1736k;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import p088d9.C3977g;
import p341ob.C7839c;
import p341ob.C7844h;
import p341ob.C7845i;
import p372pb.C8215c;
import p391qb.C8559a;
import p475ub.C10358s;
import p547xb.C12013a;
import p547xb.InterfaceC12014b;
import p578y9.AbstractC12544nf;
import q00.C8473c;

/* JADX INFO: renamed from: yb.u */
/* JADX INFO: loaded from: classes.dex */
public final class C12793u extends AbstractC12787o {

    /* JADX INFO: renamed from: M */
    public AbstractC12787o f47337M;

    /* JADX INFO: renamed from: Q */
    public final String f47338Q;

    /* JADX INFO: renamed from: V1 */
    public final String f47339V1;

    /* JADX INFO: renamed from: X */
    public final List f47340X;

    /* JADX INFO: renamed from: Y */
    public final ArrayList f47341Y;

    /* JADX INFO: renamed from: Z */
    public final int f47342Z;

    /* JADX INFO: renamed from: h2 */
    public final String f47343h2;

    /* JADX INFO: renamed from: i2 */
    public final transient InterfaceC12014b f47344i2;

    /* JADX INFO: renamed from: j2 */
    public final transient Calendar f47345j2;

    public C12793u(C12792t c12792t) {
        super(c12792t);
        this.f47337M = c12792t.f47333d;
        this.f47338Q = c12792t.f47334e;
        List list = c12792t.f47335f;
        this.f47340X = list;
        ArrayList arrayList = c12792t.f47336s;
        this.f47341Y = arrayList;
        int i11 = c12792t.f47329H;
        this.f47342Z = i11;
        InterfaceC12014b interfaceC12014b = (InterfaceC12014b) AbstractC12544nf.m22072a(c12792t.f47330L, AbstractC12798z.m22294e(AbstractC12764b0.f47206c));
        this.f47344i2 = interfaceC12014b;
        this.f47339V1 = c12792t.f47331M;
        this.f47343h2 = interfaceC12014b.getClass().getName();
        this.f47345j2 = c12792t.f47332Q;
        if (list == null) {
            this.f47340X = new ArrayList();
        }
        if (arrayList == null) {
            throw new IllegalStateException("Scopes cannot be null");
        }
        if (i11 > 43200) {
            throw new IllegalStateException("lifetime must be less than or equal to 43200");
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m22292n(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        int iIndexOf = str.indexOf(":generateAccessToken");
        if (iLastIndexOf == -1 || iIndexOf == -1 || iLastIndexOf >= iIndexOf) {
            throw new IllegalArgumentException("Unable to determine target principal from service account impersonation URL.");
        }
        return str.substring(iLastIndexOf + 1, iIndexOf);
    }

    @Override // p580yb.AbstractC12798z
    public final boolean equals(Object obj) {
        if (!(obj instanceof C12793u)) {
            return false;
        }
        C12793u c12793u = (C12793u) obj;
        return Objects.equals(this.f47337M, c12793u.f47337M) && Objects.equals(this.f47338Q, c12793u.f47338Q) && Objects.equals(this.f47340X, c12793u.f47340X) && Objects.equals(this.f47341Y, c12793u.f47341Y) && Integer.valueOf(this.f47342Z).equals(Integer.valueOf(c12793u.f47342Z)) && Objects.equals(this.f47343h2, c12793u.f47343h2) && Objects.equals(this.f47322L, c12793u.f47322L) && Objects.equals(this.f47339V1, c12793u.f47339V1);
    }

    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() throws IOException {
        if (this.f47337M.m22297d() == null) {
            this.f47337M = this.f47337M.mo22276k(Arrays.asList("https://www.googleapis.com/auth/cloud-platform"));
        }
        try {
            AbstractC12798z.m22295i(this.f47337M.m22296c(EnumC1736k.INSTANCE));
            C8215c c8215cCreate = this.f47344i2.create();
            C8473c c8473c = new C8473c(AbstractC12764b0.f47207d);
            C12013a c12013a = new C12013a(this.f47337M);
            c8215cCreate.getClass();
            String strM8493j = this.f47339V1;
            if (strM8493j == null) {
                strM8493j = AbstractC2834b.m8493j("https://iamcredentials.googleapis.com/v1/projects/-/serviceAccounts/", this.f47338Q, ":generateAccessToken");
            }
            C7839c c7839c = new C7839c(strM8493j);
            String str = this.f47342Z + "s";
            List list = this.f47340X;
            AbstractC1708a.m3537a("delegates", list);
            ArrayList arrayList = this.f47341Y;
            AbstractC1708a.m3537a("scope", arrayList);
            AbstractC1708a.m3537a("lifetime", str);
            C8559a c8559a = new C8559a((C3977g) c8473c.f35952c, C0236v.m557b(3, new Object[]{"delegates", list, "scope", arrayList, "lifetime", str}, null));
            C7844h c7844h = new C7844h(c8215cCreate);
            c7844h.f32689j = c7839c;
            c7844h.m16594d("POST");
            c7844h.f32686g = c8559a;
            c12013a.m21464b(c7844h);
            c7844h.f32694o = c8473c;
            try {
                C7845i c7845iM16592b = c7844h.m16592b();
                C10358s c10358s = (C10358s) c7845iM16592b.m16598d();
                c7845iM16592b.m16597c();
                ((HttpURLConnection) c7845iM16592b.f32701d.f23747c).disconnect();
                String strM22272d = AbstractC12764b0.m22272d(c10358s, "accessToken", "Expected to find an accessToken");
                String strM22272d2 = AbstractC12764b0.m22272d(c10358s, "expireTime", "Expected to find an expireTime");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssX");
                simpleDateFormat.setCalendar(this.f47345j2);
                try {
                    return new C12761a(strM22272d, simpleDateFormat.parse(strM22272d2));
                } catch (ParseException e2) {
                    throw new IOException("Error parsing expireTime: " + e2.getMessage());
                }
            } catch (IOException e11) {
                throw new IOException("Error requesting access token", e11);
            }
        } catch (IOException e12) {
            throw new IOException("Unable to refresh sourceCredentials", e12);
        }
    }

    @Override // p580yb.AbstractC12798z
    public final int hashCode() {
        return Objects.hash(this.f47337M, this.f47338Q, this.f47340X, this.f47341Y, Integer.valueOf(this.f47342Z), this.f47322L, this.f47339V1);
    }

    @Override // p580yb.AbstractC12787o
    /* JADX INFO: renamed from: k */
    public final AbstractC12787o mo22276k(List list) {
        AbstractC12787o abstractC12787o = this.f47337M;
        C12792t c12792t = new C12792t(0);
        c12792t.f47329H = 3600;
        c12792t.f47332Q = Calendar.getInstance();
        c12792t.f47333d = abstractC12787o;
        c12792t.f47334e = this.f47338Q;
        c12792t.f47336s = new ArrayList(list);
        int i11 = this.f47342Z;
        c12792t.f47329H = i11 != 0 ? i11 : 3600;
        c12792t.f47335f = this.f47340X;
        c12792t.f47330L = this.f47344i2;
        c12792t.f40027c = this.f47322L;
        c12792t.f47331M = this.f47339V1;
        return new C12793u(c12792t);
    }

    @Override // p580yb.AbstractC12798z
    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f47337M, "sourceCredentials");
        c0468m0M22073b.m1372j(this.f47338Q, "targetPrincipal");
        c0468m0M22073b.m1372j(this.f47340X, "delegates");
        c0468m0M22073b.m1372j(this.f47341Y, "scopes");
        c0468m0M22073b.m1364b(this.f47342Z, "lifetime");
        c0468m0M22073b.m1372j(this.f47343h2, "transportFactoryClassName");
        c0468m0M22073b.m1372j(this.f47322L, "quotaProjectId");
        c0468m0M22073b.m1372j(this.f47339V1, "iamEndpointOverride");
        return c0468m0M22073b.toString();
    }
}
