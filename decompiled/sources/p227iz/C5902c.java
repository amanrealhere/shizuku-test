package p227iz;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iz.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5902c implements InterfaceC5922w {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26495a = 0;

    /* JADX INFO: renamed from: b */
    public final C5923x f26496b;

    /* JADX INFO: renamed from: c */
    public final Object f26497c;

    public C5902c(OutputStream outputStream, C5923x c5923x) {
        this.f26497c = outputStream;
        this.f26496b = c5923x;
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2965c() {
        switch (this.f26495a) {
            case 0:
                break;
        }
        return this.f26496b;
    }

    @Override // p227iz.InterfaceC5922w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f26495a) {
            case 0:
                C5902c c5902c = (C5902c) this.f26497c;
                C5923x c5923x = this.f26496b;
                c5923x.m13501h();
                try {
                    try {
                        c5902c.close();
                        if (c5923x.m13502i()) {
                            throw c5923x.m13569k(null);
                        }
                        return;
                    } catch (IOException e2) {
                        if (!c5923x.m13502i()) {
                            throw e2;
                        }
                        throw c5923x.m13569k(e2);
                    }
                } catch (Throwable th2) {
                    c5923x.m13502i();
                    throw th2;
                }
            default:
                ((OutputStream) this.f26497c).close();
                return;
        }
    }

    @Override // p227iz.InterfaceC5922w, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f26495a) {
            case 0:
                C5902c c5902c = (C5902c) this.f26497c;
                C5923x c5923x = this.f26496b;
                c5923x.m13501h();
                try {
                    try {
                        c5902c.flush();
                        if (c5923x.m13502i()) {
                            throw c5923x.m13569k(null);
                        }
                        return;
                    } catch (IOException e2) {
                        if (!c5923x.m13502i()) {
                            throw e2;
                        }
                        throw c5923x.m13569k(e2);
                    }
                } catch (Throwable th2) {
                    c5923x.m13502i();
                    throw th2;
                }
            default:
                ((OutputStream) this.f26497c).flush();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009a A[LOOP:1: B:12:0x0063->B:25:0x009a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x009c A[SYNTHETIC] */
    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g source, long j11) {
        C5923x c5923x;
        switch (this.f26495a) {
            case 0:
                AbstractC6405j.m14278f(source, "source");
                AbstractC5901b.m13494d(source.f26512b, 0L, j11);
                long j12 = j11;
                while (true) {
                    long j13 = 0;
                    if (j12 <= 0) {
                        return;
                    }
                    C5919t c5919t = source.f26511a;
                    AbstractC6405j.m14275c(c5919t);
                    try {
                        try {
                            while (j13 < 65536) {
                                j13 += (long) (c5919t.f26545c - c5919t.f26544b);
                                if (j13 >= j12) {
                                    j13 = j12;
                                    C5902c c5902c = (C5902c) this.f26497c;
                                    c5923x = this.f26496b;
                                    c5923x.m13501h();
                                    c5902c.mo2966g(source, j13);
                                    if (!c5923x.m13502i()) {
                                        throw c5923x.m13569k(null);
                                    }
                                    j12 -= j13;
                                } else {
                                    c5919t = c5919t.f26548f;
                                    AbstractC6405j.m14275c(c5919t);
                                }
                            }
                            c5902c.mo2966g(source, j13);
                            if (!c5923x.m13502i()) {
                                throw c5923x.m13569k(null);
                            }
                            j12 -= j13;
                        } catch (IOException e2) {
                            if (!c5923x.m13502i()) {
                                throw e2;
                            }
                            throw c5923x.m13569k(e2);
                        }
                    } catch (Throwable th2) {
                        c5923x.m13502i();
                        throw th2;
                    }
                    C5902c c5902c2 = (C5902c) this.f26497c;
                    c5923x = this.f26496b;
                    c5923x.m13501h();
                }
                break;
            default:
                AbstractC6405j.m14278f(source, "source");
                AbstractC5901b.m13494d(source.f26512b, 0L, j11);
                while (j11 > 0) {
                    this.f26496b.mo13489f();
                    C5919t c5919t2 = source.f26511a;
                    AbstractC6405j.m14275c(c5919t2);
                    int iMin = (int) Math.min(j11, c5919t2.f26545c - c5919t2.f26544b);
                    ((OutputStream) this.f26497c).write(c5919t2.f26543a, c5919t2.f26544b, iMin);
                    int i11 = c5919t2.f26544b + iMin;
                    c5919t2.f26544b = i11;
                    long j14 = iMin;
                    j11 -= j14;
                    source.f26512b -= j14;
                    if (i11 == c5919t2.f26545c) {
                        source.f26511a = c5919t2.m13563a();
                        AbstractC5920u.m13567a(c5919t2);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.f26495a) {
            case 0:
                return "AsyncTimeout.sink(" + ((C5902c) this.f26497c) + ')';
            default:
                return "sink(" + ((OutputStream) this.f26497c) + ')';
        }
    }

    public C5902c(C5923x c5923x, C5902c c5902c) {
        this.f26496b = c5923x;
        this.f26497c = c5902c;
    }
}
