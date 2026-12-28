package com.samsung.android.vexfwk.sdk.common.runtime;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import mu.AbstractC7329l;
import p115e8.C4206c;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 &2\u00060\u0002j\u0002`\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010$\u001a\u00020%H\u0016R+\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "Lkotlin/AutoCloseable;", "Ljava/lang/AutoCloseable;", "nativeHandle", "", "<init>", "(J)V", "<set-?>", "getNativeHandle", "()J", "setNativeHandle", "nativeHandle$delegate", "Lkotlin/properties/ReadWriteProperty;", "partialResultsCached", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "request", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "getRequest", "()Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "requestNumber", "", "getRequestNumber", "()I", "resultMetadata", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "getResultMetadata", "()Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "requestResult", "", "getRequestResult", "()Z", "partialResults", "", "getPartialResults", "()Ljava/util/List;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSessionTotalResult implements AutoCloseable {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {AbstractC6416u.f28156a.mo14290e(new C6407l(VexFwkSessionTotalResult.class, "nativeHandle", "getNativeHandle()J", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: nativeHandle$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty nativeHandle = new C4206c((char) 0, 7);
    private final LinkedList<VexFwkSessionPartialResult> partialResultsCached = new LinkedList<>();

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0083 J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0083 J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0005H\u0083 J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0083 J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0005H\u0083 J\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\t\u001a\u00020\u0005H\u0083 ¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult$Companion;", "", "<init>", "()V", "cloneNative", "", "bufferHandle", "deleteNative", "", "requestHandle", "getRequestNative", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "getResultMetadataNative", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "getRequestResultNative", "", "getPartialResultsNative", "", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long cloneNative(long bufferHandle) {
            return VexFwkSessionTotalResult.cloneNative(bufferHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void deleteNative(long requestHandle) {
            VexFwkSessionTotalResult.deleteNative(requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VexFwkSessionPartialResult[] getPartialResultsNative(long j11) {
            return VexFwkSessionTotalResult.getPartialResultsNative(j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VexFwkSessionRequest getRequestNative(long requestHandle) {
            return VexFwkSessionTotalResult.getRequestNative(requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getRequestResultNative(long requestHandle) {
            return VexFwkSessionTotalResult.getRequestResultNative(requestHandle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VexFwkMetadataNative getResultMetadataNative(long requestHandle) {
            return VexFwkSessionTotalResult.getResultMetadataNative(requestHandle);
        }

        private Companion() {
        }
    }

    public VexFwkSessionTotalResult(long j11) {
        setNativeHandle(INSTANCE.cloneNative(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long cloneNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void deleteNative(long j11);

    private final long getNativeHandle() {
        return ((Number) this.nativeHandle.mo11628g(this, $$delegatedProperties[0])).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native VexFwkSessionPartialResult[] getPartialResultsNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native VexFwkSessionRequest getRequestNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean getRequestResultNative(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native VexFwkMetadataNative getResultMetadataNative(long j11);

    private final void setNativeHandle(long j11) {
        this.nativeHandle.mo11622c(Long.valueOf(j11), $$delegatedProperties[0]);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Iterator<T> it = this.partialResultsCached.iterator();
        while (it.hasNext()) {
            ((VexFwkSessionPartialResult) it.next()).close();
        }
        this.partialResultsCached.clear();
        if (getNativeHandle() != 0) {
            INSTANCE.deleteNative(getNativeHandle());
            setNativeHandle(0L);
        }
    }

    public final List<VexFwkSessionPartialResult> getPartialResults() {
        if (!this.partialResultsCached.isEmpty()) {
            return this.partialResultsCached;
        }
        List<VexFwkSessionPartialResult> listM15681O = AbstractC7329l.m15681O(INSTANCE.getPartialResultsNative(getNativeHandle()));
        this.partialResultsCached.addAll(listM15681O);
        return listM15681O;
    }

    public final VexFwkSessionRequest getRequest() {
        return INSTANCE.getRequestNative(getNativeHandle());
    }

    public final int getRequestNumber() {
        VexFwkSessionRequest request = getRequest();
        try {
            int requestFrameNumber = request.getRequestFrameNumber();
            AbstractC12489ke.m21999a(request, null);
            return requestFrameNumber;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(request, th2);
                throw th3;
            }
        }
    }

    public final boolean getRequestResult() {
        return INSTANCE.getRequestResultNative(getNativeHandle());
    }

    public final VexFwkMetadataNative getResultMetadata() {
        return INSTANCE.getResultMetadataNative(getNativeHandle());
    }
}
