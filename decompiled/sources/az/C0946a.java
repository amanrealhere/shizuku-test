package az;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.scs.p069ai.sdkcommon.ResultCode;
import cz.C3585a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import okhttp3.Response;
import p005a4.C0099k;
import p010a9.C0179d;
import p031b8.C1080c;
import p101ds.AbstractC4036a;
import p204hz.C5541c;
import p227iz.C5912m;
import p227iz.C5918s;
import p457t9.AbstractC9779t;
import p504vm.C10762a;
import p513vy.AbstractC10860e0;
import p513vy.AbstractC10866h0;
import p513vy.C10851a;
import p513vy.C10852a0;
import p513vy.C10853b;
import p513vy.C10862f0;
import p513vy.C10863g;
import p513vy.C10868i0;
import p513vy.C10880s;
import p513vy.C10881t;
import p513vy.C10882u;
import p513vy.C10884w;
import p513vy.InterfaceC10883v;
import p522w9.AbstractC11229oe;
import p535wy.AbstractC11571b;
import p624zy.C13219d;
import p624zy.C13220e;
import p624zy.C13224i;
import p624zy.C13226k;
import p624zy.C13227l;
import r00.C8818a;

/* JADX INFO: renamed from: az.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0946a implements InterfaceC10883v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4004a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f4005b;

    public C0946a(C10853b cookieJar) {
        AbstractC6405j.m14278f(cookieJar, "cookieJar");
        this.f4005b = cookieJar;
    }

    /* JADX INFO: renamed from: d */
    public static int m2482d(Response response, int i11) {
        String strM16615a = Response.m16615a("Retry-After", response);
        if (strM16615a == null) {
            return i11;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(strM16615a).matches()) {
            return EnumC1814f0.EDITION_MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strM16615a);
        AbstractC6405j.m14277e(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // p513vy.InterfaceC10883v
    /* JADX INFO: renamed from: a */
    public final Response mo2483a(C0952g c0952g) {
        AbstractC10866h0 abstractC10866h0;
        Response responseM2497b;
        boolean z9;
        SSLSocketFactory sSLSocketFactory;
        C5541c c5541c;
        C10863g c10863g;
        switch (this.f4004a) {
            case 0:
                C10853b c10853b = (C10853b) this.f4005b;
                C10762a c10762a = c0952g.f4013e;
                C0179d c0179dM20097L = c10762a.m20097L();
                C10880s c10880s = (C10880s) c10762a.f42936d;
                C10882u url = (C10882u) c10762a.f42935c;
                AbstractC10860e0 abstractC10860e0 = (AbstractC10860e0) c10762a.f42937e;
                long j11 = -1;
                if (abstractC10860e0 != null) {
                    C10884w c10884wMo13987d = abstractC10860e0.mo13987d();
                    if (c10884wMo13987d != null) {
                        c0179dM20097L.m453z("Content-Type", c10884wMo13987d.f43343a);
                    }
                    long jMo18140a = abstractC10860e0.mo18140a();
                    if (jMo18140a != -1) {
                        c0179dM20097L.m453z("Content-Length", String.valueOf(jMo18140a));
                        ((C1080c) c0179dM20097L.f525d).m2692f("Transfer-Encoding");
                    } else {
                        c0179dM20097L.m453z("Transfer-Encoding", "chunked");
                        ((C1080c) c0179dM20097L.f525d).m2692f("Content-Length");
                    }
                }
                boolean z11 = false;
                if (c10880s.m20260e("Host") == null) {
                    c0179dM20097L.m453z("Host", AbstractC11571b.m20843w(url, false));
                }
                if (c10880s.m20260e("Connection") == null) {
                    c0179dM20097L.m453z("Connection", "Keep-Alive");
                }
                if (c10880s.m20260e("Accept-Encoding") == null && c10880s.m20260e("Range") == null) {
                    c0179dM20097L.m453z("Accept-Encoding", "gzip");
                    z11 = true;
                }
                c10853b.getClass();
                AbstractC6405j.m14278f(url, "url");
                if (c10880s.m20260e("User-Agent") == null) {
                    c0179dM20097L.m453z("User-Agent", "okhttp/4.12.0");
                }
                Response responseM2497b2 = c0952g.m2497b(c0179dM20097L.m434g());
                C10880s c10880s2 = responseM2497b2.f32780f;
                AbstractC0951f.m2495b(c10853b, url, c10880s2);
                C10862f0 c10862f0M16617e = responseM2497b2.m16617e();
                c10862f0M16617e.f43240a = c10762a;
                if (z11 && "gzip".equalsIgnoreCase(Response.m16615a("Content-Encoding", responseM2497b2)) && AbstractC0951f.m2494a(responseM2497b2) && (abstractC10866h0 = responseM2497b2.f32781s) != null) {
                    C5912m c5912m = new C5912m(abstractC10866h0.mo2500h());
                    C1080c c1080cM20263j = c10880s2.m20263j();
                    c1080cM20263j.m2692f("Content-Encoding");
                    c1080cM20263j.m2692f("Content-Length");
                    c10862f0M16617e.f43245f = c1080cM20263j.m2691e().m20263j();
                    c10862f0M16617e.f43246g = new C0953h(Response.m16615a("Content-Type", responseM2497b2), j11, new C5918s(c5912m), 0);
                }
                return c10862f0M16617e.m20246a();
            default:
                C10762a c10762a2 = c0952g.f4013e;
                C13224i c13224i = c0952g.f4009a;
                List listM15745g0 = C7339v.f30921a;
                Response response = null;
                int i11 = 0;
                C10762a request = c10762a2;
                while (true) {
                    boolean z12 = true;
                    while (true) {
                        AbstractC6405j.m14278f(request, "request");
                        if (c13224i.f48484X != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        synchronized (c13224i) {
                            try {
                                if (c13224i.f48486Z) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (c13224i.f48485Y) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (z12) {
                            C8818a c8818a = c13224i.f48490d;
                            C10882u c10882u = (C10882u) request.f42935c;
                            C10852a0 c10852a0 = c13224i.f48487a;
                            if (c10882u.f43340j) {
                                SSLSocketFactory sSLSocketFactory2 = c10852a0.f43197V1;
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("CLEARTEXT-only client");
                                }
                                C5541c c5541c2 = c10852a0.f43210k2;
                                c10863g = c10852a0.f43211l2;
                                sSLSocketFactory = sSLSocketFactory2;
                                c5541c = c5541c2;
                            } else {
                                sSLSocketFactory = null;
                                c5541c = null;
                                c10863g = null;
                            }
                            c13224i.f48480L = new C13220e(c8818a, new C10851a(c10882u.f43334d, c10882u.f43335e, c10852a0.f43196Q, c10852a0.f43200Z, sSLSocketFactory, c5541c, c10863g, c10852a0.f43199Y, c10852a0.f43209j2, c10852a0.f43208i2, c10852a0.f43198X), c13224i, c13224i.f48491e);
                        }
                        try {
                            if (c13224i.f48493h2) {
                                throw new IOException("Canceled");
                            }
                            try {
                                responseM2497b = c0952g.m2497b(request);
                            } catch (IOException e2) {
                                if (!m2485c(e2, c13224i, request, !(e2 instanceof C3585a))) {
                                    Iterator it = listM15745g0.iterator();
                                    while (it.hasNext()) {
                                        AbstractC11229oe.m20518a(e2, (Exception) it.next());
                                    }
                                    throw e2;
                                }
                                listM15745g0 = AbstractC7332o.m15745g0(listM15745g0, e2);
                                c13224i.m22687g(true);
                                z12 = false;
                            } catch (C13227l e11) {
                                if (!m2485c(e11.f48515b, c13224i, request, false)) {
                                    IOException iOException = e11.f48514a;
                                    AbstractC6405j.m14278f(iOException, "<this>");
                                    Iterator it2 = listM15745g0.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC11229oe.m20518a(iOException, (Exception) it2.next());
                                    }
                                    throw iOException;
                                }
                                listM15745g0 = AbstractC7332o.m15745g0(listM15745g0, e11.f48514a);
                                c13224i.m22687g(true);
                                z12 = false;
                            }
                        } catch (Throwable th3) {
                            c13224i.m22687g(true);
                            throw th3;
                        }
                        break;
                    }
                    if (response != null) {
                        C10862f0 c10862f0M16617e2 = responseM2497b.m16617e();
                        C10862f0 c10862f0M16617e3 = response.m16617e();
                        c10862f0M16617e3.f43246g = null;
                        Response responseM20246a = c10862f0M16617e3.m20246a();
                        if (responseM20246a.f32781s != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        c10862f0M16617e2.f43249j = responseM20246a;
                        responseM2497b = c10862f0M16617e2.m20246a();
                    }
                    response = responseM2497b;
                    C13219d c13219d = c13224i.f48484X;
                    request = m2484b(response, c13219d);
                    if (request == null) {
                        if (c13219d != null && c13219d.f48461e) {
                            if (c13224i.f48482Q) {
                                throw new IllegalStateException("Check failed.");
                            }
                            c13224i.f48482Q = true;
                            c13224i.f48492f.m13502i();
                        }
                        z9 = false;
                    } else {
                        z9 = false;
                        AbstractC10860e0 abstractC10860e1 = (AbstractC10860e0) request.f42937e;
                        if (abstractC10860e1 == null || !(abstractC10860e1 instanceof AbstractC4036a)) {
                            AbstractC10866h0 abstractC10866h1 = response.f32781s;
                            if (abstractC10866h1 != null) {
                                AbstractC11571b.m20824d(abstractC10866h1);
                            }
                            i11++;
                            if (i11 > 20) {
                                throw new ProtocolException("Too many follow-up requests: " + i11);
                            }
                            c13224i.m22687g(true);
                        }
                    }
                    c13224i.m22687g(z9);
                    return response;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x013b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x016a  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    /* JADX INFO: renamed from: b */
    public C10762a m2484b(Response response, C13219d c13219d) throws ProtocolException {
        C10852a0 c10852a0;
        String strM16615a;
        C10762a c10762a;
        C10881t c10881tM20275f;
        C10882u c10882uM20266a;
        C0179d c0179dM20097L;
        boolean z9;
        AbstractC10860e0 abstractC10860e0;
        Response response2;
        C13226k c13226k;
        C10868i0 c10868i0 = (c13219d == null || (c13226k = c13219d.f48463g) == null) ? null : c13226k.f48498b;
        int i11 = response.f32778d;
        C10762a c10762a2 = response.f32775a;
        String str = (String) c10762a2.f42934b;
        if (i11 == 307 || i11 == 308) {
            c10852a0 = (C10852a0) this.f4005b;
            if (c10852a0.f43193H) {
                strM16615a = Response.m16615a("Location", response);
                c10762a = response.f32775a;
                if (strM16615a != null) {
                    C10882u c10882u = (C10882u) c10762a.f42935c;
                    c10882u.getClass();
                    c10881tM20275f = c10882u.m20275f(strM16615a);
                    if (c10881tM20275f != null) {
                        c10882uM20266a = c10881tM20275f.m20266a();
                    } else {
                        c10882uM20266a = null;
                    }
                    if (c10882uM20266a != null && (AbstractC6405j.m14274b(c10882uM20266a.f43331a, ((C10882u) c10762a.f42935c).f43331a) || c10852a0.f43194L)) {
                        c0179dM20097L = c10762a.m20097L();
                        if (AbstractC9779t.m19014a(str)) {
                            int i12 = response.f32778d;
                            z9 = !str.equals("PROPFIND") || i12 == 308 || i12 == 307;
                            if (!str.equals("PROPFIND") || i12 == 308 || i12 == 307) {
                                c0179dM20097L.m413D(str, z9 ? (AbstractC10860e0) c10762a.f42937e : null);
                            } else {
                                c0179dM20097L.m413D("GET", null);
                            }
                            if (!z9) {
                                ((C1080c) c0179dM20097L.f525d).m2692f("Transfer-Encoding");
                                ((C1080c) c0179dM20097L.f525d).m2692f("Content-Length");
                                ((C1080c) c0179dM20097L.f525d).m2692f("Content-Type");
                            }
                        }
                        if (!AbstractC11571b.m20821a((C10882u) c10762a.f42935c, c10882uM20266a)) {
                            ((C1080c) c0179dM20097L.f525d).m2692f("Authorization");
                        }
                        c0179dM20097L.f523b = c10882uM20266a;
                        return c0179dM20097L.m434g();
                    }
                }
            }
        } else {
            if (i11 == 401) {
                ((C10852a0) this.f4005b).f43218s.getClass();
                return null;
            }
            if (i11 == 421) {
                AbstractC10860e0 abstractC10860e1 = (AbstractC10860e0) c10762a2.f42937e;
                if ((abstractC10860e1 == null || !(abstractC10860e1 instanceof AbstractC4036a)) && c13219d != null && !AbstractC6405j.m14274b(c13219d.f48459c.f48465b.f43188h.f43334d, c13219d.f48463g.f48498b.f43281a.f43188h.f43334d)) {
                    C13226k c13226k2 = c13219d.f48463g;
                    synchronized (c13226k2) {
                        c13226k2.f48507k = true;
                    }
                    return response.f32775a;
                }
            } else if (i11 == 503) {
                Response response3 = response.f32771M;
                if ((response3 == null || response3.f32778d != 503) && m2482d(response, EnumC1814f0.EDITION_MAX_VALUE) == 0) {
                    return response.f32775a;
                }
            } else {
                if (i11 == 407) {
                    AbstractC6405j.m14275c(c10868i0);
                    if (c10868i0.f43282b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    ((C10852a0) this.f4005b).f43199Y.getClass();
                    return null;
                }
                if (i11 != 408) {
                    switch (i11) {
                        case 300:
                        case ResultCode.RESULT_TERMS_NOT_ACCEPTED /* 301 */:
                        case 302:
                        case 303:
                            c10852a0 = (C10852a0) this.f4005b;
                            if (c10852a0.f43193H) {
                                strM16615a = Response.m16615a("Location", response);
                                c10762a = response.f32775a;
                                if (strM16615a != null) {
                                    C10882u c10882u2 = (C10882u) c10762a.f42935c;
                                    c10882u2.getClass();
                                    c10881tM20275f = c10882u2.m20275f(strM16615a);
                                    if (c10881tM20275f != null) {
                                        c10882uM20266a = c10881tM20275f.m20266a();
                                    } else {
                                        c10882uM20266a = null;
                                    }
                                    if (c10882uM20266a != null) {
                                        c0179dM20097L = c10762a.m20097L();
                                        if (AbstractC9779t.m19014a(str)) {
                                            int i13 = response.f32778d;
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                c0179dM20097L.m413D(str, z9 ? (AbstractC10860e0) c10762a.f42937e : null);
                                            } else {
                                                c0179dM20097L.m413D(str, z9 ? (AbstractC10860e0) c10762a.f42937e : null);
                                            }
                                            if (!z9) {
                                                ((C1080c) c0179dM20097L.f525d).m2692f("Transfer-Encoding");
                                                ((C1080c) c0179dM20097L.f525d).m2692f("Content-Length");
                                                ((C1080c) c0179dM20097L.f525d).m2692f("Content-Type");
                                            }
                                        }
                                        if (!AbstractC11571b.m20821a((C10882u) c10762a.f42935c, c10882uM20266a)) {
                                            ((C1080c) c0179dM20097L.f525d).m2692f("Authorization");
                                        }
                                        c0179dM20097L.f523b = c10882uM20266a;
                                        return c0179dM20097L.m434g();
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (((C10852a0) this.f4005b).f43206f && (((abstractC10860e0 = (AbstractC10860e0) c10762a2.f42937e) == null || !(abstractC10860e0 instanceof AbstractC4036a)) && (((response2 = response.f32771M) == null || response2.f32778d != 408) && m2482d(response, 0) <= 0))) {
                    return response.f32775a;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0053  */
    /* JADX WARN: Code duplicated, block: B:40:0x0058  */
    /* JADX WARN: Code duplicated, block: B:42:0x005b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0070 A[ADDED_TO_REGION, DONT_GENERATE, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:55:0x0072 A[Catch: all -> 0x0088, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:51:0x006c, B:55:0x0072, B:59:0x0084), top: B:80:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x008d  */
    /* JADX WARN: Code duplicated, block: B:67:0x008f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0091  */
    /* JADX WARN: Code duplicated, block: B:70:0x0095  */
    /* JADX WARN: Code duplicated, block: B:73:0x009c  */
    /* JADX WARN: Code duplicated, block: B:79:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public boolean m2485c(IOException iOException, C13224i c13224i, C10762a c10762a, boolean z9) {
        C13220e c13220e;
        int i11;
        boolean zM20268c;
        C10868i0 c10868i0;
        C0099k c0099k;
        C10881t c10881t;
        C13226k c13226k;
        AbstractC10860e0 abstractC10860e0;
        if (!((C10852a0) this.f4005b).f43206f || ((z9 && (((abstractC10860e0 = (AbstractC10860e0) c10762a.f42937e) != null && (abstractC10860e0 instanceof AbstractC4036a)) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            c13220e = c13224i.f48480L;
            AbstractC6405j.m14275c(c13220e);
            i11 = c13220e.f48470g;
            if (i11 != 0) {
                if (c13220e.f48473j != null) {
                    zM20268c = true;
                } else {
                    c10868i0 = null;
                    if (i11 <= 1) {
                        synchronized (c13226k) {
                            if (c13226k.f48508l != 0) {
                                c10868i0 = c13226k.f48498b;
                            }
                        }
                    }
                    if (c10868i0 != null) {
                        c13220e.f48473j = c10868i0;
                    } else {
                        c0099k = c13220e.f48468e;
                        zM20268c = c0099k != null ? c10881t.m20268c() : c10881t.m20268c();
                    }
                    zM20268c = true;
                }
            } else if (c13220e.f48473j != null) {
                zM20268c = true;
            } else {
                c10868i0 = null;
                if (i11 <= 1) {
                    synchronized (c13226k) {
                        if (c13226k.f48508l != 0) {
                            c10868i0 = c13226k.f48498b;
                        }
                    }
                }
                if (c10868i0 != null) {
                    c13220e.f48473j = c10868i0;
                } else {
                    c0099k = c13220e.f48468e;
                    if (c0099k != null) {
                    }
                }
                zM20268c = true;
            }
            if (!zM20268c) {
                return true;
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z9) {
            c13220e = c13224i.f48480L;
            AbstractC6405j.m14275c(c13220e);
            i11 = c13220e.f48470g;
            if (i11 != 0 && c13220e.f48471h == 0 && c13220e.f48472i == 0) {
                zM20268c = false;
            } else if (c13220e.f48473j != null) {
                zM20268c = true;
            } else {
                c10868i0 = null;
                if (i11 <= 1 && c13220e.f48471h <= 1 && c13220e.f48472i <= 0 && (c13226k = c13220e.f48466c.f48481M) != null) {
                    synchronized (c13226k) {
                        if (c13226k.f48508l != 0 && AbstractC11571b.m20821a(c13226k.f48498b.f43281a.f43188h, c13220e.f48465b.f43188h)) {
                            c10868i0 = c13226k.f48498b;
                        }
                    }
                }
                if (c10868i0 != null) {
                    c13220e.f48473j = c10868i0;
                } else {
                    c0099k = c13220e.f48468e;
                    if ((c0099k != null || !c0099k.m326w()) && (c10881t = c13220e.f48469f) != null) {
                    }
                }
                zM20268c = true;
            }
            if (!zM20268c) {
                return true;
            }
        }
        return false;
    }

    public C0946a(C10852a0 c10852a0) {
        this.f4005b = c10852a0;
    }
}
