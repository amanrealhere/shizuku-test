package com.samsung.android.vexfwk.sdk.common.runtime;

import android.util.Log;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.C7339v;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00060\u0002j\u0002`\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fJ\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0014\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u001cJ\u000e\u0010\u0014\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001dJ\u0006\u0010\u001f\u001a\u00020\u0013J\b\u0010 \u001a\u00020\u0013H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "Lkotlin/AutoCloseable;", "Ljava/lang/AutoCloseable;", "usecase", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "<init>", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;)V", "getUsecase", "()Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "nativeHandle", "", "configRequest", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest;", "streams", "", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkStream;", "getStreams", "()Ljava/util/List;", "configure", "", "processRequest", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "request", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Sync;", "processRequest-IoAF18A", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Sync;)Ljava/lang/Object;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkResultCode;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Async;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "cancelRequest", "flush", ExtensionConst.VALUE_SCS_OP_CLOSE, "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSession implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkSession";
    private VexFwkSessionConfigRequest configRequest;
    private long nativeHandle;
    private final VexFwkUsecase usecase;

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\b\u001a\u00020\tH\u0083 J\u0011\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0083 J\u0011\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0083 J\u0019\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0083 J\u0019\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0083 J\u0019\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0083 J\u0011\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\tH\u0083 R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "createNative", "", "createWithUsecaseNative", "usecaseId", "", "deleteNative", "", "sessionHandle", "configureNative", "configRequestHandle", "processRequestNative", "requestHandle", "cancelRequestNative", "flushNative", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int cancelRequestNative(long sessionHandle, long requestHandle) {
            return VexFwkSession.cancelRequestNative(sessionHandle, requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int configureNative(long sessionHandle, long configRequestHandle) {
            return VexFwkSession.configureNative(sessionHandle, configRequestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createNative() {
            return VexFwkSession.createNative();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long createWithUsecaseNative(int usecaseId) {
            return VexFwkSession.createWithUsecaseNative(usecaseId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void deleteNative(long sessionHandle) {
            VexFwkSession.deleteNative(sessionHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int flushNative(long sessionHandle) {
            return VexFwkSession.flushNative(sessionHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int processRequestNative(long sessionHandle, long requestHandle) {
            return VexFwkSession.processRequestNative(sessionHandle, requestHandle);
        }

        private Companion() {
        }
    }

    public VexFwkSession(VexFwkUsecase usecase) {
        AbstractC6405j.m14278f(usecase, "usecase");
        this.usecase = usecase;
        this.nativeHandle = VexFwkProvider.getNdkVersion() == 0 ? INSTANCE.createNative() : INSTANCE.createWithUsecaseNative(usecase.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int cancelRequestNative(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int configureNative(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createWithUsecaseNative(int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void deleteNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int flushNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int processRequestNative(long j11, long j12);

    public final void cancelRequest(VexFwkSessionRequest request) {
        AbstractC6405j.m14278f(request, "request");
        INSTANCE.cancelRequestNative(this.nativeHandle, request.getNativeHandle());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        VexFwkSessionConfigRequest vexFwkSessionConfigRequest = this.configRequest;
        if (vexFwkSessionConfigRequest != null) {
            vexFwkSessionConfigRequest.close();
        }
        this.configRequest = null;
        long j11 = this.nativeHandle;
        if (j11 != 0) {
            INSTANCE.deleteNative(j11);
            this.nativeHandle = 0L;
        }
    }

    public final void configure(VexFwkSessionConfigRequest configRequest) {
        AbstractC6405j.m14278f(configRequest, "configRequest");
        VexFwkSessionConfigRequest vexFwkSessionConfigRequest = this.configRequest;
        if (vexFwkSessionConfigRequest != null) {
            vexFwkSessionConfigRequest.close();
        }
        configRequest.setUsecaseId(this.usecase.getId());
        this.configRequest = configRequest;
        INSTANCE.configureNative(this.nativeHandle, configRequest.getNativeHandle());
    }

    public final void flush() {
        INSTANCE.flushNative(this.nativeHandle);
    }

    public final List<VexFwkStream> getStreams() {
        List<VexFwkStream> streams;
        VexFwkSessionConfigRequest vexFwkSessionConfigRequest = this.configRequest;
        return (vexFwkSessionConfigRequest == null || (streams = vexFwkSessionConfigRequest.getStreams()) == null) ? C7339v.f30921a : streams;
    }

    public final VexFwkUsecase getUsecase() {
        return this.usecase;
    }

    public final VexFwkResultCode processRequest(VexFwkSessionRequest.Async request) {
        AbstractC6405j.m14278f(request, "request");
        return VexFwkResultCode.INSTANCE.fromVexFwkStatus(INSTANCE.processRequestNative(this.nativeHandle, request.getNativeHandle()));
    }

    /* JADX INFO: renamed from: processRequest-IoAF18A, reason: not valid java name */
    public final Object m22730processRequestIoAF18A(VexFwkSessionRequest.Sync request) {
        AbstractC6405j.m14278f(request, "request");
        VexFwkResultCode vexFwkResultCodeFromVexFwkStatus = VexFwkResultCode.INSTANCE.fromVexFwkStatus(INSTANCE.processRequestNative(this.nativeHandle, request.getNativeHandle()));
        Log.i(TAG, "retCode : " + vexFwkResultCodeFromVexFwkStatus);
        if (vexFwkResultCodeFromVexFwkStatus != VexFwkResultCode.OK) {
            return AbstractC11267qe.m20541a(new Exception("Sending Request Failed(" + vexFwkResultCodeFromVexFwkStatus + ")"));
        }
        VexFwkSessionTotalResult vexFwkSessionTotalResultAwaitTotalResult = request.awaitTotalResult();
        if (vexFwkSessionTotalResultAwaitTotalResult.getRequestResult()) {
            return vexFwkSessionTotalResultAwaitTotalResult;
        }
        vexFwkSessionTotalResultAwaitTotalResult.close();
        return AbstractC11267qe.m20541a(new Exception("RequestResult Fail Received"));
    }

    public final VexFwkResultCode processRequest(VexFwkSessionRequest request) {
        AbstractC6405j.m14278f(request, "request");
        return VexFwkResultCode.INSTANCE.fromVexFwkStatus(INSTANCE.processRequestNative(this.nativeHandle, request.getNativeHandle()));
    }
}
