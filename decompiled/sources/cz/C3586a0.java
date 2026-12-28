package cz;

import java.io.IOException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.AbstractC6405j;
import p513vy.C10880s;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: cz.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3586a0 {

    /* JADX INFO: renamed from: a */
    public final int f19417a;

    /* JADX INFO: renamed from: b */
    public final C3610s f19418b;

    /* JADX INFO: renamed from: c */
    public long f19419c;

    /* JADX INFO: renamed from: d */
    public long f19420d;

    /* JADX INFO: renamed from: e */
    public long f19421e;

    /* JADX INFO: renamed from: f */
    public long f19422f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque f19423g;

    /* JADX INFO: renamed from: h */
    public boolean f19424h;

    /* JADX INFO: renamed from: i */
    public final C3616y f19425i;

    /* JADX INFO: renamed from: j */
    public final C3615x f19426j;

    /* JADX INFO: renamed from: k */
    public final C3617z f19427k;

    /* JADX INFO: renamed from: l */
    public final C3617z f19428l;

    /* JADX INFO: renamed from: m */
    public EnumC3589c f19429m;

    /* JADX INFO: renamed from: n */
    public IOException f19430n;

    public C3586a0(int i11, C3610s connection, boolean z9, boolean z11, C10880s c10880s) {
        AbstractC6405j.m14278f(connection, "connection");
        this.f19417a = i11;
        this.f19418b = connection;
        this.f19422f = connection.f19518i2.m10834a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f19423g = arrayDeque;
        this.f19425i = new C3616y(this, connection.f19517h2.m10834a(), z11);
        this.f19426j = new C3615x(this, z9);
        this.f19427k = new C3617z(this);
        this.f19428l = new C3617z(this);
        if (c10880s == null) {
            if (!m10809g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (m10809g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(c10880s);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    /* JADX INFO: renamed from: a */
    public final void m10803a() {
        boolean z9;
        boolean zM10810h;
        byte[] bArr = AbstractC11571b.f44690a;
        synchronized (this) {
            try {
                C3616y c3616y = this.f19425i;
                if (c3616y.f19551b || !c3616y.f19554e) {
                    z9 = false;
                } else {
                    C3615x c3615x = this.f19426j;
                    if (c3615x.f19546a || c3615x.f19548c) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                zM10810h = m10810h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z9) {
            m10805c(EnumC3589c.CANCEL, null);
        } else {
            if (zM10810h) {
                return;
            }
            this.f19418b.m10845h(this.f19417a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10804b() throws IOException {
        C3615x c3615x = this.f19426j;
        if (c3615x.f19548c) {
            throw new IOException("stream closed");
        }
        if (c3615x.f19546a) {
            throw new IOException("stream finished");
        }
        if (this.f19429m != null) {
            IOException iOException = this.f19430n;
            if (iOException != null) {
                throw iOException;
            }
            EnumC3589c enumC3589c = this.f19429m;
            AbstractC6405j.m14275c(enumC3589c);
            throw new C3598g0(enumC3589c);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10805c(EnumC3589c rstStatusCode, IOException iOException) {
        AbstractC6405j.m14278f(rstStatusCode, "rstStatusCode");
        if (m10806d(rstStatusCode, iOException)) {
            C3610s c3610s = this.f19418b;
            c3610s.getClass();
            c3610s.f19524o2.m10819r(this.f19417a, rstStatusCode);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10806d(EnumC3589c enumC3589c, IOException iOException) {
        byte[] bArr = AbstractC11571b.f44690a;
        synchronized (this) {
            if (this.f19429m != null) {
                return false;
            }
            this.f19429m = enumC3589c;
            this.f19430n = iOException;
            notifyAll();
            if (this.f19425i.f19551b && this.f19426j.f19546a) {
                return false;
            }
            this.f19418b.m10845h(this.f19417a);
            return true;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10807e(EnumC3589c errorCode) {
        AbstractC6405j.m14278f(errorCode, "errorCode");
        if (m10806d(errorCode, null)) {
            this.f19418b.m10849s(this.f19417a, errorCode);
        }
    }

    /* JADX INFO: renamed from: f */
    public final C3615x m10808f() {
        synchronized (this) {
            if (!this.f19424h && !m10809g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f19426j;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10809g() {
        boolean z9 = (this.f19417a & 1) == 1;
        this.f19418b.getClass();
        return true == z9;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m10810h() {
        try {
            if (this.f19429m != null) {
                return false;
            }
            C3616y c3616y = this.f19425i;
            if (c3616y.f19551b || c3616y.f19554e) {
                C3615x c3615x = this.f19426j;
                if ((c3615x.f19546a || c3615x.f19548c) && this.f19424h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m10811i(C10880s headers, boolean z9) {
        boolean zM10810h;
        AbstractC6405j.m14278f(headers, "headers");
        byte[] bArr = AbstractC11571b.f44690a;
        synchronized (this) {
            try {
                if (this.f19424h && z9) {
                    this.f19425i.getClass();
                } else {
                    this.f19424h = true;
                    this.f19423g.add(headers);
                }
                if (z9) {
                    this.f19425i.f19551b = true;
                }
                zM10810h = m10810h();
                notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zM10810h) {
            return;
        }
        this.f19418b.m10845h(this.f19417a);
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m10812j(EnumC3589c errorCode) {
        AbstractC6405j.m14278f(errorCode, "errorCode");
        if (this.f19429m == null) {
            this.f19429m = errorCode;
            notifyAll();
        }
    }
}
