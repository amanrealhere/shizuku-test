package org.tensorflow.lite.gpu;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public class CompatibilityList implements Closeable {

    /* JADX INFO: renamed from: a */
    public long f33831a;

    public CompatibilityList() {
        this.f33831a = 0L;
        GpuDelegateNative.m17036a();
        this.f33831a = createCompatibilityList();
    }

    private static native long createCompatibilityList();

    private static native void deleteCompatibilityList(long handle);

    private static native boolean nativeIsDelegateSupportedOnThisDevice(long handle);

    /* JADX INFO: renamed from: a */
    public final boolean m17035a() {
        long j11 = this.f33831a;
        if (j11 != 0) {
            return nativeIsDelegateSupportedOnThisDevice(j11);
        }
        throw new IllegalStateException("Trying to query a closed compatibilityList.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j11 = this.f33831a;
        if (j11 != 0) {
            deleteCompatibilityList(j11);
            this.f33831a = 0L;
        }
    }
}
