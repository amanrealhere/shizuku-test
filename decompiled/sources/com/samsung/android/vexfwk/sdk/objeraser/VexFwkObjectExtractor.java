package com.samsung.android.vexfwk.sdk.objeraser;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Log;
import android.util.Size;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.objeraser.VexFwkObjectExtractorCapabilities;
import com.samsung.android.vexfwk.objeraser.VexFwkObjectExtractorCapabilityType;
import com.samsung.android.vexfwk.sdk.common.C3225a;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7337t;
import p195hi.C5422b;
import p312n1.C7441d;
import p426rm.C8954b;
import p426rm.C8956d;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjectExtractor;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "extractObject", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjectExtractor$Result;", "bitmap", "Landroid/graphics/Bitmap;", "touchCoordinateX", "", "touchCoordinateY", "extractObjectWithContourPath", "contourPath", "Landroid/graphics/Path;", "handleProcessResult", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "Companion", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkObjectExtractor extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_MASK = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkObjectExtractor";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.OBJECT_EXTRACTION);
    private static final Lazy isContourSupported$delegate = AbstractC11248pe.m20529b(new C8954b(3));

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000eR!\u0010\u000f\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjectExtractor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_MASK", "isAvailable", "", "isAvailable$annotations", "()Z", "isContourSupported", "isContourSupported$annotations", "isContourSupported$delegate", "Lkotlin/Lazy;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public static /* synthetic */ void isContourSupported$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkObjectExtractor.isAvailable;
        }

        public final boolean isContourSupported() {
            return ((Boolean) VexFwkObjectExtractor.isContourSupported$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjectExtractor$Result;", "", "segmentationMask", "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "<init>", "([ILandroid/util/Size;)V", "getSegmentationMask", "()[I", "setSegmentationMask", "([I)V", "getSize", "()Landroid/util/Size;", "setSize", "(Landroid/util/Size;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Result {
        private int[] segmentationMask;
        private Size size;

        public Result(int[] segmentationMask, Size size) {
            AbstractC6405j.m14278f(segmentationMask, "segmentationMask");
            AbstractC6405j.m14278f(size, "size");
            this.segmentationMask = segmentationMask;
            this.size = size;
        }

        public static /* synthetic */ Result copy$default(Result result, int[] iArr, Size size, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                iArr = result.segmentationMask;
            }
            if ((i11 & 2) != 0) {
                size = result.size;
            }
            return result.copy(iArr, size);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int[] getSegmentationMask() {
            return this.segmentationMask;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Size getSize() {
            return this.size;
        }

        public final Result copy(int[] segmentationMask, Size size) {
            AbstractC6405j.m14278f(segmentationMask, "segmentationMask");
            AbstractC6405j.m14278f(size, "size");
            return new Result(segmentationMask, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return AbstractC6405j.m14274b(this.segmentationMask, result.segmentationMask) && AbstractC6405j.m14274b(this.size, result.size);
        }

        public final int[] getSegmentationMask() {
            return this.segmentationMask;
        }

        public final Size getSize() {
            return this.size;
        }

        public int hashCode() {
            return this.size.hashCode() + (Arrays.hashCode(this.segmentationMask) * 31);
        }

        public final void setSegmentationMask(int[] iArr) {
            AbstractC6405j.m14278f(iArr, "<set-?>");
            this.segmentationMask = iArr;
        }

        public final void setSize(Size size) {
            AbstractC6405j.m14278f(size, "<set-?>");
            this.size = size;
        }

        public String toString() {
            return "Result(segmentationMask=" + Arrays.toString(this.segmentationMask) + ", size=" + this.size + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkObjectExtractor configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.OBJECT_EXTRACTION, new C8956d(0));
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result extractObject$lambda$5(float f11, float f12, Bitmap bitmap, VexFwkObjectExtractor this$0) {
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "extractObject E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmap), new C5422b(27, new PointF(f11, f12)))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.OBJECT_EXTRACTION).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            AbstractC11267qe.m20542b(objM22730processRequestIoAF18A);
            Result resultHandleProcessResult = this$0.handleProcessResult((VexFwkSessionTotalResult) objM22730processRequestIoAF18A);
            Log.d(str, "extractObject X");
            return resultHandleProcessResult;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(syncBuild, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit extractObject$lambda$5$lambda$2(PointF touchCoordinateFloat, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(touchCoordinateFloat, "$touchCoordinateFloat");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.AILASSO_TOUCH_COORDINATE.INSTANCE, touchCoordinateFloat);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result extractObjectWithContourPath$lambda$10(Bitmap bitmap, VexFwkObjectExtractor this$0, Path contourPath) {
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(contourPath, "$contourPath");
        String str = TAG;
        Log.d(str, "extractObjectWithContourPath E");
        if (!INSTANCE.isContourSupported()) {
            throw new IllegalStateException("Contour segmentation is not supported on this device");
        }
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmap), new C5422b(28, contourPath))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.OBJECT_EXTRACTION).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            AbstractC11267qe.m20542b(objM22730processRequestIoAF18A);
            Result resultHandleProcessResult = this$0.handleProcessResult((VexFwkSessionTotalResult) objM22730processRequestIoAF18A);
            Log.d(str, "extractObjectWithContourPath X");
            return resultHandleProcessResult;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(syncBuild, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit extractObjectWithContourPath$lambda$10$lambda$7(Path contourPath, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(contourPath, "$contourPath");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.OBJECT_EXTRACTOR_CONTOUR_PATH.INSTANCE, contourPath);
        return Unit.f28134a;
    }

    private final Result handleProcessResult(VexFwkSessionTotalResult totalResult) {
        List<VexFwkSessionPartialResult> partialResults = totalResult.getPartialResults();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = partialResults.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((VexFwkSessionPartialResult) it.next()).getOutputBuffers());
        }
        for (Object obj : arrayList) {
            if (((VexFwkBuffer) obj).getStreamId() == 1) {
                VexFwkBuffer vexFwkBuffer = (VexFwkBuffer) obj;
                VexFwkHardwareBufferNative.Companion companion = VexFwkHardwareBufferNative.INSTANCE;
                AbstractC6405j.m14275c(vexFwkBuffer);
                return new Result(companion.convertToArgbIntArray(vexFwkBuffer.getHardwareBuffer()), new Size(vexFwkBuffer.getHardwareBuffer().getWidth(), vexFwkBuffer.getHardwareBuffer().getHeight()));
            }
        }
        obj = null;
        VexFwkBuffer vexFwkBuffer2 = (VexFwkBuffer) obj;
        VexFwkHardwareBufferNative.Companion companion2 = VexFwkHardwareBufferNative.INSTANCE;
        AbstractC6405j.m14275c(vexFwkBuffer2);
        return new Result(companion2.convertToArgbIntArray(vexFwkBuffer2.getHardwareBuffer()), new Size(vexFwkBuffer2.getHardwareBuffer().getWidth(), vexFwkBuffer2.getHardwareBuffer().getHeight()));
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public static final boolean isContourSupported() {
        return INSTANCE.isContourSupported();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isContourSupported_delegate$lambda$16() {
        boolean zContains = ((VexFwkObjectExtractorCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.OBJECT_EXTRACTION).getOrElse(VexFwkMetadataKey.PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES.INSTANCE, new C7441d(15))).contains((Object) VexFwkObjectExtractorCapabilityType.CAPABILITY_CONTOUR_SEGMENTATION);
        Log.d(TAG, "isContourSupported: " + zContains);
        return zContains;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkObjectExtractorCapabilities isContourSupported_delegate$lambda$16$lambda$14$lambda$13() {
        return new VexFwkObjectExtractorCapabilities(new int[0]);
    }

    public final VexFwkObjectExtractor configure() {
        return (VexFwkObjectExtractor) configureWith(this, new C8956d(1));
    }

    public final CompletableFuture<Result> extractObject(final Bitmap bitmap, final float touchCoordinateX, final float touchCoordinateY) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        CompletableFuture<Result> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: rm.e
            @Override // java.util.function.Supplier
            public final Object get() {
                return VexFwkObjectExtractor.extractObject$lambda$5(touchCoordinateX, touchCoordinateY, bitmap, this);
            }
        });
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final CompletableFuture<Result> extractObjectWithContourPath(Bitmap bitmap, Path contourPath) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(contourPath, "contourPath");
        CompletableFuture<Result> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3225a(bitmap, this, contourPath, 5));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
