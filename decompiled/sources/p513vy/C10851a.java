package p513vy;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p535wy.AbstractC11571b;
import p578y9.AbstractC12595qc;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: vy.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10851a {

    /* JADX INFO: renamed from: a */
    public final C10853b f43181a;

    /* JADX INFO: renamed from: b */
    public final SocketFactory f43182b;

    /* JADX INFO: renamed from: c */
    public final SSLSocketFactory f43183c;

    /* JADX INFO: renamed from: d */
    public final HostnameVerifier f43184d;

    /* JADX INFO: renamed from: e */
    public final C10863g f43185e;

    /* JADX INFO: renamed from: f */
    public final C10853b f43186f;

    /* JADX INFO: renamed from: g */
    public final ProxySelector f43187g;

    /* JADX INFO: renamed from: h */
    public final C10882u f43188h;

    /* JADX INFO: renamed from: i */
    public final List f43189i;

    /* JADX INFO: renamed from: j */
    public final List f43190j;

    public C10851a(String uriHost, int i11, C10853b dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C10863g c10863g, C10853b proxyAuthenticator, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        AbstractC6405j.m14278f(uriHost, "uriHost");
        AbstractC6405j.m14278f(dns, "dns");
        AbstractC6405j.m14278f(socketFactory, "socketFactory");
        AbstractC6405j.m14278f(proxyAuthenticator, "proxyAuthenticator");
        AbstractC6405j.m14278f(protocols, "protocols");
        AbstractC6405j.m14278f(connectionSpecs, "connectionSpecs");
        AbstractC6405j.m14278f(proxySelector, "proxySelector");
        this.f43181a = dns;
        this.f43182b = socketFactory;
        this.f43183c = sSLSocketFactory;
        this.f43184d = hostnameVerifier;
        this.f43185e = c10863g;
        this.f43186f = proxyAuthenticator;
        this.f43187g = proxySelector;
        C10881t c10881t = new C10881t();
        String str = sSLSocketFactory != null ? "https" : "http";
        if (str.equalsIgnoreCase("http")) {
            c10881t.f43324d = "http";
        } else {
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            c10881t.f43324d = "https";
        }
        String strM22125b = AbstractC12595qc.m22125b(C10853b.m20231e(uriHost, 0, 0, 7));
        if (strM22125b == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(uriHost));
        }
        c10881t.f43327g = strM22125b;
        if (1 > i11 || i11 >= 65536) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "unexpected port: ").toString());
        }
        c10881t.f43322b = i11;
        this.f43188h = c10881t.m20266a();
        this.f43189i = AbstractC11571b.m20844x(protocols);
        this.f43190j = AbstractC11571b.m20844x(connectionSpecs);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20225a(C10851a that) {
        AbstractC6405j.m14278f(that, "that");
        return AbstractC6405j.m14274b(this.f43181a, that.f43181a) && AbstractC6405j.m14274b(this.f43186f, that.f43186f) && AbstractC6405j.m14274b(this.f43189i, that.f43189i) && AbstractC6405j.m14274b(this.f43190j, that.f43190j) && AbstractC6405j.m14274b(this.f43187g, that.f43187g) && AbstractC6405j.m14274b(this.f43183c, that.f43183c) && AbstractC6405j.m14274b(this.f43184d, that.f43184d) && AbstractC6405j.m14274b(this.f43185e, that.f43185e) && this.f43188h.f43335e == that.f43188h.f43335e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10851a)) {
            return false;
        }
        C10851a c10851a = (C10851a) obj;
        return AbstractC6405j.m14274b(this.f43188h, c10851a.f43188h) && m20225a(c10851a);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43185e) + ((Objects.hashCode(this.f43184d) + ((Objects.hashCode(this.f43183c) + ((this.f43187g.hashCode() + AbstractC8471a.m17541b(AbstractC8471a.m17541b((this.f43186f.hashCode() + ((this.f43181a.hashCode() + AbstractC6317a.m14159c(527, 31, this.f43188h.f43339i)) * 31)) * 31, 31, this.f43189i), 31, this.f43190j)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Address{");
        C10882u c10882u = this.f43188h;
        sb2.append(c10882u.f43334d);
        sb2.append(':');
        sb2.append(c10882u.f43335e);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append("proxySelector=" + this.f43187g);
        sb2.append('}');
        return sb2.toString();
    }
}
