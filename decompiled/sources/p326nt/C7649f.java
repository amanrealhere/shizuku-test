package p326nt;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: nt.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7649f extends AbstractC7648e {

    /* JADX INFO: renamed from: f */
    public final int f32065f;

    public C7649f(int i11, int i12) {
        super(i11);
        this.f32065f = i12;
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: d */
    public final Object mo15039d(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        byteBuffer.clear();
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        return byteBuffer;
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: h */
    public final Object mo13352h() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f32065f);
        AbstractC6405j.m14275c(byteBufferAllocateDirect);
        return byteBufferAllocateDirect;
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: l */
    public final void mo15040l(Object obj) {
        ByteBuffer instance = (ByteBuffer) obj;
        AbstractC6405j.m14278f(instance, "instance");
        if (instance.capacity() != this.f32065f) {
            throw new IllegalStateException("Check failed.");
        }
        if (!instance.isDirect()) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
