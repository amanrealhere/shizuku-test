package cz;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p227iz.C5917r;
import p227iz.C5918s;
import p504vm.C10762a;
import p535wy.AbstractC11571b;
import p598yy.C12900b;
import p598yy.C12901c;

/* JADX INFO: renamed from: cz.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C3610s implements Closeable {

    /* JADX INFO: renamed from: r2 */
    public static final C3596f0 f19502r2;

    /* JADX INFO: renamed from: H */
    public final C12900b f19503H;

    /* JADX INFO: renamed from: L */
    public final C12900b f19504L;

    /* JADX INFO: renamed from: M */
    public final C12900b f19505M;

    /* JADX INFO: renamed from: Q */
    public final C3594e0 f19506Q;

    /* JADX INFO: renamed from: V1 */
    public long f19507V1;

    /* JADX INFO: renamed from: X */
    public long f19508X;

    /* JADX INFO: renamed from: Y */
    public long f19509Y;

    /* JADX INFO: renamed from: Z */
    public long f19510Z;

    /* JADX INFO: renamed from: a */
    public final AbstractC3601j f19511a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f19512b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final String f19513c;

    /* JADX INFO: renamed from: d */
    public int f19514d;

    /* JADX INFO: renamed from: e */
    public int f19515e;

    /* JADX INFO: renamed from: f */
    public boolean f19516f;

    /* JADX INFO: renamed from: h2 */
    public final C3596f0 f19517h2;

    /* JADX INFO: renamed from: i2 */
    public C3596f0 f19518i2;

    /* JADX INFO: renamed from: j2 */
    public long f19519j2;

    /* JADX INFO: renamed from: k2 */
    public long f19520k2;

    /* JADX INFO: renamed from: l2 */
    public long f19521l2;

    /* JADX INFO: renamed from: m2 */
    public long f19522m2;

    /* JADX INFO: renamed from: n2 */
    public final Socket f19523n2;

    /* JADX INFO: renamed from: o2 */
    public final C3588b0 f19524o2;

    /* JADX INFO: renamed from: p2 */
    public final C3604m f19525p2;

    /* JADX INFO: renamed from: q2 */
    public final LinkedHashSet f19526q2;

    /* JADX INFO: renamed from: s */
    public final C12901c f19527s;

    static {
        C3596f0 c3596f0 = new C3596f0();
        c3596f0.m10836c(7, 65535);
        c3596f0.m10836c(5, 16384);
        f19502r2 = c3596f0;
    }

    public C3610s(C10762a c10762a) {
        this.f19511a = (AbstractC3601j) c10762a.f42939s;
        String str = (String) c10762a.f42934b;
        if (str == null) {
            AbstractC6405j.m14283k("connectionName");
            throw null;
        }
        this.f19513c = str;
        this.f19515e = 3;
        C12901c c12901c = (C12901c) c10762a.f42935c;
        this.f19527s = c12901c;
        this.f19503H = c12901c.m22393e();
        this.f19504L = c12901c.m22393e();
        this.f19505M = c12901c.m22393e();
        this.f19506Q = C3594e0.f19459a;
        C3596f0 c3596f0 = new C3596f0();
        c3596f0.m10836c(7, SpenWritingView.CAPTURE_BACKGROUND);
        this.f19517h2 = c3596f0;
        C3596f0 c3596f1 = f19502r2;
        this.f19518i2 = c3596f1;
        this.f19522m2 = c3596f1.m10834a();
        Socket socket = (Socket) c10762a.f42936d;
        if (socket == null) {
            AbstractC6405j.m14283k("socket");
            throw null;
        }
        this.f19523n2 = socket;
        C5917r c5917r = (C5917r) c10762a.f42938f;
        if (c5917r == null) {
            AbstractC6405j.m14283k("sink");
            throw null;
        }
        this.f19524o2 = new C3588b0(c5917r);
        C5918s c5918s = (C5918s) c10762a.f42937e;
        if (c5918s == null) {
            AbstractC6405j.m14283k(TextConst.KEY_PARAM_SOURCE);
            throw null;
        }
        this.f19525p2 = new C3604m(0, this, new C3614w(c5918s));
        this.f19526q2 = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public final void m10842a(EnumC3589c connectionCode, EnumC3589c streamCode, IOException iOException) {
        int i11;
        Object[] array;
        AbstractC6405j.m14278f(connectionCode, "connectionCode");
        AbstractC6405j.m14278f(streamCode, "streamCode");
        byte[] bArr = AbstractC11571b.f44690a;
        try {
            m10846j(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f19512b.isEmpty()) {
                array = null;
            } else {
                array = this.f19512b.values().toArray(new C3586a0[0]);
                this.f19512b.clear();
            }
        }
        C3586a0[] c3586a0Arr = (C3586a0[]) array;
        if (c3586a0Arr != null) {
            for (C3586a0 c3586a0 : c3586a0Arr) {
                try {
                    c3586a0.m10805c(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f19524o2.close();
        } catch (IOException unused3) {
        }
        try {
            this.f19523n2.close();
        } catch (IOException unused4) {
        }
        this.f19503H.m22388e();
        this.f19504L.m22388e();
        this.f19505M.m22388e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m10842a(EnumC3589c.NO_ERROR, EnumC3589c.CANCEL, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m10843d(IOException iOException) {
        EnumC3589c enumC3589c = EnumC3589c.PROTOCOL_ERROR;
        m10842a(enumC3589c, enumC3589c, iOException);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized C3586a0 m10844e(int i11) {
        return (C3586a0) this.f19512b.get(Integer.valueOf(i11));
    }

    public final void flush() {
        this.f19524o2.flush();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized C3586a0 m10845h(int i11) {
        C3586a0 c3586a0;
        c3586a0 = (C3586a0) this.f19512b.remove(Integer.valueOf(i11));
        notifyAll();
        return c3586a0;
    }

    /* JADX INFO: renamed from: j */
    public final void m10846j(EnumC3589c statusCode) {
        AbstractC6405j.m14278f(statusCode, "statusCode");
        synchronized (this.f19524o2) {
            synchronized (this) {
                if (this.f19516f) {
                    return;
                }
                this.f19516f = true;
                this.f19524o2.m10816h(this.f19514d, statusCode, AbstractC11571b.f44690a);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m10847l(long j11) {
        long j12 = this.f19519j2 + j11;
        this.f19519j2 = j12;
        long j13 = j12 - this.f19520k2;
        if (j13 >= this.f19517h2.m10834a() / 2) {
            m10850t(0, j13);
            this.f19520k2 += j13;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m10848r(int i11, boolean z9, C5906g c5906g, long j11) {
        long j12;
        long j13;
        int iMin;
        long j14;
        if (j11 == 0) {
            this.f19524o2.m10814d(z9, i11, c5906g, 0);
            return;
        }
        while (j11 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j12 = this.f19521l2;
                            j13 = this.f19522m2;
                            if (j12 >= j13) {
                                if (!this.f19512b.containsKey(Integer.valueOf(i11))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                iMin = Math.min((int) Math.min(j11, j13 - j12), this.f19524o2.f19434c);
                j14 = iMin;
                this.f19521l2 += j14;
            }
            j11 -= j14;
            this.f19524o2.m10814d(z9 && j11 == 0, i11, c5906g, iMin);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m10849s(int i11, EnumC3589c errorCode) {
        AbstractC6405j.m14278f(errorCode, "errorCode");
        this.f19503H.m22386c(new C3606o(this.f19513c + '[' + i11 + "] writeSynReset", this, i11, errorCode, 2), 0L);
    }

    /* JADX INFO: renamed from: t */
    public final void m10850t(int i11, long j11) {
        this.f19503H.m22386c(new C3609r(this.f19513c + '[' + i11 + "] windowUpdate", this, i11, j11), 0L);
    }
}
