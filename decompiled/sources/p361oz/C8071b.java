package p361oz;

import com.google.protobuf.EnumC1814f0;
import java.io.IOException;
import java.io.OutputStream;
import nz.InterfaceC7707a;
import p112e5.C4193a;
import p234j5.C6099a;

/* JADX INFO: renamed from: oz.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8071b extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final int f34132a = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: b */
    public final C4193a f34133b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7707a f34134c;

    /* JADX INFO: renamed from: d */
    public long f34135d;

    /* JADX INFO: renamed from: e */
    public boolean f34136e;

    public C8071b(C4193a c4193a, C6099a c6099a) {
        this.f34133b = c4193a;
        this.f34134c = c6099a;
    }

    /* JADX INFO: renamed from: a */
    public final void m17159a(int i11) {
        if (this.f34136e || this.f34135d + ((long) i11) <= this.f34132a) {
            return;
        }
        this.f34136e = true;
        this.f34133b.getClass();
        throw new IllegalArgumentException(String.format("Cannot read more than %,d into a byte array", Integer.valueOf(EnumC1814f0.EDITION_MAX_VALUE)));
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            flush();
        } catch (IOException unused) {
        }
        ((OutputStream) this.f34134c.mo13874d(this)).close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        ((OutputStream) this.f34134c.mo13874d(this)).flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        m17159a(bArr.length);
        ((OutputStream) this.f34134c.mo13874d(this)).write(bArr);
        this.f34135d += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) throws IOException {
        m17159a(i12);
        ((OutputStream) this.f34134c.mo13874d(this)).write(bArr, i11, i12);
        this.f34135d += (long) i12;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) throws IOException {
        m17159a(1);
        ((OutputStream) this.f34134c.mo13874d(this)).write(i11);
        this.f34135d++;
    }
}
