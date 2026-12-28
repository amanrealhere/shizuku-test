package p341ob;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Date;
import g10.C5031p;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p306m8.C7238b;
import p372pb.C8213a;
import p474u9.AbstractC10177l0;
import p475ub.AbstractC10347h;
import p475ub.AbstractC10365z;
import p475ub.C10345f;
import p475ub.C10354o;
import p475ub.C10358s;
import p475ub.EnumC10357r;
import p475ub.InterfaceC10359t;
import p578y9.AbstractC12333c1;

/* JADX INFO: renamed from: ob.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7842f extends C10358s {

    @InterfaceC10359t("Accept")
    private List<String> accept;

    @InterfaceC10359t("Accept-Encoding")
    private List<String> acceptEncoding;

    @InterfaceC10359t("Age")
    private List<Long> age;

    @InterfaceC10359t("WWW-Authenticate")
    private List<String> authenticate;

    @InterfaceC10359t("Authorization")
    private List<String> authorization;

    @InterfaceC10359t("Cache-Control")
    private List<String> cacheControl;

    @InterfaceC10359t("Content-Encoding")
    private List<String> contentEncoding;

    @InterfaceC10359t("Content-Length")
    private List<Long> contentLength;

    @InterfaceC10359t("Content-MD5")
    private List<String> contentMD5;

    @InterfaceC10359t("Content-Range")
    private List<String> contentRange;

    @InterfaceC10359t("Content-Type")
    private List<String> contentType;

    @InterfaceC10359t("Cookie")
    private List<String> cookie;

    @InterfaceC10359t(Date.TAG)
    private List<String> date;

    @InterfaceC10359t("ETag")
    private List<String> etag;

    @InterfaceC10359t("Expires")
    private List<String> expires;

    @InterfaceC10359t("If-Match")
    private List<String> ifMatch;

    @InterfaceC10359t("If-Modified-Since")
    private List<String> ifModifiedSince;

    @InterfaceC10359t("If-None-Match")
    private List<String> ifNoneMatch;

    @InterfaceC10359t("If-Range")
    private List<String> ifRange;

    @InterfaceC10359t("If-Unmodified-Since")
    private List<String> ifUnmodifiedSince;

    @InterfaceC10359t("Last-Modified")
    private List<String> lastModified;

    @InterfaceC10359t("Location")
    private List<String> location;

    @InterfaceC10359t("MIME-Version")
    private List<String> mimeVersion;

    @InterfaceC10359t("Range")
    private List<String> range;

    @InterfaceC10359t("Retry-After")
    private List<String> retryAfter;

    @InterfaceC10359t("User-Agent")
    private List<String> userAgent;

    @InterfaceC10359t("Warning")
    private List<String> warning;

    public C7842f() {
        super(EnumSet.of(EnumC10357r.IGNORE_CASE));
        this.acceptEncoding = new ArrayList(Collections.singleton("gzip"));
    }

    /* JADX INFO: renamed from: d */
    public static void m16573d(Logger logger, StringBuilder sb2, StringBuilder sb3, C8213a c8213a, String str, Object obj) {
        if (obj == null || AbstractC10347h.m19609c(obj)) {
            return;
        }
        String string = obj instanceof Enum ? C10354o.m19620b((Enum) obj).f41524d : obj.toString();
        String str2 = (("Authorization".equalsIgnoreCase(str) || "Cookie".equalsIgnoreCase(str)) && (logger == null || !logger.isLoggable(Level.ALL))) ? "<Not Logged>" : string;
        if (sb2 != null) {
            AbstractC10177l0.m19458x(sb2, str, ": ", str2);
            sb2.append(AbstractC10365z.f41541a);
        }
        if (sb3 != null) {
            AbstractC0073a.m146B(sb3, " -H '", str, ": ", str2);
            sb3.append("'");
        }
        c8213a.f34639d.addRequestProperty(str, string);
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m16574f(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return arrayList;
    }

    @Override // p475ub.C10358s
    /* JADX INFO: renamed from: a */
    public final C10358s clone() {
        return (C7842f) super.clone();
    }

    @Override // p475ub.C10358s, java.util.AbstractMap
    public final Object clone() {
        return (C7842f) super.clone();
    }

    /* JADX INFO: renamed from: e */
    public final void m16575e(C5031p c5031p, StringBuilder sb2) {
        clear();
        List listAsList = Arrays.asList(C7842f.class);
        C10345f c10345fM19605b = C10345f.m19605b(C7842f.class, true);
        C7238b c7238b = new C7238b(this);
        ArrayList arrayList = (ArrayList) c5031p.f23749e;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str = (String) arrayList.get(i11);
            String str2 = (String) ((ArrayList) c5031p.f23750f).get(i11);
            if (sb2 != null) {
                sb2.append(str + ": " + str2);
                sb2.append(AbstractC10365z.f41541a);
            }
            C10354o c10354oM19606a = c10345fM19605b.m19606a(str);
            if (c10354oM19606a != null) {
                Field field = c10354oM19606a.f41522b;
                Type typeM19615i = AbstractC10347h.m19615i(listAsList, field.getGenericType());
                if (AbstractC12333c1.m21866f(typeM19615i)) {
                    Class clsM21863c = AbstractC12333c1.m21863c(listAsList, AbstractC12333c1.m21862b(typeM19615i));
                    c7238b.m15544E(field, clsM21863c, AbstractC10347h.m19614h(str2, AbstractC10347h.m19615i(listAsList, clsM21863c)));
                } else if (AbstractC12333c1.m21867g(AbstractC12333c1.m21863c(listAsList, typeM19615i), Iterable.class)) {
                    Collection collectionM19611e = (Collection) C10354o.m19619a(this, field);
                    if (collectionM19611e == null) {
                        collectionM19611e = AbstractC10347h.m19611e(typeM19615i);
                        c10354oM19606a.m19623e(this, collectionM19611e);
                    }
                    collectionM19611e.add(AbstractC10347h.m19614h(str2, AbstractC10347h.m19615i(listAsList, typeM19615i == Object.class ? null : AbstractC12333c1.m21861a(typeM19615i, Iterable.class, 0))));
                } else {
                    c10354oM19606a.m19623e(this, AbstractC10347h.m19614h(str2, AbstractC10347h.m19615i(listAsList, typeM19615i)));
                }
            } else {
                ArrayList arrayList2 = (ArrayList) get(str);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    super.mo18237c(str, arrayList2);
                }
                arrayList2.add(str2);
            }
        }
        c7238b.m15551L();
    }

    /* JADX INFO: renamed from: g */
    public final List m16576g() {
        return this.authenticate;
    }

    /* JADX INFO: renamed from: i */
    public final String m16577i() {
        List<String> list = this.contentType;
        return list == null ? null : list.get(0);
    }

    /* JADX INFO: renamed from: k */
    public final String m16578k() {
        List<String> list = this.location;
        return list == null ? null : list.get(0);
    }

    /* JADX INFO: renamed from: m */
    public final String m16579m() {
        List<String> list = this.userAgent;
        return list == null ? null : list.get(0);
    }

    /* JADX INFO: renamed from: n */
    public final void m16580n(Object obj, String str) {
        super.mo18237c(str, obj);
    }

    /* JADX INFO: renamed from: o */
    public final void m16581o(String str) {
        this.authorization = m16574f(str);
    }

    /* JADX INFO: renamed from: p */
    public final void m16582p() {
        this.ifMatch = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m16583q() {
        this.ifModifiedSince = null;
    }

    /* JADX INFO: renamed from: u */
    public final void m16584u() {
        this.ifNoneMatch = null;
    }

    /* JADX INFO: renamed from: v */
    public final void m16585v() {
        this.ifRange = null;
    }

    /* JADX INFO: renamed from: w */
    public final void m16586w() {
        this.ifUnmodifiedSince = null;
    }

    /* JADX INFO: renamed from: z */
    public final void m16587z(String str) {
        this.userAgent = m16574f(str);
    }
}
