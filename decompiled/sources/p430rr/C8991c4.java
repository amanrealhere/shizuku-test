package p430rr;

import java.io.IOException;
import java.io.InputStream;
import p403qr.InterfaceC8637j0;

/* JADX INFO: renamed from: rr.c4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8991c4 extends InputStream implements InterfaceC8637j0 {

    /* JADX INFO: renamed from: a */
    public AbstractC8993d f37356a;

    @Override // java.io.InputStream
    public final int available() {
        return this.f37356a.mo18293s();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f37356a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i11) {
        this.f37356a.mo18287d();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f37356a.mo18288e();
    }

    @Override // java.io.InputStream
    public final int read() {
        AbstractC8993d abstractC8993d = this.f37356a;
        if (abstractC8993d.mo18293s() == 0) {
            return -1;
        }
        return abstractC8993d.mo18292r();
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f37356a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j11) {
        AbstractC8993d abstractC8993d = this.f37356a;
        int iMin = (int) Math.min(abstractC8993d.mo18293s(), j11);
        abstractC8993d.mo18294t(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        AbstractC8993d abstractC8993d = this.f37356a;
        if (abstractC8993d.mo18293s() == 0) {
            return -1;
        }
        int iMin = Math.min(abstractC8993d.mo18293s(), i12);
        abstractC8993d.mo18290j(i11, iMin, bArr);
        return iMin;
    }
}
