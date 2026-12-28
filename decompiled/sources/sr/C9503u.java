package sr;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.AbstractC5901b;
import p227iz.AbstractC5920u;
import p227iz.C5906g;
import p227iz.C5919t;
import p430rr.AbstractC8993d;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: sr.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C9503u extends AbstractC8993d {

    /* JADX INFO: renamed from: a */
    public final C5906g f39094a;

    public C9503u(C5906g c5906g) {
        this.f39094a = c5906g;
    }

    @Override // p430rr.AbstractC8993d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f39094a.m13523a();
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: h */
    public final AbstractC8993d mo18289h(int i11) {
        C5906g c5906g = new C5906g();
        c5906g.mo2966g(this.f39094a, i11);
        return new C9503u(c5906g);
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: j */
    public final void mo18290j(int i11, int i12, byte[] bArr) {
        while (i12 > 0) {
            int i13 = this.f39094a.read(bArr, i11, i12);
            if (i13 == -1) {
                throw new IndexOutOfBoundsException(AbstractC8471a.m17546g(i12, "EOF trying to read ", " bytes"));
            }
            i12 -= i13;
            i11 += i13;
        }
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: l */
    public final void mo18291l(OutputStream out, int i11) throws IOException {
        long j11 = i11;
        C5906g c5906g = this.f39094a;
        c5906g.getClass();
        AbstractC6405j.m14278f(out, "out");
        AbstractC5901b.m13494d(c5906g.f26512b, 0L, j11);
        C5919t c5919t = c5906g.f26511a;
        while (j11 > 0) {
            AbstractC6405j.m14275c(c5919t);
            int iMin = (int) Math.min(j11, c5919t.f26545c - c5919t.f26544b);
            out.write(c5919t.f26543a, c5919t.f26544b, iMin);
            int i12 = c5919t.f26544b + iMin;
            c5919t.f26544b = i12;
            long j12 = iMin;
            c5906g.f26512b -= j12;
            j11 -= j12;
            if (i12 == c5919t.f26545c) {
                C5919t c5919tM13563a = c5919t.m13563a();
                c5906g.f26511a = c5919tM13563a;
                AbstractC5920u.m13567a(c5919t);
                c5919t = c5919tM13563a;
            }
        }
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: r */
    public final int mo18292r() {
        try {
            return this.f39094a.readByte() & 255;
        } catch (EOFException e2) {
            throw new IndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: s */
    public final int mo18293s() {
        return (int) this.f39094a.f26512b;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: t */
    public final void mo18294t(int i11) {
        try {
            this.f39094a.skip(i11);
        } catch (EOFException e2) {
            throw new IndexOutOfBoundsException(e2.getMessage());
        }
    }
}
