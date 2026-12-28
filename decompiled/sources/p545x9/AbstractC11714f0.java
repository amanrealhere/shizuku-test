package p545x9;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: x9.f0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11714f0 {
    /* JADX INFO: renamed from: a */
    public static final void m20994a(ByteBuffer byteBuffer, ByteBuffer other) {
        AbstractC6405j.m14278f(other, "other");
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        ByteBuffer byteBufferSlice2 = other.slice();
        int iRemaining = byteBufferSlice2.remaining();
        int iRemaining2 = byteBufferSlice.remaining();
        for (int i11 = 0; i11 < iRemaining2; i11++) {
            byteBufferSlice.put(i11, (byte) (byteBufferSlice.get(i11) ^ byteBufferSlice2.get(i11 % iRemaining)));
        }
    }
}
