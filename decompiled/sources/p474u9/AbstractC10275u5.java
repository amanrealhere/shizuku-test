package p474u9;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: u9.u5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10275u5 {
    /* JADX INFO: renamed from: a */
    public static final int m19541a(ByteBuffer byteBuffer, ByteBuffer destination, int i11) {
        AbstractC6405j.m14278f(byteBuffer, "<this>");
        AbstractC6405j.m14278f(destination, "destination");
        int iMin = Math.min(i11, Math.min(byteBuffer.remaining(), destination.remaining()));
        if (iMin == byteBuffer.remaining()) {
            destination.put(byteBuffer);
            return iMin;
        }
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + iMin);
        destination.put(byteBuffer);
        byteBuffer.limit(iLimit);
        return iMin;
    }
}
