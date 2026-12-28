package p247jt;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: jt.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6191b {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f27533a;

    static {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(0).order(ByteOrder.BIG_ENDIAN);
        AbstractC6405j.m14277e(byteBufferOrder, "allocate(0).order(ByteOrder.BIG_ENDIAN)");
        f27533a = byteBufferOrder;
    }

    /* JADX INFO: renamed from: a */
    public static final void m14007a(ByteBuffer byteBuffer, ByteBuffer destination, int i11, int i12, int i13) {
        AbstractC6405j.m14278f(destination, "destination");
        if (byteBuffer.hasArray() && destination.hasArray() && !byteBuffer.isReadOnly() && !destination.isReadOnly()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + i11, destination.array(), destination.arrayOffset() + i13, i12);
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i11);
        byteBufferDuplicate.limit(i11 + i12);
        ByteBuffer byteBufferDuplicate2 = destination.duplicate();
        byteBufferDuplicate2.position(i13);
        byteBufferDuplicate2.put(byteBufferDuplicate);
    }
}
