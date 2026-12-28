package com.samsung.android.vexfwk.sdk.common.runtime;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.media.Image;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmap;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import p115e8.C4206c;
import p257k3.AbstractC6317a;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001d2\u00060\u0002j\u0002`\u0001:\u0002\u001d\u001eB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0016R+\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0007R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "Lkotlin/AutoCloseable;", "Ljava/lang/AutoCloseable;", "<init>", "()V", "nativeHandle", "", "(J)V", "<set-?>", "getNativeHandle", "()J", "setNativeHandle", "nativeHandle$delegate", "Lkotlin/properties/ReadWriteProperty;", "hardwareBufferCached", "Landroid/hardware/HardwareBuffer;", "streamId", "", "getStreamId", "()I", "hardwareBuffer", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "Companion", "BitmapBuffer", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class VexFwkBuffer implements AutoCloseable {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {AbstractC6416u.f28156a.mo14290e(new C6407l(VexFwkBuffer.class, "nativeHandle", "getNativeHandle()J", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HardwareBuffer hardwareBufferCached;

    /* JADX INFO: renamed from: nativeHandle$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty nativeHandle = new C4206c((char) 0, 7);

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer$BitmapBuffer;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "streamId", "", "inoutBitmap", "Landroid/graphics/Bitmap;", "<init>", "(ILandroid/graphics/Bitmap;)V", "bitmapHardware", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class BitmapBuffer extends VexFwkBuffer {
        private final Bitmap bitmapHardware;
        private final Bitmap inoutBitmap;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Bitmap.Config.values().length];
                try {
                    iArr[Bitmap.Config.HARDWARE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public BitmapBuffer(int i11, Bitmap inoutBitmap) {
            Bitmap bitmapCopy;
            AbstractC6405j.m14278f(inoutBitmap, "inoutBitmap");
            this.inoutBitmap = inoutBitmap;
            Bitmap.Config config = inoutBitmap.getConfig();
            if ((config == null ? -1 : WhenMappings.$EnumSwitchMapping$0[config.ordinal()]) == 1) {
                bitmapCopy = inoutBitmap;
            } else {
                bitmapCopy = VexFwkBitmap.INSTANCE.copy(inoutBitmap, Bitmap.Config.HARDWARE, false);
                if (bitmapCopy == null) {
                    throw new IllegalStateException(AbstractC6317a.m14163g(inoutBitmap.getWidth(), inoutBitmap.getHeight(), "Failed to create hardware bitmap: ", "x"));
                }
            }
            this.bitmapHardware = bitmapCopy;
            setNativeHandle(VexFwkBuffer.INSTANCE.createBitmapNative(i11, inoutBitmap, bitmapCopy));
        }

        @Override // com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer, java.lang.AutoCloseable
        public void close() {
            super.close();
            if (this.inoutBitmap.hashCode() != this.bitmapHardware.hashCode()) {
                this.bitmapHardware.recycle();
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0083 J!\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0083 J\u0011\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0083 J\u0011\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0005H\u0083 J\u0011\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0005H\u0083 J\u0011\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005H\u0083 J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u0014\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0019H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J#\u0010\u0014\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u0002H\u001aH\u0007¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer$Companion;", "", "<init>", "()V", "createNative", "", "streamId", "", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "createBitmapNative", "bitmap", "Landroid/graphics/Bitmap;", "bitmapHardware", "cloneNative", "bufferHandle", "deleteNative", "", "getStreamIdNative", "getHardwareBufferNative", "from", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "image", "Landroid/media/Image;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer$BitmapBuffer;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer;", "T", "buffer", "(ILjava/lang/Object;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long cloneNative(long bufferHandle) {
            return VexFwkBuffer.cloneNative(bufferHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createBitmapNative(int streamId, Bitmap bitmap, Bitmap bitmapHardware) {
            return VexFwkBuffer.createBitmapNative(streamId, bitmap, bitmapHardware);
        }

        private final long createNative(int streamId, HardwareBuffer hardwareBuffer) {
            return VexFwkBuffer.createNative(streamId, hardwareBuffer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void deleteNative(long bufferHandle) {
            VexFwkBuffer.deleteNative(bufferHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HardwareBuffer getHardwareBufferNative(long bufferHandle) {
            return VexFwkBuffer.getHardwareBufferNative(bufferHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getStreamIdNative(long bufferHandle) {
            return VexFwkBuffer.getStreamIdNative(bufferHandle);
        }

        public final VexFwkBuffer from(int streamId, Image image) {
            AbstractC6405j.m14278f(image, "image");
            VexFwkBuffer vexFwkBuffer = new VexFwkBuffer();
            HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
            AbstractC6405j.m14275c(hardwareBuffer);
            try {
                Long lValueOf = Long.valueOf(VexFwkBuffer.INSTANCE.createNative(streamId, hardwareBuffer));
                AbstractC12489ke.m21999a(hardwareBuffer, null);
                vexFwkBuffer.setNativeHandle(lValueOf.longValue());
                return vexFwkBuffer;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(hardwareBuffer, th2);
                    throw th3;
                }
            }
        }

        private Companion() {
        }

        public final BitmapBuffer from(int streamId, Bitmap bitmap) {
            AbstractC6405j.m14278f(bitmap, "bitmap");
            return new BitmapBuffer(streamId, bitmap);
        }

        public final VexFwkBuffer from(int streamId, VexFwkYuvByteBuffer image) {
            AbstractC6405j.m14278f(image, "image");
            VexFwkBuffer vexFwkBuffer = new VexFwkBuffer();
            VexFwkYuvByteBuffer.PlaneLayout layout = image.getLayout();
            HardwareBuffer hardwareBufferCreate = HardwareBuffer.create(layout.getWidths()[0], layout.getHeights()[0], 35, 1, 307L);
            try {
                VexFwkHardwareBufferNative.Companion companion = VexFwkHardwareBufferNative.INSTANCE;
                AbstractC6405j.m14275c(hardwareBufferCreate);
                companion.copyFromByteBuffer(hardwareBufferCreate, layout.getBuffers(), layout.getWidths(), layout.getHeights(), layout.getStrides(), layout.getSlices(), 35);
                vexFwkBuffer.setNativeHandle(VexFwkBuffer.INSTANCE.createNative(streamId, hardwareBufferCreate));
                AbstractC12489ke.m21999a(hardwareBufferCreate, null);
                return vexFwkBuffer;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(hardwareBufferCreate, th2);
                    throw th3;
                }
            }
        }

        public final VexFwkBuffer from(int streamId) {
            VexFwkBuffer vexFwkBuffer = new VexFwkBuffer();
            vexFwkBuffer.setNativeHandle(VexFwkBuffer.INSTANCE.createNative(streamId, null));
            return vexFwkBuffer;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T> VexFwkBuffer from(int streamId, T buffer) {
            if (buffer instanceof Image) {
                return from(streamId, (Image) buffer);
            }
            if (buffer instanceof Bitmap) {
                return from(streamId, (Bitmap) buffer);
            }
            if (buffer instanceof VexFwkYuvByteBuffer) {
                return from(streamId, (VexFwkYuvByteBuffer) buffer);
            }
            throw new IllegalArgumentException("Unsupported buffer type(" + buffer + ")");
        }
    }

    public VexFwkBuffer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long cloneNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createBitmapNative(int i11, Bitmap bitmap, Bitmap bitmap2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createNative(int i11, HardwareBuffer hardwareBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void deleteNative(long j11);

    public static final BitmapBuffer from(int i11, Bitmap bitmap) {
        return INSTANCE.from(i11, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native HardwareBuffer getHardwareBufferNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getStreamIdNative(long j11);

    @Override // java.lang.AutoCloseable
    public void close() {
        HardwareBuffer hardwareBuffer = this.hardwareBufferCached;
        if (hardwareBuffer != null) {
            hardwareBuffer.close();
        }
        this.hardwareBufferCached = null;
        if (getNativeHandle() != 0) {
            INSTANCE.deleteNative(getNativeHandle());
            setNativeHandle(0L);
        }
    }

    public final Bitmap getBitmap() {
        return VexFwkHardwareBufferNative.INSTANCE.convertToBitmap(getHardwareBuffer(), 0, 0, getHardwareBuffer().getWidth(), getHardwareBuffer().getHeight());
    }

    public final HardwareBuffer getHardwareBuffer() {
        HardwareBuffer hardwareBuffer = this.hardwareBufferCached;
        if (hardwareBuffer != null) {
            return hardwareBuffer;
        }
        HardwareBuffer hardwareBufferNative = INSTANCE.getHardwareBufferNative(getNativeHandle());
        this.hardwareBufferCached = hardwareBufferNative;
        return hardwareBufferNative;
    }

    public final long getNativeHandle() {
        return ((Number) this.nativeHandle.mo11628g(this, $$delegatedProperties[0])).longValue();
    }

    public final int getStreamId() {
        return INSTANCE.getStreamIdNative(getNativeHandle());
    }

    public final void setNativeHandle(long j11) {
        this.nativeHandle.mo11622c(Long.valueOf(j11), $$delegatedProperties[0]);
    }

    public static final VexFwkBuffer from(int i11) {
        return INSTANCE.from(i11);
    }

    public static final VexFwkBuffer from(int i11, Image image) {
        return INSTANCE.from(i11, image);
    }

    public static final VexFwkBuffer from(int i11, VexFwkYuvByteBuffer vexFwkYuvByteBuffer) {
        return INSTANCE.from(i11, vexFwkYuvByteBuffer);
    }

    public VexFwkBuffer(long j11) {
        setNativeHandle(INSTANCE.cloneNative(j11));
    }

    public static final <T> VexFwkBuffer from(int i11, T t5) {
        return INSTANCE.from(i11, t5);
    }
}
