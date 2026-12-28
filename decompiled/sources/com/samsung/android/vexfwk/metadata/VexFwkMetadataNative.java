package com.samsung.android.vexfwk.metadata;

import android.hardware.HardwareBuffer;
import android.util.Log;
import androidx.core.util.Supplier;
import com.samsung.android.lib.episode.EternalContract;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001+B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bB\u0013\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\u000bJ$\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018H\u0086\u0002¢\u0006\u0002\u0010\u0019J*\u0010\u001a\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u00182\u0006\u0010\f\u001a\u0002H\u0016H\u0086\u0002¢\u0006\u0002\u0010\u001cJ-\u0010\u001d\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00160\u001f¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018¢\u0006\u0002\u0010\u0019J\b\u0010\"\u001a\u0004\u0018\u00010#J\b\u0010$\u001a\u0004\u0018\u00010\nJ\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020&J\u0006\u0010)\u001a\u00020\u0000J\b\u0010*\u001a\u00020\u001bH\u0004R\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000f¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "", "<init>", "()V", "other", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;)V", "rawHandle", "", "(J)V", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "(Landroid/hardware/HardwareBuffer;)V", "value", "nativeHandle", "getNativeHandle", "()J", "getRawHandle", "bufferSize", "getBufferSize", "bufferCompactSize", "getBufferCompactSize", "get", "T", "key", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;)Ljava/lang/Object;", "set", "", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;Ljava/lang/Object;)V", "getOrElse", EternalContract.ATTRIBUTE_DEFAULT_VALUE, "Landroidx/core/util/Supplier;", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;Landroidx/core/util/Supplier;)Ljava/lang/Object;", "getOrThrow", "copyToByteArray", "", "copyToHardwareBuffer", "lock", "Ljava/nio/ByteBuffer;", "unlock", "buffer", "clone", "finalize", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkMetadataNative {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkMetadataNative";
    private long nativeHandle;

    @Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\b\u001a\u00020\tH\u0083 J\u0011\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0083 J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0011\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0011\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0019\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0083 J\u0019\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0083 J!\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0015H\u0083 J\u0019\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0083 J\u0011\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0005H\u0083 J\u0019\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0005H\u0083 J\u0011\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0019\u0010\u001f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001eH\u0083 J\u0013\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0013\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0011\u0010$\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0011\u0010%\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0083 J\u0011\u0010&\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0015H\u0083 J\u0011\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020#H\u0083 J\u0018\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0007J\u0018\u0010-\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020+H\u0007J\u0010\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u0005H\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u00060"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "createMetadataNative", "", "cloneMetadataNative", "other", "freeMetadataNative", "", "src", "getBufferSizeNative", "getBufferCompactSizeNative", "swapNative", "updateNative", "dst", "readValuesNative", "", "tag", "", "writeValuesNative", "getTypeFromTagLocalNative", "getTagFromKeyNative", "key", "getTagFromKeyLocalNative", "getAndLockByteBufferNative", "Ljava/nio/ByteBuffer;", "unlockByteBufferNative", "buffer", "copyToByteArrayNative", "copyToHardwareBufferNative", "Landroid/hardware/HardwareBuffer;", "cloneMetadataRawNative", "getRawHandleNative", "cloneMetadataFromByteArrayNative", "cloneMetadataFromHardwareBufferNative", "hardwareBuffer", "swap", "a", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "b", "update", "getTag", "keyName", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final long cloneMetadataFromByteArrayNative(byte[] src) {
            return VexFwkMetadataNative.cloneMetadataFromByteArrayNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long cloneMetadataFromHardwareBufferNative(HardwareBuffer hardwareBuffer) {
            return VexFwkMetadataNative.cloneMetadataFromHardwareBufferNative(hardwareBuffer);
        }

        private final long cloneMetadataNative(long other) {
            return VexFwkMetadataNative.cloneMetadataNative(other);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @InterfaceC6854c
        public final long cloneMetadataRawNative(long src) {
            return VexFwkMetadataNative.cloneMetadataRawNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] copyToByteArrayNative(long src) {
            return VexFwkMetadataNative.copyToByteArrayNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HardwareBuffer copyToHardwareBufferNative(long src) {
            return VexFwkMetadataNative.copyToHardwareBufferNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createMetadataNative() {
            return VexFwkMetadataNative.createMetadataNative();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void freeMetadataNative(long src) {
            VexFwkMetadataNative.freeMetadataNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ByteBuffer getAndLockByteBufferNative(long src) {
            return VexFwkMetadataNative.getAndLockByteBufferNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long getBufferCompactSizeNative(long src) {
            return VexFwkMetadataNative.getBufferCompactSizeNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long getBufferSizeNative(long src) {
            return VexFwkMetadataNative.getBufferSizeNative(src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @InterfaceC6854c
        public final long getRawHandleNative(long src) {
            return VexFwkMetadataNative.getRawHandleNative(src);
        }

        @InterfaceC6854c
        private final int getTagFromKeyLocalNative(long src, String key) {
            return VexFwkMetadataNative.getTagFromKeyLocalNative(src, key);
        }

        private final int getTagFromKeyNative(String key) {
            return VexFwkMetadataNative.getTagFromKeyNative(key);
        }

        private final int getTypeFromTagLocalNative(long src, int tag) {
            return VexFwkMetadataNative.getTypeFromTagLocalNative(src, tag);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] readValuesNative(long src, int tag) {
            return VexFwkMetadataNative.readValuesNative(src, tag);
        }

        private final void swapNative(long src, long other) {
            VexFwkMetadataNative.swapNative(src, other);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void unlockByteBufferNative(long src, ByteBuffer buffer) {
            VexFwkMetadataNative.unlockByteBufferNative(src, buffer);
        }

        private final void updateNative(long dst, long src) {
            VexFwkMetadataNative.updateNative(dst, src);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void writeValuesNative(long dst, int tag, byte[] src) {
            VexFwkMetadataNative.writeValuesNative(dst, tag, src);
        }

        public final int getTag(String keyName) {
            AbstractC6405j.m14278f(keyName, "keyName");
            return getTagFromKeyNative(keyName);
        }

        public final void swap(VexFwkMetadataNative a11, VexFwkMetadataNative b9) {
            AbstractC6405j.m14278f(a11, "a");
            AbstractC6405j.m14278f(b9, "b");
            swapNative(a11.getNativeHandle(), b9.getNativeHandle());
        }

        public final void update(VexFwkMetadataNative dst, VexFwkMetadataNative src) {
            AbstractC6405j.m14278f(dst, "dst");
            AbstractC6405j.m14278f(src, "src");
            updateNative(dst.getNativeHandle(), src.getNativeHandle());
        }

        private Companion() {
        }
    }

    public VexFwkMetadataNative() {
        this(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long cloneMetadataFromByteArrayNative(byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long cloneMetadataFromHardwareBufferNative(HardwareBuffer hardwareBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long cloneMetadataNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC6854c
    public static final native long cloneMetadataRawNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native byte[] copyToByteArrayNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native HardwareBuffer copyToHardwareBufferNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createMetadataNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void freeMetadataNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native ByteBuffer getAndLockByteBufferNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long getBufferCompactSizeNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long getBufferSizeNative(long j11);

    private final long getRawHandle() {
        return INSTANCE.getRawHandleNative(this.nativeHandle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC6854c
    public static final native long getRawHandleNative(long j11);

    public static final int getTag(String str) {
        return INSTANCE.getTag(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC6854c
    public static final native int getTagFromKeyLocalNative(long j11, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getTagFromKeyNative(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getTypeFromTagLocalNative(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native byte[] readValuesNative(long j11, int i11);

    public static final void swap(VexFwkMetadataNative vexFwkMetadataNative, VexFwkMetadataNative vexFwkMetadataNative2) {
        INSTANCE.swap(vexFwkMetadataNative, vexFwkMetadataNative2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void swapNative(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void unlockByteBufferNative(long j11, ByteBuffer byteBuffer);

    public static final void update(VexFwkMetadataNative vexFwkMetadataNative, VexFwkMetadataNative vexFwkMetadataNative2) {
        INSTANCE.update(vexFwkMetadataNative, vexFwkMetadataNative2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void updateNative(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void writeValuesNative(long j11, int i11, byte[] bArr);

    public final VexFwkMetadataNative clone() {
        return new VexFwkMetadataNative(this);
    }

    public final byte[] copyToByteArray() {
        return INSTANCE.copyToByteArrayNative(this.nativeHandle);
    }

    public final HardwareBuffer copyToHardwareBuffer() {
        return INSTANCE.copyToHardwareBufferNative(this.nativeHandle);
    }

    public final void finalize() {
        Object objM20541a;
        try {
            long j11 = this.nativeHandle;
            if (0 != j11) {
                INSTANCE.freeMetadataNative(j11);
            }
            this.nativeHandle = 0L;
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (Result.m14262a(objM20541a) != null) {
            Log.e(TAG, "Failed to finalize VexFwkMetadataNativeKot");
        }
    }

    public final <T> T get(VexFwkMetadataKey<T> key) {
        AbstractC6405j.m14278f(key, "key");
        byte[] valuesNative = INSTANCE.readValuesNative(this.nativeHandle, key.getTag());
        if (valuesNative == null) {
            return null;
        }
        return key.getConverter().from(valuesNative);
    }

    public final long getBufferCompactSize() {
        return INSTANCE.getBufferCompactSizeNative(this.nativeHandle);
    }

    public final long getBufferSize() {
        return INSTANCE.getBufferSizeNative(this.nativeHandle);
    }

    public final long getNativeHandle() {
        return this.nativeHandle;
    }

    public final <T> T getOrElse(VexFwkMetadataKey<T> key, Supplier defaultValue) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(defaultValue, "defaultValue");
        T t5 = (T) get(key);
        return t5 == null ? (T) defaultValue.get() : t5;
    }

    public final <T> T getOrThrow(VexFwkMetadataKey<T> key) {
        AbstractC6405j.m14278f(key, "key");
        T t5 = (T) get(key);
        if (t5 != null) {
            return t5;
        }
        throw new IllegalArgumentException("Missing metadata key: " + key);
    }

    public final ByteBuffer lock() {
        return INSTANCE.getAndLockByteBufferNative(this.nativeHandle);
    }

    public final <T> void set(VexFwkMetadataKey<T> key, T value) {
        AbstractC6405j.m14278f(key, "key");
        INSTANCE.writeValuesNative(this.nativeHandle, key.getTag(), key.getConverter().mo9746to(value));
    }

    public final void unlock(ByteBuffer buffer) {
        AbstractC6405j.m14278f(buffer, "buffer");
        INSTANCE.unlockByteBufferNative(this.nativeHandle, buffer);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VexFwkMetadataNative(VexFwkMetadataNative other) {
        this(other.getRawHandle());
        AbstractC6405j.m14278f(other, "other");
    }

    public VexFwkMetadataNative(long j11) {
        long jCloneMetadataRawNative;
        if (j11 == 0) {
            jCloneMetadataRawNative = INSTANCE.createMetadataNative();
        } else {
            jCloneMetadataRawNative = INSTANCE.cloneMetadataRawNative(j11);
        }
        this.nativeHandle = jCloneMetadataRawNative;
        if (0 == jCloneMetadataRawNative) {
            throw new OutOfMemoryError("Failed to allocate native VexFwkMetadata.");
        }
    }

    public VexFwkMetadataNative(HardwareBuffer hardwareBuffer) {
        long jCloneMetadataFromHardwareBufferNative;
        if (hardwareBuffer == null) {
            jCloneMetadataFromHardwareBufferNative = INSTANCE.createMetadataNative();
        } else if (hardwareBuffer.getFormat() == 33) {
            jCloneMetadataFromHardwareBufferNative = INSTANCE.cloneMetadataFromHardwareBufferNative(hardwareBuffer);
        } else {
            throw new RuntimeException(AbstractC8471a.m17545f(hardwareBuffer.getFormat(), "Only BLOB format is supported for metadata input. : format="));
        }
        this.nativeHandle = jCloneMetadataFromHardwareBufferNative;
        if (0 == jCloneMetadataFromHardwareBufferNative) {
            throw new OutOfMemoryError("Failed to allocate native VexFwkMetadata.");
        }
    }
}
