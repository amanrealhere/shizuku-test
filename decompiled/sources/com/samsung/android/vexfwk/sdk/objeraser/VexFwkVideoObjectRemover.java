package com.samsung.android.vexfwk.sdk.objeraser;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.C3118c;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmapHardware;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import p290lm.C6748a;
import p426rm.C8956d;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J.\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "removeObject", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "inputPath", "", "outputPath", "inputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover$ObjectMask;", "mediaScan", "", "Companion", "ObjectMask", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC6854c
public final class VexFwkVideoObjectRemover extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_MASK = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkVideoObjectRemover";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.VIDEO_OBJECT_REMOVAL);

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_MASK", "", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkVideoObjectRemover.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover$ObjectMask;", "", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "cropRect", "Landroid/graphics/Rect;", "maskFrameTimestampMs", "", "<init>", "([ILandroid/util/Size;Landroid/graphics/Rect;J)V", "getMask", "()[I", "setMask", "([I)V", "getSize", "()Landroid/util/Size;", "setSize", "(Landroid/util/Size;)V", "getCropRect", "()Landroid/graphics/Rect;", "setCropRect", "(Landroid/graphics/Rect;)V", "getMaskFrameTimestampMs", "()J", "setMaskFrameTimestampMs", "(J)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ObjectMask {
        private Rect cropRect;
        private int[] mask;
        private long maskFrameTimestampMs;
        private Size size;

        public ObjectMask(int[] mask, Size size, Rect cropRect, long j11) {
            AbstractC6405j.m14278f(mask, "mask");
            AbstractC6405j.m14278f(size, "size");
            AbstractC6405j.m14278f(cropRect, "cropRect");
            this.mask = mask;
            this.size = size;
            this.cropRect = cropRect;
            this.maskFrameTimestampMs = j11;
        }

        public static /* synthetic */ ObjectMask copy$default(ObjectMask objectMask, int[] iArr, Size size, Rect rect, long j11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                iArr = objectMask.mask;
            }
            if ((i11 & 2) != 0) {
                size = objectMask.size;
            }
            if ((i11 & 4) != 0) {
                rect = objectMask.cropRect;
            }
            if ((i11 & 8) != 0) {
                j11 = objectMask.maskFrameTimestampMs;
            }
            Rect rect2 = rect;
            return objectMask.copy(iArr, size, rect2, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int[] getMask() {
            return this.mask;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Size getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Rect getCropRect() {
            return this.cropRect;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getMaskFrameTimestampMs() {
            return this.maskFrameTimestampMs;
        }

        public final ObjectMask copy(int[] mask, Size size, Rect cropRect, long maskFrameTimestampMs) {
            AbstractC6405j.m14278f(mask, "mask");
            AbstractC6405j.m14278f(size, "size");
            AbstractC6405j.m14278f(cropRect, "cropRect");
            return new ObjectMask(mask, size, cropRect, maskFrameTimestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ObjectMask)) {
                return false;
            }
            ObjectMask objectMask = (ObjectMask) other;
            return AbstractC6405j.m14274b(this.mask, objectMask.mask) && AbstractC6405j.m14274b(this.size, objectMask.size) && AbstractC6405j.m14274b(this.cropRect, objectMask.cropRect) && this.maskFrameTimestampMs == objectMask.maskFrameTimestampMs;
        }

        public final Rect getCropRect() {
            return this.cropRect;
        }

        public final int[] getMask() {
            return this.mask;
        }

        public final long getMaskFrameTimestampMs() {
            return this.maskFrameTimestampMs;
        }

        public final Size getSize() {
            return this.size;
        }

        public int hashCode() {
            return Long.hashCode(this.maskFrameTimestampMs) + ((this.cropRect.hashCode() + ((this.size.hashCode() + (Arrays.hashCode(this.mask) * 31)) * 31)) * 31);
        }

        public final void setCropRect(Rect rect) {
            AbstractC6405j.m14278f(rect, "<set-?>");
            this.cropRect = rect;
        }

        public final void setMask(int[] iArr) {
            AbstractC6405j.m14278f(iArr, "<set-?>");
            this.mask = iArr;
        }

        public final void setMaskFrameTimestampMs(long j11) {
            this.maskFrameTimestampMs = j11;
        }

        public final void setSize(Size size) {
            AbstractC6405j.m14278f(size, "<set-?>");
            this.size = size;
        }

        public String toString() {
            return "ObjectMask(mask=" + Arrays.toString(this.mask) + ", size=" + this.size + ", cropRect=" + this.cropRect + ", maskFrameTimestampMs=" + this.maskFrameTimestampMs + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkVideoObjectRemover configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.VIDEO_OBJECT_REMOVAL, new C8956d(2));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, VexFwkStreamType.BUFFER, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public static /* synthetic */ CompletableFuture removeObject$default(VexFwkVideoObjectRemover vexFwkVideoObjectRemover, String str, String str2, ObjectMask objectMask, boolean z9, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        return vexFwkVideoObjectRemover.removeObject(str, str2, objectMask, z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkNodeResultCode removeObject$lambda$9(boolean z9, ObjectMask inputMask, String inputPath, String outputPath, VexFwkVideoObjectRemover this$0) throws Throwable {
        AbstractC6405j.m14278f(inputMask, "$inputMask");
        AbstractC6405j.m14278f(inputPath, "$inputPath");
        AbstractC6405j.m14278f(outputPath, "$outputPath");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "removeObject E");
        Log.d(str, "inputMask size " + inputMask.getSize() + ", cropRect " + inputMask.getCropRect());
        VexFwkBitmapHardware vexFwkBitmapHardware = new VexFwkBitmapHardware(inputMask.getSize().getWidth(), inputMask.getSize().getHeight(), 1, inputMask.getMask());
        try {
            Bitmap bitmapCropped = vexFwkBitmapHardware.toBitmapCropped(inputMask.getCropRect().left, inputMask.getCropRect().top, inputMask.getCropRect().right, inputMask.getCropRect().bottom, Bitmap.Config.ARGB_8888);
            AbstractC12489ke.m21999a(vexFwkBitmapHardware, null);
            VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmapCropped), new C3118c(inputMask, inputPath, outputPath, z9 ? 1 : 0, 2))).build();
            try {
                Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.VIDEO_OBJECT_REMOVAL).m22730processRequestIoAF18A(syncBuild);
                AbstractC12489ke.m21999a(syncBuild, null);
                Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                    throw thM14262a;
                }
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
                try {
                    VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                    AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                    bitmapCropped.recycle();
                    Log.d(str, "removeObject X");
                    return vexFwkNodeResultCode;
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
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC12489ke.m21999a(vexFwkBitmapHardware, th6);
                throw th7;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeObject$lambda$9$lambda$3(ObjectMask inputMask, String inputPath, String outputPath, int i11, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(inputMask, "$inputMask");
        AbstractC6405j.m14278f(inputPath, "$inputPath");
        AbstractC6405j.m14278f(outputPath, "$outputPath");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS.INSTANCE, Long.valueOf(inputMask.getMaskFrameTimestampMs()));
        setSettingMetadata.set(VexFwkMetadataKey.INPUT_PATH.INSTANCE, inputPath);
        setSettingMetadata.set(VexFwkMetadataKey.OUTPUT_PATH.INSTANCE, outputPath);
        setSettingMetadata.set(VexFwkMetadataKey.MEDIA_SCAN.INSTANCE, Integer.valueOf(i11));
        return Unit.f28134a;
    }

    public final VexFwkVideoObjectRemover configure() {
        return (VexFwkVideoObjectRemover) configureWith(this, new C8956d(3));
    }

    public final CompletableFuture<VexFwkNodeResultCode> removeObject(String inputPath, String outputPath, ObjectMask inputMask, boolean mediaScan) {
        AbstractC6405j.m14278f(inputPath, "inputPath");
        AbstractC6405j.m14278f(outputPath, "outputPath");
        AbstractC6405j.m14278f(inputMask, "inputMask");
        CompletableFuture<VexFwkNodeResultCode> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C6748a(mediaScan, inputMask, inputPath, outputPath, this, 2));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
