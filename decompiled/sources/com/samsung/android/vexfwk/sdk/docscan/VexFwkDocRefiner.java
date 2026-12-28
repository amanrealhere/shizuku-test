package com.samsung.android.vexfwk.sdk.docscan;

import ai.C0261d;
import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import android.util.Size;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmapHardware;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefineModes;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefinerCapabilities;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefinerCapabilityType;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefinerTaskCapabilities;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkCpuBoost;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerModes;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParams;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParamsExtV1;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParamsExtV2;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerResult;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkResultCode;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p008a7.RunnableC0129f;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0003-./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0003J\u0006\u0010\f\u001a\u00020\u0000J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J0\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J:\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0007J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010%\u001a\u00020\u0005H\u0007J\u001e\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010)\u001a\u00020*H\u0003J \u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010'2\u0006\u0010+\u001a\u00020,H\u0003¨\u00060"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocRefiner;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "isExecutorShutdown", "", "executor", "Ljava/util/concurrent/Executor;", "createSessionCallback", "Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;", "callback", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocRefiner$VexFwkBatchRefineCallback;", "configure", "cpuBoost", "refineDocumentImpl", "Ljava/util/concurrent/CompletableFuture;", "Landroid/graphics/Bitmap;", "T", "buffer", "enhance", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$EnhancementMode;", "colorFilter", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$ColorFilterType;", "(Ljava/lang/Object;Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$EnhancementMode;Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$ColorFilterType;)Ljava/util/concurrent/CompletableFuture;", "refineDocument", "image", "Landroid/media/Image;", "bitmap", "batchRefineDocument", "", "docRefineParam", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "docCornerList", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "docRectBase", "processParam", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocumentRefinerProcessParam;", "isBatchRefineDocumentSupported", "handleProcessResult", "Lkotlin/Pair;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerResult;", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "partialResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "Companion", "RequiresBatchRefineSupport", "VexFwkBatchRefineCallback", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocRefiner extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_IMAGE = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkDocRefiner";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.DOCUMENT_REFINEMENT);
    private static final Lazy supportedModes$delegate = AbstractC11248pe.m20529b(new C3230a(3));
    private static final Lazy supportedTasks$delegate = AbstractC11248pe.m20529b(new C3230a(4));

    @Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000eR'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016R'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00128FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001c\u0010\u0016¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocRefiner$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "capabilities", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefinerCapabilities;", "supportedModes", "", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerModes;", "getSupportedModes$annotations", "getSupportedModes", "()Ljava/util/List;", "supportedModes$delegate", "Lkotlin/Lazy;", "supportedTasks", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "getSupportedTasks$annotations", "getSupportedTasks", "supportedTasks$delegate", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VexFwkDocRefinerCapabilities capabilities$lambda$1$lambda$0() {
            return new VexFwkDocRefinerCapabilities(new int[0]);
        }

        public static /* synthetic */ void getSupportedModes$annotations() {
        }

        public static /* synthetic */ void getSupportedTasks$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final VexFwkDocRefinerCapabilities capabilities() {
            VexFwkDocRefinerCapabilities vexFwkDocRefinerCapabilities = (VexFwkDocRefinerCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.DOCUMENT_REFINEMENT).getOrElse(VexFwkMetadataKey.PROPERTY_DOC_REFINER_CAPABILITIES.INSTANCE, new C3236g(6));
            AbstractC0073a.m145A("capabilities : ", AbstractC7332o.m15727O(vexFwkDocRefinerCapabilities, null, null, null, null, 63), VexFwkDocRefiner.TAG);
            return vexFwkDocRefinerCapabilities;
        }

        public final List<VexFwkDocumentRefinerModes> getSupportedModes() {
            return (List) VexFwkDocRefiner.supportedModes$delegate.getValue();
        }

        public final List<VexFwkDocRefineModes.Companion.TaskType> getSupportedTasks() {
            return (List) VexFwkDocRefiner.supportedTasks$delegate.getValue();
        }

        public final boolean isAvailable() {
            return VexFwkDocRefiner.isAvailable;
        }

        private Companion() {
        }
    }

    @Target({ElementType.METHOD})
    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocRefiner$RequiresBatchRefineSupport;", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface RequiresBatchRefineSupport {
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H&J\u001e\u0010\b\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocRefiner$VexFwkBatchRefineCallback;", "", "onTaskCompleted", "", "result", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerResult;", "onAllTasksCompleted", "onFailed", "throwable", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface VexFwkBatchRefineCallback {
        void onAllTasksCompleted(Pair result);

        void onFailed(Throwable throwable);

        void onTaskCompleted(Pair result);
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocRefiner$createSessionCallback$1 */
    @Metadata(m14255d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m14256d2 = {"com/samsung/android/vexfwk/sdk/docscan/VexFwkDocRefiner$createSessionCallback$1", "Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;", "onRequestProgressed", "", "partialResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "onRequestCompleted", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class C32291 implements IVexFwkSessionCallback {
        final /* synthetic */ VexFwkBatchRefineCallback $callback;
        final /* synthetic */ Executor $executor;

        public C32291(Executor executor, VexFwkBatchRefineCallback vexFwkBatchRefineCallback) {
            this.$executor = executor;
            this.$callback = vexFwkBatchRefineCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onRequestCompleted$lambda$3(VexFwkBatchRefineCallback callback, Pair convertResult) {
            AbstractC6405j.m14278f(callback, "$callback");
            AbstractC6405j.m14278f(convertResult, "$convertResult");
            callback.onAllTasksCompleted(convertResult);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onRequestCompleted$lambda$4(VexFwkBatchRefineCallback callback, Exception e2) {
            AbstractC6405j.m14278f(callback, "$callback");
            AbstractC6405j.m14278f(e2, "$e");
            callback.onFailed(e2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onRequestProgressed$lambda$1$lambda$0(VexFwkBatchRefineCallback callback, Pair result) {
            AbstractC6405j.m14278f(callback, "$callback");
            AbstractC6405j.m14278f(result, "$result");
            callback.onTaskCompleted(result);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onRequestProgressed$lambda$2(VexFwkBatchRefineCallback callback, Exception e2) {
            AbstractC6405j.m14278f(callback, "$callback");
            AbstractC6405j.m14278f(e2, "$e");
            callback.onFailed(e2);
        }

        @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
        public void onRequestCompleted(VexFwkSessionTotalResult totalResult) {
            AbstractC6405j.m14278f(totalResult, "totalResult");
            IVexFwkSessionCallback.DefaultImpls.onRequestCompleted(this, totalResult);
            Log.i(VexFwkDocRefiner.TAG, "onRequestCompleted E");
            try {
                Pair pairHandleProcessResult = VexFwkDocRefiner.this.handleProcessResult(totalResult);
                if (VexFwkDocRefiner.this.isExecutorShutdown(this.$executor)) {
                    Log.e(VexFwkDocRefiner.TAG, "Executor is shutdown, cannot execute onAllTasksCompleted callback");
                } else {
                    this.$executor.execute(new RunnableC3238i(this.$callback, pairHandleProcessResult, 0));
                }
            } catch (Exception e2) {
                Log.e(VexFwkDocRefiner.TAG, "Failed to process request : " + e2);
                if (VexFwkDocRefiner.this.isExecutorShutdown(this.$executor)) {
                    Log.e(VexFwkDocRefiner.TAG, "Executor is shutdown, cannot execute onFailed callback");
                } else {
                    this.$executor.execute(new RunnableC3239j(this.$callback, e2, 0));
                }
            }
        }

        @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
        public void onRequestProgressed(VexFwkSessionPartialResult partialResult) {
            AbstractC6405j.m14278f(partialResult, "partialResult");
            IVexFwkSessionCallback.DefaultImpls.onRequestProgressed(this, partialResult);
            Log.i(VexFwkDocRefiner.TAG, "onRequestProgressed E");
            try {
                Pair pairHandleProcessResult = VexFwkDocRefiner.this.handleProcessResult(partialResult);
                if (pairHandleProcessResult != null) {
                    VexFwkDocRefiner vexFwkDocRefiner = VexFwkDocRefiner.this;
                    Executor executor = this.$executor;
                    VexFwkBatchRefineCallback vexFwkBatchRefineCallback = this.$callback;
                    if (vexFwkDocRefiner.isExecutorShutdown(executor)) {
                        Log.e(VexFwkDocRefiner.TAG, "Executor is shutdown, cannot execute onTaskCompleted callback");
                    } else {
                        executor.execute(new RunnableC3238i(vexFwkBatchRefineCallback, pairHandleProcessResult, 1));
                    }
                }
            } catch (Exception e2) {
                Log.e(VexFwkDocRefiner.TAG, "Failed to process request : " + e2);
                if (VexFwkDocRefiner.this.isExecutorShutdown(this.$executor)) {
                    Log.e(VexFwkDocRefiner.TAG, "Executor is shutdown, cannot execute onFailed callback");
                } else {
                    this.$executor.execute(new RunnableC3239j(this.$callback, e2, 1));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit batchRefineDocument$lambda$15(VexFwkDocumentRefinerProcessParam processParam, VexFwkDocumentRefinerParamsExtV1 processParam1, VexFwkDocumentRefinerParamsExtV2 vexFwkDocumentRefinerParamsExtV2, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(processParam, "$processParam");
        AbstractC6405j.m14278f(processParam1, "$processParam1");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_REFINE_PARAM.INSTANCE, processParam.getDocRefineParam());
        setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_RECT.INSTANCE, processParam.getDocCornerList());
        setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_REFINE_PROCESS_PARAM_1.INSTANCE, processParam1);
        if (vexFwkDocumentRefinerParamsExtV2 != null) {
            setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_REFINE_PROCESS_PARAM_2.INSTANCE, vexFwkDocumentRefinerParamsExtV2);
        }
        VexFwkDocumentCorners docRectBase = processParam.getDocRectBase();
        if (docRectBase != null) {
            Log.d(TAG, "document Rect Base provided " + docRectBase);
            setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_RECT_BASE.INSTANCE, docRectBase);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void batchRefineDocument$lambda$18$lambda$17$lambda$16(VexFwkBatchRefineCallback callback, VexFwkResultCode resultCode) {
        AbstractC6405j.m14278f(callback, "$callback");
        AbstractC6405j.m14278f(resultCode, "$resultCode");
        callback.onFailed(new IllegalStateException("Failed to process request : " + resultCode));
    }

    public static final VexFwkDocRefinerCapabilities capabilities() {
        return INSTANCE.capabilities();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2(boolean z9, VexFwkDocRefiner configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.DOCUMENT_REFINEMENT, new C3233d(3, z9));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1(boolean z9, VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        if (z9) {
            createSession.setConfigMetadata(new C3237h(2));
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1$lambda$0(VexFwkMetadataNative setConfigMetadata) {
        AbstractC6405j.m14278f(setConfigMetadata, "$this$setConfigMetadata");
        setConfigMetadata.set(VexFwkMetadataKey.CPU_BOOST.INSTANCE, Integer.valueOf(VexFwkCpuBoost.ENABLE.getValue()));
        return Unit.f28134a;
    }

    private final IVexFwkSessionCallback createSessionCallback(Executor executor, VexFwkBatchRefineCallback callback) {
        return new C32291(executor, callback);
    }

    public static final List<VexFwkDocumentRefinerModes> getSupportedModes() {
        return INSTANCE.getSupportedModes();
    }

    public static final List<VexFwkDocRefineModes.Companion.TaskType> getSupportedTasks() {
        return INSTANCE.getSupportedTasks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair handleProcessResult(VexFwkSessionTotalResult totalResult) {
        Object objPrevious;
        Log.i(TAG, "handleProcessResult E");
        if (totalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE) != VexFwkNodeResultCode.OK) {
            throw new IllegalStateException("Failed to process refine");
        }
        List<VexFwkSessionPartialResult> partialResults = totalResult.getPartialResults();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = partialResults.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((VexFwkSessionPartialResult) it.next()).getOutputBuffers());
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((VexFwkBuffer) objPrevious).getStreamId() != 1);
        VexFwkBuffer vexFwkBuffer = (VexFwkBuffer) objPrevious;
        Bitmap bitmapConvertToBitmap$default = vexFwkBuffer != null ? VexFwkHardwareBufferNative.Companion.convertToBitmap$default(VexFwkHardwareBufferNative.INSTANCE, vexFwkBuffer.getHardwareBuffer(), false, null, 6, null) : null;
        if (bitmapConvertToBitmap$default == null) {
            throw new IllegalStateException("Output buffer for image not found");
        }
        VexFwkDocumentRefinerResult vexFwkDocumentRefinerResult = (VexFwkDocumentRefinerResult) totalResult.getResultMetadata().get(VexFwkMetadataKey.DOCUMENT_REFINE_RESULT.INSTANCE);
        Log.i(TAG, "handleProcessResult X");
        return new Pair(bitmapConvertToBitmap$default, vexFwkDocumentRefinerResult);
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isExecutorShutdown(Executor executor) {
        if (executor instanceof ThreadPoolExecutor) {
            return ((ThreadPoolExecutor) executor).isShutdown();
        }
        if (executor instanceof ExecutorService) {
            return ((ExecutorService) executor).isShutdown();
        }
        return false;
    }

    private final <T> CompletableFuture<Bitmap> refineDocumentImpl(T buffer, VexFwkDocRefineModes.Companion.EnhancementMode enhance, VexFwkDocRefineModes.Companion.ColorFilterType colorFilter) {
        CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3234e(enhance, colorFilter, buffer, this));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap refineDocumentImpl$lambda$10(VexFwkDocRefineModes.Companion.EnhancementMode enhance, VexFwkDocRefineModes.Companion.ColorFilterType colorFilter, Object obj, VexFwkDocRefiner this$0) throws Throwable {
        Size size;
        AbstractC6405j.m14278f(enhance, "$enhance");
        AbstractC6405j.m14278f(colorFilter, "$colorFilter");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.i(str, "refineDocumentImpl E");
        if (enhance == VexFwkDocRefineModes.Companion.EnhancementMode.OFF && colorFilter == VexFwkDocRefineModes.Companion.ColorFilterType.COLOR_FILTER_NONE && !(obj instanceof Image) && (obj instanceof Bitmap)) {
            return (Bitmap) obj;
        }
        if (obj instanceof Image) {
            Image image = (Image) obj;
            size = new Size(image.getWidth(), image.getHeight());
        } else {
            if (!(obj instanceof Bitmap)) {
                throw new IllegalArgumentException("Unsupported image type");
            }
            Bitmap bitmap = (Bitmap) obj;
            size = new Size(bitmap.getWidth(), bitmap.getHeight());
        }
        VexFwkBitmapHardware vexFwkBitmapHardware = new VexFwkBitmapHardware(size.getWidth(), size.getHeight(), 1, null);
        Log.d(str, "refineDocumentImpl enhance: " + enhance);
        Log.d(str, "refineDocumentImpl colorfilter: " + colorFilter);
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addOutputBuffer(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj), 1, vexFwkBitmapHardware.getBitmap()), new C0261d(3, colorFilter, enhance))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.DOCUMENT_REFINEMENT).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            Log.d(str, "refineDocumentImpl success");
            ((VexFwkSessionTotalResult) objM22730processRequestIoAF18A).close();
            try {
                Bitmap bitmapCropped = vexFwkBitmapHardware.toBitmapCropped(0, 0, vexFwkBitmapHardware.getWidth(), vexFwkBitmapHardware.getHeight(), Bitmap.Config.ARGB_8888);
                AbstractC12489ke.m21999a(vexFwkBitmapHardware, null);
                Log.i(str, "refineDocumentImpl X");
                return bitmapCropped;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(vexFwkBitmapHardware, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12489ke.m21999a(syncBuild, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refineDocumentImpl$lambda$10$lambda$4(VexFwkDocRefineModes.Companion.ColorFilterType colorFilter, VexFwkDocRefineModes.Companion.EnhancementMode enhance, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(colorFilter, "$colorFilter");
        AbstractC6405j.m14278f(enhance, "$enhance");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_REFINE_COLOR_FILTER_TYPE.INSTANCE, Integer.valueOf(colorFilter.getValue()));
        setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_REFINE_ENHANCE.INSTANCE, Integer.valueOf(enhance.getValue()));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedModes_delegate$lambda$29() {
        return (List) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.DOCUMENT_REFINEMENT, VexFwkMetadataKey.PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES.INSTANCE, new C3236g(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedModes_delegate$lambda$29$lambda$28() {
        return isAvailable ? AbstractC7333p.m15779i(VexFwkDocumentRefinerModes.SINGLE) : C7339v.f30921a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedTasks_delegate$lambda$32() {
        VexFwkDocRefinerTaskCapabilities vexFwkDocRefinerTaskCapabilities = (VexFwkDocRefinerTaskCapabilities) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.DOCUMENT_REFINEMENT, VexFwkMetadataKey.PROPERTY_DOC_REFINER_TASK_CAPABILITIES.INSTANCE, new C3236g(5));
        Log.d(TAG, "supported task list : " + vexFwkDocRefinerTaskCapabilities);
        return AbstractC7332o.m15762v0(vexFwkDocRefinerTaskCapabilities);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkDocRefinerTaskCapabilities supportedTasks_delegate$lambda$32$lambda$31() {
        List taskTypes;
        Companion companion = INSTANCE;
        List<VexFwkDocumentRefinerModes> supportedModes = companion.getSupportedModes();
        VexFwkDocumentRefinerModes vexFwkDocumentRefinerModes = VexFwkDocumentRefinerModes.BATCH;
        if (supportedModes.contains(vexFwkDocumentRefinerModes)) {
            taskTypes = VexFwkDocRefineModes.Companion.TaskType.INSTANCE.getTaskTypes(vexFwkDocumentRefinerModes);
            if (!companion.capabilities().contains((Object) VexFwkDocRefinerCapabilityType.CAPABILITY_SHADOW_DEBLUR_FINGER_REMOVAL)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : taskTypes) {
                    if (((VexFwkDocRefineModes.Companion.TaskType) obj) != VexFwkDocRefineModes.Companion.TaskType.TASK_SHADOW_DEBLUR_FINGER_REMOVAL) {
                        arrayList.add(obj);
                    }
                }
                taskTypes = arrayList;
            }
        } else if (companion.capabilities().contains((Object) VexFwkDocRefinerCapabilityType.CAPABILITY_SHADOW_DEBLUR_FINGER_REMOVAL)) {
            taskTypes = VexFwkDocRefineModes.Companion.TaskType.INSTANCE.getTaskTypes(VexFwkDocumentRefinerModes.SINGLE);
        } else {
            Log.w(TAG, "SINGLE mode without CAPABILITY_SHADOW_DEBLUR_FINGER_REMOVAL, task processing is not supported");
            taskTypes = C7339v.f30921a;
        }
        return new VexFwkDocRefinerTaskCapabilities((List<? extends VexFwkDocRefineModes.Companion.TaskType>) taskTypes);
    }

    @RequiresBatchRefineSupport
    public final void batchRefineDocument(Bitmap bitmap, VexFwkDocumentRefinerParams docRefineParam, VexFwkDocumentCorners docCornerList, VexFwkBatchRefineCallback callback, Executor executor) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(docRefineParam, "docRefineParam");
        AbstractC6405j.m14278f(docCornerList, "docCornerList");
        AbstractC6405j.m14278f(callback, "callback");
        AbstractC6405j.m14278f(executor, "executor");
        batchRefineDocument(new VexFwkDocumentRefinerProcessParam.Builder().setBitmap(bitmap).setDocumentRefinerParams(docRefineParam).setDocumentCorners(docCornerList).build(), callback, executor);
    }

    public final VexFwkDocRefiner configure() {
        return configure(false);
    }

    public final boolean isBatchRefineDocumentSupported() {
        if (!isAvailable) {
            Log.w(TAG, "Document refinement feature is not available");
            return false;
        }
        String str = TAG;
        Companion companion = INSTANCE;
        Log.d(str, "Supported Modes : " + companion.getSupportedModes());
        return companion.getSupportedModes().contains(VexFwkDocumentRefinerModes.BATCH);
    }

    public final CompletableFuture<Bitmap> refineDocument(Image image, VexFwkDocRefineModes.Companion.EnhancementMode enhance, VexFwkDocRefineModes.Companion.ColorFilterType colorFilter) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(enhance, "enhance");
        AbstractC6405j.m14278f(colorFilter, "colorFilter");
        return refineDocumentImpl(image, enhance, colorFilter);
    }

    public final VexFwkDocRefiner configure(boolean cpuBoost) {
        return (VexFwkDocRefiner) configureWith(this, new C3233d(2, cpuBoost));
    }

    public final CompletableFuture<Bitmap> refineDocument(Bitmap bitmap, VexFwkDocRefineModes.Companion.EnhancementMode enhance, VexFwkDocRefineModes.Companion.ColorFilterType colorFilter) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(enhance, "enhance");
        AbstractC6405j.m14278f(colorFilter, "colorFilter");
        return refineDocumentImpl(bitmap, enhance, colorFilter);
    }

    @RequiresBatchRefineSupport
    public final void batchRefineDocument(Bitmap bitmap, VexFwkDocumentRefinerParams docRefineParam, VexFwkDocumentCorners docCornerList, VexFwkBatchRefineCallback callback, Executor executor, VexFwkDocumentCorners docRectBase) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(docRefineParam, "docRefineParam");
        AbstractC6405j.m14278f(docCornerList, "docCornerList");
        AbstractC6405j.m14278f(callback, "callback");
        AbstractC6405j.m14278f(executor, "executor");
        batchRefineDocument(new VexFwkDocumentRefinerProcessParam.Builder().setBitmap(bitmap).setDocumentRefinerParams(docRefineParam).setDocumentCorners(docCornerList).setDocumentRectBase(docRectBase).build(), callback, executor);
    }

    @RequiresBatchRefineSupport
    public final void batchRefineDocument(VexFwkDocumentRefinerProcessParam processParam, VexFwkBatchRefineCallback callback, Executor executor) {
        AbstractC6405j.m14278f(processParam, "processParam");
        AbstractC6405j.m14278f(callback, "callback");
        AbstractC6405j.m14278f(executor, "executor");
        Log.i(TAG, "batchRefineDocument E");
        for (VexFwkDocRefineModes.Companion.TaskType taskType : processParam.getDocRefineParam().getTaskList()) {
            if (!INSTANCE.getSupportedTasks().contains(taskType)) {
                throw new UnsupportedOperationException(taskType + " is not supported on this device. please check supported task");
            }
        }
        VexFwkDocumentRefinerParamsExtV1 vexFwkDocumentRefinerParamsExtV1 = new VexFwkDocumentRefinerParamsExtV1(processParam.getIsNeedIntermediateImage(), processParam.getIsClockSpeedUp());
        VexFwkDocumentRefinerParamsExtV2 vexFwkDocumentRefinerParamsExtV2 = new VexFwkDocumentRefinerParamsExtV2(processParam.getTwoPageScanBaseWidth(), processParam.getTwoPageScanBaseHeight());
        if (vexFwkDocumentRefinerParamsExtV2.getTwoPageScanBaseWidth() == null || vexFwkDocumentRefinerParamsExtV2.getTwoPageScanBaseHeight() == null) {
            vexFwkDocumentRefinerParamsExtV2 = null;
        }
        VexFwkSessionRequest.Async asyncBuild = ((VexFwkSessionRequest.Async.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Async.Builder(), 0, processParam.getBitmap()), new C3235f(processParam, vexFwkDocumentRefinerParamsExtV1, vexFwkDocumentRefinerParamsExtV2, 1))).setCallback(createSessionCallback(executor, callback)).build();
        try {
            VexFwkResultCode vexFwkResultCodeProcessRequest = getSession(VexFwkUsecase.DOCUMENT_REFINEMENT).processRequest(asyncBuild);
            if (vexFwkResultCodeProcessRequest != VexFwkResultCode.OK) {
                String str = TAG;
                Log.e(str, "Failed to process request : " + vexFwkResultCodeProcessRequest);
                try {
                    if (isExecutorShutdown(executor)) {
                        Log.e(str, "Executor is shutdown, cannot execute onFailed callback");
                    } else {
                        executor.execute(new RunnableC0129f(11, callback, vexFwkResultCodeProcessRequest));
                    }
                } catch (Throwable th2) {
                    AbstractC11267qe.m20541a(th2);
                }
            }
            AbstractC12489ke.m21999a(asyncBuild, null);
            Log.i(TAG, "batchRefineDocument X");
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC12489ke.m21999a(asyncBuild, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair handleProcessResult(VexFwkSessionPartialResult partialResult) {
        Object next;
        String str = TAG;
        Log.i(str, "handleProcessResult E");
        if (partialResult.getResultMetadata() != null && !partialResult.getOutputBuffers().isEmpty()) {
            VexFwkMetadataNative resultMetadata = partialResult.getResultMetadata();
            if ((resultMetadata != null ? (VexFwkNodeResultCode) resultMetadata.get(VexFwkMetadataKey.RESULT_CODE.INSTANCE) : null) == VexFwkNodeResultCode.OK) {
                Iterator<T> it = partialResult.getOutputBuffers().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((VexFwkBuffer) next).getStreamId() != 1);
                VexFwkBuffer vexFwkBuffer = (VexFwkBuffer) next;
                Bitmap bitmapConvertToBitmap$default = vexFwkBuffer != null ? VexFwkHardwareBufferNative.Companion.convertToBitmap$default(VexFwkHardwareBufferNative.INSTANCE, vexFwkBuffer.getHardwareBuffer(), false, null, 6, null) : null;
                VexFwkMetadataNative resultMetadata2 = partialResult.getResultMetadata();
                VexFwkDocumentRefinerResult vexFwkDocumentRefinerResult = resultMetadata2 != null ? (VexFwkDocumentRefinerResult) resultMetadata2.get(VexFwkMetadataKey.DOCUMENT_REFINE_RESULT.INSTANCE) : null;
                if (bitmapConvertToBitmap$default != null) {
                    Log.i(TAG, "handleProcessResult X");
                    return new Pair(bitmapConvertToBitmap$default, vexFwkDocumentRefinerResult);
                }
                throw new IllegalStateException("Output buffer for image not found");
            }
            throw new IllegalStateException("Failed to process refine");
        }
        Log.d(str, "No metadata or output buffers found in partial result. Returning null.");
        return null;
    }
}
