package p522w9;

import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6846d;
import mt.C7308b;

/* JADX INFO: renamed from: w9.ge */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11078ge {
    /* JADX INFO: renamed from: a */
    public static final int m20390a(C6846d c6846d, ByteBuffer byteBuffer) throws EOFException {
        int i11 = 0;
        while (byteBuffer.hasRemaining()) {
            C7308b c7308bM15045j = c6846d.m15045j();
            if (c6846d.f29818e - c6846d.f29817d < 1) {
                c7308bM15045j = c6846d.m15047r(1, c7308bM15045j);
            }
            if (c7308bM15045j == null) {
                break;
            }
            int iRemaining = byteBuffer.remaining();
            int i12 = c7308bM15045j.f29796c - c7308bM15045j.f29795b;
            if (iRemaining < i12) {
                AbstractC11040ee.m20370a(c7308bM15045j, byteBuffer, iRemaining);
                c6846d.f29817d = c7308bM15045j.f29795b;
                return i11 + iRemaining;
            }
            AbstractC11040ee.m20370a(c7308bM15045j, byteBuffer, i12);
            c6846d.m15049t(c7308bM15045j);
            i11 += i12;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static final void m20391b(C6846d c6846d, ByteBuffer byteBuffer) throws EOFException {
        AbstractC6405j.m14278f(c6846d, "<this>");
        m20390a(c6846d, byteBuffer);
        if (byteBuffer.hasRemaining()) {
            throw new EOFException("Not enough data in packet to fill buffer: " + byteBuffer.remaining() + " more bytes required");
        }
    }
}
