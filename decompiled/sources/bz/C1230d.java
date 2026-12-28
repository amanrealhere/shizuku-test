package bz;

import az.AbstractC0951f;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p227iz.InterfaceC5908i;
import p513vy.C10852a0;
import p513vy.C10853b;
import p513vy.C10880s;
import p513vy.C10882u;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p624zy.C13226k;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: bz.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C1230d extends AbstractC1228b {

    /* JADX INFO: renamed from: d */
    public final C10882u f5151d;

    /* JADX INFO: renamed from: e */
    public long f5152e;

    /* JADX INFO: renamed from: f */
    public boolean f5153f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1234h f5154s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230d(C1234h c1234h, C10882u url) {
        super(c1234h);
        AbstractC6405j.m14278f(url, "url");
        this.f5154s = c1234h;
        this.f5151d = url;
        this.f5152e = -1L;
        this.f5153f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        if (r11.f5153f == false) goto L27;
     */
    @Override // bz.AbstractC1228b, p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        C1234h c1234h = this.f5154s;
        InterfaceC5908i interfaceC5908i = (InterfaceC5908i) c1234h.f5165e;
        AbstractC6405j.m14278f(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        if (this.f5146b) {
            throw new IllegalStateException("closed");
        }
        if (this.f5153f) {
            long j12 = this.f5152e;
            if (j12 == 0 || j12 == -1) {
                if (j12 != -1) {
                    interfaceC5908i.mo13511K();
                }
                try {
                    this.f5152e = interfaceC5908i.mo13527c0();
                    String string = AbstractC12165o.m21669X(interfaceC5908i.mo13511K()).toString();
                    if (this.f5152e < 0 || (string.length() > 0 && !AbstractC12172v.m21694o(string, ";", false))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f5152e + string + '\"');
                    }
                    if (this.f5152e == 0) {
                        this.f5153f = false;
                        c1234h.f5168h = ((C1227a) c1234h.f5167g).m2957f();
                        C10852a0 c10852a0 = (C10852a0) c1234h.f5163c;
                        AbstractC6405j.m14275c(c10852a0);
                        C10853b c10853b = c10852a0.f43195M;
                        C10880s c10880s = (C10880s) c1234h.f5168h;
                        AbstractC6405j.m14275c(c10880s);
                        AbstractC0951f.m2495b(c10853b, this.f5151d, c10880s);
                        m2963a();
                    }
                } catch (NumberFormatException e2) {
                    throw new ProtocolException(e2.getMessage());
                }
            }
            long jMo2962O = super.mo2962O(sink, Math.min(j11, this.f5152e));
            if (jMo2962O != -1) {
                this.f5152e -= jMo2962O;
                return jMo2962O;
            }
            ((C13226k) c1234h.f5164d).m22700k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m2963a();
            throw protocolException;
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zM20841u;
        if (this.f5146b) {
            return;
        }
        if (this.f5153f) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = AbstractC11571b.f44690a;
            AbstractC6405j.m14278f(timeUnit, "timeUnit");
            try {
                zM20841u = AbstractC11571b.m20841u(this, 100);
            } catch (IOException unused) {
                zM20841u = false;
            }
            if (!zM20841u) {
                ((C13226k) this.f5154s.f5164d).m22700k();
                m2963a();
            }
        }
        this.f5146b = true;
    }
}
