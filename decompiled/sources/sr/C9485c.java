package sr;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.io.IOException;
import java.net.Socket;
import p227iz.C5900a0;
import p227iz.C5902c;
import p227iz.C5906g;
import p227iz.InterfaceC5922w;
import p367p5.RunnableC8139i;
import p430rr.ExecutorC9006e5;
import p509vt.AbstractC10805b;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: sr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9485c implements InterfaceC5922w {

    /* JADX INFO: renamed from: L */
    public C5902c f38944L;

    /* JADX INFO: renamed from: M */
    public Socket f38945M;

    /* JADX INFO: renamed from: Q */
    public boolean f38946Q;

    /* JADX INFO: renamed from: X */
    public int f38947X;

    /* JADX INFO: renamed from: Y */
    public int f38948Y;

    /* JADX INFO: renamed from: c */
    public final ExecutorC9006e5 f38951c;

    /* JADX INFO: renamed from: d */
    public final C9498p f38952d;

    /* JADX INFO: renamed from: e */
    public final int f38953e;

    /* JADX INFO: renamed from: a */
    public final Object f38949a = new Object();

    /* JADX INFO: renamed from: b */
    public final C5906g f38950b = new C5906g();

    /* JADX INFO: renamed from: f */
    public boolean f38954f = false;

    /* JADX INFO: renamed from: s */
    public boolean f38955s = false;

    /* JADX INFO: renamed from: H */
    public boolean f38943H = false;

    public C9485c(ExecutorC9006e5 executorC9006e5, C9498p c9498p) {
        AbstractC12580pf.m22112i(executorC9006e5, "executor");
        this.f38951c = executorC9006e5;
        this.f38952d = c9498p;
        this.f38953e = 10000;
    }

    /* JADX INFO: renamed from: a */
    public final void m18629a(C5902c c5902c, Socket socket) {
        AbstractC12580pf.m22117n("AsyncSink's becomeConnected should only be called once.", this.f38944L == null);
        this.f38944L = c5902c;
        AbstractC12580pf.m22112i(socket, "socket");
        this.f38945M = socket;
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2965c() {
        return C5900a0.f26491d;
    }

    @Override // p227iz.InterfaceC5922w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f38943H) {
            return;
        }
        this.f38943H = true;
        this.f38951c.execute(new RunnableC8139i(13, this));
    }

    @Override // p227iz.InterfaceC5922w, java.io.Flushable
    public final void flush() throws IOException {
        if (this.f38943H) {
            throw new IOException("closed");
        }
        AbstractC10805b.m20142c();
        try {
            synchronized (this.f38949a) {
                if (!this.f38955s) {
                    this.f38955s = true;
                    this.f38951c.execute(new C9482a(this, 1));
                }
            }
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g c5906g, long j11) throws IOException {
        AbstractC12580pf.m22112i(c5906g, TextConst.KEY_PARAM_SOURCE);
        if (this.f38943H) {
            throw new IOException("closed");
        }
        AbstractC10805b.m20142c();
        try {
            synchronized (this.f38949a) {
                try {
                    this.f38950b.mo2966g(c5906g, j11);
                    int i11 = this.f38948Y + this.f38947X;
                    this.f38948Y = i11;
                    boolean z9 = false;
                    this.f38947X = 0;
                    if (!this.f38946Q && i11 > this.f38953e) {
                        this.f38946Q = true;
                        z9 = true;
                    } else if (!this.f38954f && !this.f38955s && this.f38950b.m13528d() > 0) {
                        this.f38954f = true;
                    }
                    if (z9) {
                        try {
                            this.f38945M.close();
                        } catch (IOException e2) {
                            this.f38952d.m18653o(e2);
                        }
                    } else {
                        this.f38951c.execute(new C9482a(this, 0));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th3) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
