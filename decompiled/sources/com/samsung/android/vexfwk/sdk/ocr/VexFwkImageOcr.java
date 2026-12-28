package com.samsung.android.vexfwk.sdk.ocr;

import af.C0244b;
import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrCapabilities;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrCapabilityType;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrFuncType;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrOptionVersion;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrResultCode;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrResultVersion;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.param.VexFwkOcrAdditionalMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrProcessMode;
import com.samsung.android.vexfwk.param.VexFwkOcrRecognizeOptions;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMetaV2;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p028b5.C1029k;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\nH\u0002¢\u0006\u0002\u0010\fJ+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\nH\u0002¢\u0006\u0002\u0010\fJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u0002H\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0017J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u0019J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u0006\u0010\u0016\u001a\u00020\u0017J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u0006\u0010\u0018\u001a\u00020\u0019J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "mode", "Lcom/samsung/android/vexfwk/param/VexFwkOcrProcessMode;", "hasTextImpl", "Ljava/util/concurrent/CompletableFuture;", "", "T", "buffer", "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;", "options", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;", "(Ljava/lang/Object;Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;)Ljava/util/concurrent/CompletableFuture;", "recognizeImpl", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result;", "processResult", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "hasText", "bitmap", "Landroid/graphics/Bitmap;", "image", "Landroid/media/Image;", "recognize", "checkOptionSupport", "Companion", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageOcr extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageOcr";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_OCR);
    private static final Lazy capabilities$delegate = AbstractC11248pe.m20529b(new C0244b(14));
    private static final Lazy ocrOptionVersion$delegate = AbstractC11248pe.m20529b(new C0244b(15));

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\rR'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013R'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "capabilities", "", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilityType;", "getCapabilities$annotations", "getCapabilities", "()Ljava/util/List;", "capabilities$delegate", "Lkotlin/Lazy;", "ocrOptionVersion", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrOptionVersion;", "getOcrOptionVersion$annotations", "getOcrOptionVersion", "ocrOptionVersion$delegate", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getCapabilities$annotations() {
        }

        public static /* synthetic */ void getOcrOptionVersion$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final List<VexFwkImageOcrCapabilityType> getCapabilities() {
            return (List) VexFwkImageOcr.capabilities$delegate.getValue();
        }

        public final List<VexFwkImageOcrOptionVersion> getOcrOptionVersion() {
            return (List) VexFwkImageOcr.ocrOptionVersion$delegate.getValue();
        }

        public final boolean isAvailable() {
            return VexFwkImageOcr.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result;", "", "<init>", "()V", "SuccessWithData", "Error", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result$SuccessWithData;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Result {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result;", "resultCode", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;)V", "getResultCode", "()Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Error extends Result {
            private final VexFwkImageOcrResultCode resultCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(VexFwkImageOcrResultCode resultCode) {
                super(null);
                AbstractC6405j.m14278f(resultCode, "resultCode");
                this.resultCode = resultCode;
            }

            public static /* synthetic */ Error copy$default(Error error, VexFwkImageOcrResultCode vexFwkImageOcrResultCode, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    vexFwkImageOcrResultCode = error.resultCode;
                }
                return error.copy(vexFwkImageOcrResultCode);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VexFwkImageOcrResultCode getResultCode() {
                return this.resultCode;
            }

            public final Error copy(VexFwkImageOcrResultCode resultCode) {
                AbstractC6405j.m14278f(resultCode, "resultCode");
                return new Error(resultCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.resultCode == ((Error) other).resultCode;
            }

            public final VexFwkImageOcrResultCode getResultCode() {
                return this.resultCode;
            }

            public int hashCode() {
                return this.resultCode.hashCode();
            }

            public String toString() {
                return "Error(resultCode=" + this.resultCode + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result$SuccessWithData;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcr$Result;", "ocrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;)V", "getOcrResult", "()Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class SuccessWithData extends Result {
            private final VexFwkOcrResultV2 ocrResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SuccessWithData(VexFwkOcrResultV2 ocrResult) {
                super(null);
                AbstractC6405j.m14278f(ocrResult, "ocrResult");
                this.ocrResult = ocrResult;
            }

            public static /* synthetic */ SuccessWithData copy$default(SuccessWithData successWithData, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    vexFwkOcrResultV2 = successWithData.ocrResult;
                }
                return successWithData.copy(vexFwkOcrResultV2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VexFwkOcrResultV2 getOcrResult() {
                return this.ocrResult;
            }

            public final SuccessWithData copy(VexFwkOcrResultV2 ocrResult) {
                AbstractC6405j.m14278f(ocrResult, "ocrResult");
                return new SuccessWithData(ocrResult);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SuccessWithData) && AbstractC6405j.m14274b(this.ocrResult, ((SuccessWithData) other).ocrResult);
            }

            public final VexFwkOcrResultV2 getOcrResult() {
                return this.ocrResult;
            }

            public int hashCode() {
                return this.ocrResult.hashCode();
            }

            public String toString() {
                return "SuccessWithData(ocrResult=" + this.ocrResult + ")";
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
    public static final VexFwkImageOcrCapabilities capabilities_delegate$lambda$21() {
        VexFwkImageOcrCapabilities vexFwkImageOcrCapabilities = (VexFwkImageOcrCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.IMAGE_OCR).getOrElse(VexFwkMetadataKey.PROPERTY_IMAGE_OCR_CAPABILITIES.INSTANCE, new C1029k(24));
        AbstractC0073a.m145A("capabilities : ", AbstractC7332o.m15727O(vexFwkImageOcrCapabilities, null, null, null, null, 63), TAG);
        return vexFwkImageOcrCapabilities;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkImageOcrCapabilities capabilities_delegate$lambda$21$lambda$19$lambda$18() {
        return new VexFwkImageOcrCapabilities(new int[0]);
    }

    private final VexFwkOcrRecognizeOptions checkOptionSupport(VexFwkOcrRecognizeOptions options) {
        if (options == null) {
            return null;
        }
        VexFwkImageOcrOptionVersion vexFwkImageOcrOptionVersion = options instanceof VexFwkOcrRecognizeOptions.C3198V1 ? VexFwkImageOcrOptionVersion.V1 : null;
        if (vexFwkImageOcrOptionVersion != null && INSTANCE.getOcrOptionVersion().contains(vexFwkImageOcrOptionVersion)) {
            return options;
        }
        Log.w(TAG, "VexFwkImageOcr only supports V1 options. Received unsupported option version. Running without options.");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2(VexFwkOcrProcessMode mode, VexFwkImageOcr configureWith) {
        AbstractC6405j.m14278f(mode, "$mode");
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.IMAGE_OCR, new C3273a(mode, 0));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1(VexFwkOcrProcessMode mode, VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(mode, "$mode");
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, VexFwkStreamType.BUFFER, VexFwkStreamUsage.IMAGE, 0, 0, 0, null, MOCRLang.KANNADA, null);
        createSession.setConfigMetadata(new C3273a(mode, 2));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1$lambda$0(VexFwkOcrProcessMode mode, VexFwkMetadataNative setConfigMetadata) {
        AbstractC6405j.m14278f(mode, "$mode");
        AbstractC6405j.m14278f(setConfigMetadata, "$this$setConfigMetadata");
        setConfigMetadata.set(VexFwkMetadataKey.OCR_PROCESS_MODE.INSTANCE, Integer.valueOf(mode.getValue()));
        return Unit.f28134a;
    }

    public static final List<VexFwkImageOcrCapabilityType> getCapabilities() {
        return INSTANCE.getCapabilities();
    }

    public static final List<VexFwkImageOcrOptionVersion> getOcrOptionVersion() {
        return INSTANCE.getOcrOptionVersion();
    }

    private final <T> CompletableFuture<Boolean> hasTextImpl(T buffer) {
        return hasTextImpl(buffer, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean hasTextImpl$lambda$10(VexFwkImageOcr this$0, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Object obj) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.i(str, "hasTextImpl E");
        boolean zBooleanValue = false;
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj), new C3278f(this$0.checkOptionSupport(vexFwkOcrRecognizeOptions), 2))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_OCR).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = kotlin.Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                Object obj2 = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                AbstractC6405j.m14275c(obj2);
                if (WhenMappings.$EnumSwitchMapping$0[((VexFwkNodeResultCode) obj2).ordinal()] == 1) {
                    Object obj3 = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_HAS_TEXT.INSTANCE);
                    AbstractC6405j.m14275c(obj3);
                    zBooleanValue = ((Boolean) obj3).booleanValue();
                }
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                Log.i(str, "hasTextImpl X");
                return boolValueOf;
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
    public static final Unit hasTextImpl$lambda$10$lambda$4(VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.OCR_FUNCTION.INSTANCE, Integer.valueOf(VexFwkImageOcrFuncType.HAS_TEXT.getValue()));
        if (vexFwkOcrRecognizeOptions != null) {
            setSettingMetadata.set(VexFwkMetadataKey.OCR_RECOGNIZE_OPTION.INSTANCE, vexFwkOcrRecognizeOptions);
        }
        return Unit.f28134a;
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ocrOptionVersion_delegate$lambda$24() {
        List list = (List) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.IMAGE_OCR, VexFwkMetadataKey.PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES.INSTANCE, new C1029k(25));
        Log.d(TAG, "options : " + list);
        return list;
    }

    private final Result processResult(VexFwkSessionTotalResult totalResult) {
        VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) totalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
        if ((vexFwkNodeResultCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vexFwkNodeResultCode.ordinal()]) != 1) {
            return new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
        }
        VexFwkOcrResultMeta vexFwkOcrResultMeta = (VexFwkOcrResultMeta) totalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_RESULT.INSTANCE);
        VexFwkOcrAdditionalMeta vexFwkOcrAdditionalMeta = (VexFwkOcrAdditionalMeta) totalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_ADDITIONAL_RESULT.INSTANCE);
        VexFwkOcrResultMetaV2 vexFwkOcrResultMetaV2 = (VexFwkOcrResultMetaV2) totalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_RESULT_V2.INSTANCE);
        if (vexFwkOcrResultMeta == null && vexFwkOcrResultMetaV2 == null) {
            Log.e(TAG, "No result metadata found!");
            return new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
        }
        if (vexFwkOcrResultMetaV2 == null && vexFwkOcrResultMeta != null) {
            vexFwkOcrResultMetaV2 = new VexFwkOcrResultMetaV2(vexFwkOcrResultMeta, vexFwkOcrAdditionalMeta);
        }
        return vexFwkOcrResultMetaV2 == null ? new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN) : new Result.SuccessWithData(vexFwkOcrResultMetaV2.toResult());
    }

    private final <T> CompletableFuture<Result> recognizeImpl(T buffer) {
        return recognizeImpl(buffer, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result recognizeImpl$lambda$17(VexFwkImageOcr this$0, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Object obj) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.i(str, "recognizeV2Impl E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj), new C3278f(this$0.checkOptionSupport(vexFwkOcrRecognizeOptions), 1))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_OCR).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = kotlin.Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request: ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                Result resultProcessResult = this$0.processResult(vexFwkSessionTotalResult);
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.i(str, "recognizeV2Impl X");
                return resultProcessResult;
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
    public static final Unit recognizeImpl$lambda$17$lambda$12(VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE, VexFwkImageOcrResultVersion.RESULT_V2);
        setSettingMetadata.set(VexFwkMetadataKey.OCR_FUNCTION.INSTANCE, Integer.valueOf(VexFwkImageOcrFuncType.RECOGNIZE.getValue()));
        if (vexFwkOcrRecognizeOptions != null) {
            setSettingMetadata.set(VexFwkMetadataKey.OCR_RECOGNIZE_OPTION.INSTANCE, vexFwkOcrRecognizeOptions);
        }
        return Unit.f28134a;
    }

    public final VexFwkImageOcr configure() {
        return configure(VexFwkOcrProcessMode.SINGLE);
    }

    public final CompletableFuture<Boolean> hasText(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return hasTextImpl(bitmap);
    }

    public final CompletableFuture<Result> recognize(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return recognizeImpl(bitmap);
    }

    private final <T> CompletableFuture<Boolean> hasTextImpl(T buffer, VexFwkOcrRecognizeOptions options) {
        CompletableFuture<Boolean> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3274b(this, options, buffer, 1));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    private final <T> CompletableFuture<Result> recognizeImpl(T buffer, VexFwkOcrRecognizeOptions options) {
        CompletableFuture<Result> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3274b(this, options, buffer, 0));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final VexFwkImageOcr configure(VexFwkOcrProcessMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        return (VexFwkImageOcr) configureWith(this, new C3273a(mode, 1));
    }

    public final CompletableFuture<Boolean> hasText(Bitmap bitmap, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(options, "options");
        return hasTextImpl(bitmap, options);
    }

    public final CompletableFuture<Result> recognize(Bitmap bitmap, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(options, "options");
        return recognizeImpl(bitmap, options);
    }

    public final CompletableFuture<Boolean> hasText(Image image) {
        AbstractC6405j.m14278f(image, "image");
        return hasTextImpl(image);
    }

    public final CompletableFuture<Result> recognize(Image image) {
        AbstractC6405j.m14278f(image, "image");
        return recognizeImpl(image);
    }

    public final CompletableFuture<Boolean> hasText(Image image, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(options, "options");
        return hasTextImpl(image, options);
    }

    public final CompletableFuture<Result> recognize(Image image, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(options, "options");
        return recognizeImpl(image, options);
    }
}
