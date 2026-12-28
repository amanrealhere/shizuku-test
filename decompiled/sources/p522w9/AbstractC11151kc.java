package p522w9;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.AbstractC6405j;
import p247jt.AbstractC6191b;

/* JADX INFO: renamed from: w9.kc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11151kc {
    /* JADX INFO: renamed from: a */
    public static final void m20441a(ByteBuffer copyTo, ByteBuffer destination, int i11) {
        AbstractC6405j.m14278f(copyTo, "$this$copyTo");
        AbstractC6405j.m14278f(destination, "destination");
        int iRemaining = destination.remaining();
        if (copyTo.hasArray() && !copyTo.isReadOnly() && destination.hasArray() && !destination.isReadOnly()) {
            int iPosition = destination.position();
            System.arraycopy(copyTo.array(), copyTo.arrayOffset() + i11, destination.array(), destination.arrayOffset() + iPosition, iRemaining);
            destination.position(iPosition + iRemaining);
        } else {
            ByteBuffer byteBufferDuplicate = copyTo.duplicate();
            byteBufferDuplicate.limit(iRemaining + i11);
            byteBufferDuplicate.position(i11);
            destination.put(byteBufferDuplicate);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m20442b(ByteBuffer copyTo, ByteBuffer destination, int i11) {
        AbstractC6405j.m14278f(copyTo, "$this$copyTo");
        AbstractC6405j.m14278f(destination, "destination");
        if (!copyTo.hasArray() || copyTo.isReadOnly()) {
            m20443c(destination, i11, copyTo.remaining()).put(copyTo);
            return;
        }
        byte[] bArrArray = copyTo.array();
        AbstractC6405j.m14277e(bArrArray, "array()");
        int iPosition = copyTo.position() + copyTo.arrayOffset();
        int iRemaining = copyTo.remaining();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrArray, iPosition, iRemaining).slice().order(ByteOrder.BIG_ENDIAN);
        AbstractC6405j.m14277e(byteBufferOrder, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
        ByteBuffer byteBuffer = AbstractC6191b.f27533a;
        AbstractC6191b.m14007a(byteBufferOrder, destination, 0, iRemaining, i11);
        copyTo.position(copyTo.limit());
    }

    /* JADX INFO: renamed from: c */
    public static final ByteBuffer m20443c(ByteBuffer byteBuffer, int i11, int i12) {
        AbstractC6405j.m14278f(byteBuffer, "<this>");
        ByteBuffer myDuplicate$lambda$1 = byteBuffer.duplicate();
        AbstractC6405j.m14277e(myDuplicate$lambda$1, "myDuplicate$lambda$1");
        myDuplicate$lambda$1.position(i11);
        myDuplicate$lambda$1.limit(i11 + i12);
        ByteBuffer mySlice$lambda$2 = myDuplicate$lambda$1.slice();
        AbstractC6405j.m14277e(mySlice$lambda$2, "mySlice$lambda$2");
        return mySlice$lambda$2;
    }
}
