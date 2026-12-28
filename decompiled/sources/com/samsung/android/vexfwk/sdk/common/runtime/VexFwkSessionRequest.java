package com.samsung.android.vexfwk.sdk.common.runtime;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6862k;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 <2\u00060\u0001j\u0002`\u0002:\u0005<=>?@B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J!\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000e\u0010\rJ!\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0007R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010*\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b\u0010\u0010)R0\u00100\u001a\b\u0012\u0004\u0012\u00020\u001a0+2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0+2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R(\u00109\u001a\u0004\u0018\u0001042\b\u0010!\u001a\u0004\u0018\u0001048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0011\u0010;\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b:\u0010\u0013¨\u0006A"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "", "nativeHandle", "(J)V", "Lkotlin/Function1;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$BufferSetter;", "", CommandContract.KEY_ACTION, "setInputBuffer", "(Lkotlin/jvm/functions/Function1;)V", "setOutputBuffer", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "setSettingMetadata", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "awaitTotalResult", "()Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", ExtensionConst.VALUE_SCS_OP_CLOSE, "J", "getNativeHandle", "()J", "setNativeHandle", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "inputBuffersCached", "Ljava/util/LinkedList;", "outputBuffersCached", "totalResultCached", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "", "value", "getRequestFrameNumber", "()I", "setRequestFrameNumber", "(I)V", "requestFrameNumber", "getSettingMetadata", "()Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;)V", "settingMetadata", "", "getInputBuffers", "()Ljava/util/List;", "setInputBuffers", "(Ljava/util/List;)V", "inputBuffers", "getOutputBuffers", "setOutputBuffers", "outputBuffers", "Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;", "getCallback", "()Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;", "setCallback", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;)V", "callback", "getTotalResult", "totalResult", "Companion", "Builder", "Sync", "Async", "BufferSetter", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class VexFwkSessionRequest implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LinkedList<VexFwkBuffer> inputBuffersCached;
    private long nativeHandle;
    private final LinkedList<VexFwkBuffer> outputBuffersCached;
    private VexFwkSessionTotalResult totalResultCached;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Async;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<init>", "()V", "Builder", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Async extends VexFwkSessionRequest {

        @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Async$Builder;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "<init>", "()V", "callback", "Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;", "setCallback", "build", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Async;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Builder extends Builder {
            private IVexFwkSessionCallback callback;

            public final Async build() {
                Async async = new Async();
                async.setSettingMetadata(getSettingMetadata());
                async.setInputBuffers(getInputBuffers());
                async.setOutputBuffers(getOutputBuffers());
                IVexFwkSessionCallback iVexFwkSessionCallback = this.callback;
                if (iVexFwkSessionCallback != null) {
                    async.setCallback(iVexFwkSessionCallback);
                    return async;
                }
                AbstractC6405j.m14283k("callback");
                throw null;
            }

            public final Builder setCallback(IVexFwkSessionCallback callback) {
                AbstractC6405j.m14278f(callback, "callback");
                this.callback = callback;
                return this;
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0005¢\u0006\u0002\u0010\tJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$BufferSetter;", "", "<init>", "()V", "add", "T", "streamId", "", "buffer", "(ILjava/lang/Object;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$BufferSetter;", "isNotEmpty", "", "release", "", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "buffers", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class BufferSetter {
        private final List<VexFwkBuffer> buffers = new ArrayList();

        public final <T> BufferSetter add(int streamId, T buffer) {
            this.buffers.add(VexFwkBuffer.INSTANCE.from(streamId, buffer));
            return this;
        }

        public final boolean isNotEmpty() {
            return !this.buffers.isEmpty();
        }

        public final List<VexFwkBuffer> release() {
            List<VexFwkBuffer> listM15762v0 = AbstractC7332o.m15762v0(this.buffers);
            this.buffers.clear();
            return listM15762v0;
        }

        public final BufferSetter add(int streamId) {
            this.buffers.add(VexFwkBuffer.INSTANCE.from(streamId));
            return this;
        }
    }

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "", "<init>", "()V", "inputBuffers", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "getInputBuffers", "()Ljava/util/LinkedList;", "outputBuffers", "getOutputBuffers", "settingMetadata", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "getSettingMetadata", "()Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "setSettingMetadata", "(Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;)V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Builder {
        private final LinkedList<VexFwkBuffer> inputBuffers = new LinkedList<>();
        private final LinkedList<VexFwkBuffer> outputBuffers = new LinkedList<>();
        private VexFwkMetadataNative settingMetadata;

        public final LinkedList<VexFwkBuffer> getInputBuffers() {
            return this.inputBuffers;
        }

        public final LinkedList<VexFwkBuffer> getOutputBuffers() {
            return this.outputBuffers;
        }

        public final VexFwkMetadataNative getSettingMetadata() {
            return this.settingMetadata;
        }

        public final void setSettingMetadata(VexFwkMetadataNative vexFwkMetadataNative) {
            this.settingMetadata = vexFwkMetadataNative;
        }
    }

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0083 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0005H\u0083 J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0083 J\u0019\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0083 J\u0019\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0083 J\u0019\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0083 J\u0019\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0083 J\u0011\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0005H\u0083 ¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Companion;", "", "<init>", "()V", "createNative", "", "cloneNative", "requestHandle", "deleteNative", "", "getRequestNumberNative", "", "setSettingMetadataNative", "settingMetadataHandle", "setInputBuffersNative", "bufferHandleArray", "", "setOutputBuffersNative", "setCallbackNative", "callback", "Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;", "awaitTotalResultNative", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VexFwkSessionTotalResult awaitTotalResultNative(long requestHandle) {
            return VexFwkSessionRequest.awaitTotalResultNative(requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long cloneNative(long requestHandle) {
            return VexFwkSessionRequest.cloneNative(requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createNative() {
            return VexFwkSessionRequest.createNative();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void deleteNative(long requestHandle) {
            VexFwkSessionRequest.deleteNative(requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getRequestNumberNative(long requestHandle) {
            return VexFwkSessionRequest.getRequestNumberNative(requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setCallbackNative(long requestHandle, IVexFwkSessionCallback callback) {
            VexFwkSessionRequest.setCallbackNative(requestHandle, callback);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setInputBuffersNative(long requestHandle, long[] bufferHandleArray) {
            VexFwkSessionRequest.setInputBuffersNative(requestHandle, bufferHandleArray);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setOutputBuffersNative(long requestHandle, long[] bufferHandleArray) {
            VexFwkSessionRequest.setOutputBuffersNative(requestHandle, bufferHandleArray);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setSettingMetadataNative(long requestHandle, long settingMetadataHandle) {
            VexFwkSessionRequest.setSettingMetadataNative(requestHandle, settingMetadataHandle);
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Sync;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<init>", "()V", "Builder", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Sync extends VexFwkSessionRequest {

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Sync$Builder;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "<init>", "()V", "build", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Sync;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Builder extends Builder {
            public final Sync build() {
                Sync sync = new Sync();
                sync.setSettingMetadata(getSettingMetadata());
                sync.setInputBuffers(getInputBuffers());
                sync.setOutputBuffers(getOutputBuffers());
                return sync;
            }
        }
    }

    public VexFwkSessionRequest() {
        this.inputBuffersCached = new LinkedList<>();
        this.outputBuffersCached = new LinkedList<>();
        this.nativeHandle = INSTANCE.createNative();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native VexFwkSessionTotalResult awaitTotalResultNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long cloneNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void deleteNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int getRequestNumberNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setCallbackNative(long j11, IVexFwkSessionCallback iVexFwkSessionCallback);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setInputBuffersNative(long j11, long[] jArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setOutputBuffersNative(long j11, long[] jArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setSettingMetadataNative(long j11, long j12);

    public final VexFwkSessionTotalResult awaitTotalResult() {
        return INSTANCE.awaitTotalResultNative(this.nativeHandle);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Iterator<T> it = this.inputBuffersCached.iterator();
        while (it.hasNext()) {
            ((VexFwkBuffer) it.next()).close();
        }
        this.inputBuffersCached.clear();
        Iterator<T> it2 = this.outputBuffersCached.iterator();
        while (it2.hasNext()) {
            ((VexFwkBuffer) it2.next()).close();
        }
        this.outputBuffersCached.clear();
        VexFwkSessionTotalResult vexFwkSessionTotalResult = this.totalResultCached;
        if (vexFwkSessionTotalResult != null) {
            vexFwkSessionTotalResult.close();
        }
        this.totalResultCached = null;
        long j11 = this.nativeHandle;
        if (j11 != 0) {
            INSTANCE.deleteNative(j11);
            this.nativeHandle = 0L;
        }
    }

    public final IVexFwkSessionCallback getCallback() {
        throw new C6862k();
    }

    public final List<VexFwkBuffer> getInputBuffers() {
        return this.inputBuffersCached;
    }

    public final long getNativeHandle() {
        return this.nativeHandle;
    }

    public final List<VexFwkBuffer> getOutputBuffers() {
        return this.outputBuffersCached;
    }

    public final int getRequestFrameNumber() {
        return INSTANCE.getRequestNumberNative(this.nativeHandle);
    }

    public final VexFwkMetadataNative getSettingMetadata() {
        throw new C6862k();
    }

    public final VexFwkSessionTotalResult getTotalResult() {
        VexFwkSessionTotalResult vexFwkSessionTotalResult = this.totalResultCached;
        if (vexFwkSessionTotalResult != null) {
            return vexFwkSessionTotalResult;
        }
        VexFwkSessionTotalResult vexFwkSessionTotalResultAwaitTotalResultNative = INSTANCE.awaitTotalResultNative(this.nativeHandle);
        this.totalResultCached = vexFwkSessionTotalResultAwaitTotalResultNative;
        return vexFwkSessionTotalResultAwaitTotalResultNative;
    }

    public final void setCallback(IVexFwkSessionCallback iVexFwkSessionCallback) {
        if (iVexFwkSessionCallback != null) {
            INSTANCE.setCallbackNative(this.nativeHandle, iVexFwkSessionCallback);
        }
    }

    public final void setInputBuffer(Function1 action) {
        AbstractC6405j.m14278f(action, "action");
        BufferSetter bufferSetter = new BufferSetter();
        action.invoke(bufferSetter);
        if (bufferSetter.isNotEmpty()) {
            setInputBuffers(bufferSetter.release());
        }
    }

    public final void setInputBuffers(List<? extends VexFwkBuffer> value) {
        AbstractC6405j.m14278f(value, "value");
        this.inputBuffersCached.addAll(value);
        Companion companion = INSTANCE;
        long j11 = this.nativeHandle;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((VexFwkBuffer) it.next()).getNativeHandle()));
        }
        companion.setInputBuffersNative(j11, AbstractC7332o.m15764w0(arrayList));
    }

    public final void setNativeHandle(long j11) {
        this.nativeHandle = j11;
    }

    public final void setOutputBuffer(Function1 action) {
        AbstractC6405j.m14278f(action, "action");
        BufferSetter bufferSetter = new BufferSetter();
        action.invoke(bufferSetter);
        if (bufferSetter.isNotEmpty()) {
            setOutputBuffers(bufferSetter.release());
        }
    }

    public final void setOutputBuffers(List<? extends VexFwkBuffer> value) {
        AbstractC6405j.m14278f(value, "value");
        this.outputBuffersCached.addAll(value);
        Companion companion = INSTANCE;
        long j11 = this.nativeHandle;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((VexFwkBuffer) it.next()).getNativeHandle()));
        }
        companion.setOutputBuffersNative(j11, AbstractC7332o.m15764w0(arrayList));
    }

    public final void setRequestFrameNumber(int i11) {
        throw new C6862k();
    }

    public final void setSettingMetadata(VexFwkMetadataNative vexFwkMetadataNative) {
        if (vexFwkMetadataNative != null) {
            INSTANCE.setSettingMetadataNative(this.nativeHandle, vexFwkMetadataNative.getNativeHandle());
        }
    }

    public final void setSettingMetadata(Function1 action) {
        AbstractC6405j.m14278f(action, "action");
        VexFwkMetadataNative vexFwkMetadataNative = new VexFwkMetadataNative();
        action.invoke(vexFwkMetadataNative);
        setSettingMetadata(vexFwkMetadataNative);
    }

    public VexFwkSessionRequest(long j11) {
        this.inputBuffersCached = new LinkedList<>();
        this.outputBuffersCached = new LinkedList<>();
        this.nativeHandle = INSTANCE.cloneNative(j11);
    }
}
