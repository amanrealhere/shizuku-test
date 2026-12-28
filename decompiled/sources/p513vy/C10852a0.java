package p513vy;

import dz.C4090m;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import p161fz.C4937a;
import p204hz.C5541c;
import p234j5.C6099a;
import p359ow.C8055d;
import p504vm.C10762a;
import p522w9.AbstractC10952a2;
import p535wy.AbstractC11571b;
import p624zy.C13224i;

/* JADX INFO: renamed from: vy.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10852a0 implements Cloneable, InterfaceC10859e {

    /* JADX INFO: renamed from: t2 */
    public static final List f43191t2 = AbstractC11571b.m20832l(EnumC10856c0.HTTP_2, EnumC10856c0.HTTP_1_1);

    /* JADX INFO: renamed from: u2 */
    public static final List f43192u2 = AbstractC11571b.m20832l(C10871k.f43285e, C10871k.f43286f);

    /* JADX INFO: renamed from: H */
    public final boolean f43193H;

    /* JADX INFO: renamed from: L */
    public final boolean f43194L;

    /* JADX INFO: renamed from: M */
    public final C10853b f43195M;

    /* JADX INFO: renamed from: Q */
    public final C10853b f43196Q;

    /* JADX INFO: renamed from: V1 */
    public final SSLSocketFactory f43197V1;

    /* JADX INFO: renamed from: X */
    public final ProxySelector f43198X;

    /* JADX INFO: renamed from: Y */
    public final C10853b f43199Y;

    /* JADX INFO: renamed from: Z */
    public final SocketFactory f43200Z;

    /* JADX INFO: renamed from: a */
    public final C10874m f43201a;

    /* JADX INFO: renamed from: b */
    public final C10869j f43202b;

    /* JADX INFO: renamed from: c */
    public final List f43203c;

    /* JADX INFO: renamed from: d */
    public final List f43204d;

    /* JADX INFO: renamed from: e */
    public final C6099a f43205e;

    /* JADX INFO: renamed from: f */
    public final boolean f43206f;

    /* JADX INFO: renamed from: h2 */
    public final X509TrustManager f43207h2;

    /* JADX INFO: renamed from: i2 */
    public final List f43208i2;

    /* JADX INFO: renamed from: j2 */
    public final List f43209j2;

    /* JADX INFO: renamed from: k2 */
    public final C5541c f43210k2;

    /* JADX INFO: renamed from: l2 */
    public final C10863g f43211l2;

    /* JADX INFO: renamed from: m2 */
    public final AbstractC10952a2 f43212m2;

    /* JADX INFO: renamed from: n2 */
    public final int f43213n2;

    /* JADX INFO: renamed from: o2 */
    public final int f43214o2;

    /* JADX INFO: renamed from: p2 */
    public final int f43215p2;

    /* JADX INFO: renamed from: q2 */
    public final int f43216q2;

    /* JADX INFO: renamed from: r2 */
    public final long f43217r2;

    /* JADX INFO: renamed from: s */
    public final C10853b f43218s;

    /* JADX INFO: renamed from: s2 */
    public final C8055d f43219s2;

    public C10852a0(C10887z c10887z) throws NoSuchAlgorithmException, KeyStoreException {
        this.f43201a = c10887z.f43358a;
        this.f43202b = c10887z.f43359b;
        this.f43203c = AbstractC11571b.m20844x(c10887z.f43360c);
        this.f43204d = AbstractC11571b.m20844x(c10887z.f43361d);
        this.f43205e = c10887z.f43362e;
        this.f43206f = c10887z.f43363f;
        this.f43218s = c10887z.f43364g;
        this.f43193H = c10887z.f43365h;
        this.f43194L = c10887z.f43366i;
        this.f43195M = c10887z.f43367j;
        this.f43196Q = c10887z.f43368k;
        ProxySelector proxySelector = c10887z.f43369l;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.f43198X = proxySelector == null ? C4937a.f23425a : proxySelector;
        this.f43199Y = c10887z.f43370m;
        this.f43200Z = c10887z.f43371n;
        List list = c10887z.f43374q;
        this.f43208i2 = list;
        this.f43209j2 = c10887z.f43375r;
        this.f43210k2 = c10887z.f43376s;
        this.f43213n2 = c10887z.f43379v;
        this.f43214o2 = c10887z.f43380w;
        this.f43215p2 = c10887z.f43381x;
        this.f43216q2 = c10887z.f43382y;
        this.f43217r2 = c10887z.f43383z;
        C8055d c8055d = c10887z.f43357A;
        this.f43219s2 = c8055d == null ? new C8055d(22) : c8055d;
        if (list != null && list.isEmpty()) {
            this.f43197V1 = null;
            this.f43212m2 = null;
            this.f43207h2 = null;
            this.f43211l2 = C10863g.f43253c;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f43197V1 = null;
                this.f43212m2 = null;
                this.f43207h2 = null;
                this.f43211l2 = C10863g.f43253c;
                break;
            }
            if (((C10871k) it.next()).f43287a) {
                SSLSocketFactory sSLSocketFactory = c10887z.f43372o;
                if (sSLSocketFactory == null) {
                    C4090m c4090m = C4090m.f20986a;
                    X509TrustManager x509TrustManagerMo11525j = C4090m.f20986a.mo11525j();
                    this.f43207h2 = x509TrustManagerMo11525j;
                    this.f43197V1 = C4090m.f20986a.mo11527i(x509TrustManagerMo11525j);
                    AbstractC10952a2 abstractC10952a2Mo11519b = C4090m.f20986a.mo11519b(x509TrustManagerMo11525j);
                    this.f43212m2 = abstractC10952a2Mo11519b;
                    C10863g c10863g = c10887z.f43377t;
                    c10863g.getClass();
                    this.f43211l2 = AbstractC6405j.m14274b(c10863g.f43255b, abstractC10952a2Mo11519b) ? c10863g : new C10863g(c10863g.f43254a, abstractC10952a2Mo11519b);
                    break;
                }
                this.f43197V1 = sSLSocketFactory;
                AbstractC10952a2 abstractC10952a2 = c10887z.f43378u;
                AbstractC6405j.m14275c(abstractC10952a2);
                this.f43212m2 = abstractC10952a2;
                X509TrustManager x509TrustManager = c10887z.f43373p;
                AbstractC6405j.m14275c(x509TrustManager);
                this.f43207h2 = x509TrustManager;
                C10863g c10863g2 = c10887z.f43377t;
                c10863g2.getClass();
                this.f43211l2 = AbstractC6405j.m14274b(c10863g2.f43255b, abstractC10952a2) ? c10863g2 : new C10863g(c10863g2.f43254a, abstractC10952a2);
                break;
            }
        }
        X509TrustManager x509TrustManager2 = this.f43207h2;
        AbstractC10952a2 abstractC10952a3 = this.f43212m2;
        SSLSocketFactory sSLSocketFactory2 = this.f43197V1;
        List list2 = this.f43204d;
        List list3 = this.f43203c;
        AbstractC6405j.m14276d(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list3).toString());
        }
        AbstractC6405j.m14276d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list2).toString());
        }
        List list4 = this.f43208i2;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((C10871k) it2.next()).f43287a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (abstractC10952a3 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (abstractC10952a3 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (x509TrustManager2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!AbstractC6405j.m14274b(this.f43211l2, C10863g.f43253c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final C10887z m20226a() {
        C10887z c10887z = new C10887z();
        c10887z.f43358a = this.f43201a;
        c10887z.f43359b = this.f43202b;
        AbstractC7337t.m15788r(c10887z.f43360c, this.f43203c);
        AbstractC7337t.m15788r(c10887z.f43361d, this.f43204d);
        c10887z.f43362e = this.f43205e;
        c10887z.f43363f = this.f43206f;
        c10887z.f43364g = this.f43218s;
        c10887z.f43365h = this.f43193H;
        c10887z.f43366i = this.f43194L;
        c10887z.f43367j = this.f43195M;
        c10887z.f43368k = this.f43196Q;
        c10887z.f43369l = this.f43198X;
        c10887z.f43370m = this.f43199Y;
        c10887z.f43371n = this.f43200Z;
        c10887z.f43372o = this.f43197V1;
        c10887z.f43373p = this.f43207h2;
        c10887z.f43374q = this.f43208i2;
        c10887z.f43375r = this.f43209j2;
        c10887z.f43376s = this.f43210k2;
        c10887z.f43377t = this.f43211l2;
        c10887z.f43378u = this.f43212m2;
        c10887z.f43379v = this.f43213n2;
        c10887z.f43380w = this.f43214o2;
        c10887z.f43381x = this.f43215p2;
        c10887z.f43382y = this.f43216q2;
        c10887z.f43383z = this.f43217r2;
        c10887z.f43357A = this.f43219s2;
        return c10887z;
    }

    /* JADX INFO: renamed from: b */
    public final C13224i m20227b(C10762a request) {
        AbstractC6405j.m14278f(request, "request");
        return new C13224i(this, request, false);
    }

    public final Object clone() {
        return super.clone();
    }
}
