package com.samsung.android.vexfwk.sdk.docscan;

import ai.C0261d;
import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import android.util.Size;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmapHardware;
import com.samsung.android.vexfwk.docscan.VexFwkDocDewarpModes;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkCpuBoost;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkDocumentScanRect;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J1\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDewarper;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "cpuBoost", "", "dewarpDocumentImpl", "Ljava/util/concurrent/CompletableFuture;", "Landroid/graphics/Bitmap;", "T", "buffer", "corners", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "dewarpMode", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocDewarpModes$Companion$DewarpMode;", "(Ljava/lang/Object;Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;Lcom/samsung/android/vexfwk/docscan/VexFwkDocDewarpModes$Companion$DewarpMode;)Ljava/util/concurrent/CompletableFuture;", "dewarpDocument", "image", "Landroid/media/Image;", "bitmap", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocDewarper extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_IMAGE = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkDocDewarper";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.DOCUMENT_DEWARPING);

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDewarper$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkDocDewarper.isAvailable;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2(boolean z9, VexFwkDocDewarper configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.DOCUMENT_DEWARPING, new C3233d(0, z9));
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
            createSession.setConfigMetadata(new C3237h(1));
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1$lambda$0(VexFwkMetadataNative setConfigMetadata) {
        AbstractC6405j.m14278f(setConfigMetadata, "$this$setConfigMetadata");
        setConfigMetadata.set(VexFwkMetadataKey.CPU_BOOST.INSTANCE, Integer.valueOf(VexFwkCpuBoost.ENABLE.getValue()));
        return Unit.f28134a;
    }

    public static /* synthetic */ CompletableFuture dewarpDocument$default(VexFwkDocDewarper vexFwkDocDewarper, Image image, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocDewarpModes.Companion.DewarpMode dewarpMode, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            dewarpMode = VexFwkDocDewarpModes.Companion.DewarpMode.DEWARP_MODE_CV;
        }
        return vexFwkDocDewarper.dewarpDocument(image, vexFwkDocumentCorners, dewarpMode);
    }

    private final <T> CompletableFuture<Bitmap> dewarpDocumentImpl(T buffer, VexFwkDocumentCorners corners, VexFwkDocDewarpModes.Companion.DewarpMode dewarpMode) {
        CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3234e(buffer, corners, dewarpMode, this, 0));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap dewarpDocumentImpl$lambda$13(Object obj, VexFwkDocumentCorners corners, VexFwkDocDewarpModes.Companion.DewarpMode dewarpMode, VexFwkDocDewarper this$0) throws Throwable {
        Size size;
        AbstractC6405j.m14278f(corners, "$corners");
        AbstractC6405j.m14278f(dewarpMode, "$dewarpMode");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "dewarpDocumentImpl E");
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
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addOutputBuffer(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj), 1, vexFwkBitmapHardware.getBitmap()), new C0261d(2, corners, dewarpMode))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.DOCUMENT_DEWARPING).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                VexFwkDocumentScanRect vexFwkDocumentScanRect = (VexFwkDocumentScanRect) vexFwkSessionTotalResult.getResultMetadata().getOrElse(VexFwkMetadataKey.DOCUMENT_SCAN_RECT.INSTANCE, new C3236g(3));
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.d(str, "documentRectificationRect(" + vexFwkDocumentScanRect + ")");
                try {
                    Bitmap bitmapCropped = vexFwkBitmapHardware.toBitmapCropped(vexFwkDocumentScanRect.getLeft(), vexFwkDocumentScanRect.getTop(), vexFwkDocumentScanRect.getRight(), vexFwkDocumentScanRect.getBottom(), Bitmap.Config.ARGB_8888);
                    AbstractC12489ke.m21999a(vexFwkBitmapHardware, null);
                    Log.d(str, "dewarpDocumentImpl X");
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
                    AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC12489ke.m21999a(syncBuild, th6);
                throw th7;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dewarpDocumentImpl$lambda$13$lambda$4(VexFwkDocumentCorners corners, VexFwkDocDewarpModes.Companion.DewarpMode dewarpMode, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(corners, "$corners");
        AbstractC6405j.m14278f(dewarpMode, "$dewarpMode");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_RECT.INSTANCE, corners);
        setSettingMetadata.set(VexFwkMetadataKey.DOCUMENT_DEWARP_MODE.INSTANCE, Integer.valueOf(dewarpMode.getValue()));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkDocumentScanRect dewarpDocumentImpl$lambda$13$lambda$8$lambda$7$lambda$6() throws Exception {
        throw new Exception("Request Failed due to no ROI metadata found in result metadata.");
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public final VexFwkDocDewarper configure() {
        return configure(false);
    }

    public final CompletableFuture<Bitmap> dewarpDocument(Image image, VexFwkDocumentCorners corners, VexFwkDocDewarpModes.Companion.DewarpMode dewarpMode) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(corners, "corners");
        AbstractC6405j.m14278f(dewarpMode, "dewarpMode");
        return dewarpDocumentImpl(image, corners, dewarpMode);
    }

    public final VexFwkDocDewarper configure(boolean cpuBoost) {
        return (VexFwkDocDewarper) configureWith(this, new C3233d(1, cpuBoost));
    }

    public final CompletableFuture<Bitmap> dewarpDocument(Bitmap bitmap, VexFwkDocumentCorners corners, VexFwkDocDewarpModes.Companion.DewarpMode dewarpMode) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(corners, "corners");
        AbstractC6405j.m14278f(dewarpMode, "dewarpMode");
        return dewarpDocumentImpl(bitmap, corners, dewarpMode);
    }

    public static /* synthetic */ CompletableFuture dewarpDocument$default(VexFwkDocDewarper vexFwkDocDewarper, Bitmap bitmap, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocDewarpModes.Companion.DewarpMode dewarpMode, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            dewarpMode = VexFwkDocDewarpModes.Companion.DewarpMode.DEWARP_MODE_CV;
        }
        return vexFwkDocDewarper.dewarpDocument(bitmap, vexFwkDocumentCorners, dewarpMode);
    }
}
