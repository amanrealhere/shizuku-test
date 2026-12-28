package p624zy;

import az.C0952g;
import az.C0953h;
import az.InterfaceC0950e;
import bz.C1231e;
import bz.C1234h;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import cz.AbstractC3599h;
import cz.AbstractC3601j;
import cz.C3586a0;
import cz.C3588b0;
import cz.C3596f0;
import cz.C3608q;
import cz.C3610s;
import cz.C3611t;
import cz.EnumC3589c;
import dz.C4090m;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import okhttp3.Call;
import okhttp3.Response;
import p010a9.C0179d;
import p031b8.C1080c;
import p042c2.C1448m0;
import p204hz.C5541c;
import p227iz.AbstractC5901b;
import p227iz.C5900a0;
import p227iz.C5909j;
import p227iz.C5917r;
import p227iz.C5918s;
import p359ow.C8055d;
import p403qr.C8627g;
import p504vm.C10762a;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10876o;
import p513vy.C10851a;
import p513vy.C10852a0;
import p513vy.C10854b0;
import p513vy.C10862f0;
import p513vy.C10863g;
import p513vy.C10868i0;
import p513vy.C10871k;
import p513vy.C10879r;
import p513vy.C10880s;
import p513vy.C10882u;
import p513vy.EnumC10856c0;
import p522w9.AbstractC11229oe;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12166p;
import p598yy.C12901c;
import q00.AbstractC8471a;
import r00.C8818a;

