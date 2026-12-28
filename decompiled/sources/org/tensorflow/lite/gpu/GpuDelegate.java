package org.tensorflow.lite.gpu;

import org.tensorflow.lite.InterfaceC7964c;
import org.tensorflow.lite.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes2.dex */
@UsedByReflection
public class GpuDelegate implements InterfaceC7964c {

    /* JADX INFO: renamed from: a */
    public long f33832a;

    @UsedByReflection
    public GpuDelegate(C7969b options) {
        GpuDelegateNative.m17036a();
        options.getClass();
        this.f33832a = createDelegate(true, true, 0, null, null, options.f33835a.m17037a());
    }

    private static native long createDelegate(boolean precisionLossAllowed, boolean quantizedModelsAllowed, int preference, String serializationDir, String modelToken, int forceBackend);

    private static native void deleteDelegate(long delegateHandle);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j11 = this.f33832a;
        if (j11 != 0) {
            deleteDelegate(j11);
            this.f33832a = 0L;
        }
    }

    @Override // org.tensorflow.lite.InterfaceC7964c
    public final long getNativeHandle() {
        return this.f33832a;
    }

    @UsedByReflection
    public GpuDelegate() {
        C7969b c7969b = new C7969b();
        c7969b.f33835a = EnumC7968a.UNSET;
        this(c7969b);
    }
}
