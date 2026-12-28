package p415r4;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: renamed from: r4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8838a extends MediaDataSource {

    /* JADX INFO: renamed from: a */
    public long f36846a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8843f f36847b;

    public C8838a(C8843f c8843f) {
        this.f36847b = c8843f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j11, byte[] bArr, int i11, int i12) {
        if (i12 == 0) {
            return 0;
        }
        if (j11 < 0) {
            return -1;
        }
        try {
            long j12 = this.f36846a;
            C8843f c8843f = this.f36847b;
            if (j12 != j11) {
                if (j12 >= 0 && j11 >= j12 + ((long) c8843f.f36850a.available())) {
                    return -1;
                }
                c8843f.m18090d(j11);
                this.f36846a = j11;
            }
            if (i12 > c8843f.f36850a.available()) {
                i12 = c8843f.f36850a.available();
            }
            int i13 = c8843f.read(bArr, i11, i12);
            if (i13 >= 0) {
                this.f36846a += (long) i13;
                return i13;
            }
        } catch (IOException unused) {
        }
        this.f36846a = -1L;
        return -1;
    }
}
