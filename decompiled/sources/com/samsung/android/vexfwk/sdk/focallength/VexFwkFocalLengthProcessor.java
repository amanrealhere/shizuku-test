package com.samsung.android.vexfwk.sdk.focallength;

import ai.C0261d;
import android.graphics.Bitmap;
import android.util.Log;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.FocalLengthModeType;
import com.samsung.android.vexfwk.param.VexFwkFocalLengthCapabilities;
import com.samsung.android.vexfwk.param.VexFwkFocalLengthParams;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.param.VexFwkOrientation;
import com.samsung.android.vexfwk.sdk.common.C3225a;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import im.C5685a;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.C7339v;
import p112e5.C4193a;
import p127eq.C4291c;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0003\u0016\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "convertToVexFwkFocalLengthParams", "Lcom/samsung/android/vexfwk/param/VexFwkFocalLengthParams;", "focalParam", "Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$FocalLengthParam;", "getFocalLength", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result;", "bitmap", "Landroid/graphics/Bitmap;", "focal", "handleProcessResult", "", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "getFocalLengthInternal", "pipelineName", "", "Companion", "FocalLengthParam", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkFocalLengthProcessor extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkFocalLengthProcessor";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C4291c(16));

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\n\u001a\u00020\u000b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\r¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "getSupportedFeatures", "", "Lcom/samsung/android/vexfwk/param/FocalLengthModeType;", "getFocalLengthParam", "Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$FocalLengthParam;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VexFwkFocalLengthCapabilities getSupportedFeatures$lambda$1$lambda$0() {
            return new VexFwkFocalLengthCapabilities();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final FocalLengthParam getFocalLengthParam() {
            return new FocalLengthParam(VexFwkOrientation.ORIENTATION_ROTATE_0);
        }

        public final List<FocalLengthModeType> getSupportedFeatures() {
            try {
                VexFwkFocalLengthCapabilities vexFwkFocalLengthCapabilities = (VexFwkFocalLengthCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.FOCALLENGTH_PROCESSOR).getOrElse(VexFwkMetadataKey.PROPERTY_FOCAL_LENGTH_CAPABILITIES.INSTANCE, new C4193a(17));
                Log.d(VexFwkFocalLengthProcessor.TAG, "getSupportedFeatures capabilities : " + AbstractC7332o.m15727O(vexFwkFocalLengthCapabilities, null, null, null, null, 63));
                Log.d(VexFwkFocalLengthProcessor.TAG, "getSupportedFeatures result: " + vexFwkFocalLengthCapabilities);
                Log.d(VexFwkFocalLengthProcessor.TAG, "getSupportedFeatures returning list: " + AbstractC7332o.m15727O(vexFwkFocalLengthCapabilities, null, null, null, null, 63));
                return vexFwkFocalLengthCapabilities;
            } catch (Exception e2) {
                Log.e(VexFwkFocalLengthProcessor.TAG, "Failed to get supported features", e2);
                return C7339v.f30921a;
            }
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkFocalLengthProcessor.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$FocalLengthParam;", "", "imageOrientation", "Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkOrientation;)V", "getImageOrientation", "()Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "setImageOrientation", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class FocalLengthParam {
        private VexFwkOrientation imageOrientation;

        public FocalLengthParam(VexFwkOrientation imageOrientation) {
            AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
            this.imageOrientation = imageOrientation;
        }

        public static /* synthetic */ FocalLengthParam copy$default(FocalLengthParam focalLengthParam, VexFwkOrientation vexFwkOrientation, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                vexFwkOrientation = focalLengthParam.imageOrientation;
            }
            return focalLengthParam.copy(vexFwkOrientation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VexFwkOrientation getImageOrientation() {
            return this.imageOrientation;
        }

        public final FocalLengthParam copy(VexFwkOrientation imageOrientation) {
            AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
            return new FocalLengthParam(imageOrientation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FocalLengthParam) && this.imageOrientation == ((FocalLengthParam) other).imageOrientation;
        }

        public final VexFwkOrientation getImageOrientation() {
            return this.imageOrientation;
        }

        public int hashCode() {
            return this.imageOrientation.hashCode();
        }

        public final void setImageOrientation(VexFwkOrientation vexFwkOrientation) {
            AbstractC6405j.m14278f(vexFwkOrientation, "<set-?>");
            this.imageOrientation = vexFwkOrientation;
        }

        public String toString() {
            return "FocalLengthParam(imageOrientation=" + this.imageOrientation + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result;", "", "<init>", "()V", "Success", "Error", "Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result$Success;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Result {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result;", "returnCode", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;)V", "getReturnCode", "()Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Error extends Result {
            private final VexFwkNodeResultCode returnCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(VexFwkNodeResultCode returnCode) {
                super(null);
                AbstractC6405j.m14278f(returnCode, "returnCode");
                this.returnCode = returnCode;
            }

            public static /* synthetic */ Error copy$default(Error error, VexFwkNodeResultCode vexFwkNodeResultCode, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    vexFwkNodeResultCode = error.returnCode;
                }
                return error.copy(vexFwkNodeResultCode);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VexFwkNodeResultCode getReturnCode() {
                return this.returnCode;
            }

            public final Error copy(VexFwkNodeResultCode returnCode) {
                AbstractC6405j.m14278f(returnCode, "returnCode");
                return new Error(returnCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.returnCode == ((Error) other).returnCode;
            }

            public final VexFwkNodeResultCode getReturnCode() {
                return this.returnCode;
            }

            public int hashCode() {
                return this.returnCode.hashCode();
            }

            public String toString() {
                return "Error(returnCode=" + this.returnCode + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result$Success;", "Lcom/samsung/android/vexfwk/sdk/focallength/VexFwkFocalLengthProcessor$Result;", "focalLength", "", "<init>", "(F)V", "getFocalLength", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Success extends Result {
            private final float focalLength;

            public Success(float f11) {
                super(null);
                this.focalLength = f11;
            }

            public static /* synthetic */ Success copy$default(Success success, float f11, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    f11 = success.focalLength;
                }
                return success.copy(f11);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final float getFocalLength() {
                return this.focalLength;
            }

            public final Success copy(float focalLength) {
                return new Success(focalLength);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Float.compare(this.focalLength, ((Success) other).focalLength) == 0;
            }

            public final float getFocalLength() {
                return this.focalLength;
            }

            public int hashCode() {
                return Float.hashCode(this.focalLength);
            }

            public String toString() {
                return "Success(focalLength=" + this.focalLength + ")";
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Result() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkFocalLengthProcessor configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        String str = TAG;
        Log.d(str, "E");
        configureWith.createSession(VexFwkUsecase.FOCALLENGTH_PROCESSOR, new C5685a(10));
        Log.d(str, "X");
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, VexFwkStreamType.BUFFER, VexFwkStreamUsage.IMAGE, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    private final VexFwkFocalLengthParams convertToVexFwkFocalLengthParams(FocalLengthParam focalParam) {
        return new VexFwkFocalLengthParams(focalParam.getImageOrientation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result getFocalLength$lambda$2(VexFwkFocalLengthProcessor this$0, Bitmap bitmap, FocalLengthParam focal) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(focal, "$focal");
        String str = TAG;
        Log.d(str, "E");
        float focalLengthInternal = this$0.getFocalLengthInternal(bitmap, focal, "default");
        Log.d(str, "focalLength : " + focalLengthInternal);
        Log.d(str, "X");
        return new Result.Success(focalLengthInternal);
    }

    private final float getFocalLengthInternal(Bitmap bitmap, FocalLengthParam focal, String pipelineName) {
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmap), new C0261d(26, convertToVexFwkFocalLengthParams(focal), pipelineName))).build();
        try {
            Object objM22730processRequestIoAF18A = getSession(VexFwkUsecase.FOCALLENGTH_PROCESSOR).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            AbstractC11267qe.m20542b(objM22730processRequestIoAF18A);
            AutoCloseable autoCloseable = (AutoCloseable) objM22730processRequestIoAF18A;
            try {
                float fHandleProcessResult = handleProcessResult((VexFwkSessionTotalResult) autoCloseable);
                AbstractC12489ke.m21999a(autoCloseable, null);
                return fHandleProcessResult;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(autoCloseable, th2);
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
    public static final Unit getFocalLengthInternal$lambda$5(VexFwkFocalLengthParams focalParam, String pipelineName, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(focalParam, "$focalParam");
        AbstractC6405j.m14278f(pipelineName, "$pipelineName");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.FOCALLENGTH_PARAMS.INSTANCE, focalParam);
        setSettingMetadata.set(VexFwkMetadataKey.PIPELINE_NAME.INSTANCE, pipelineName);
        return Unit.f28134a;
    }

    public static final FocalLengthParam getFocalLengthParam() {
        return INSTANCE.getFocalLengthParam();
    }

    public static final List<FocalLengthModeType> getSupportedFeatures() {
        return INSTANCE.getSupportedFeatures();
    }

    private final float handleProcessResult(VexFwkSessionTotalResult totalResult) {
        if (totalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE) != VexFwkNodeResultCode.OK) {
            throw new IllegalStateException("Failed to get focal length");
        }
        Float f11 = (Float) totalResult.getResultMetadata().get(VexFwkMetadataKey.FOCALLENGTH_RESULT.INSTANCE);
        if (f11 != null) {
            return f11.floatValue();
        }
        throw new IllegalStateException("Focal length result not found in metadata");
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$8() {
        boolean zIsAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.FOCALLENGTH_PROCESSOR);
        Log.d(TAG, "isAvailable result: " + zIsAvailable);
        return zIsAvailable;
    }

    public final VexFwkFocalLengthProcessor configure() {
        return (VexFwkFocalLengthProcessor) configureWith(this, new C5685a(11));
    }

    public final CompletableFuture<Result> getFocalLength(Bitmap bitmap, FocalLengthParam focal) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(focal, "focal");
        CompletableFuture<Result> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3225a(this, bitmap, focal, 2));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
