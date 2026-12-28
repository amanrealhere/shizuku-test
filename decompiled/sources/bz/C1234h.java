package bz;

import ac.C0222h;
import az.AbstractC0951f;
import az.InterfaceC0950e;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Response;
import p227iz.C5917r;
import p227iz.C5918s;
import p227iz.InterfaceC5907h;
import p227iz.InterfaceC5908i;
import p227iz.InterfaceC5922w;
import p227iz.InterfaceC5924y;
import p244jq.C6181a;
import p359ow.EnumC8053b;
import p474u9.AbstractC10176l;
import p504vm.C10762a;
import p513vy.AbstractC10860e0;
import p513vy.C10852a0;
import p513vy.C10862f0;
import p513vy.C10880s;
import p513vy.C10882u;
import p513vy.EnumC10856c0;
import p535wy.AbstractC11571b;
import p624zy.C13226k;
import rw.C9243e;

/* JADX INFO: renamed from: bz.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C1234h implements InterfaceC0950e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5161a = 2;

    /* JADX INFO: renamed from: b */
    public int f5162b;

    /* JADX INFO: renamed from: c */
    public final Object f5163c;

    /* JADX INFO: renamed from: d */
    public final Object f5164d;

    /* JADX INFO: renamed from: e */
    public final Object f5165e;

    /* JADX INFO: renamed from: f */
    public final Object f5166f;

    /* JADX INFO: renamed from: g */
    public final Object f5167g;

    /* JADX INFO: renamed from: h */
    public Object f5168h;

    public C1234h(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger, BigInteger bigInteger2, int i11) {
        m2967i(bigIntegerArr, "v1");
        m2967i(bigIntegerArr2, "v2");
        this.f5163c = bigIntegerArr[0];
        this.f5164d = bigIntegerArr[1];
        this.f5165e = bigIntegerArr2[0];
        this.f5166f = bigIntegerArr2[1];
        this.f5167g = bigInteger;
        this.f5168h = bigInteger2;
        this.f5162b = i11;
    }

    /* JADX INFO: renamed from: i */
    public static void m2967i(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("'", str, "' must consist of exactly 2 (non-null) values"));
        }
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: a */
    public void mo2486a() {
        ((InterfaceC5907h) this.f5166f).flush();
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: b */
    public InterfaceC5924y mo2487b(Response response) {
        if (!AbstractC0951f.m2494a(response)) {
            return m2968j(0L);
        }
        if ("chunked".equalsIgnoreCase(Response.m16615a("Transfer-Encoding", response))) {
            C10882u c10882u = (C10882u) response.f32775a.f42935c;
            if (this.f5162b == 4) {
                this.f5162b = 5;
                return new C1230d(this, c10882u);
            }
            throw new IllegalStateException(("state: " + this.f5162b).toString());
        }
        long jM20831k = AbstractC11571b.m20831k(response);
        if (jM20831k != -1) {
            return m2968j(jM20831k);
        }
        if (this.f5162b == 4) {
            this.f5162b = 5;
            ((C13226k) this.f5164d).m22700k();
            return new C1233g(this);
        }
        throw new IllegalStateException(("state: " + this.f5162b).toString());
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: c */
    public void mo2488c(C10762a request) {
        AbstractC6405j.m14278f(request, "request");
        Proxy.Type type = ((C13226k) this.f5164d).f48498b.f43282b.type();
        AbstractC6405j.m14277e(type, "connection.route().proxy.type()");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((String) request.f42934b);
        sb2.append(' ');
        C10882u c10882u = (C10882u) request.f42935c;
        if (c10882u.f43340j || type != Proxy.Type.HTTP) {
            String strM20271b = c10882u.m20271b();
            String strM20273d = c10882u.m20273d();
            if (strM20273d != null) {
                strM20271b = strM20271b + '?' + strM20273d;
            }
            sb2.append(strM20271b);
        } else {
            sb2.append(c10882u);
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        m2969k((C10880s) request.f42936d, string);
    }

    @Override // az.InterfaceC0950e
    public void cancel() {
        Socket socket = ((C13226k) this.f5164d).f48499c;
        if (socket != null) {
            AbstractC11571b.m20825e(socket);
        }
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: d */
    public C10862f0 mo2489d(boolean z9) {
        C1227a c1227a = (C1227a) this.f5167g;
        int i11 = this.f5162b;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            throw new IllegalStateException(("state: " + this.f5162b).toString());
        }
        try {
            String strMo13541v = ((InterfaceC5908i) c1227a.f5144c).mo13541v(c1227a.f5143b);
            c1227a.f5143b -= (long) strMo13541v.length();
            C0222h c0222hM19432a = AbstractC10176l.m19432a(strMo13541v);
            int i12 = c0222hM19432a.f676b;
            C10862f0 c10862f0 = new C10862f0();
            EnumC10856c0 protocol = (EnumC10856c0) c0222hM19432a.f677c;
            AbstractC6405j.m14278f(protocol, "protocol");
            c10862f0.f43241b = protocol;
            c10862f0.f43242c = i12;
            c10862f0.f43243d = (String) c0222hM19432a.f678d;
            c10862f0.f43245f = c1227a.m2957f().m20263j();
            if (z9 && i12 == 100) {
                return null;
            }
            if (i12 == 100) {
                this.f5162b = 3;
                return c10862f0;
            }
            if (102 > i12 || i12 >= 200) {
                this.f5162b = 4;
                return c10862f0;
            }
            this.f5162b = 3;
            return c10862f0;
        } catch (EOFException e2) {
            throw new IOException("unexpected end of stream on ".concat(((C13226k) this.f5164d).f48498b.f43281a.f43188h.m20276g()), e2);
        }
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: e */
    public C13226k mo2490e() {
        return (C13226k) this.f5164d;
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: f */
    public InterfaceC5922w mo2491f(C10762a request, long j11) throws ProtocolException {
        AbstractC6405j.m14278f(request, "request");
        AbstractC10860e0 abstractC10860e0 = (AbstractC10860e0) request.f42937e;
        if (abstractC10860e0 != null && (abstractC10860e0 instanceof C6181a)) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(((C10880s) request.f42936d).m20260e("Transfer-Encoding"))) {
            if (this.f5162b == 1) {
                this.f5162b = 2;
                return new C1229c(this);
            }
            throw new IllegalStateException(("state: " + this.f5162b).toString());
        }
        if (j11 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f5162b == 1) {
            this.f5162b = 2;
            return new C1232f(this);
        }
        throw new IllegalStateException(("state: " + this.f5162b).toString());
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: g */
    public void mo2492g() {
        ((InterfaceC5907h) this.f5166f).flush();
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: h */
    public long mo2493h(Response response) {
        if (!AbstractC0951f.m2494a(response)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(Response.m16615a("Transfer-Encoding", response))) {
            return -1L;
        }
        return AbstractC11571b.m20831k(response);
    }

    /* JADX INFO: renamed from: j */
    public C1231e m2968j(long j11) {
        if (this.f5162b == 4) {
            this.f5162b = 5;
            return new C1231e(this, j11);
        }
        throw new IllegalStateException(("state: " + this.f5162b).toString());
    }

    /* JADX INFO: renamed from: k */
    public void m2969k(C10880s c10880s, String requestLine) {
        InterfaceC5907h interfaceC5907h = (InterfaceC5907h) this.f5166f;
        AbstractC6405j.m14278f(requestLine, "requestLine");
        if (this.f5162b != 0) {
            throw new IllegalStateException(("state: " + this.f5162b).toString());
        }
        interfaceC5907h.mo13505C(requestLine).mo13505C("\r\n");
        int size = c10880s.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC5907h.mo13505C(c10880s.m20261f(i11)).mo13505C(": ").mo13505C(c10880s.m20264k(i11)).mo13505C("\r\n");
        }
        interfaceC5907h.mo13505C("\r\n");
        this.f5162b = 1;
    }

    public String toString() {
        switch (this.f5161a) {
            case 2:
                return ((EnumC8053b) this.f5163c) + " version=" + ((C9243e) this.f5164d);
            default:
                return super.toString();
        }
    }

    public C1234h(EnumC8053b kind, C9243e c9243e, String[] strArr, String[] strArr2, String[] strArr3, String str, int i11) {
        AbstractC6405j.m14278f(kind, "kind");
        this.f5163c = kind;
        this.f5164d = c9243e;
        this.f5165e = strArr;
        this.f5166f = strArr2;
        this.f5167g = strArr3;
        this.f5168h = str;
        this.f5162b = i11;
    }

    public C1234h(C10852a0 c10852a0, C13226k c13226k, C5918s source, C5917r sink) {
        AbstractC6405j.m14278f(source, "source");
        AbstractC6405j.m14278f(sink, "sink");
        this.f5163c = c10852a0;
        this.f5164d = c13226k;
        this.f5165e = source;
        this.f5166f = sink;
        this.f5167g = new C1227a(source);
    }
}
