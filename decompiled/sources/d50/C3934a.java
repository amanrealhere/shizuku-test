package d50;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: d50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3934a extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final OutputStream f20535a;

    /* JADX INFO: renamed from: b */
    public final OutputStream f20536b;

    public C3934a(OutputStream outputStream, OutputStream outputStream2) {
        this.f20535a = outputStream;
        this.f20536b = outputStream2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f20535a.close();
        this.f20536b.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f20535a.flush();
        this.f20536b.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i11) throws IOException {
        this.f20535a.write(i11);
        this.f20536b.write(i11);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.f20535a.write(bArr);
        this.f20536b.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f20535a.write(bArr, i11, i12);
        this.f20536b.write(bArr, i11, i12);
    }
}
