package p326nt;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: nt.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7646c extends AbstractC7648e {

    /* JADX INFO: renamed from: f */
    public final int f32058f;

    public C7646c(int i11, int i12) {
        super(i11);
        this.f32058f = i12;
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
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f32058f);
        AbstractC6405j.m14275c(byteBufferAllocate);
        return byteBufferAllocate;
    }

    @Override // p326nt.AbstractC7648e
    /* JADX INFO: renamed from: l */
    public final void mo15040l(Object obj) {
        ByteBuffer instance = (ByteBuffer) obj;
        AbstractC6405j.m14278f(instance, "instance");
        if (instance.capacity() != this.f32058f) {
            throw new IllegalStateException("Check failed.");
        }
        if (instance.isDirect()) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
