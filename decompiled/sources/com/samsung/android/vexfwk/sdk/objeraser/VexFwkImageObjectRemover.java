package com.samsung.android.vexfwk.sdk.objeraser;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmapHardware;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.param.VexFwkObjectRemoverMode;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import mu.C7339v;
import p290lm.C6748a;
import p312n1.C7441d;
import p344og.C7879b;
import p426rm.C8953a;
import p426rm.C8954b;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007J.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "", "mode", "Lcom/samsung/android/vexfwk/param/VexFwkObjectRemoverMode;", "removeObject", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "inputPath", "", "outputPath", "inputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover$ObjectMask;", "mediaScan", "", "Companion", "ObjectMask", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageObjectRemover extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_MASK = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageObjectRemover";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C7879b(29));
    private static final Lazy supportedModes$delegate = AbstractC11248pe.m20529b(new C8954b(0));

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\n\u001a\u00020\u000b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\rR'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u000f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_MASK", "", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "supportedModes", "", "Lcom/samsung/android/vexfwk/param/VexFwkObjectRemoverMode;", "getSupportedModes$annotations", "getSupportedModes", "()Ljava/util/List;", "supportedModes$delegate", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSupportedModes$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final List<VexFwkObjectRemoverMode> getSupportedModes() {
            return (List) VexFwkImageObjectRemover.supportedModes$delegate.getValue();
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkImageObjectRemover.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover$ObjectMask;", "", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "cropRect", "Landroid/graphics/Rect;", "<init>", "([ILandroid/util/Size;Landroid/graphics/Rect;)V", "getMask", "()[I", "setMask", "([I)V", "getSize", "()Landroid/util/Size;", "setSize", "(Landroid/util/Size;)V", "getCropRect", "()Landroid/graphics/Rect;", "setCropRect", "(Landroid/graphics/Rect;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ObjectMask {
        private Rect cropRect;
        private int[] mask;
        private Size size;

        public ObjectMask(int[] mask, Size size, Rect cropRect) {
            AbstractC6405j.m14278f(mask, "mask");
            AbstractC6405j.m14278f(size, "size");
            AbstractC6405j.m14278f(cropRect, "cropRect");
            this.mask = mask;
            this.size = size;
            this.cropRect = cropRect;
        }

        public static /* synthetic */ ObjectMask copy$default(ObjectMask objectMask, int[] iArr, Size size, Rect rect, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                iArr = objectMask.mask;
            }
            if ((i11 & 2) != 0) {
                size = objectMask.size;
            }
            if ((i11 & 4) != 0) {
                rect = objectMask.cropRect;
            }
            return objectMask.copy(iArr, size, rect);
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

        public final ObjectMask copy(int[] mask, Size size, Rect cropRect) {
            AbstractC6405j.m14278f(mask, "mask");
            AbstractC6405j.m14278f(size, "size");
            AbstractC6405j.m14278f(cropRect, "cropRect");
            return new ObjectMask(mask, size, cropRect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ObjectMask)) {
                return false;
            }
            ObjectMask objectMask = (ObjectMask) other;
            return AbstractC6405j.m14274b(this.mask, objectMask.mask) && AbstractC6405j.m14274b(this.size, objectMask.size) && AbstractC6405j.m14274b(this.cropRect, objectMask.cropRect);
        }

        public final Rect getCropRect() {
            return this.cropRect;
        }

        public final int[] getMask() {
            return this.mask;
        }

        public final Size getSize() {
            return this.size;
        }

        public int hashCode() {
            return this.cropRect.hashCode() + ((this.size.hashCode() + (Arrays.hashCode(this.mask) * 31)) * 31);
        }

        public final void setCropRect(Rect rect) {
            AbstractC6405j.m14278f(rect, "<set-?>");
            this.cropRect = rect;
        }

        public final void setMask(int[] iArr) {
            AbstractC6405j.m14278f(iArr, "<set-?>");
            this.mask = iArr;
        }

        public final void setSize(Size size) {
            AbstractC6405j.m14278f(size, "<set-?>");
            this.size = size;
        }

        public String toString() {
            return "ObjectMask(mask=" + Arrays.toString(this.mask) + ", size=" + this.size + ", cropRect=" + this.cropRect + ")";
        }
    }

    public static /* synthetic */ void configure$default(VexFwkImageObjectRemover vexFwkImageObjectRemover, VexFwkObjectRemoverMode vexFwkObjectRemoverMode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            vexFwkObjectRemoverMode = VexFwkObjectRemoverMode.LOW_QUALITY;
        }
        vexFwkImageObjectRemover.configure(vexFwkObjectRemoverMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2(VexFwkObjectRemoverMode mode, VexFwkImageObjectRemover configureWith) {
        AbstractC6405j.m14278f(mode, "$mode");
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.IMAGE_OBJECT_REMOVAL, new C8953a(mode, 1));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1(VexFwkObjectRemoverMode mode, VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(mode, "$mode");
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, VexFwkStreamType.BUFFER, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        createSession.setConfigMetadata(new C8953a(mode, 2));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1$lambda$0(VexFwkObjectRemoverMode mode, VexFwkMetadataNative setConfigMetadata) {
        AbstractC6405j.m14278f(mode, "$mode");
        AbstractC6405j.m14278f(setConfigMetadata, "$this$setConfigMetadata");
        setConfigMetadata.set(VexFwkMetadataKey.OBJECT_REMOVER_MODE.INSTANCE, mode);
        return Unit.f28134a;
    }

    public static final List<VexFwkObjectRemoverMode> getSupportedModes() {
        return INSTANCE.getSupportedModes();
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$11() {
        return VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_OBJECT_REMOVAL);
    }

    public static /* synthetic */ CompletableFuture removeObject$default(VexFwkImageObjectRemover vexFwkImageObjectRemover, String str, String str2, ObjectMask objectMask, boolean z9, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        return vexFwkImageObjectRemover.removeObject(str, str2, objectMask, z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkNodeResultCode removeObject$lambda$10(boolean z9, ObjectMask inputMask, final String inputPath, final String outputPath, VexFwkImageObjectRemover this$0) throws Throwable {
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
            VexFwkSessionRequest.Builder builderAddInputBuffer = VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmapCropped);
            final int i11 = z9 ? 1 : 0;
            VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(builderAddInputBuffer, new Function1() { // from class: rm.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VexFwkImageObjectRemover.removeObject$lambda$10$lambda$4(inputPath, outputPath, i11, (VexFwkMetadataNative) obj);
                }
            })).build();
            try {
                Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_OBJECT_REMOVAL).m22730processRequestIoAF18A(syncBuild);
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
    public static final Unit removeObject$lambda$10$lambda$4(String inputPath, String outputPath, int i11, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(inputPath, "$inputPath");
        AbstractC6405j.m14278f(outputPath, "$outputPath");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.INPUT_PATH.INSTANCE, inputPath);
        setSettingMetadata.set(VexFwkMetadataKey.OUTPUT_PATH.INSTANCE, outputPath);
        setSettingMetadata.set(VexFwkMetadataKey.MEDIA_SCAN.INSTANCE, Integer.valueOf(i11));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedModes_delegate$lambda$13() {
        return (List) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.IMAGE_OBJECT_REMOVAL, VexFwkMetadataKey.PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES.INSTANCE, new C7441d(13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedModes_delegate$lambda$13$lambda$12() {
        return INSTANCE.isAvailable() ? AbstractC7333p.m15779i(VexFwkObjectRemoverMode.LOW_QUALITY) : C7339v.f30921a;
    }

    public final void configure(VexFwkObjectRemoverMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        if (!INSTANCE.getSupportedModes().contains(mode)) {
            throw new IllegalStateException("Check failed.");
        }
        configureWith(this, new C8953a(mode, 0));
    }

    public final CompletableFuture<VexFwkNodeResultCode> removeObject(String inputPath, String outputPath, ObjectMask inputMask, boolean mediaScan) {
        AbstractC6405j.m14278f(inputPath, "inputPath");
        AbstractC6405j.m14278f(outputPath, "outputPath");
        AbstractC6405j.m14278f(inputMask, "inputMask");
        CompletableFuture<VexFwkNodeResultCode> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C6748a(mediaScan, inputMask, inputPath, outputPath, this, 1));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
