package p624zy;

import dz.C4090m;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p513vy.C10852a0;
import p513vy.C10882u;
import p513vy.InterfaceC10861f;
import p522w9.AbstractC11229oe;

/* JADX INFO: renamed from: zy.f */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13221f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10861f f48474a;

    /* JADX INFO: renamed from: b */
    public volatile AtomicInteger f48475b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13224i f48476c;

    public RunnableC13221f(C13224i c13224i, InterfaceC10861f interfaceC10861f) {
        this.f48476c = c13224i;
        this.f48474a = interfaceC10861f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10852a0 c10852a0;
        String strConcat = "OkHttp ".concat(((C10882u) this.f48476c.f48488b.f42935c).m20276g());
        C13224i c13224i = this.f48476c;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            c13224i.f48492f.m13501h();
            boolean z9 = false;
            try {
                try {
                    try {
                        this.f48474a.onResponse(c13224i, c13224i.m22688i());
                        c10852a0 = c13224i.f48487a;
                    } catch (IOException e2) {
                        e = e2;
                        z9 = true;
                        if (z9) {
                            C4090m c4090m = C4090m.f20986a;
                            C4090m c4090m2 = C4090m.f20986a;
                            String str = "Callback failure for " + C13224i.m22681a(c13224i);
                            c4090m2.getClass();
                            C4090m.m11530g(4, str, e);
                        } else {
                            this.f48474a.onFailure(c13224i, e);
                        }
                        c10852a0 = c13224i.f48487a;
                    } catch (Throwable th2) {
                        th = th2;
                        z9 = true;
                        c13224i.cancel();
                        if (!z9) {
                            IOException iOException = new IOException("canceled due to " + th);
                            AbstractC11229oe.m20518a(iOException, th);
                            this.f48474a.onFailure(c13224i, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    c13224i.f48487a.f43201a.m20256g(this);
                    throw th3;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (Throwable th4) {
                th = th4;
            }
            c10852a0.f43201a.m20256g(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th5) {
            threadCurrentThread.setName(name);
            throw th5;
        }
    }
}
