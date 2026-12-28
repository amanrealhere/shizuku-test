package com.samsung.android.vexfwk.sdk.imagesegmentation;

import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import android.util.Size;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.sdk.docscan.C3231b;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7337t;
import ne.C7540a;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u0002H\bH\u0002¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\u000e¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "doSegmentationImpl", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result;", "T", "buffer", "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;", "doSegmentation", "image", "Landroid/media/Image;", "Landroid/graphics/Bitmap;", "Companion", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHumanSegmentor extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_MASK = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkHumanSegmentor";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.HUMAN_SEGMENTATION);

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_MASK", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkHumanSegmentor.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result;", "", "<init>", "()V", "Success", "Error", "Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result$Success;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Result {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result;", "resultCode", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;)V", "getResultCode", "()Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Error extends Result {
            private final VexFwkNodeResultCode resultCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(VexFwkNodeResultCode resultCode) {
                super(null);
                AbstractC6405j.m14278f(resultCode, "resultCode");
                this.resultCode = resultCode;
            }

            public static /* synthetic */ Error copy$default(Error error, VexFwkNodeResultCode vexFwkNodeResultCode, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    vexFwkNodeResultCode = error.resultCode;
                }
                return error.copy(vexFwkNodeResultCode);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VexFwkNodeResultCode getResultCode() {
                return this.resultCode;
            }

            public final Error copy(VexFwkNodeResultCode resultCode) {
                AbstractC6405j.m14278f(resultCode, "resultCode");
                return new Error(resultCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.resultCode == ((Error) other).resultCode;
            }

            public final VexFwkNodeResultCode getResultCode() {
                return this.resultCode;
            }

            public int hashCode() {
                return this.resultCode.hashCode();
            }

            public String toString() {
                return "Error(resultCode=" + this.resultCode + ")";
            }
        }

        @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result$Success;", "Lcom/samsung/android/vexfwk/sdk/imagesegmentation/VexFwkHumanSegmentor$Result;", "segmentationMask", "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "<init>", "([ILandroid/util/Size;)V", "getSegmentationMask", "()[I", "setSegmentationMask", "([I)V", "getSize", "()Landroid/util/Size;", "setSize", "(Landroid/util/Size;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Success extends Result {
            private int[] segmentationMask;
            private Size size;

            public /* synthetic */ Success(int[] iArr, Size size, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : iArr, size);
            }

            public static /* synthetic */ Success copy$default(Success success, int[] iArr, Size size, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    iArr = success.segmentationMask;
                }
                if ((i11 & 2) != 0) {
                    size = success.size;
                }
                return success.copy(iArr, size);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int[] getSegmentationMask() {
                return this.segmentationMask;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Size getSize() {
                return this.size;
            }

            public final Success copy(int[] segmentationMask, Size size) {
                AbstractC6405j.m14278f(size, "size");
                return new Success(segmentationMask, size);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return AbstractC6405j.m14274b(this.segmentationMask, success.segmentationMask) && AbstractC6405j.m14274b(this.size, success.size);
            }

            public final int[] getSegmentationMask() {
                return this.segmentationMask;
            }

            public final Size getSize() {
                return this.size;
            }

            public int hashCode() {
                int[] iArr = this.segmentationMask;
                return this.size.hashCode() + ((iArr == null ? 0 : Arrays.hashCode(iArr)) * 31);
            }

            public final void setSegmentationMask(int[] iArr) {
                this.segmentationMask = iArr;
            }

            public final void setSize(Size size) {
                AbstractC6405j.m14278f(size, "<set-?>");
                this.size = size;
            }

            public String toString() {
                return "Success(segmentationMask=" + Arrays.toString(this.segmentationMask) + ", size=" + this.size + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(int[] iArr, Size size) {
                super(null);
                AbstractC6405j.m14278f(size, "size");
                this.segmentationMask = iArr;
                this.size = size;
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Result() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VexFwkNodeResultCode.values().length];
            try {
                iArr[VexFwkNodeResultCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkHumanSegmentor configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.HUMAN_SEGMENTATION, new C7540a(19));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, VexFwkStreamUsage.IMAGE, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    private final <T> CompletableFuture<Result> doSegmentationImpl(T buffer) {
        CompletableFuture<Result> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3231b(4, buffer, this));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result doSegmentationImpl$lambda$9(Object obj, VexFwkHumanSegmentor this$0) throws Throwable {
        Result error;
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "doSegmentationImpl E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj)).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.HUMAN_SEGMENTATION).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = kotlin.Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            Log.d(str, "doSegmentation success");
            try {
                Object obj2 = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                AbstractC6405j.m14275c(obj2);
                if (WhenMappings.$EnumSwitchMapping$0[((VexFwkNodeResultCode) obj2).ordinal()] == 1) {
                    List<VexFwkSessionPartialResult> partialResults = vexFwkSessionTotalResult.getPartialResults();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = partialResults.iterator();
                    while (it.hasNext()) {
                        AbstractC7337t.m15788r(arrayList, ((VexFwkSessionPartialResult) it.next()).getOutputBuffers());
                    }
                    for (Object obj3 : arrayList) {
                        if (((VexFwkBuffer) obj3).getStreamId() == 1) {
                            VexFwkBuffer vexFwkBuffer = (VexFwkBuffer) obj3;
                            error = new Result.Success(VexFwkHardwareBufferNative.INSTANCE.convertToArgbIntArray(vexFwkBuffer.getHardwareBuffer()), new Size(vexFwkBuffer.getHardwareBuffer().getWidth(), vexFwkBuffer.getHardwareBuffer().getHeight()));
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                error = new Result.Error(VexFwkNodeResultCode.PROCESS_FAIL);
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.d(TAG, "doSegmentationImpl X");
                return error;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th2);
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

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public final VexFwkHumanSegmentor configure() {
        return (VexFwkHumanSegmentor) configureWith(this, new C7540a(20));
    }

    public final CompletableFuture<Result> doSegmentation(Image image) {
        AbstractC6405j.m14278f(image, "image");
        return doSegmentationImpl(image);
    }

    public final CompletableFuture<Result> doSegmentation(Bitmap image) {
        AbstractC6405j.m14278f(image, "image");
        return doSegmentationImpl(image);
    }
}
