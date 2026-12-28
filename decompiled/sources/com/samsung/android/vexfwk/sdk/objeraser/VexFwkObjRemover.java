package com.samsung.android.vexfwk.sdk.objeraser;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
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
import com.samsung.android.vexfwk.sdk.docscan.C3234e;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7333p;
import mu.C7339v;
import p312n1.C7441d;
import p426rm.C8953a;
import p426rm.C8954b;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007J-\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjRemover;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "", "mode", "Lcom/samsung/android/vexfwk/param/VexFwkObjectRemoverMode;", "removeObjectInternal", "Lkotlin/Result;", "Landroid/graphics/Bitmap;", "inputBitmap", "maskBitmap", "roi", "Landroid/graphics/Rect;", "removeObjectInternal-0E7RQCE", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Ljava/lang/Object;", "removeObject", "Ljava/util/concurrent/CompletableFuture;", "bitmap", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkObjRemover extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_INPUT_MASK = 1;
    private static final int STREAM_ID_OUTPUT_IMAGE = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkObjRemover";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C8954b(1));
    private static final Lazy supportedModes$delegate = AbstractC11248pe.m20529b(new C8954b(2));

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\f\u001a\u00020\r8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\u000fR'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjRemover$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_INPUT_MASK", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "supportedModes", "", "Lcom/samsung/android/vexfwk/param/VexFwkObjectRemoverMode;", "getSupportedModes$annotations", "getSupportedModes", "()Ljava/util/List;", "supportedModes$delegate", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSupportedModes$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final List<VexFwkObjectRemoverMode> getSupportedModes() {
            return (List) VexFwkObjRemover.supportedModes$delegate.getValue();
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkObjRemover.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VexFwkObjectRemoverMode.values().length];
            try {
                iArr[VexFwkObjectRemoverMode.TEXT_QUALITY_WITH_CHAR_MASK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VexFwkObjectRemoverMode.TEXT_QUALITY_WITHOUT_CHAR_MASK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void configure$default(VexFwkObjRemover vexFwkObjRemover, VexFwkObjectRemoverMode vexFwkObjectRemoverMode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            vexFwkObjectRemoverMode = VexFwkObjectRemoverMode.LOW_QUALITY;
        }
        vexFwkObjRemover.configure(vexFwkObjectRemoverMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2(VexFwkObjectRemoverMode effectiveMode, VexFwkObjRemover configureWith) {
        AbstractC6405j.m14278f(effectiveMode, "$effectiveMode");
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.OBJECT_REMOVAL, new C8953a(effectiveMode, 5));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1(VexFwkObjectRemoverMode effectiveMode, VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(effectiveMode, "$effectiveMode");
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 1, vexFwkStreamType, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 2, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        createSession.setConfigMetadata(new C8953a(effectiveMode, 3));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1$lambda$0(VexFwkObjectRemoverMode effectiveMode, VexFwkMetadataNative setConfigMetadata) {
        AbstractC6405j.m14278f(effectiveMode, "$effectiveMode");
        AbstractC6405j.m14278f(setConfigMetadata, "$this$setConfigMetadata");
        setConfigMetadata.set(VexFwkMetadataKey.OBJECT_REMOVER_MODE.INSTANCE, effectiveMode);
        return Unit.f28134a;
    }

    public static final List<VexFwkObjectRemoverMode> getSupportedModes() {
        return INSTANCE.getSupportedModes();
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$9() {
        return VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.OBJECT_REMOVAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap removeObject$lambda$8(Rect roi, int[] mask, VexFwkObjRemover this$0, Bitmap bitmap) {
        AbstractC6405j.m14278f(roi, "$roi");
        AbstractC6405j.m14278f(mask, "$mask");
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        String str = TAG;
        Log.d(str, "removeObject E");
        VexFwkBitmapHardware vexFwkBitmapHardware = new VexFwkBitmapHardware(roi.width(), roi.height(), 1, mask);
        Object objM22731removeObjectInternal0E7RQCE = this$0.m22731removeObjectInternal0E7RQCE(bitmap, vexFwkBitmapHardware.getBitmap(), roi);
        vexFwkBitmapHardware.close();
        AbstractC11267qe.m20542b(objM22731removeObjectInternal0E7RQCE);
        Bitmap bitmap2 = (Bitmap) objM22731removeObjectInternal0E7RQCE;
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int iWidth = roi.width();
        int iHeight = roi.height();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("removeObject : ", "x", " -> ", width, height);
        sbM8502s.append(iWidth);
        sbM8502s.append("x");
        sbM8502s.append(iHeight);
        Log.d(str, sbM8502s.toString());
        Log.d(str, "removeObject X");
        return bitmap2;
    }

    /* JADX INFO: renamed from: removeObjectInternal-0E7RQCE, reason: not valid java name */
    private final Object m22731removeObjectInternal0E7RQCE(Bitmap inputBitmap, Bitmap maskBitmap, Rect roi) {
        Object objM20541a;
        VexFwkBitmapHardware vexFwkBitmapHardware = new VexFwkBitmapHardware(roi.width(), roi.height(), 1, null);
        try {
            VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.addOutputBuffer(VexFwkSessionRequestKt.addInputBuffer(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, inputBitmap), 1, maskBitmap), 2, vexFwkBitmapHardware.getBitmap())).build();
            try {
                Object objM22730processRequestIoAF18A = getSession(VexFwkUsecase.OBJECT_REMOVAL).m22730processRequestIoAF18A(syncBuild);
                AbstractC12489ke.m21999a(syncBuild, null);
                if (!(objM22730processRequestIoAF18A instanceof C6864m)) {
                    VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
                    try {
                        VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                        AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                        objM22730processRequestIoAF18A = vexFwkNodeResultCode;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th2);
                            throw th3;
                        }
                    }
                }
                AbstractC11267qe.m20542b(objM22730processRequestIoAF18A);
                if (((VexFwkNodeResultCode) objM22730processRequestIoAF18A) != VexFwkNodeResultCode.OK) {
                    throw new IllegalStateException("Failed to remove object");
                }
                int i11 = roi.left;
                int i12 = roi.top;
                int i13 = roi.right;
                int i14 = roi.bottom;
                Bitmap.Config config = inputBitmap.getConfig();
                AbstractC6405j.m14275c(config);
                objM20541a = vexFwkBitmapHardware.toBitmapCropped(i11, i12, i13, i14, config);
                vexFwkBitmapHardware.close();
                return objM20541a;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC12489ke.m21999a(syncBuild, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            objM20541a = AbstractC11267qe.m20541a(th6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedModes_delegate$lambda$11() {
        return (List) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.OBJECT_REMOVAL, VexFwkMetadataKey.PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES.INSTANCE, new C7441d(14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedModes_delegate$lambda$11$lambda$10() {
        return INSTANCE.isAvailable() ? AbstractC7333p.m15779i(VexFwkObjectRemoverMode.LOW_QUALITY) : C7339v.f30921a;
    }

    public final void configure() {
        configure(VexFwkObjectRemoverMode.LOW_QUALITY);
    }

    public final CompletableFuture<Bitmap> removeObject(Bitmap bitmap, int[] mask, Rect roi) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(mask, "mask");
        AbstractC6405j.m14278f(roi, "roi");
        CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3234e(roi, mask, this, bitmap, 2));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final void configure(VexFwkObjectRemoverMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        int i11 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if ((i11 == 1 || i11 == 2) && !INSTANCE.getSupportedModes().contains(mode)) {
            mode = VexFwkObjectRemoverMode.LOW_QUALITY;
        }
        Log.d(TAG, "effectiveMode = " + mode);
        configureWith(this, new C8953a(mode, 4));
    }
}
