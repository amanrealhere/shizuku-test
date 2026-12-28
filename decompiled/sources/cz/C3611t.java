package cz;

import ac.C0222h;
import az.AbstractC0951f;
import az.C0952g;
import az.InterfaceC0950e;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import okhttp3.Response;
import p031b8.C1080c;
import p227iz.C5909j;
import p227iz.InterfaceC5922w;
import p227iz.InterfaceC5924y;
import p474u9.AbstractC10176l;
import p504vm.C10762a;
import p513vy.AbstractC10860e0;
import p513vy.C10852a0;
import p513vy.C10862f0;
import p513vy.C10880s;
import p513vy.C10882u;
import p513vy.EnumC10856c0;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p624zy.C13226k;

/* JADX INFO: renamed from: cz.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C3611t implements InterfaceC0950e {

    /* JADX INFO: renamed from: g */
    public static final List f19528g = AbstractC11571b.m20832l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h */
    public static final List f19529h = AbstractC11571b.m20832l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a */
    public final C13226k f19530a;

    /* JADX INFO: renamed from: b */
    public final C0952g f19531b;

    /* JADX INFO: renamed from: c */
    public final C3610s f19532c;

    /* JADX INFO: renamed from: d */
    public volatile C3586a0 f19533d;

    /* JADX INFO: renamed from: e */
    public final EnumC10856c0 f19534e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f19535f;

    public C3611t(C10852a0 c10852a0, C13226k c13226k, C0952g c0952g, C3610s http2Connection) {
        AbstractC6405j.m14278f(http2Connection, "http2Connection");
        this.f19530a = c13226k;
        this.f19531b = c0952g;
        this.f19532c = http2Connection;
        List list = c10852a0.f43209j2;
        EnumC10856c0 enumC10856c0 = EnumC10856c0.H2_PRIOR_KNOWLEDGE;
        this.f19534e = list.contains(enumC10856c0) ? enumC10856c0 : EnumC10856c0.HTTP_2;
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: a */
    public final void mo2486a() {
        C3586a0 c3586a0 = this.f19533d;
        AbstractC6405j.m14275c(c3586a0);
        c3586a0.m10808f().close();
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: b */
    public final InterfaceC5924y mo2487b(Response response) {
        C3586a0 c3586a0 = this.f19533d;
        AbstractC6405j.m14275c(c3586a0);
        return c3586a0.f19425i;
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: c */
    public final void mo2488c(C10762a request) throws IOException {
        int i11;
        C3586a0 c3586a0;
        boolean z9;
        AbstractC6405j.m14278f(request, "request");
        if (this.f19533d != null) {
            return;
        }
        boolean z11 = ((AbstractC10860e0) request.f42937e) != null;
        C10880s c10880s = (C10880s) request.f42936d;
        ArrayList arrayList = new ArrayList(c10880s.size() + 4);
        arrayList.add(new C3591d(C3591d.f19442f, (String) request.f42934b));
        C5909j c5909j = C3591d.f19443g;
        C10882u url = (C10882u) request.f42935c;
        AbstractC6405j.m14278f(url, "url");
        String strM20271b = url.m20271b();
        String strM20273d = url.m20273d();
        if (strM20273d != null) {
            strM20271b = strM20271b + '?' + strM20273d;
        }
        arrayList.add(new C3591d(c5909j, strM20271b));
        String strM20260e = ((C10880s) request.f42936d).m20260e("Host");
        if (strM20260e != null) {
            arrayList.add(new C3591d(C3591d.f19445i, strM20260e));
        }
        arrayList.add(new C3591d(C3591d.f19444h, url.f43331a));
        int size = c10880s.size();
        for (int i12 = 0; i12 < size; i12++) {
            String strM20261f = c10880s.m20261f(i12);
            Locale US = Locale.US;
            AbstractC6405j.m14277e(US, "US");
            String lowerCase = strM20261f.toLowerCase(US);
            AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!f19528g.contains(lowerCase) || (lowerCase.equals("te") && AbstractC6405j.m14274b(c10880s.m20264k(i12), "trailers"))) {
                arrayList.add(new C3591d(lowerCase, c10880s.m20264k(i12)));
            }
        }
        C3610s c3610s = this.f19532c;
        c3610s.getClass();
        boolean z12 = !z11;
        synchronized (c3610s.f19524o2) {
            synchronized (c3610s) {
                try {
                    if (c3610s.f19515e > 1073741823) {
                        c3610s.m10846j(EnumC3589c.REFUSED_STREAM);
                    }
                    if (c3610s.f19516f) {
                        throw new C3585a();
                    }
                    i11 = c3610s.f19515e;
                    c3610s.f19515e = i11 + 2;
                    c3586a0 = new C3586a0(i11, c3610s, z12, false, null);
                    z9 = !z11 || c3610s.f19521l2 >= c3610s.f19522m2 || c3586a0.f19421e >= c3586a0.f19422f;
                    if (c3586a0.m10810h()) {
                        c3610s.f19512b.put(Integer.valueOf(i11), c3586a0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c3610s.f19524o2.m10817j(z12, i11, arrayList);
        }
        if (z9) {
            c3610s.f19524o2.flush();
        }
        this.f19533d = c3586a0;
        if (this.f19535f) {
            C3586a0 c3586a1 = this.f19533d;
            AbstractC6405j.m14275c(c3586a1);
            c3586a1.m10807e(EnumC3589c.CANCEL);
            throw new IOException("Canceled");
        }
        C3586a0 c3586a2 = this.f19533d;
        AbstractC6405j.m14275c(c3586a2);
        C3617z c3617z = c3586a2.f19427k;
        long j11 = this.f19531b.f4015g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c3617z.mo13490g(j11, timeUnit);
        C3586a0 c3586a3 = this.f19533d;
        AbstractC6405j.m14275c(c3586a3);
        c3586a3.f19428l.mo13490g(this.f19531b.f4016h, timeUnit);
    }

    @Override // az.InterfaceC0950e
    public final void cancel() {
        this.f19535f = true;
        C3586a0 c3586a0 = this.f19533d;
        if (c3586a0 != null) {
            c3586a0.m10807e(EnumC3589c.CANCEL);
        }
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: d */
    public final C10862f0 mo2489d(boolean z9) throws IOException {
        C10880s c10880s;
        C3586a0 c3586a0 = this.f19533d;
        if (c3586a0 == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (c3586a0) {
            c3586a0.f19427k.m13501h();
            while (c3586a0.f19423g.isEmpty() && c3586a0.f19429m == null) {
                try {
                    try {
                        c3586a0.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th2) {
                    c3586a0.f19427k.m10859k();
                    throw th2;
                }
            }
            c3586a0.f19427k.m10859k();
            if (c3586a0.f19423g.isEmpty()) {
                IOException iOException = c3586a0.f19430n;
                if (iOException != null) {
                    throw iOException;
                }
                EnumC3589c enumC3589c = c3586a0.f19429m;
                AbstractC6405j.m14275c(enumC3589c);
                throw new C3598g0(enumC3589c);
            }
            Object objRemoveFirst = c3586a0.f19423g.removeFirst();
            AbstractC6405j.m14277e(objRemoveFirst, "headersQueue.removeFirst()");
            c10880s = (C10880s) objRemoveFirst;
        }
        EnumC10856c0 protocol = this.f19534e;
        AbstractC6405j.m14278f(protocol, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = c10880s.size();
        C0222h c0222hM19432a = null;
        for (int i11 = 0; i11 < size; i11++) {
            String name = c10880s.m20261f(i11);
            String value = c10880s.m20264k(i11);
            if (AbstractC6405j.m14274b(name, ":status")) {
                c0222hM19432a = AbstractC10176l.m19432a("HTTP/1.1 " + value);
            } else if (!f19529h.contains(name)) {
                AbstractC6405j.m14278f(name, "name");
                AbstractC6405j.m14278f(value, "value");
                arrayList.add(name);
                arrayList.add(AbstractC12165o.m21669X(value).toString());
            }
        }
        if (c0222hM19432a == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C10862f0 c10862f0 = new C10862f0();
        c10862f0.f43241b = protocol;
        c10862f0.f43242c = c0222hM19432a.f676b;
        c10862f0.f43243d = (String) c0222hM19432a.f678d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        C1080c c1080c = new C1080c(2);
        AbstractC7337t.m15789s(c1080c.f4837a, strArr);
        c10862f0.f43245f = c1080c;
        if (z9 && c10862f0.f43242c == 100) {
            return null;
        }
        return c10862f0;
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: e */
    public final C13226k mo2490e() {
        return this.f19530a;
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: f */
    public final InterfaceC5922w mo2491f(C10762a request, long j11) {
        AbstractC6405j.m14278f(request, "request");
        C3586a0 c3586a0 = this.f19533d;
        AbstractC6405j.m14275c(c3586a0);
        return c3586a0.m10808f();
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: g */
    public final void mo2492g() {
        this.f19532c.flush();
    }

    @Override // az.InterfaceC0950e
    /* JADX INFO: renamed from: h */
    public final long mo2493h(Response response) {
        if (AbstractC0951f.m2494a(response)) {
            return AbstractC11571b.m20831k(response);
        }
        return 0L;
    }
}
