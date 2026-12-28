package p227iz;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iz.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5903d implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26498a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f26499b;

    /* JADX INFO: renamed from: c */
    public final Object f26500c;

    public C5903d(InputStream input, C5900a0 c5900a0) {
        AbstractC6405j.m14278f(input, "input");
        this.f26499b = input;
        this.f26500c = c5900a0;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        switch (this.f26498a) {
            case 0:
                AbstractC6405j.m14278f(sink, "sink");
                C5923x c5923x = (C5923x) this.f26499b;
                C5903d c5903d = (C5903d) this.f26500c;
                c5923x.m13501h();
                try {
                    try {
                        long jMo2962O = c5903d.mo2962O(sink, j11);
                        if (c5923x.m13502i()) {
                            throw c5923x.m13569k(null);
                        }
                        return jMo2962O;
                    } catch (IOException e2) {
                        if (c5923x.m13502i()) {
                            throw c5923x.m13569k(e2);
                        }
                        throw e2;
                    }
                } catch (Throwable th2) {
                    c5923x.m13502i();
                    throw th2;
                }
            default:
                AbstractC6405j.m14278f(sink, "sink");
                if (j11 == 0) {
                    return 0L;
                }
                if (j11 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
                }
                try {
                    ((C5900a0) this.f26500c).mo13489f();
                    C5919t c5919tM13517U = sink.m13517U(1);
                    int i11 = ((InputStream) this.f26499b).read(c5919tM13517U.f26543a, c5919tM13517U.f26545c, (int) Math.min(j11, 8192 - c5919tM13517U.f26545c));
                    if (i11 == -1) {
                        if (c5919tM13517U.f26544b == c5919tM13517U.f26545c) {
                            sink.f26511a = c5919tM13517U.m13563a();
                            AbstractC5920u.m13567a(c5919tM13517U);
                        }
                        return -1L;
                    }
                    c5919tM13517U.f26545c += i11;
                    long j12 = i11;
                    sink.f26512b += j12;
                    return j12;
                } catch (AssertionError e11) {
                    if (AbstractC5901b.m13495e(e11)) {
                        throw new IOException(e11);
                    }
                    throw e11;
                }
        }
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        switch (this.f26498a) {
            case 0:
                return (C5923x) this.f26499b;
            default:
                return (C5900a0) this.f26500c;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f26498a) {
            case 0:
                C5923x c5923x = (C5923x) this.f26499b;
                C5903d c5903d = (C5903d) this.f26500c;
                c5923x.m13501h();
                try {
                    try {
                        c5903d.close();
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
                ((InputStream) this.f26499b).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f26498a) {
            case 0:
                return "AsyncTimeout.source(" + ((C5903d) this.f26500c) + ')';
            default:
                return "source(" + ((InputStream) this.f26499b) + ')';
        }
    }

    public C5903d(C5923x c5923x, C5903d c5903d) {
        this.f26499b = c5923x;
        this.f26500c = c5903d;
    }
}
