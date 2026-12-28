package p561xs;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xs.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12086b {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f46006a;

    static {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        AbstractC6405j.m14277e(byteBufferAllocate, "allocate(0)");
        f46006a = byteBufferAllocate;
    }

    /* JADX INFO: renamed from: a */
    public static final void m21526a(long j11, int i11, byte[] bArr) {
        for (int i12 = 0; i12 < 8; i12++) {
            bArr[i12 + i11] = (byte) (j11 >>> ((7 - i12) * 8));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m21527b(byte[] bArr, short s5) {
        for (int i11 = 0; i11 < 2; i11++) {
            bArr[i11 + 11] = (byte) (s5 >>> ((1 - i11) * 8));
        }
    }
}
