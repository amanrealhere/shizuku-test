package p415r4;

import com.google.protobuf.EnumC1814f0;
import java.io.BufferedInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: r4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8843f extends C8839b {
    public C8843f(byte[] bArr) {
        super(bArr);
        this.f36850a.mark(EnumC1814f0.EDITION_MAX_VALUE);
    }

    /* JADX INFO: renamed from: d */
    public final void m18090d(long j11) throws IOException {
        int i11 = this.f36852c;
        if (i11 > j11) {
            this.f36852c = 0;
            this.f36850a.reset();
        } else {
            j11 -= (long) i11;
        }
        m18079a((int) j11);
    }

    public C8843f(BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream);
        if (bufferedInputStream.markSupported()) {
            this.f36850a.mark(EnumC1814f0.EDITION_MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
