package p522w9;

import at.C0776a;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.AbstractC6405j;
import mt.C7308b;
import p247jt.AbstractC6191b;

/* JADX INFO: renamed from: w9.de */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11021de {
    /* JADX INFO: renamed from: a */
    public static final void m20360a(C7308b c7308b, byte[] bArr, int i11, int i12) throws EOFException {
        ByteBuffer copyTo = c7308b.f29794a;
        int i13 = c7308b.f29795b;
        if (c7308b.f29796c - i13 < i12) {
            throw new EOFException("Not enough bytes to read a byte array of size " + i12 + '.');
        }
        AbstractC6405j.m14278f(copyTo, "$this$copyTo");
        if (!copyTo.hasArray() || copyTo.isReadOnly()) {
            copyTo.duplicate().get(bArr, i11, i12);
        } else {
            System.arraycopy(copyTo.array(), copyTo.arrayOffset() + i13, bArr, i11, i12);
        }
        c7308b.m15022c(i12);
    }

    /* JADX INFO: renamed from: b */
    public static final void m20361b(C7308b c7308b, byte[] source, int i11, int i12) throws C0776a {
        AbstractC6405j.m14278f(source, "source");
        ByteBuffer byteBuffer = c7308b.f29794a;
        int i13 = c7308b.f29796c;
        int i14 = c7308b.f29798e - i13;
        if (i14 < i12) {
            throw new C0776a("byte array", i12, i14);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(source, i11, i12).slice().order(ByteOrder.BIG_ENDIAN);
        AbstractC6405j.m14277e(byteBufferOrder, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
        AbstractC6191b.m14007a(byteBufferOrder, byteBuffer, 0, i12, i13);
        c7308b.m15020a(i12);
    }
}
