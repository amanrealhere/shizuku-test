package com.samsung.android.vexfwk.surface;

import android.view.Surface;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\tJ&\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0007J\b\u0010\u0013\u001a\u00020\tH\u0004R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/surface/VexFwkSurfaceNative;", "", "surface", "Landroid/view/Surface;", "<init>", "(Landroid/view/Surface;)V", "nativeHandle", "", "configureSurface", "", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "rotationDegree", "releaseSurface", "queueBufferWithCopy", "buffer", "Ljava/nio/ByteBuffer;", "timestampNs", "finalize", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSurfaceNative {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long nativeHandle;

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0083 J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0083 J\u0011\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0083 J1\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0005H\u0083 ¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/surface/VexFwkSurfaceNative$Companion;", "", "<init>", "()V", "createHandleNative", "", "surface", "Landroid/view/Surface;", "freeHandleNative", "", "nativeHandle", "configureSurfaceNative", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "rotationDegree", "releaseSurfaceNative", "queueBufferWithCopyNative", "buffer", "Ljava/nio/ByteBuffer;", "timestampNs", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void configureSurfaceNative(long nativeHandle, int width, int height, int rotationDegree) {
            VexFwkSurfaceNative.configureSurfaceNative(nativeHandle, width, height, rotationDegree);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createHandleNative(Surface surface) {
            return VexFwkSurfaceNative.createHandleNative(surface);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void freeHandleNative(long nativeHandle) {
            VexFwkSurfaceNative.freeHandleNative(nativeHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void queueBufferWithCopyNative(long nativeHandle, ByteBuffer buffer, int width, int height, long timestampNs) {
            VexFwkSurfaceNative.queueBufferWithCopyNative(nativeHandle, buffer, width, height, timestampNs);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void releaseSurfaceNative(long nativeHandle) {
            VexFwkSurfaceNative.releaseSurfaceNative(nativeHandle);
        }

        private Companion() {
        }
    }

    public VexFwkSurfaceNative(Surface surface) {
        AbstractC6405j.m14278f(surface, "surface");
        this.nativeHandle = INSTANCE.createHandleNative(surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void configureSurfaceNative(long j11, int i11, int i12, int i13);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createHandleNative(Surface surface);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void freeHandleNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void queueBufferWithCopyNative(long j11, ByteBuffer byteBuffer, int i11, int i12, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void releaseSurfaceNative(long j11);

    public final void configureSurface(int width, int height, int rotationDegree) {
        INSTANCE.configureSurfaceNative(this.nativeHandle, width, height, rotationDegree);
    }

    public final void finalize() {
        INSTANCE.freeHandleNative(this.nativeHandle);
    }

    public final void queueBufferWithCopy(ByteBuffer buffer, int width, int height, long timestampNs) {
        AbstractC6405j.m14278f(buffer, "buffer");
        INSTANCE.queueBufferWithCopyNative(this.nativeHandle, buffer, width, height, timestampNs);
    }

    public final void releaseSurface() {
        INSTANCE.releaseSurfaceNative(this.nativeHandle);
    }
}
