package p372pb;

import g10.C5031p;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: pb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8214b extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public long f34640a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5031p f34641b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8214b(C5031p c5031p, InputStream inputStream) {
        super(inputStream);
        this.f34641b = c5031p;
        this.f34640a = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m17312a() throws IOException {
        String headerField = ((HttpURLConnection) this.f34641b.f23747c).getHeaderField("Content-Length");
        long j11 = headerField == null ? -1L : Long.parseLong(headerField);
        if (j11 == -1) {
            return;
        }
        long j12 = this.f34640a;
        if (j12 == 0 || j12 >= j11) {
            return;
        }
        throw new IOException("Connection closed prematurely: bytesRead = " + this.f34640a + ", Content-Length = " + j11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = ((FilterInputStream) this).in.read(bArr, i11, i12);
        if (i13 == -1) {
            m17312a();
            return i13;
        }
        this.f34640a += (long) i13;
        return i13;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j11) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j11);
        this.f34640a += jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i11 = ((FilterInputStream) this).in.read();
        if (i11 == -1) {
            m17312a();
            return i11;
        }
        this.f34640a++;
        return i11;
    }
}
