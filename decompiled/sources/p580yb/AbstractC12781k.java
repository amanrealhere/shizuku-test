package p580yb;

import ec.C4223b;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import p341ob.C7839c;
import p341ob.C7844h;
import p341ob.C7847k;
import p341ob.C7851o;
import p372pb.C8215c;
import p421rb.C8940a;
import p474u9.C10205n6;
import p475ub.C10358s;
import p523wb.AbstractC11434a;
import p547xb.InterfaceC12014b;
import p578y9.AbstractC12454ie;
import p578y9.AbstractC12544nf;
import q00.C8473c;

/* JADX INFO: renamed from: yb.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12781k extends AbstractC12787o {

    /* JADX INFO: renamed from: M */
    public final String f47280M;

    /* JADX INFO: renamed from: Q */
    public final String f47281Q;

    /* JADX INFO: renamed from: V1 */
    public final C12779j f47282V1;

    /* JADX INFO: renamed from: X */
    public final String f47283X;

    /* JADX INFO: renamed from: Y */
    public final AbstractC11434a f47284Y;

    /* JADX INFO: renamed from: Z */
    public final Collection f47285Z;

    /* JADX INFO: renamed from: h2 */
    public final String f47286h2;

    /* JADX INFO: renamed from: i2 */
    public final String f47287i2;

    /* JADX INFO: renamed from: j2 */
    public final String f47288j2;

    /* JADX INFO: renamed from: k2 */
    public final String f47289k2;

    /* JADX INFO: renamed from: l2 */
    public final String f47290l2;

    /* JADX INFO: renamed from: m2 */
    public final String f47291m2;

    /* JADX INFO: renamed from: n2 */
    public final transient InterfaceC12014b f47292n2;

    /* JADX INFO: renamed from: o2 */
    public final C12793u f47293o2;

    /* JADX INFO: renamed from: p2 */
    public C12793u f47294p2;

    /* JADX INFO: renamed from: q2 */
    public final C12780j0 f47295q2;

    public AbstractC12781k(AbstractC12777i abstractC12777i) {
        super(abstractC12777i);
        this.f47292n2 = (InterfaceC12014b) AbstractC12544nf.m22072a(abstractC12777i.f47254M, AbstractC12798z.m22294e(AbstractC12764b0.f47206c));
        String str = abstractC12777i.f47260d;
        str.getClass();
        this.f47280M = str;
        String str2 = abstractC12777i.f47261e;
        str2.getClass();
        this.f47281Q = str2;
        String str3 = abstractC12777i.f47262f;
        str3.getClass();
        this.f47283X = str3;
        AbstractC11434a abstractC11434a = abstractC12777i.f47252H;
        abstractC11434a.getClass();
        this.f47284Y = abstractC11434a;
        this.f47286h2 = abstractC12777i.f47265s;
        String str4 = abstractC12777i.f47255Q;
        this.f47287i2 = str4;
        this.f47288j2 = abstractC12777i.f47257X;
        this.f47289k2 = abstractC12777i.f47258Y;
        Collection collection = abstractC12777i.f47259Z;
        this.f47285Z = (collection == null || collection.isEmpty()) ? Arrays.asList("https://www.googleapis.com/auth/cloud-platform") : abstractC12777i.f47259Z;
        C12780j0 c12780j0 = abstractC12777i.f47253L;
        this.f47295q2 = c12780j0 == null ? C12780j0.f47279a : c12780j0;
        C12779j c12779j = abstractC12777i.f47263h2;
        this.f47282V1 = c12779j == null ? new C12779j(new HashMap()) : c12779j;
        String str5 = abstractC12777i.f47256V1;
        this.f47291m2 = str5;
        if (str5 != null) {
            Pattern patternCompile = Pattern.compile("^//iam.googleapis.com/locations/.+/workforcePools/.+/providers/.+$");
            if (str5 == null || !patternCompile.matcher(str).matches()) {
                throw new IllegalArgumentException("The workforce_pool_user_project parameter should only be provided for a Workforce Pool configuration.");
            }
        }
        this.f47290l2 = abstractC12777i.f47264i2;
        if (!m22284p(str3)) {
            throw new IllegalArgumentException("The provided token URL is invalid.");
        }
        if (str4 != null && !m22284p(str4)) {
            throw new IllegalArgumentException("The provided service account impersonation URL is invalid.");
        }
        this.f47293o2 = m22285n();
    }

    /* JADX INFO: renamed from: p */
    public static boolean m22284p(String str) {
        try {
            URI uriCreate = URI.create(str);
            return (uriCreate.getScheme() == null || uriCreate.getHost() == null || !"https".equals(uriCreate.getScheme().toLowerCase(Locale.US))) ? false : true;
        } catch (Exception unused) {
        }
    }

    @Override // p580yb.AbstractC12798z, p523wb.AbstractC11434a
    /* JADX INFO: renamed from: a */
    public final Map mo20693a(URI uri) {
        return AbstractC12787o.m22289j(this.f47322L, super.mo20693a(uri));
    }

    /* JADX INFO: renamed from: n */
    public final C12793u m22285n() {
        AbstractC12787o c12791s;
        String str = this.f47287i2;
        if (str == null) {
            return null;
        }
        if (this instanceof C12769e) {
            C12767d c12767d = new C12767d((C12769e) this);
            c12767d.f47255Q = null;
            c12791s = new C12769e(c12767d);
        } else if (this instanceof C12772f0) {
            C12772f0 c12772f0 = (C12772f0) this;
            C12768d0 c12768d0 = new C12768d0(c12772f0);
            c12768d0.f47218j2 = c12772f0.f47224s2;
            c12768d0.f47255Q = null;
            c12791s = new C12772f0(c12768d0);
        } else {
            C12767d c12767d2 = new C12767d((C12791s) this);
            c12767d2.f47255Q = null;
            c12791s = new C12791s(c12767d2);
        }
        String strM22292n = C12793u.m22292n(str);
        C12792t c12792t = new C12792t(0);
        c12792t.f47329H = 3600;
        c12792t.f47332Q = Calendar.getInstance();
        c12792t.f47333d = c12791s;
        c12792t.f47330L = this.f47292n2;
        c12792t.f47334e = strM22292n;
        c12792t.f47336s = new ArrayList(this.f47285Z);
        int i11 = this.f47282V1.f47278a;
        c12792t.f47329H = i11 != 0 ? i11 : 3600;
        c12792t.f47331M = str;
        return new C12793u(c12792t);
    }

    /* JADX INFO: renamed from: o */
    public final C12761a m22286o(C10205n6 c10205n6) throws C12766c0 {
        String string;
        C12793u c12793u = this.f47294p2;
        if (c12793u != null) {
            return c12793u.mo22275h();
        }
        C12793u c12793u2 = this.f47293o2;
        if (c12793u2 != null) {
            return c12793u2.mo22275h();
        }
        C8215c c8215cCreate = this.f47292n2.create();
        c8215cCreate.getClass();
        Pattern patternCompile = Pattern.compile("^//iam.googleapis.com/locations/.+/workforcePools/.+/providers/.+$");
        String str = this.f47291m2;
        if (str == null || !patternCompile.matcher(this.f47280M).matches()) {
            string = null;
        } else {
            C8940a c8940a = new C8940a();
            c8940a.f37232c = AbstractC12764b0.f47207d;
            c8940a.put(str, "userProject");
            string = c8940a.toString();
        }
        C10358s c10358s = new C10358s();
        c10358s.mo18237c("grant_type", "urn:ietf:params:oauth:grant-type:token-exchange");
        String str2 = (String) c10205n6.f41257b;
        String str3 = (String) c10205n6.f41259d;
        c10358s.mo18237c("subject_token_type", str2);
        c10358s.mo18237c("subject_token", (String) c10205n6.f41256a);
        ArrayList arrayList = new ArrayList();
        List list = (List) c10205n6.f41258c;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
            c10358s.mo18237c("scope", new C4223b(String.valueOf(' ')).m11691a(arrayList));
        }
        c10358s.mo18237c("requested_token_type", "urn:ietf:params:oauth:token-type:access_token");
        if (str3 != null && !str3.isEmpty()) {
            c10358s.mo18237c("audience", str3);
        }
        if (string != null && !string.isEmpty()) {
            c10358s.mo18237c("options", string);
        }
        C7851o c7851o = new C7851o(c10358s);
        C7839c c7839c = new C7839c(this.f47283X);
        C7844h c7844h = new C7844h(c8215cCreate);
        c7844h.f32689j = c7839c;
        c7844h.m16594d("POST");
        c7844h.f32686g = c7851o;
        c7844h.f32694o = new C8473c(AbstractC12764b0.f47207d);
        try {
            return (C12761a) AbstractC12454ie.m21967a((C10358s) c7844h.m16592b().m16598d()).f32546a;
        } catch (C7847k e2) {
            throw C12766c0.m22273a(e2);
        }
    }
}
