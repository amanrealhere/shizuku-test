package com.samsung.android.vexfwk.surface;

import android.hardware.HardwareBuffer;
import android.util.Log;
import android.view.Surface;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00060\u0002j\u0002`\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J.\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0010J\u000e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0015J\b\u0010\u001b\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/surface/VexFwkSurfaceWriterNative;", "Lkotlin/AutoCloseable;", "Ljava/lang/AutoCloseable;", "<init>", "()V", "nativeHandle", "", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "isClosed", "", "configure", "", "surface", "Landroid/view/Surface;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "format", "maxBufferCount", "dequeueBuffer", "Landroid/hardware/HardwareBuffer;", "enqueueBuffer", "hardwareBuffer", "timestampNs", "rotationDegree", "cancelBuffer", ExtensionConst.VALUE_SCS_OP_CLOSE, "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSurfaceWriterNative implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkSurfaceWriterNative";
    private boolean isClosed;
    private final long nativeHandle = INSTANCE.createHandleNative();
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\b\u001a\u00020\tH\u0083 J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0083 J9\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0083 J\u0011\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\tH\u0083 J)\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0011H\u0083 J\u0019\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0016H\u0083 R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/vexfwk/surface/VexFwkSurfaceWriterNative$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "createHandleNative", "", "freeHandleNative", "", "nativeHandle", "configureNative", "surface", "Landroid/view/Surface;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "format", "maxBufferCount", "dequeueBufferNative", "Landroid/hardware/HardwareBuffer;", "enqueueBufferNative", "hardwareBuffer", "timestampNs", "rotationDegree", "cancelBufferNative", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void cancelBufferNative(long nativeHandle, HardwareBuffer hardwareBuffer) {
            VexFwkSurfaceWriterNative.cancelBufferNative(nativeHandle, hardwareBuffer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void configureNative(long nativeHandle, Surface surface, int width, int height, int format, int maxBufferCount) {
            VexFwkSurfaceWriterNative.configureNative(nativeHandle, surface, width, height, format, maxBufferCount);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createHandleNative() {
            return VexFwkSurfaceWriterNative.createHandleNative();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HardwareBuffer dequeueBufferNative(long nativeHandle) {
            return VexFwkSurfaceWriterNative.dequeueBufferNative(nativeHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void enqueueBufferNative(long nativeHandle, HardwareBuffer hardwareBuffer, long timestampNs, int rotationDegree) {
            VexFwkSurfaceWriterNative.enqueueBufferNative(nativeHandle, hardwareBuffer, timestampNs, rotationDegree);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void freeHandleNative(long nativeHandle) {
            VexFwkSurfaceWriterNative.freeHandleNative(nativeHandle);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void cancelBufferNative(long j11, HardwareBuffer hardwareBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void configureNative(long j11, Surface surface, int i11, int i12, int i13, int i14);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createHandleNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native HardwareBuffer dequeueBufferNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void enqueueBufferNative(long j11, HardwareBuffer hardwareBuffer, long j12, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void freeHandleNative(long j11);

    public final void cancelBuffer(HardwareBuffer hardwareBuffer) {
        AbstractC6405j.m14278f(hardwareBuffer, "hardwareBuffer");
        INSTANCE.cancelBufferNative(this.nativeHandle, hardwareBuffer);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i11 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i12 = 0; i12 < readHoldCount; i12++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.isClosed = true;
            INSTANCE.freeHandleNative(this.nativeHandle);
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
        } finally {
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
        }
    }

    public final void configure(Surface surface, int width, int height, int format, int maxBufferCount) {
        AbstractC6405j.m14278f(surface, "surface");
        INSTANCE.configureNative(this.nativeHandle, surface, width, height, format, maxBufferCount);
    }

    public final HardwareBuffer dequeueBuffer() {
        HardwareBuffer hardwareBufferDequeueBufferNative;
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        try {
            if (this.isClosed) {
                Log.w(TAG, "dequeueImage called after close");
                hardwareBufferDequeueBufferNative = null;
            } else {
                hardwareBufferDequeueBufferNative = INSTANCE.dequeueBufferNative(this.nativeHandle);
            }
            return hardwareBufferDequeueBufferNative;
        } finally {
            lock.unlock();
        }
    }

    public final void enqueueBuffer(HardwareBuffer hardwareBuffer, long timestampNs, int rotationDegree) {
        AbstractC6405j.m14278f(hardwareBuffer, "hardwareBuffer");
        INSTANCE.enqueueBufferNative(this.nativeHandle, hardwareBuffer, timestampNs, rotationDegree);
    }
}
