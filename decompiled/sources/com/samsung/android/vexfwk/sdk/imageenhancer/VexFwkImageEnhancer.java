package com.samsung.android.vexfwk.sdk.imageenhancer;

import android.graphics.Bitmap;
import android.util.Log;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import com.samsung.android.vexfwk.imageenhancer.EnhanceType;
import com.samsung.android.vexfwk.imageenhancer.VexFwkImageEnhancerCapabilities;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkImageEnhancerParams;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.C3225a;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import im.C5685a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import p004a3.AbstractC0073a;
import p112e5.C4193a;
import p195hi.C5422b;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageenhancer/VexFwkImageEnhancer;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "applyImageEnhancer", "Ljava/util/concurrent/CompletableFuture;", "Landroid/graphics/Bitmap;", "inputBitmap", "enhanceType", "Lcom/samsung/android/vexfwk/imageenhancer/EnhanceType;", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageEnhancer extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_IMAGE = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageEnhancer";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_ENHANCER);

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageenhancer/VexFwkImageEnhancer$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "capabilities", "", "Lcom/samsung/android/vexfwk/imageenhancer/EnhanceType;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VexFwkImageEnhancerCapabilities capabilities$lambda$1$lambda$0() {
            return VexFwkImageEnhancer.INSTANCE.isAvailable() ? new VexFwkImageEnhancerCapabilities(EnhanceType.getEntries()) : new VexFwkImageEnhancerCapabilities();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final List<EnhanceType> capabilities() {
            VexFwkImageEnhancerCapabilities vexFwkImageEnhancerCapabilities = (VexFwkImageEnhancerCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.IMAGE_ENHANCER).getOrElse(VexFwkMetadataKey.PROPERTY_IMAGE_ENHANCER_CAPABILITIES.INSTANCE, new C4193a(29));
            AbstractC0073a.m145A("capabilities : ", AbstractC7332o.m15727O(vexFwkImageEnhancerCapabilities, null, null, null, null, 63), VexFwkImageEnhancer.TAG);
            return vexFwkImageEnhancerCapabilities;
        }

        public final boolean isAvailable() {
            return VexFwkImageEnhancer.isAvailable;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap applyImageEnhancer$lambda$11(Bitmap inputBitmap, EnhanceType enhanceType, VexFwkImageEnhancer this$0) throws Throwable {
        AbstractC6405j.m14278f(inputBitmap, "$inputBitmap");
        AbstractC6405j.m14278f(enhanceType, "$enhanceType");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "applyImageEnhancer E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, inputBitmap), new C5422b(10, enhanceType))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_ENHANCER).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                Object obj = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                if (obj == null) {
                    throw new IllegalStateException("Result code is null for the request");
                }
                VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) obj;
                if (vexFwkNodeResultCode != VexFwkNodeResultCode.OK) {
                    throw new IllegalStateException(("Failed to Enhance Image ResultCode : " + vexFwkNodeResultCode).toString());
                }
                List<VexFwkSessionPartialResult> partialResults = vexFwkSessionTotalResult.getPartialResults();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = partialResults.iterator();
                while (it.hasNext()) {
                    AbstractC7337t.m15788r(arrayList, ((VexFwkSessionPartialResult) it.next()).getOutputBuffers());
                }
                for (Object obj2 : arrayList) {
                    if (((VexFwkBuffer) obj2).getStreamId() == 1) {
                        Bitmap bitmapConvertToBitmap$default = VexFwkHardwareBufferNative.Companion.convertToBitmap$default(VexFwkHardwareBufferNative.INSTANCE, ((VexFwkBuffer) obj2).getHardwareBuffer(), false, null, 6, null);
                        String str2 = TAG;
                        Log.d(str2, "Image Enhance SUCCESS, ResultCode : " + vexFwkNodeResultCode);
                        AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                        Log.d(str2, "applyImageEnhancer X");
                        AbstractC6405j.m14275c(bitmapConvertToBitmap$default);
                        return bitmapConvertToBitmap$default;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applyImageEnhancer$lambda$11$lambda$2(EnhanceType enhanceType, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(enhanceType, "$enhanceType");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.IMAGE_ENHANCER_PARAMS.INSTANCE, new VexFwkImageEnhancerParams(enhanceType));
        return Unit.f28134a;
    }

    public static final List<EnhanceType> capabilities() {
        return INSTANCE.capabilities();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkImageEnhancer configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.IMAGE_ENHANCER, new C5685a(27));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public final CompletableFuture<Bitmap> applyImageEnhancer(Bitmap inputBitmap, EnhanceType enhanceType) {
        AbstractC6405j.m14278f(inputBitmap, "inputBitmap");
        AbstractC6405j.m14278f(enhanceType, "enhanceType");
        CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3225a(inputBitmap, enhanceType, this, 3));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final VexFwkImageEnhancer configure() {
        return (VexFwkImageEnhancer) configureWith(this, new C5685a(28));
    }
}
