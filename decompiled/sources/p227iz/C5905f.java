package p227iz;

import com.google.protobuf.EnumC1814f0;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iz.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5905f extends InputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26509a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC5908i f26510b;

    public /* synthetic */ C5905f(InterfaceC5908i interfaceC5908i, int i11) {
        this.f26509a = i11;
        this.f26510b = interfaceC5908i;
    }

    /* JADX INFO: renamed from: a */
    private final void m13503a() {
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long jMin;
        switch (this.f26509a) {
            case 0:
                jMin = Math.min(((C5906g) this.f26510b).f26512b, EnumC1814f0.EDITION_MAX_VALUE);
                break;
            default:
                C5918s c5918s = (C5918s) this.f26510b;
                if (c5918s.f26542c) {
                    throw new IOException("closed");
                }
                jMin = Math.min(c5918s.f26541b.f26512b, EnumC1814f0.EDITION_MAX_VALUE);
                break;
        }
        return (int) jMin;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f26509a) {
            case 0:
                break;
            default:
                ((C5918s) this.f26510b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.f26509a) {
            case 0:
                C5906g c5906g = (C5906g) this.f26510b;
                if (c5906g.f26512b > 0) {
                    return c5906g.readByte() & 255;
                }
                return -1;
            default:
                C5918s c5918s = (C5918s) this.f26510b;
                C5906g c5906g2 = c5918s.f26541b;
                if (c5918s.f26542c) {
                    throw new IOException("closed");
                }
                if (c5906g2.f26512b == 0 && c5918s.f26540a.mo2962O(c5906g2, 8192L) == -1) {
                    return -1;
                }
                return c5906g2.readByte() & 255;
        }
    }

    public final String toString() {
        switch (this.f26509a) {
            case 0:
                return ((C5906g) this.f26510b) + ".inputStream()";
            default:
                return ((C5918s) this.f26510b) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] sink, int i11, int i12) throws IOException {
        switch (this.f26509a) {
            case 0:
                AbstractC6405j.m14278f(sink, "sink");
                return ((C5906g) this.f26510b).read(sink, i11, i12);
            default:
                AbstractC6405j.m14278f(sink, "data");
                C5918s c5918s = (C5918s) this.f26510b;
                C5906g c5906g = c5918s.f26541b;
                if (!c5918s.f26542c) {
                    AbstractC5901b.m13494d(sink.length, i11, i12);
                    if (c5906g.f26512b == 0 && c5918s.f26540a.mo2962O(c5906g, 8192L) == -1) {
                        return -1;
                    }
                    return c5906g.read(sink, i11, i12);
                }
                throw new IOException("closed");
        }
    }
}
