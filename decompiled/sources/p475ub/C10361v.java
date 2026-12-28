package p475ub;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: ub.v */
/* JADX INFO: loaded from: classes.dex */
public final class C10361v extends FilterOutputStream {

    /* JADX INFO: renamed from: a */
    public final C10360u f41537a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10361v(OutputStream outputStream, Logger logger, int i11) {
        super(outputStream);
        Level level = Level.CONFIG;
        this.f41537a = new C10360u(logger, i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f41537a.close();
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i11) throws IOException {
        ((FilterOutputStream) this).out.write(i11);
        this.f41537a.write(i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i11, i12);
        this.f41537a.write(bArr, i11, i12);
    }
}
