package cz;

import java.io.IOException;
import java.io.InterruptedIOException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.InterfaceC5924y;
import p535wy.AbstractC11571b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: cz.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C3616y implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final long f19550a;

    /* JADX INFO: renamed from: b */
    public boolean f19551b;

    /* JADX INFO: renamed from: c */
    public final C5906g f19552c = new C5906g();

    /* JADX INFO: renamed from: d */
    public final C5906g f19553d = new C5906g();

    /* JADX INFO: renamed from: e */
    public boolean f19554e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3586a0 f19555f;

    public C3616y(C3586a0 c3586a0, long j11, boolean z9) {
        this.f19555f = c3586a0;
        this.f19550a = j11;
        this.f19551b = z9;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0096 A[LOOP:0: B:4:0x000f->B:47:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:76:0x009a A[SYNTHETIC] */
    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws Throwable {
        EnumC3589c enumC3589c;
        Throwable c3598g0;
        boolean z9;
        long jMo2962O;
        AbstractC6405j.m14278f(sink, "sink");
        long j12 = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        while (true) {
            C3586a0 c3586a0 = this.f19555f;
            synchronized (c3586a0) {
                c3586a0.f19427k.m13501h();
                try {
                    synchronized (c3586a0) {
                        enumC3589c = c3586a0.f19429m;
                    }
                    if (z9) {
                        if (jMo2962O != -1) {
                            return jMo2962O;
                        }
                        if (c3598g0 == null) {
                            return -1L;
                        }
                        throw c3598g0;
                    }
                    j12 = 0;
                } catch (Throwable th2) {
                    c3586a0.f19427k.m10859k();
                    throw th2;
                }
            }
            if (enumC3589c != null && !this.f19551b) {
                c3598g0 = c3586a0.f19430n;
                if (c3598g0 == null) {
                    synchronized (c3586a0) {
                        EnumC3589c enumC3589c2 = c3586a0.f19429m;
                        AbstractC6405j.m14275c(enumC3589c2);
                        c3598g0 = new C3598g0(enumC3589c2);
                    }
                }
                throw th;
            }
            c3598g0 = null;
            if (this.f19554e) {
                throw new IOException("stream closed");
            }
            C5906g c5906g = this.f19553d;
            long j13 = c5906g.f26512b;
            z9 = false;
            if (j13 > j12) {
                jMo2962O = c5906g.mo2962O(sink, Math.min(j11, j13));
                long j14 = c3586a0.f19419c + jMo2962O;
                c3586a0.f19419c = j14;
                long j15 = j14 - c3586a0.f19420d;
                if (c3598g0 == null && j15 >= c3586a0.f19418b.f19517h2.m10834a() / 2) {
                    c3586a0.f19418b.m10850t(c3586a0.f19417a, j15);
                    c3586a0.f19420d = c3586a0.f19419c;
                }
            } else {
                if (!this.f19551b && c3598g0 == null) {
                    try {
                        c3586a0.wait();
                        z9 = true;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                jMo2962O = -1;
            }
            c3586a0.f19427k.m10859k();
            if (z9) {
                if (jMo2962O != -1) {
                    return jMo2962O;
                }
                if (c3598g0 == null) {
                    return -1L;
                }
                throw c3598g0;
            }
            j12 = 0;
        }
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f19555f.f19427k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j11;
        C3586a0 c3586a0 = this.f19555f;
        synchronized (c3586a0) {
            this.f19554e = true;
            C5906g c5906g = this.f19553d;
            j11 = c5906g.f26512b;
            c5906g.m13523a();
            c3586a0.notifyAll();
        }
        if (j11 > 0) {
            C3586a0 c3586a1 = this.f19555f;
            byte[] bArr = AbstractC11571b.f44690a;
            c3586a1.f19418b.m10847l(j11);
        }
        this.f19555f.m10803a();
    }
}
