package p430rr;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p403qr.AbstractC8630h;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.f3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9011f3 extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final int f37398a;

    /* JADX INFO: renamed from: b */
    public final C9062m5 f37399b;

    /* JADX INFO: renamed from: c */
    public long f37400c;

    /* JADX INFO: renamed from: d */
    public long f37401d;

    /* JADX INFO: renamed from: e */
    public long f37402e;

    public C9011f3(InputStream inputStream, int i11, C9062m5 c9062m5) {
        super(inputStream);
        this.f37402e = -1L;
        this.f37398a = i11;
        this.f37399b = c9062m5;
    }

    /* JADX INFO: renamed from: a */
    public final void m18310a() {
        long j11 = this.f37401d;
        long j12 = this.f37400c;
        if (j11 > j12) {
            long j13 = j11 - j12;
            for (AbstractC8630h abstractC8630h : this.f37399b.f37596a) {
                abstractC8630h.mo17754g(j13);
            }
            this.f37400c = this.f37401d;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m18311d() {
        long j11 = this.f37401d;
        int i11 = this.f37398a;
        if (j11 <= i11) {
            return;
        }
        throw C8668t1.f36454j.m17841h("Decompressed gRPC message exceeds maximum size " + i11).m17837a();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i11) {
        ((FilterInputStream) this).in.mark(i11);
        this.f37402e = this.f37401d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i11 = ((FilterInputStream) this).in.read();
        if (i11 != -1) {
            this.f37401d++;
        }
        m18311d();
        m18310a();
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f37402e == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f37401d = this.f37402e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j11) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j11);
        this.f37401d += jSkip;
        m18311d();
        m18310a();
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = ((FilterInputStream) this).in.read(bArr, i11, i12);
        if (i13 != -1) {
            this.f37401d += (long) i13;
        }
        m18311d();
        m18310a();
        return i13;
    }
}
