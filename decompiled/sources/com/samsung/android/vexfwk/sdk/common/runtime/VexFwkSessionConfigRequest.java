package com.samsung.android.vexfwk.sdk.common.runtime;

import android.view.Surface;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.session.VexFwkStreamInoutDirection;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6862k;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00060\u0002j\u0002`\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010 \u001a\u00020!H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\u00128B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest;", "Lkotlin/AutoCloseable;", "Ljava/lang/AutoCloseable;", "<init>", "()V", "nativeHandle", "", "getNativeHandle", "()J", "setNativeHandle", "(J)V", "value", "", "usecaseId", "getUsecaseId", "()I", "setUsecaseId", "(I)V", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "configMetadata", "getConfigMetadata", "()Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "setConfigMetadata", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;)V", "streamsCached", "", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkStream;", "streams", "getStreams", "()Ljava/util/List;", "setStreams", "(Ljava/util/List;)V", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "Companion", "Builder", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSessionConfigRequest implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private long nativeHandle = INSTANCE.createNative();
    private List<VexFwkStream> streamsCached;

    @Metadata(m14255d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u000bJ)\u0010\u0010\u001a\u00020\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011JO\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJO\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010\u001eJO\u0010\"\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Builder;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "", CommandContract.KEY_ACTION, "setConfigMetadata", "(Lkotlin/jvm/functions/Function1;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Builder;", "metadata", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Builder;", "T", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "key", "value", "addMetadataValue", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;Ljava/lang/Object;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Builder;", "", "id", "Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "streamType", "Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "usage", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "format", "Landroid/view/Surface;", "surface", "addInputStream", "(ILcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;IIILandroid/view/Surface;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Builder;", "addOutputStream", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "inoutDirection", "addStream", "(ILcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;Lcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;IIILandroid/view/Surface;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Builder;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest;", "build", "()Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest;", "configMetadata", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkStream;", "streams", "Ljava/util/List;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        private VexFwkMetadataNative configMetadata;
        private List<VexFwkStream> streams = new ArrayList();

        public static /* synthetic */ Builder addInputStream$default(Builder builder, int i11, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, int i12, int i13, int i14, Surface surface, int i15, Object obj) {
            if ((i15 & 8) != 0) {
                i12 = -1;
            }
            if ((i15 & 16) != 0) {
                i13 = -1;
            }
            if ((i15 & 32) != 0) {
                i14 = -1;
            }
            if ((i15 & 64) != 0) {
                surface = null;
            }
            return builder.addInputStream(i11, vexFwkStreamType, vexFwkStreamUsage, i12, i13, i14, surface);
        }

        public static /* synthetic */ Builder addOutputStream$default(Builder builder, int i11, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, int i12, int i13, int i14, Surface surface, int i15, Object obj) {
            if ((i15 & 8) != 0) {
                i12 = -1;
            }
            if ((i15 & 16) != 0) {
                i13 = -1;
            }
            if ((i15 & 32) != 0) {
                i14 = -1;
            }
            if ((i15 & 64) != 0) {
                surface = null;
            }
            return builder.addOutputStream(i11, vexFwkStreamType, vexFwkStreamUsage, i12, i13, i14, surface);
        }

        public final Builder addInputStream(int id2, VexFwkStreamType streamType, VexFwkStreamUsage usage, int width, int height, int format, Surface surface) {
            AbstractC6405j.m14278f(streamType, "streamType");
            AbstractC6405j.m14278f(usage, "usage");
            return addStream(id2, VexFwkStreamInoutDirection.IN, streamType, usage, width, height, format, surface);
        }

        public final <T> Builder addMetadataValue(VexFwkMetadataKey<T> key, T value) {
            AbstractC6405j.m14278f(key, "key");
            VexFwkMetadataNative vexFwkMetadataNative = this.configMetadata;
            if (vexFwkMetadataNative == null) {
                vexFwkMetadataNative = new VexFwkMetadataNative();
                this.configMetadata = vexFwkMetadataNative;
            }
            vexFwkMetadataNative.set(key, value);
            return this;
        }

        public final Builder addOutputStream(int id2, VexFwkStreamType streamType, VexFwkStreamUsage usage, int width, int height, int format, Surface surface) {
            AbstractC6405j.m14278f(streamType, "streamType");
            AbstractC6405j.m14278f(usage, "usage");
            return addStream(id2, VexFwkStreamInoutDirection.OUT, streamType, usage, width, height, format, surface);
        }

        public final Builder addStream(int id2, VexFwkStreamInoutDirection inoutDirection, VexFwkStreamType streamType, VexFwkStreamUsage usage, int width, int height, int format, Surface surface) {
            AbstractC6405j.m14278f(inoutDirection, "inoutDirection");
            AbstractC6405j.m14278f(streamType, "streamType");
            AbstractC6405j.m14278f(usage, "usage");
            List<VexFwkStream> list = this.streams;
            VexFwkStream vexFwkStream = new VexFwkStream();
            vexFwkStream.setId(id2);
            vexFwkStream.setInoutDirection(inoutDirection);
            vexFwkStream.setStreamType(streamType);
            vexFwkStream.setUsage(usage);
            vexFwkStream.setWidth(width);
            vexFwkStream.setHeight(height);
            vexFwkStream.setFormat(format);
            vexFwkStream.setSurface(surface);
            list.add(vexFwkStream);
            return this;
        }

        public final VexFwkSessionConfigRequest build() {
            VexFwkSessionConfigRequest vexFwkSessionConfigRequest = new VexFwkSessionConfigRequest();
            vexFwkSessionConfigRequest.setConfigMetadata(this.configMetadata);
            vexFwkSessionConfigRequest.setStreams(this.streams);
            return vexFwkSessionConfigRequest;
        }

        public final Builder setConfigMetadata(Function1 action) {
            AbstractC6405j.m14278f(action, "action");
            VexFwkMetadataNative vexFwkMetadataNative = new VexFwkMetadataNative();
            action.invoke(vexFwkMetadataNative);
            this.configMetadata = vexFwkMetadataNative;
            return this;
        }

        public final Builder setConfigMetadata(VexFwkMetadataNative metadata) {
            AbstractC6405j.m14278f(metadata, "metadata");
            this.configMetadata = metadata;
            return this;
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0083 J\u0019\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0083 J\u0019\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0083 J\u0019\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0083 ¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Companion;", "", "<init>", "()V", "createNative", "", "deleteNative", "", "configRequestHandle", "setUsecaseIdNative", "usecasdId", "", "setConfigMetadataNative", "configMetadataHandle", "setStreamsNative", "streamHandleArray", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createNative() {
            return VexFwkSessionConfigRequest.createNative();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void deleteNative(long configRequestHandle) {
            VexFwkSessionConfigRequest.deleteNative(configRequestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setConfigMetadataNative(long configRequestHandle, long configMetadataHandle) {
            VexFwkSessionConfigRequest.setConfigMetadataNative(configRequestHandle, configMetadataHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setStreamsNative(long configRequestHandle, long[] streamHandleArray) {
            VexFwkSessionConfigRequest.setStreamsNative(configRequestHandle, streamHandleArray);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setUsecaseIdNative(long configRequestHandle, int usecasdId) {
            VexFwkSessionConfigRequest.setUsecaseIdNative(configRequestHandle, usecasdId);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void deleteNative(long j11);

    private final VexFwkMetadataNative getConfigMetadata() {
        throw new C6862k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConfigMetadata(VexFwkMetadataNative vexFwkMetadataNative) {
        if (vexFwkMetadataNative != null) {
            INSTANCE.setConfigMetadataNative(this.nativeHandle, vexFwkMetadataNative.getNativeHandle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setConfigMetadataNative(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setStreamsNative(long j11, long[] jArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setUsecaseIdNative(long j11, int i11);

    @Override // java.lang.AutoCloseable
    public void close() {
        List<VexFwkStream> list = this.streamsCached;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((VexFwkStream) it.next()).close();
            }
        }
        this.streamsCached = null;
        long j11 = this.nativeHandle;
        if (j11 != 0) {
            INSTANCE.deleteNative(j11);
            this.nativeHandle = 0L;
        }
    }

    public final long getNativeHandle() {
        return this.nativeHandle;
    }

    public final List<VexFwkStream> getStreams() {
        List<VexFwkStream> list = this.streamsCached;
        return list == null ? C7339v.f30921a : list;
    }

    public final int getUsecaseId() {
        throw new C6862k();
    }

    public final void setNativeHandle(long j11) {
        this.nativeHandle = j11;
    }

    public final void setStreams(List<VexFwkStream> value) {
        AbstractC6405j.m14278f(value, "value");
        this.streamsCached = value;
        Companion companion = INSTANCE;
        long j11 = this.nativeHandle;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((VexFwkStream) it.next()).getNativeHandle()));
        }
        companion.setStreamsNative(j11, AbstractC7332o.m15764w0(arrayList));
    }

    public final void setUsecaseId(int i11) {
        INSTANCE.setUsecaseIdNative(this.nativeHandle, i11);
    }
}
