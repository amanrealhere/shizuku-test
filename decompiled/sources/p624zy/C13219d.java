package p624zy;

import az.C0953h;
import az.InterfaceC0950e;
import cz.C3585a;
import cz.C3598g0;
import cz.EnumC3589c;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Response;
import p227iz.C5918s;
import p504vm.C10762a;
import p513vy.AbstractC10860e0;
import p513vy.AbstractC10876o;
import p513vy.C10862f0;

/* JADX INFO: renamed from: zy.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C13219d {

    /* JADX INFO: renamed from: a */
    public final C13224i f48457a;

    /* JADX INFO: renamed from: b */
    public final AbstractC10876o f48458b;

    /* JADX INFO: renamed from: c */
    public final C13220e f48459c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0950e f48460d;

    /* JADX INFO: renamed from: e */
    public boolean f48461e;

    /* JADX INFO: renamed from: f */
    public boolean f48462f;

    /* JADX INFO: renamed from: g */
    public final C13226k f48463g;

    public C13219d(C13224i c13224i, AbstractC10876o eventListener, C13220e finder, InterfaceC0950e interfaceC0950e) {
        AbstractC6405j.m14278f(eventListener, "eventListener");
        AbstractC6405j.m14278f(finder, "finder");
        this.f48457a = c13224i;
        this.f48458b = eventListener;
        this.f48459c = finder;
        this.f48460d = interfaceC0950e;
        this.f48463g = interfaceC0950e.mo2490e();
    }

    /* JADX INFO: renamed from: a */
    public final IOException m22673a(boolean z9, boolean z11, IOException iOException) {
        if (iOException != null) {
            m22677e(iOException);
        }
        AbstractC10876o abstractC10876o = this.f48458b;
        if (z11) {
            if (iOException != null) {
                abstractC10876o.getClass();
            } else {
                abstractC10876o.getClass();
            }
        }
        if (z9) {
            if (iOException != null) {
                abstractC10876o.getClass();
            } else {
                abstractC10876o.getClass();
            }
        }
        return this.f48457a.m22689k(this, z11, z9, iOException);
    }

    /* JADX INFO: renamed from: b */
    public final C13217b m22674b(C10762a request, boolean z9) {
        AbstractC6405j.m14278f(request, "request");
        this.f48461e = z9;
        AbstractC10860e0 abstractC10860e0 = (AbstractC10860e0) request.f42937e;
        AbstractC6405j.m14275c(abstractC10860e0);
        long jMo18140a = abstractC10860e0.mo18140a();
        this.f48458b.getClass();
        return new C13217b(this, this.f48460d.mo2491f(request, jMo18140a), jMo18140a);
    }

    /* JADX INFO: renamed from: c */
    public final C0953h m22675c(Response response) throws IOException {
        InterfaceC0950e interfaceC0950e = this.f48460d;
        try {
            String strM16615a = Response.m16615a("Content-Type", response);
            long jMo2493h = interfaceC0950e.mo2493h(response);
            return new C0953h(strM16615a, jMo2493h, new C5918s(new C13218c(this, interfaceC0950e.mo2487b(response), jMo2493h)), 0);
        } catch (IOException e2) {
            this.f48458b.getClass();
            m22677e(e2);
            throw e2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final C10862f0 m22676d(boolean z9) throws IOException {
        try {
            C10862f0 c10862f0Mo2489d = this.f48460d.mo2489d(z9);
            if (c10862f0Mo2489d == null) {
                return c10862f0Mo2489d;
            }
            c10862f0Mo2489d.f43252m = this;
            return c10862f0Mo2489d;
        } catch (IOException e2) {
            this.f48458b.getClass();
            m22677e(e2);
            throw e2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m22677e(IOException iOException) {
        this.f48462f = true;
        this.f48459c.m22680c(iOException);
        C13226k c13226kMo2490e = this.f48460d.mo2490e();
        C13224i c13224i = this.f48457a;
        synchronized (c13226kMo2490e) {
            try {
                if (!(iOException instanceof C3598g0)) {
                    if (!(c13226kMo2490e.f48503g != null) || (iOException instanceof C3585a)) {
                        c13226kMo2490e.f48506j = true;
                        if (c13226kMo2490e.f48509m == 0) {
                            C13226k.m22692d(c13224i.f48487a, c13226kMo2490e.f48498b, iOException);
                            c13226kMo2490e.f48508l++;
                        }
                    }
                } else if (((C3598g0) iOException).f19472a == EnumC3589c.REFUSED_STREAM) {
                    int i11 = c13226kMo2490e.f48510n + 1;
                    c13226kMo2490e.f48510n = i11;
                    if (i11 > 1) {
                        c13226kMo2490e.f48506j = true;
                        c13226kMo2490e.f48508l++;
                    }
                } else if (((C3598g0) iOException).f19472a != EnumC3589c.CANCEL || !c13224i.f48493h2) {
                    c13226kMo2490e.f48506j = true;
                    c13226kMo2490e.f48508l++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
