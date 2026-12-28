package p227iz;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iz.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5913n implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final C5918s f26524a;

    /* JADX INFO: renamed from: b */
    public final Inflater f26525b;

    /* JADX INFO: renamed from: c */
    public int f26526c;

    /* JADX INFO: renamed from: d */
    public boolean f26527d;

    public C5913n(C5918s c5918s, Inflater inflater) {
        this.f26524a = c5918s;
        this.f26525b = inflater;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        AbstractC6405j.m14278f(sink, "sink");
        do {
            Inflater inflater = this.f26525b;
            AbstractC6405j.m14278f(sink, "sink");
            long j12 = 0;
            if (j11 < 0) {
                throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
            }
            if (this.f26527d) {
                throw new IllegalStateException("closed");
            }
            if (j11 != 0) {
                try {
                    C5919t c5919tM13517U = sink.m13517U(1);
                    int iMin = (int) Math.min(j11, 8192 - c5919tM13517U.f26545c);
                    boolean zNeedsInput = inflater.needsInput();
                    C5918s c5918s = this.f26524a;
                    if (zNeedsInput && !c5918s.mo13540n()) {
                        C5919t c5919t = c5918s.f26541b.f26511a;
                        AbstractC6405j.m14275c(c5919t);
                        int i11 = c5919t.f26545c;
                        int i12 = c5919t.f26544b;
                        int i13 = i11 - i12;
                        this.f26526c = i13;
                        inflater.setInput(c5919t.f26543a, i12, i13);
                    }
                    int iInflate = inflater.inflate(c5919tM13517U.f26543a, c5919tM13517U.f26545c, iMin);
                    int i14 = this.f26526c;
                    if (i14 != 0) {
                        int remaining = i14 - inflater.getRemaining();
                        this.f26526c -= remaining;
                        c5918s.skip(remaining);
                    }
                    if (iInflate > 0) {
                        c5919tM13517U.f26545c += iInflate;
                        long j13 = iInflate;
                        sink.f26512b += j13;
                        j12 = j13;
                    } else if (c5919tM13517U.f26544b == c5919tM13517U.f26545c) {
                        sink.f26511a = c5919tM13517U.m13563a();
                        AbstractC5920u.m13567a(c5919tM13517U);
                    }
                } catch (DataFormatException e2) {
                    throw new IOException(e2);
                }
            }
            if (j12 > 0) {
                return j12;
            }
            Inflater inflater2 = this.f26525b;
            if (inflater2.finished() || inflater2.needsDictionary()) {
                return -1L;
            }
        } while (!this.f26524a.mo13540n());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f26524a.f26540a.mo2964c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f26527d) {
            return;
        }
        this.f26525b.end();
        this.f26527d = true;
        this.f26524a.close();
    }
}
