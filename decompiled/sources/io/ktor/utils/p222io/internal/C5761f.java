package io.ktor.utils.p222io.internal;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import p326nt.InterfaceC7650g;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5761f implements InterfaceC7650g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26119a;

    @Override // p326nt.InterfaceC7650g
    /* JADX INFO: renamed from: R */
    public void mo13349R(Object instance) {
        AbstractC6405j.m14278f(instance, "instance");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p326nt.InterfaceC7650g
    /* JADX INFO: renamed from: k */
    public final Object mo13350k() {
        switch (this.f26119a) {
            case 0:
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(AbstractC5763h.f26120a);
                AbstractC6405j.m14277e(byteBufferAllocateDirect, "allocateDirect(BUFFER_SIZE)");
                return new C5767l(byteBufferAllocateDirect, 8);
            default:
                return new char[SpenSettingSelectionInfo.FIND_TYPE_TABLE];
        }
    }
}
