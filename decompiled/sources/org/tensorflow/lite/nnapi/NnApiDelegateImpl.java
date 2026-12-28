package org.tensorflow.lite.nnapi;

import org.tensorflow.lite.InterfaceC7964c;
import org.tensorflow.lite.TensorFlowLite;
import p321nd.C7539a;

/* JADX INFO: loaded from: classes2.dex */
public class NnApiDelegateImpl implements InterfaceC7964c, AutoCloseable {

    /* JADX INFO: renamed from: a */
    public long f33836a;

    public NnApiDelegateImpl(C7539a c7539a) {
        TensorFlowLite.m17019a();
        c7539a.getClass();
        this.f33836a = createDelegate(-1, null, null, null, -1, false, true, false, 0L);
    }

    private static native long createDelegate(int preference, String deviceName, String cacheDir, String modelToken, int maxDelegatedPartitions, boolean overrideDisallowCpu, boolean disallowCpuValue, boolean allowFp16, long nnApiSupportLibraryHandle);

    private static native void deleteDelegate(long delegateHandle);

    private static native int getNnapiErrno(long delegateHandle);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j11 = this.f33836a;
        if (j11 != 0) {
            deleteDelegate(j11);
            this.f33836a = 0L;
        }
    }

    @Override // org.tensorflow.lite.InterfaceC7964c
    public final long getNativeHandle() {
        return this.f33836a;
    }
}
