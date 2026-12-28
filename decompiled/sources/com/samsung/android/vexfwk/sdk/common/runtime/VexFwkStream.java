package com.samsung.android.vexfwk.sdk.common.runtime;

import android.view.Surface;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.session.VexFwkStreamInoutDirection;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 52\u00060\u0002j\u0002`\u0001:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u00103\u001a\u000204H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R$\u0010'\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011R$\u0010*\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R(\u0010.\u001a\u0004\u0018\u00010-2\b\u0010\u000b\u001a\u0004\u0018\u00010-8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00066"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkStream;", "Lkotlin/AutoCloseable;", "Ljava/lang/AutoCloseable;", "<init>", "()V", "nativeHandle", "", "getNativeHandle", "()J", "setNativeHandle", "(J)V", "value", "", "id", "getId", "()I", "setId", "(I)V", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "inoutDirection", "getInoutDirection", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "setInoutDirection", "(Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;)V", "Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "streamType", "getStreamType", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "setStreamType", "(Lcom/samsung/android/vexfwk/session/VexFwkStreamType;)V", "Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "usage", "getUsage", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "setUsage", "(Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;)V", IParameterKey.SRC_WIDTH, "getWidth", "setWidth", IParameterKey.SRC_HEIGHT, "getHeight", "setHeight", "format", "getFormat", "setFormat", "Landroid/view/Surface;", "surface", "getSurface", "()Landroid/view/Surface;", "setSurface", "(Landroid/view/Surface;)V", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkStream implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private long nativeHandle = INSTANCE.createNative();

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\nH\u0083 J\u0011\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nH\u0083 J\u0011\u0010\u0010\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\nH\u0083 J\u0011\u0010\u0013\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\nH\u0083 J\u0011\u0010\u0016\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\nH\u0083 J\u0011\u0010\u0019\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\nH\u0083 J\u0011\u0010\u001c\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\nH\u0083 J\u0011\u0010\u001f\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010!\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020 H\u0083 ¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkStream$Companion;", "", "<init>", "()V", "createNative", "", "deleteNative", "", "streamHandle", "getIdNative", "", "setIdNative", "id", "getInoutDirectionNative", "setInoutDirectionNative", "inoutDirection", "getStreamTypeNative", "setStreamTypeNative", "streamType", "getUsageNative", "setUsageNative", "usage", "getWidthNative", "setWidthNative", IParameterKey.SRC_WIDTH, "getHeightNative", "setHeightNative", IParameterKey.SRC_HEIGHT, "getFormatNative", "setFormatNative", "format", "getSurfaceNative", "Landroid/view/Surface;", "setSurfaceNative", "surface", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createNative() {
            return VexFwkStream.createNative();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void deleteNative(long streamHandle) {
            VexFwkStream.deleteNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getFormatNative(long streamHandle) {
            return VexFwkStream.getFormatNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getHeightNative(long streamHandle) {
            return VexFwkStream.getHeightNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getIdNative(long streamHandle) {
            return VexFwkStream.getIdNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getInoutDirectionNative(long streamHandle) {
            return VexFwkStream.getInoutDirectionNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getStreamTypeNative(long streamHandle) {
            return VexFwkStream.getStreamTypeNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Surface getSurfaceNative(long streamHandle) {
            return VexFwkStream.getSurfaceNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getUsageNative(long streamHandle) {
            return VexFwkStream.getUsageNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getWidthNative(long streamHandle) {
            return VexFwkStream.getWidthNative(streamHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setFormatNative(long streamHandle, int format) {
            VexFwkStream.setFormatNative(streamHandle, format);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setHeightNative(long streamHandle, int height) {
            VexFwkStream.setHeightNative(streamHandle, height);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setIdNative(long streamHandle, int id2) {
            VexFwkStream.setIdNative(streamHandle, id2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setInoutDirectionNative(long streamHandle, int inoutDirection) {
            VexFwkStream.setInoutDirectionNative(streamHandle, inoutDirection);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setStreamTypeNative(long streamHandle, int streamType) {
            VexFwkStream.setStreamTypeNative(streamHandle, streamType);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setSurfaceNative(long streamHandle, Surface surface) {
            VexFwkStream.setSurfaceNative(streamHandle, surface);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setUsageNative(long streamHandle, int usage) {
            VexFwkStream.setUsageNative(streamHandle, usage);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setWidthNative(long streamHandle, int width) {
            VexFwkStream.setWidthNative(streamHandle, width);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void deleteNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getFormatNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getHeightNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getIdNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getInoutDirectionNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getStreamTypeNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native Surface getSurfaceNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getUsageNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getWidthNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setFormatNative(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setHeightNative(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setIdNative(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setInoutDirectionNative(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setStreamTypeNative(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setSurfaceNative(long j11, Surface surface);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setUsageNative(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setWidthNative(long j11, int i11);

    @Override // java.lang.AutoCloseable
    public void close() {
        long j11 = this.nativeHandle;
        if (j11 != 0) {
            INSTANCE.deleteNative(j11);
            this.nativeHandle = 0L;
        }
    }

    public final int getFormat() {
        return INSTANCE.getFormatNative(this.nativeHandle);
    }

    public final int getHeight() {
        return INSTANCE.getHeightNative(this.nativeHandle);
    }

    public final int getId() {
        return INSTANCE.getIdNative(this.nativeHandle);
    }

    public final VexFwkStreamInoutDirection getInoutDirection() {
        return VexFwkStreamInoutDirection.INSTANCE.from(INSTANCE.getInoutDirectionNative(this.nativeHandle));
    }

    public final long getNativeHandle() {
        return this.nativeHandle;
    }

    public final VexFwkStreamType getStreamType() {
        return VexFwkStreamType.INSTANCE.from(INSTANCE.getStreamTypeNative(this.nativeHandle));
    }

    public final Surface getSurface() {
        return INSTANCE.getSurfaceNative(this.nativeHandle);
    }

    public final VexFwkStreamUsage getUsage() {
        return VexFwkStreamUsage.INSTANCE.from(INSTANCE.getUsageNative(this.nativeHandle));
    }

    public final int getWidth() {
        return INSTANCE.getWidthNative(this.nativeHandle);
    }

    public final void setFormat(int i11) {
        INSTANCE.setFormatNative(this.nativeHandle, i11);
    }

    public final void setHeight(int i11) {
        INSTANCE.setHeightNative(this.nativeHandle, i11);
    }

    public final void setId(int i11) {
        INSTANCE.setIdNative(this.nativeHandle, i11);
    }

    public final void setInoutDirection(VexFwkStreamInoutDirection value) {
        AbstractC6405j.m14278f(value, "value");
        INSTANCE.setInoutDirectionNative(this.nativeHandle, value.getValue());
    }

    public final void setNativeHandle(long j11) {
        this.nativeHandle = j11;
    }

    public final void setStreamType(VexFwkStreamType value) {
        AbstractC6405j.m14278f(value, "value");
        INSTANCE.setStreamTypeNative(this.nativeHandle, value.getValue());
    }

    public final void setSurface(Surface surface) {
        if (surface != null) {
            INSTANCE.setSurfaceNative(this.nativeHandle, surface);
        }
    }

    public final void setUsage(VexFwkStreamUsage value) {
        AbstractC6405j.m14278f(value, "value");
        INSTANCE.setUsageNative(this.nativeHandle, value.getValue());
    }

    public final void setWidth(int i11) {
        INSTANCE.setWidthNative(this.nativeHandle, i11);
    }
}