/* JADX INFO: renamed from: zy.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C13226k extends AbstractC3601j {

    /* JADX INFO: renamed from: b */
    public final C10868i0 f48498b;

    /* JADX INFO: renamed from: c */
    public Socket f48499c;

    /* JADX INFO: renamed from: d */
    public Socket f48500d;

    /* JADX INFO: renamed from: e */
    public C10879r f48501e;

    /* JADX INFO: renamed from: f */
    public EnumC10856c0 f48502f;

    /* JADX INFO: renamed from: g */
    public C3610s f48503g;

    /* JADX INFO: renamed from: h */
    public C5918s f48504h;

    /* JADX INFO: renamed from: i */
    public C5917r f48505i;

    /* JADX INFO: renamed from: j */
    public boolean f48506j;

    /* JADX INFO: renamed from: k */
    public boolean f48507k;

    /* JADX INFO: renamed from: l */
    public int f48508l;

    /* JADX INFO: renamed from: m */
    public int f48509m;

    /* JADX INFO: renamed from: n */
    public int f48510n;

    /* JADX INFO: renamed from: o */
    public int f48511o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f48512p;

    /* JADX INFO: renamed from: q */
    public long f48513q;

    public C13226k(C8818a connectionPool, C10868i0 route) {
        AbstractC6405j.m14278f(connectionPool, "connectionPool");
        AbstractC6405j.m14278f(route, "route");
        this.f48498b = route;
        this.f48511o = 1;
        this.f48512p = new ArrayList();
        this.f48513q = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public static void m22692d(C10852a0 c10852a0, C10868i0 failedRoute, IOException failure) {
        AbstractC6405j.m14278f(failedRoute, "failedRoute");
        AbstractC6405j.m14278f(failure, "failure");
        if (failedRoute.f43282b.type() != Proxy.Type.DIRECT) {
            C10851a c10851a = failedRoute.f43281a;
            c10851a.f43187g.connectFailed(c10851a.f43188h.m20277h(), failedRoute.f43282b.address(), failure);
        }
        C8055d c8055d = c10852a0.f43219s2;
        synchronized (c8055d) {
            ((LinkedHashSet) c8055d.f34114a).add(failedRoute);
        }
    }

    @Override // cz.AbstractC3601j
    /* JADX INFO: renamed from: a */
    public final synchronized void mo10840a(C3610s c3610s, C3596f0 settings) {
        AbstractC6405j.m14278f(settings, "settings");
        this.f48511o = (settings.f19468a & 16) != 0 ? settings.f19469b[4] : EnumC1814f0.EDITION_MAX_VALUE;
    }

    @Override // cz.AbstractC3601j
    /* JADX INFO: renamed from: b */
    public final void mo10839b(C3586a0 c3586a0) {
        c3586a0.m10805c(EnumC3589c.REFUSED_STREAM, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m22693c(int i11, int i12, int i13, boolean z9, Call call, AbstractC10876o eventListener) throws Throwable {
        Call call2;
        AbstractC6405j.m14278f(eventListener, "eventListener");
        if (this.f48502f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f48498b.f43281a.f43190j;
        C8627g c8627g = new C8627g(list);
        C10851a c10851a = this.f48498b.f43281a;
        if (c10851a.f43183c == null) {
            if (!list.contains(C10871k.f43286f)) {
                throw new C13227l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f48498b.f43281a.f43188h.f43334d;
            C4090m c4090m = C4090m.f20986a;
            if (!C4090m.f20986a.mo11522f(str)) {
                throw new C13227l(new UnknownServiceException(AbstractC2834b.m8493j("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c10851a.f43189i.contains(EnumC10856c0.H2_PRIOR_KNOWLEDGE)) {
            throw new C13227l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        C13227l c13227l = null;
        while (true) {
            try {
                C10868i0 c10868i0 = this.f48498b;
                try {
                    if (c10868i0.f43281a.f43183c != null && c10868i0.f43282b.type() == Proxy.Type.HTTP) {
                        call2 = call;
                        m22695f(i11, i12, i13, call2, eventListener);
                        if (this.f48499c != null) {
                            break;
                        } else {
                            break;
                        }
                    }
                    call2 = call;
                    m22694e(i11, i12, call2, eventListener);
                    m22696g(c8627g, call2, eventListener);
                    InetSocketAddress inetSocketAddress = this.f48498b.f43283c;
                    AbstractC6405j.m14278f(inetSocketAddress, "inetSocketAddress");
                    break;
                } catch (IOException e2) {
                    e = e2;
                    Socket socket = this.f48500d;
                    if (socket != null) {
                        AbstractC11571b.m20825e(socket);
                    }
                    Socket socket2 = this.f48499c;
                    if (socket2 != null) {
                        AbstractC11571b.m20825e(socket2);
                    }
                    this.f48500d = null;
                    this.f48499c = null;
                    this.f48504h = null;
                    this.f48505i = null;
                    this.f48501e = null;
                    this.f48502f = null;
                    this.f48503g = null;
                    this.f48511o = 1;
                    InetSocketAddress inetSocketAddress2 = this.f48498b.f43283c;
                    AbstractC6405j.m14278f(inetSocketAddress2, "inetSocketAddress");
                    if (c13227l == null) {
                        c13227l = new C13227l(e);
                    } else {
                        AbstractC11229oe.m20518a(c13227l.f48514a, e);
                        c13227l.f48515b = e;
                    }
                    if (!z9) {
                        throw c13227l;
                    }
                    c8627g.f36359c = true;
                    if (!c8627g.f36358b) {
                        throw c13227l;
                    }
                    if (e instanceof ProtocolException) {
                        throw c13227l;
                    }
                    if (e instanceof InterruptedIOException) {
                        throw c13227l;
                    }
                    if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                        throw c13227l;
                    }
                    if (e instanceof SSLPeerUnverifiedException) {
                        throw c13227l;
                    }
                    if (!(e instanceof SSLException)) {
                        throw c13227l;
                    }
                }
            } catch (IOException e11) {
                e = e11;
            }
        }
        C10868i0 c10868i1 = this.f48498b;
        if (c10868i1.f43281a.f43183c != null && c10868i1.f43282b.type() == Proxy.Type.HTTP && this.f48499c == null) {
            throw new C13227l(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f48513q = System.nanoTime();
    }

    /* JADX INFO: renamed from: e */
    public final void m22694e(int i11, int i12, Call call, AbstractC10876o abstractC10876o) throws IOException {
        Socket socketCreateSocket;
        C10868i0 c10868i0 = this.f48498b;
        Proxy proxy = c10868i0.f43282b;
        C10851a c10851a = c10868i0.f43281a;
        Proxy.Type type = proxy.type();
        int i13 = type == null ? -1 : AbstractC13225j.f48497a[type.ordinal()];
        if (i13 == 1 || i13 == 2) {
            socketCreateSocket = c10851a.f43182b.createSocket();
            AbstractC6405j.m14275c(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.f48499c = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.f48498b.f43283c;
        abstractC10876o.getClass();
        AbstractC6405j.m14278f(inetSocketAddress, "inetSocketAddress");
        socketCreateSocket.setSoTimeout(i12);
        try {
            C4090m c4090m = C4090m.f20986a;
            C4090m c4090m2 = C4090m.f20986a;
            InetSocketAddress address = this.f48498b.f43283c;
            c4090m2.getClass();
            AbstractC6405j.m14278f(address, "address");
            socketCreateSocket.connect(address, i11);
            try {
                this.f48504h = new C5918s(AbstractC5901b.m13499i(socketCreateSocket));
                this.f48505i = AbstractC5901b.m13492b(AbstractC5901b.m13497g(socketCreateSocket));
            } catch (NullPointerException e2) {
                if (AbstractC6405j.m14274b(e2.getMessage(), "throw with null exception")) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f48498b.f43283c);
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22695f(int i11, int i12, int i13, Call call, AbstractC10876o abstractC10876o) throws IOException {
        C0179d c0179d = new C0179d(14);
        C10868i0 c10868i0 = this.f48498b;
        C10882u url = c10868i0.f43281a.f43188h;
        AbstractC6405j.m14278f(url, "url");
        c0179d.f523b = url;
        c0179d.m413D("CONNECT", null);
        C10851a c10851a = c10868i0.f43281a;
        c0179d.m453z("Host", AbstractC11571b.m20843w(c10851a.f43188h, true));
        c0179d.m453z("Proxy-Connection", "Keep-Alive");
        c0179d.m453z("User-Agent", "okhttp/4.12.0");
        C10762a c10762aM434g = c0179d.m434g();
        C1080c c1080c = new C1080c(2);
        EnumC10856c0 protocol = EnumC10856c0.HTTP_1_1;
        AbstractC6405j.m14278f(protocol, "protocol");
        C0953h c0953h = AbstractC11571b.f44692c;
        AbstractC10855c.m20235a("Proxy-Authenticate");
        AbstractC10855c.m20236b("OkHttp-Preemptive", "Proxy-Authenticate");
        c1080c.m2692f("Proxy-Authenticate");
        c1080c.m2689c("Proxy-Authenticate", "OkHttp-Preemptive");
        new Response(c10762aM434g, protocol, "Preemptive Authenticate", 407, null, c1080c.m2691e(), c0953h, null, null, null, -1L, -1L, null);
        c10851a.f43186f.getClass();
        C10882u c10882u = (C10882u) c10762aM434g.f42935c;
        m22694e(i11, i12, call, abstractC10876o);
        String str = "CONNECT " + AbstractC11571b.m20843w(c10882u, true) + " HTTP/1.1";
        C5918s c5918s = this.f48504h;
        AbstractC6405j.m14275c(c5918s);
        C5917r c5917r = this.f48505i;
        AbstractC6405j.m14275c(c5917r);
        C1234h c1234h = new C1234h(null, this, c5918s, c5917r);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c5918s.f26540a.mo2964c().mo13490g(i12, timeUnit);
        c5917r.f26537a.mo2965c().mo13490g(i13, timeUnit);
        c1234h.m2969k((C10880s) c10762aM434g.f42936d, str);
        c1234h.mo2486a();
        C10862f0 c10862f0Mo2489d = c1234h.mo2489d(false);
        AbstractC6405j.m14275c(c10862f0Mo2489d);
        c10862f0Mo2489d.f43240a = c10762aM434g;
        Response responseM20246a = c10862f0Mo2489d.m20246a();
        int i14 = responseM20246a.f32778d;
        long jM20831k = AbstractC11571b.m20831k(responseM20246a);
        if (jM20831k != -1) {
            C1231e c1231eM2968j = c1234h.m2968j(jM20831k);
            AbstractC11571b.m20841u(c1231eM2968j, EnumC1814f0.EDITION_MAX_VALUE);
            c1231eM2968j.close();
        }
        if (i14 != 200) {
            if (i14 != 407) {
                throw new IOException(AbstractC8471a.m17545f(i14, "Unexpected response code for CONNECT: "));
            }
            c10851a.f43186f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!c5918s.f26541b.mo13540n() || !c5917r.f26538b.mo13540n()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: g */
    public final void m22696g(C8627g c8627g, Call call, AbstractC10876o abstractC10876o) throws Throwable {
        Throwable th2;
        EnumC10856c0 enumC10856c0M20234a;
        C10851a c10851a = this.f48498b.f43281a;
        if (c10851a.f43183c == null) {
            List list = c10851a.f43189i;
            EnumC10856c0 enumC10856c0 = EnumC10856c0.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(enumC10856c0)) {
                this.f48500d = this.f48499c;
                this.f48502f = EnumC10856c0.HTTP_1_1;
                return;
            } else {
                this.f48500d = this.f48499c;
                this.f48502f = enumC10856c0;
                m22701l();
                return;
            }
        }
        abstractC10876o.getClass();
        C10851a c10851a2 = this.f48498b.f43281a;
        SSLSocketFactory sSLSocketFactory = c10851a2.f43183c;
        SSLSocket sSLSocket = null;
        String strMo11521e = null;
        try {
            AbstractC6405j.m14275c(sSLSocketFactory);
            Socket socket = this.f48499c;
            C10882u c10882u = c10851a2.f43188h;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, c10882u.f43334d, c10882u.f43335e, true);
            AbstractC6405j.m14276d(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                C10871k c10871kM17743b = c8627g.m17743b(sSLSocket2);
                if (c10871kM17743b.f43288b) {
                    C4090m c4090m = C4090m.f20986a;
                    C4090m.f20986a.mo11520d(sSLSocket2, c10851a2.f43188h.f43334d, c10851a2.f43189i);
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                AbstractC6405j.m14277e(sslSocketSession, "sslSocketSession");
                C10879r c10879rM20239e = AbstractC10855c.m20239e(sslSocketSession);
                HostnameVerifier hostnameVerifier = c10851a2.f43184d;
                AbstractC6405j.m14275c(hostnameVerifier);
                boolean zVerify = hostnameVerifier.verify(c10851a2.f43188h.f43334d, sslSocketSession);
                int i11 = 7;
                if (zVerify) {
                    C10863g c10863g = c10851a2.f43185e;
                    AbstractC6405j.m14275c(c10863g);
                    this.f48501e = new C10879r(c10879rM20239e.f43316a, c10879rM20239e.f43317b, c10879rM20239e.f43318c, new C1448m0(c10863g, c10879rM20239e, c10851a2, i11));
                    String hostname = c10851a2.f43188h.f43334d;
                    AbstractC6405j.m14278f(hostname, "hostname");
                    Iterator it = c10863g.f43254a.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                    if (c10871kM17743b.f43288b) {
                        C4090m c4090m2 = C4090m.f20986a;
                        strMo11521e = C4090m.f20986a.mo11521e(sSLSocket2);
                    }
                    this.f48500d = sSLSocket2;
                    this.f48504h = new C5918s(AbstractC5901b.m13499i(sSLSocket2));
                    this.f48505i = AbstractC5901b.m13492b(AbstractC5901b.m13497g(sSLSocket2));
                    if (strMo11521e != null) {
                        EnumC10856c0.Companion.getClass();
                        enumC10856c0M20234a = C10854b0.m20234a(strMo11521e);
                    } else {
                        enumC10856c0M20234a = EnumC10856c0.HTTP_1_1;
                    }
                    this.f48502f = enumC10856c0M20234a;
                    C4090m c4090m3 = C4090m.f20986a;
                    C4090m.f20986a.mo11528a(sSLSocket2);
                    if (this.f48502f == EnumC10856c0.HTTP_2) {
                        m22701l();
                        return;
                    }
                    return;
                }
                List listM20259a = c10879rM20239e.m20259a();
                if (listM20259a.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c10851a2.f43188h.f43334d + " not verified (no certificates)");
                }
                Object obj = listM20259a.get(0);
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
                sb2.append(c10851a2.f43188h.f43334d);
                sb2.append(" not verified:\n              |    certificate: ");
                C10863g c10863g2 = C10863g.f43253c;
                StringBuilder sb3 = new StringBuilder("sha256/");
                C5909j c5909j = C5909j.f26513d;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                AbstractC6405j.m14277e(encoded, "publicKey.encoded");
                int length = encoded.length;
                AbstractC5901b.m13494d(encoded.length, 0, length);
                sb3.append(new C5909j(AbstractC7329l.m15697n(0, length, encoded)).mo13545b(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).mo13544a());
                sb2.append(sb3.toString());
                sb2.append("\n              |    DN: ");
                sb2.append(x509Certificate.getSubjectDN().getName());
                sb2.append("\n              |    subjectAltNames: ");
                sb2.append(AbstractC7332o.m15744f0(C5541c.m13084a(x509Certificate, 7), C5541c.m13084a(x509Certificate, 2)));
                sb2.append("\n              ");
                throw new SSLPeerUnverifiedException(AbstractC12166p.m21683d(sb2.toString()));
            } catch (Throwable th3) {
                th2 = th3;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C4090m c4090m4 = C4090m.f20986a;
                    C4090m.f20986a.mo11528a(sSLSocket);
                }
                if (sSLSocket == null) {
                    throw th2;
                }
                AbstractC11571b.m20825e(sSLSocket);
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22697h(C10851a c10851a, List list) {
        C10879r c10879r;
        C10882u c10882u = c10851a.f43188h;
        byte[] bArr = AbstractC11571b.f44690a;
        if (this.f48512p.size() < this.f48511o && !this.f48506j) {
            C10868i0 c10868i0 = this.f48498b;
            C10851a c10851a2 = c10868i0.f43281a;
            C10851a c10851a3 = c10868i0.f43281a;
            if (c10851a2.m20225a(c10851a)) {
                String str = c10882u.f43334d;
                String hostname = c10882u.f43334d;
                if (!AbstractC6405j.m14274b(str, c10851a3.f43188h.f43334d)) {
                    if (this.f48503g != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C10868i0 c10868i1 = (C10868i0) it.next();
                            Proxy.Type type = c10868i1.f43282b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && c10868i0.f43282b.type() == type2 && AbstractC6405j.m14274b(c10868i0.f43283c, c10868i1.f43283c)) {
                                if (c10851a.f43184d != C5541c.f25411a) {
                                    break;
                                }
                                byte[] bArr2 = AbstractC11571b.f44690a;
                                C10882u c10882u2 = c10851a3.f43188h;
                                if (c10882u.f43335e != c10882u2.f43335e) {
                                    break;
                                }
                                if (!AbstractC6405j.m14274b(hostname, c10882u2.f43334d)) {
                                    if (!this.f48507k && (c10879r = this.f48501e) != null) {
                                        List listM20259a = c10879r.m20259a();
                                        if (!listM20259a.isEmpty()) {
                                            Object obj = listM20259a.get(0);
                                            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                            if (!C5541c.m13086c(hostname, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    C10863g c10863g = c10851a.f43185e;
                                    AbstractC6405j.m14275c(c10863g);
                                    C10879r c10879r2 = this.f48501e;
                                    AbstractC6405j.m14275c(c10879r2);
                                    List peerCertificates = c10879r2.m20259a();
                                    AbstractC6405j.m14278f(hostname, "hostname");
                                    AbstractC6405j.m14278f(peerCertificates, "peerCertificates");
                                    Iterator it2 = c10863g.f43254a.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    it2.next().getClass();
                                    throw new ClassCastException();
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22698i(boolean z9) {
        long j11;
        byte[] bArr = AbstractC11571b.f44690a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f48499c;
        AbstractC6405j.m14275c(socket);
        Socket socket2 = this.f48500d;
        AbstractC6405j.m14275c(socket2);
        C5918s c5918s = this.f48504h;
        AbstractC6405j.m14275c(c5918s);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C3610s c3610s = this.f48503g;
        if (c3610s != null) {
            synchronized (c3610s) {
                if (c3610s.f19516f) {
                    return false;
                }
                return c3610s.f19510Z >= c3610s.f19509Y || jNanoTime < c3610s.f19507V1;
            }
        }
        synchronized (this) {
            j11 = jNanoTime - this.f48513q;
        }
        if (j11 < 10000000000L || !z9) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !c5918s.mo13540n();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC0950e m22699j(C10852a0 c10852a0, C0952g c0952g) throws SocketException {
        int i11 = c0952g.f4015g;
        Socket socket = this.f48500d;
        AbstractC6405j.m14275c(socket);
        C5918s c5918s = this.f48504h;
        AbstractC6405j.m14275c(c5918s);
        C5917r c5917r = this.f48505i;
        AbstractC6405j.m14275c(c5917r);
        C3610s c3610s = this.f48503g;
        if (c3610s != null) {
            return new C3611t(c10852a0, this, c0952g, c3610s);
        }
        socket.setSoTimeout(i11);
        C5900a0 c5900a0Mo2964c = c5918s.f26540a.mo2964c();
        long j11 = i11;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c5900a0Mo2964c.mo13490g(j11, timeUnit);
        c5917r.f26537a.mo2965c().mo13490g(c0952g.f4016h, timeUnit);
        return new C1234h(c10852a0, this, c5918s, c5917r);
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m22700k() {
        this.f48506j = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m22701l() throws SocketException {
        int i11;
        Socket socket = this.f48500d;
        AbstractC6405j.m14275c(socket);
        C5918s c5918s = this.f48504h;
        AbstractC6405j.m14275c(c5918s);
        C5917r c5917r = this.f48505i;
        AbstractC6405j.m14275c(c5917r);
        socket.setSoTimeout(0);
        C12901c c12901c = C12901c.f47675h;
        C10762a c10762a = new C10762a(c12901c);
        String peerName = this.f48498b.f43281a.f43188h.f43334d;
        AbstractC6405j.m14278f(peerName, "peerName");
        c10762a.f42936d = socket;
        String str = AbstractC11571b.f44696g + ' ' + peerName;
        AbstractC6405j.m14278f(str, "<set-?>");
        c10762a.f42934b = str;
        c10762a.f42937e = c5918s;
        c10762a.f42938f = c5917r;
        c10762a.f42939s = this;
        C3610s c3610s = new C3610s(c10762a);
        this.f48503g = c3610s;
        C3596f0 c3596f0 = C3610s.f19502r2;
        this.f48511o = (c3596f0.f19468a & 16) != 0 ? c3596f0.f19469b[4] : EnumC1814f0.EDITION_MAX_VALUE;
        C3588b0 c3588b0 = c3610s.f19524o2;
        synchronized (c3588b0) {
            try {
                if (c3588b0.f19435d) {
                    throw new IOException("closed");
                }
                Logger logger = C3588b0.f19431f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(AbstractC11571b.m20829i(">> CONNECTION " + AbstractC3599h.f19473a.mo13547d(), new Object[0]));
                }
                c3588b0.f19432a.mo13504A(AbstractC3599h.f19473a);
                c3588b0.f19432a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3588b0 c3588b1 = c3610s.f19524o2;
        C3596f0 settings = c3610s.f19517h2;
        synchronized (c3588b1) {
            try {
                AbstractC6405j.m14278f(settings, "settings");
                if (c3588b1.f19435d) {
                    throw new IOException("closed");
                }
                c3588b1.m10815e(0, Integer.bitCount(settings.f19468a) * 6, 4, 0);
                int i12 = 0;
                while (i12 < 10) {
                    boolean z9 = true;
                    if (((1 << i12) & settings.f19468a) == 0) {
                        z9 = false;
                    }
                    if (z9) {
                        if (i12 != 4) {
                            i11 = i12 != 7 ? i12 : 4;
                        } else {
                            i11 = 3;
                        }
                        c3588b1.f19432a.writeShort(i11);
                        c3588b1.f19432a.writeInt(settings.f19469b[i12]);
                    }
                    i12++;
                }
                c3588b1.f19432a.flush();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        int iM10834a = c3610s.f19517h2.m10834a();
        if (iM10834a != 65535) {
            c3610s.f19524o2.m10820s(0, iM10834a - 65535);
        }
        c12901c.m22393e().m22386c(new C3608q(1, c3610s.f19525p2, c3610s.f19513c), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        C10868i0 c10868i0 = this.f48498b;
        sb2.append(c10868i0.f43281a.f43188h.f43334d);
        sb2.append(':');
        sb2.append(c10868i0.f43281a.f43188h.f43335e);
        sb2.append(", proxy=");
        sb2.append(c10868i0.f43282b);
        sb2.append(" hostAddress=");
        sb2.append(c10868i0.f43283c);
        sb2.append(" cipherSuite=");
        C10879r c10879r = this.f48501e;
        if (c10879r == null || (obj = c10879r.f43317b) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f48502f);
        sb2.append('}');
        return sb2.toString();
    }
}
