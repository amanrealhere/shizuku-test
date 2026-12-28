package com.samsung.android.vexfwk.sdk.ocr;

import af.C0244b;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import android.util.Size;
import androidx.fragment.app.C0436e0;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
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
import com.samsung.android.vexfwk.param.VexFwkOcrResultMetaV3;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfiguration;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcess;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p028b5.C1029k;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0003678B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\tJ\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u0011H\u0002¢\u0006\u0002\u0010\u0013J+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0015J3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u00112\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u001aJ!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\t\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u0011H\u0002¢\u0006\u0002\u0010\u0013J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\t\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u0002H\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010 \u001a\u00020!J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\f\u001a\u00020\u0014J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\"\u001a\u00020#J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u0014J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010 \u001a\u00020!J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\f\u001a\u00020\u0014J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010\"\u001a\u00020#J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u0014J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010 \u001a\u00020!J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\f\u001a\u00020\u0014J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010\"\u001a\u00020#J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u0014J7\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.¢\u0006\u0002\u00100J$\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u00102\u001a\u00020*2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.J\u0014\u00103\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u00104\u001a\u00020\u0010H\u0002J\b\u00105\u001a\u00020\u0010H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u00069"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "configure", "Lcom/google/common/util/concurrent/ListenableFuture;", "mode", "Lcom/samsung/android/vexfwk/param/VexFwkOcrProcessMode;", "options", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions$V2;", "configureImpl", "hasTextImpl", "", "T", "buffer", "(Ljava/lang/Object;)Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;", "(Ljava/lang/Object;Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;)Lcom/google/common/util/concurrent/ListenableFuture;", "processOcrImpl", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;", "funcType", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrFuncType;", "(Ljava/lang/Object;Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrFuncType;Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;)Lcom/google/common/util/concurrent/ListenableFuture;", "detectTextRegionsImpl", "processResult", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "hasText", "bitmap", "Landroid/graphics/Bitmap;", "image", "Landroid/media/Image;", "recognize", "detectTextRegions", "encodeTaggedOcrData", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult;", OCRServiceConstant.KEY_PARAM_OCR_TAGS, "", "", "ocrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "([Ljava/lang/String;Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;II)Lcom/google/common/util/concurrent/ListenableFuture;", "decodeTaggedOcrData", "encodedOcr", "checkOptionSupport", "isTaggedDataSerializationSupported", "isDetectTextRegionsSupported", "Companion", "Result", "EncodeResult", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageOcrV2 extends VexFwkHelperBase<VexFwkImageOcrV2> {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageOcrV2";
    private static final boolean isAvailable = VexFwkHelperBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_OCR);
    private static final Lazy capabilities$delegate = AbstractC11248pe.m20529b(new C0244b(16));
    private static final Lazy ocrOptionVersion$delegate = AbstractC11248pe.m20529b(new C0244b(17));
    private static final Lazy ocrResultVersion$delegate = AbstractC11248pe.m20529b(new C0244b(18));

    @Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\rR'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013R'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0019\u0010\u0013R'\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010 \u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\r¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "capabilities", "", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilityType;", "getCapabilities$annotations", "getCapabilities", "()Ljava/util/List;", "capabilities$delegate", "Lkotlin/Lazy;", "ocrOptionVersion", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrOptionVersion;", "getOcrOptionVersion$annotations", "getOcrOptionVersion", "ocrOptionVersion$delegate", "ocrResultVersion", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultVersion;", "getOcrResultVersion$annotations", "getOcrResultVersion", "ocrResultVersion$delegate", "isResultV3Supported", "isResultV3Supported$annotations", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getCapabilities$annotations() {
        }

        public static /* synthetic */ void getOcrOptionVersion$annotations() {
        }

        public static /* synthetic */ void getOcrResultVersion$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public static /* synthetic */ void isResultV3Supported$annotations() {
        }

        public final List<VexFwkImageOcrCapabilityType> getCapabilities() {
            return (List) VexFwkImageOcrV2.capabilities$delegate.getValue();
        }

        public final List<VexFwkImageOcrOptionVersion> getOcrOptionVersion() {
            return (List) VexFwkImageOcrV2.ocrOptionVersion$delegate.getValue();
        }

        public final List<VexFwkImageOcrResultVersion> getOcrResultVersion() {
            return (List) VexFwkImageOcrV2.ocrResultVersion$delegate.getValue();
        }

        public final boolean isAvailable() {
            return VexFwkImageOcrV2.isAvailable;
        }

        public final boolean isResultV3Supported() {
            return getOcrResultVersion().contains(VexFwkImageOcrResultVersion.RESULT_V3);
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult;", "", "<init>", "()V", "SuccessWithEncodedData", "Error", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult$Error;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult$SuccessWithEncodedData;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class EncodeResult {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult$Error;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult;", "resultCode", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;)V", "getResultCode", "()Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Error extends EncodeResult {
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

        @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult$SuccessWithEncodedData;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult;", "encodedData", "", "<init>", "(Ljava/lang/String;)V", "getEncodedData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class SuccessWithEncodedData extends EncodeResult {
            private final String encodedData;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SuccessWithEncodedData(String encodedData) {
                super(null);
                AbstractC6405j.m14278f(encodedData, "encodedData");
                this.encodedData = encodedData;
            }

            public static /* synthetic */ SuccessWithEncodedData copy$default(SuccessWithEncodedData successWithEncodedData, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = successWithEncodedData.encodedData;
                }
                return successWithEncodedData.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEncodedData() {
                return this.encodedData;
            }

            public final SuccessWithEncodedData copy(String encodedData) {
                AbstractC6405j.m14278f(encodedData, "encodedData");
                return new SuccessWithEncodedData(encodedData);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SuccessWithEncodedData) && AbstractC6405j.m14274b(this.encodedData, ((SuccessWithEncodedData) other).encodedData);
            }

            public final String getEncodedData() {
                return this.encodedData;
            }

            public int hashCode() {
                return this.encodedData.hashCode();
            }

            public String toString() {
                return AbstractC2834b.m8493j("SuccessWithEncodedData(encodedData=", this.encodedData, ")");
            }
        }

        public /* synthetic */ EncodeResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private EncodeResult() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;", "", "<init>", "()V", "SuccessWithData", "Error", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result$SuccessWithData;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Result {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;", "resultCode", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;)V", "getResultCode", "()Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result$SuccessWithData;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;", "ocrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;)V", "getOcrResult", "()Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32671 extends AbstractC9534h implements Function2 {
        final /* synthetic */ VexFwkOcrProcessMode $mode;
        final /* synthetic */ VexFwkOcrRecognizeOptions.C3199V2 $options;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ VexFwkOcrProcessMode $mode;
            final /* synthetic */ VexFwkOcrRecognizeOptions $validOptions;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132481 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public C132481(Continuation<? super C132481> continuation) {
                    super(2, continuation);
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C132481 c132481 = new C132481(continuation);
                    c132481.L$0 = obj;
                    return c132481;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((C132481) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkHelperConfiguration.BufferStream bufferStream = (VexFwkHelperConfiguration.BufferStream) this.L$0;
                    bufferStream.setId(new Integer(0));
                    bufferStream.setType(VexFwkStreamType.BUFFER);
                    bufferStream.setUsage(VexFwkStreamUsage.IMAGE);
                    return Unit.f28134a;
                }
            }

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1$1$2, reason: invalid class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$configureImpl$1$1$2", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
                final /* synthetic */ VexFwkOcrProcessMode $mode;
                final /* synthetic */ VexFwkOcrRecognizeOptions $validOptions;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(VexFwkOcrProcessMode vexFwkOcrProcessMode, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$mode = vexFwkOcrProcessMode;
                    this.$validOptions = vexFwkOcrRecognizeOptions;
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$mode, this.$validOptions, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkMetadataNative vexFwkMetadataNative, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(vexFwkMetadataNative, continuation)).invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkMetadataNative vexFwkMetadataNative = (VexFwkMetadataNative) this.L$0;
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_PROCESS_MODE.INSTANCE, new Integer(this.$mode.getValue()));
                    VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions = this.$validOptions;
                    if (vexFwkOcrRecognizeOptions != null) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RECOGNIZE_OPTION.INSTANCE, vexFwkOcrRecognizeOptions);
                    }
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VexFwkOcrProcessMode vexFwkOcrProcessMode, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$mode = vexFwkOcrProcessMode;
                this.$validOptions = vexFwkOcrRecognizeOptions;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mode, this.$validOptions, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperConfiguration.Session session, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(session, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperConfiguration.Session session = (VexFwkHelperConfiguration.Session) this.L$0;
                session.setUsecase(VexFwkUsecase.IMAGE_OCR);
                session.setInputBufferStream(new C132481(null));
                session.setConfigMetadata(new AnonymousClass2(this.$mode, this.$validOptions, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32671(VexFwkOcrRecognizeOptions.C3199V2 c3199v2, VexFwkOcrProcessMode vexFwkOcrProcessMode, Continuation<? super C32671> continuation) {
            super(2, continuation);
            this.$options = c3199v2;
            this.$mode = vexFwkOcrProcessMode;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32671 c32671 = VexFwkImageOcrV2.this.new C32671(this.$options, this.$mode, continuation);
            c32671.L$0 = obj;
            return c32671;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperConfiguration vexFwkHelperConfiguration, Continuation<? super Unit> continuation) {
            return ((C32671) create(vexFwkHelperConfiguration, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            ((VexFwkHelperConfiguration) this.L$0).setSession(new AnonymousClass1(this.$mode, VexFwkImageOcrV2.this.checkOptionSupport(this.$options), null));
            return Unit.f28134a;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32681 extends AbstractC9534h implements Function2 {
        final /* synthetic */ String $encodedOcr;
        final /* synthetic */ int $height;
        final /* synthetic */ int $width;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$2", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            final /* synthetic */ String $encodedOcr;
            final /* synthetic */ int $height;
            final /* synthetic */ int $width;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$2$1, reason: invalid class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$2$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class AnonymousClass1 extends AbstractC9534h implements Function3 {
                final /* synthetic */ String $encodedOcr;
                final /* synthetic */ int $height;
                final /* synthetic */ int $width;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str, int i11, int i12, Continuation<? super AnonymousClass1> continuation) {
                    super(3, continuation);
                    this.$encodedOcr = str;
                    this.$width = i11;
                    this.$height = i12;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(String str, int i11, int i12, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_FUNCTION.INSTANCE, Integer.valueOf(VexFwkImageOcrFuncType.DECODE.getValue()));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE, VexFwkImageOcrV2.INSTANCE.isResultV3Supported() ? VexFwkImageOcrResultVersion.RESULT_V3 : VexFwkImageOcrResultVersion.RESULT_V2);
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_ENCODED_RESULT.INSTANCE, str);
                    vexFwkMetadataNative.set(VexFwkMetadataKey.IMAGE_SIZE.INSTANCE, new Size(i11, i12));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.PIPELINE_NAME.INSTANCE, "util");
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$encodedOcr, this.$width, this.$height, continuation);
                    anonymousClass1.L$0 = vexFwkSessionRequest2;
                    return anonymousClass1.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    final String str = this.$encodedOcr;
                    final int i11 = this.$width;
                    final int i12 = this.$height;
                    vexFwkSessionRequest.setSettingMetadata(new Function1() { // from class: com.samsung.android.vexfwk.sdk.ocr.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VexFwkImageOcrV2.C32681.AnonymousClass2.AnonymousClass1.invokeSuspend$lambda$0(str, i11, i12, (VexFwkMetadataNative) obj2);
                        }
                    });
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str, int i11, int i12, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$encodedOcr = str;
                this.$width = i11;
                this.$height = i12;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$encodedOcr, this.$width, this.$height, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperProcess.Request request, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(request, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperProcess.Request request = (VexFwkHelperProcess.Request) this.L$0;
                request.setUsecase(VexFwkUsecase.IMAGE_OCR);
                request.setOnRequestSetup(new AnonymousClass1(this.$encodedOcr, this.$width, this.$height, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32681(String str, int i11, int i12, Continuation<? super C32681> continuation) {
            super(2, continuation);
            this.$encodedOcr = str;
            this.$width = i11;
            this.$height = i12;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32681 c32681 = VexFwkImageOcrV2.this.new C32681(this.$encodedOcr, this.$width, this.$height, continuation);
            c32681.L$0 = obj;
            return c32681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Result> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32681) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageOcrV2.TAG, "decodeImpl E");
            boolean zIsTaggedDataSerializationSupported = VexFwkImageOcrV2.this.isTaggedDataSerializationSupported();
            Unit unit = Unit.f28134a;
            if (zIsTaggedDataSerializationSupported) {
                vexFwkHelperProcess.setRequest(new AnonymousClass2(this.$encodedOcr, this.$width, this.$height, null));
                vexFwkHelperProcess.setFinally(new AnonymousClass3(null));
                return unit;
            }
            Log.e(VexFwkImageOcrV2.TAG, "TAGGED_DATA_SERIALIZATION capability not supported");
            vexFwkHelperProcess.setFinally(new AnonymousClass1(null));
            return unit;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result$Error;", "<unused var>", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super Result.Error>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
            }

            public final Object invoke(Object obj, Continuation<? super Result.Error> continuation) {
                return ((AnonymousClass1) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$3, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$3", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass3 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$decodeTaggedOcrData$1$3$WhenMappings */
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

            public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super Result>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                Object error;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((kotlin.Result) this.L$0).f28133a;
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) (obj2 instanceof C6864m ? null : obj2);
                if (vexFwkSessionTotalResult == null) {
                    Log.e(VexFwkImageOcrV2.TAG, "Failed to decode: " + kotlin.Result.m14262a(obj2));
                    error = new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
                } else {
                    try {
                        VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                        if ((vexFwkNodeResultCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vexFwkNodeResultCode.ordinal()]) == 1) {
                            VexFwkOcrResultMetaV3 vexFwkOcrResultMetaV3 = VexFwkImageOcrV2.INSTANCE.isResultV3Supported() ? (VexFwkOcrResultMetaV3) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_RESULT_V3.INSTANCE) : null;
                            VexFwkOcrResultMeta vexFwkOcrResultMeta = (VexFwkOcrResultMeta) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_RESULT.INSTANCE);
                            VexFwkOcrAdditionalMeta vexFwkOcrAdditionalMeta = (VexFwkOcrAdditionalMeta) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_ADDITIONAL_RESULT.INSTANCE);
                            VexFwkOcrResultMetaV2 vexFwkOcrResultMetaV2 = (VexFwkOcrResultMetaV2) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_RESULT_V2.INSTANCE);
                            if (vexFwkOcrResultMetaV3 != null) {
                                error = new Result.SuccessWithData(vexFwkOcrResultMetaV3.toResult());
                            } else if (vexFwkOcrResultMeta == null && vexFwkOcrResultMetaV2 == null) {
                                Log.e(VexFwkImageOcrV2.TAG, "No decoded result metadata found!");
                                error = new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
                            } else {
                                if (vexFwkOcrResultMetaV2 == null && vexFwkOcrResultMeta != null) {
                                    vexFwkOcrResultMetaV2 = new VexFwkOcrResultMetaV2(vexFwkOcrResultMeta, vexFwkOcrAdditionalMeta);
                                }
                                error = vexFwkOcrResultMetaV2 == null ? new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN) : new Result.SuccessWithData(vexFwkOcrResultMetaV2.toResult());
                            }
                        } else {
                            Log.e(VexFwkImageOcrV2.TAG, "Decode failed with result code: " + vexFwkNodeResultCode);
                            error = new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
                        }
                        AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th2);
                            throw th3;
                        }
                    }
                }
                Log.i(VexFwkImageOcrV2.TAG, "decodeImpl X");
                return error;
            }

            public final Object invoke(Object obj, Continuation<? super Result> continuation) {
                return ((AnonymousClass3) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$detectTextRegionsImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$detectTextRegionsImpl$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32691 extends AbstractC9534h implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C32691(Continuation<? super C32691> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32691 c32691 = new C32691(continuation);
            c32691.L$0 = obj;
            return c32691;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Result> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32691) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            ((VexFwkHelperProcess) this.L$0).setFinally(new AnonymousClass1(null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$detectTextRegionsImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result$Error;", "<unused var>", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$detectTextRegionsImpl$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super Result.Error>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
            }

            public final Object invoke(Object obj, Continuation<? super Result.Error> continuation) {
                return ((AnonymousClass1) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32701 extends AbstractC9534h implements Function2 {
        final /* synthetic */ int $height;
        final /* synthetic */ VexFwkOcrResultV2 $ocrResult;
        final /* synthetic */ String[] $ocrTags;
        final /* synthetic */ int $width;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$2", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            final /* synthetic */ int $height;
            final /* synthetic */ VexFwkOcrResultV2 $ocrResult;
            final /* synthetic */ String[] $ocrTags;
            final /* synthetic */ int $width;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$2$1, reason: invalid class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$2$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class AnonymousClass1 extends AbstractC9534h implements Function3 {
                final /* synthetic */ int $height;
                final /* synthetic */ VexFwkOcrResultV2 $ocrResult;
                final /* synthetic */ String[] $ocrTags;
                final /* synthetic */ int $width;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String[] strArr, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, int i12, Continuation<? super AnonymousClass1> continuation) {
                    super(3, continuation);
                    this.$ocrTags = strArr;
                    this.$ocrResult = vexFwkOcrResultV2;
                    this.$width = i11;
                    this.$height = i12;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(String[] strArr, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, int i12, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_FUNCTION.INSTANCE, Integer.valueOf(VexFwkImageOcrFuncType.ENCODE.getValue()));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_ENCODE_TAGS.INSTANCE, strArr);
                    if (VexFwkImageOcrV2.INSTANCE.isResultV3Supported()) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RESULT_V3.INSTANCE, VexFwkOcrResultMetaV3.INSTANCE.fromResult(vexFwkOcrResultV2));
                    } else {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RESULT_V2.INSTANCE, VexFwkOcrResultMetaV2.INSTANCE.fromResult(vexFwkOcrResultV2));
                    }
                    vexFwkMetadataNative.set(VexFwkMetadataKey.IMAGE_SIZE.INSTANCE, new Size(i11, i12));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.PIPELINE_NAME.INSTANCE, "util");
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$ocrTags, this.$ocrResult, this.$width, this.$height, continuation);
                    anonymousClass1.L$0 = vexFwkSessionRequest2;
                    return anonymousClass1.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    final String[] strArr = this.$ocrTags;
                    final VexFwkOcrResultV2 vexFwkOcrResultV2 = this.$ocrResult;
                    final int i11 = this.$width;
                    final int i12 = this.$height;
                    vexFwkSessionRequest.setSettingMetadata(new Function1() { // from class: com.samsung.android.vexfwk.sdk.ocr.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VexFwkImageOcrV2.C32701.AnonymousClass2.AnonymousClass1.invokeSuspend$lambda$0(strArr, vexFwkOcrResultV2, i11, i12, (VexFwkMetadataNative) obj2);
                        }
                    });
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String[] strArr, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, int i12, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$ocrTags = strArr;
                this.$ocrResult = vexFwkOcrResultV2;
                this.$width = i11;
                this.$height = i12;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ocrTags, this.$ocrResult, this.$width, this.$height, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperProcess.Request request, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(request, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperProcess.Request request = (VexFwkHelperProcess.Request) this.L$0;
                request.setUsecase(VexFwkUsecase.IMAGE_OCR);
                request.setOnRequestSetup(new AnonymousClass1(this.$ocrTags, this.$ocrResult, this.$width, this.$height, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32701(String[] strArr, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, int i12, Continuation<? super C32701> continuation) {
            super(2, continuation);
            this.$ocrTags = strArr;
            this.$ocrResult = vexFwkOcrResultV2;
            this.$width = i11;
            this.$height = i12;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32701 c32701 = VexFwkImageOcrV2.this.new C32701(this.$ocrTags, this.$ocrResult, this.$width, this.$height, continuation);
            c32701.L$0 = obj;
            return c32701;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<EncodeResult> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32701) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageOcrV2.TAG, "encodeImpl E");
            boolean zIsTaggedDataSerializationSupported = VexFwkImageOcrV2.this.isTaggedDataSerializationSupported();
            Unit unit = Unit.f28134a;
            if (zIsTaggedDataSerializationSupported) {
                vexFwkHelperProcess.setRequest(new AnonymousClass2(this.$ocrTags, this.$ocrResult, this.$width, this.$height, null));
                vexFwkHelperProcess.setFinally(new AnonymousClass3(null));
                return unit;
            }
            Log.e(VexFwkImageOcrV2.TAG, "TAGGED_DATA_SERIALIZATION capability not supported");
            vexFwkHelperProcess.setFinally(new AnonymousClass1(null));
            return unit;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult$Error;", "<unused var>", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super EncodeResult.Error>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return new EncodeResult.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
            }

            public final Object invoke(Object obj, Continuation<? super EncodeResult.Error> continuation) {
                return ((AnonymousClass1) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$3, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$EncodeResult;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$3", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass3 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$encodeTaggedOcrData$1$3$WhenMappings */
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

            public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super EncodeResult>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                Object error;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((kotlin.Result) this.L$0).f28133a;
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) (obj2 instanceof C6864m ? null : obj2);
                if (vexFwkSessionTotalResult == null) {
                    Log.e(VexFwkImageOcrV2.TAG, "Failed to encode: " + kotlin.Result.m14262a(obj2));
                    error = new EncodeResult.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
                } else {
                    try {
                        VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                        if ((vexFwkNodeResultCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vexFwkNodeResultCode.ordinal()]) == 1) {
                            String str = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_ENCODED_RESULT.INSTANCE);
                            if (str != null) {
                                error = new EncodeResult.SuccessWithEncodedData(str);
                            } else {
                                Log.e(VexFwkImageOcrV2.TAG, "No encoded result metadata found!");
                                error = new EncodeResult.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
                            }
                        } else {
                            Log.e(VexFwkImageOcrV2.TAG, "Encode failed with result code: " + vexFwkNodeResultCode);
                            error = new EncodeResult.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
                        }
                        AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th2);
                            throw th3;
                        }
                    }
                }
                Log.i(VexFwkImageOcrV2.TAG, "encodeImpl X");
                return error;
            }

            public final Object invoke(Object obj, Continuation<? super EncodeResult> continuation) {
                return ((AnonymousClass3) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", ""}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32711 extends AbstractC9534h implements Function2 {
        final /* synthetic */ T $buffer;
        final /* synthetic */ VexFwkOcrRecognizeOptions $options;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VexFwkImageOcrV2 this$0;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ T $buffer;
            final /* synthetic */ VexFwkOcrRecognizeOptions $validOptions;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132491 extends AbstractC9534h implements Function3 {
                final /* synthetic */ T $buffer;
                final /* synthetic */ VexFwkOcrRecognizeOptions $validOptions;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132491(T t5, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Continuation<? super C132491> continuation) {
                    super(3, continuation);
                    this.$buffer = t5;
                    this.$validOptions = vexFwkOcrRecognizeOptions;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(Object obj, VexFwkSessionRequest.BufferSetter bufferSetter) {
                    bufferSetter.add(0, obj);
                    return Unit.f28134a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$2(VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_FUNCTION.INSTANCE, Integer.valueOf(VexFwkImageOcrFuncType.HAS_TEXT.getValue()));
                    if (vexFwkOcrRecognizeOptions != null) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RECOGNIZE_OPTION.INSTANCE, vexFwkOcrRecognizeOptions);
                    }
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132491 c132491 = new C132491(this.$buffer, this.$validOptions, continuation);
                    c132491.L$0 = vexFwkSessionRequest2;
                    return c132491.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    int i11 = 0;
                    vexFwkSessionRequest.setInputBuffer(new C3277e(i11, this.$buffer));
                    vexFwkSessionRequest.setSettingMetadata(new C3278f(this.$validOptions, i11));
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(T t5, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$buffer = t5;
                this.$validOptions = vexFwkOcrRecognizeOptions;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$buffer, this.$validOptions, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperProcess.Request request, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(request, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperProcess.Request request = (VexFwkHelperProcess.Request) this.L$0;
                request.setUsecase(VexFwkUsecase.IMAGE_OCR);
                request.setOnRequestSetup(new C132491(this.$buffer, this.$validOptions, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32711(VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, VexFwkImageOcrV2 vexFwkImageOcrV2, T t5, Continuation<? super C32711> continuation) {
            super(2, continuation);
            this.$options = vexFwkOcrRecognizeOptions;
            this.this$0 = vexFwkImageOcrV2;
            this.$buffer = t5;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32711 c32711 = new C32711(this.$options, this.this$0, this.$buffer, continuation);
            c32711.L$0 = obj;
            return c32711;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Boolean> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32711) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageOcrV2.TAG, "hasTextImpl E");
            if (this.$options instanceof VexFwkOcrRecognizeOptions.C3199V2) {
                Log.w(VexFwkImageOcrV2.TAG, "V2 options are not supported in hasText, ignoring options");
            }
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$buffer, this.this$0.checkOptionSupport(this.$options), null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1$2", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$hasTextImpl$1$2$WhenMappings */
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

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super Boolean>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                boolean zBooleanValue;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((kotlin.Result) this.L$0).f28133a;
                Throwable thM14262a = kotlin.Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageOcrV2.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) obj2;
                try {
                    VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                    if ((vexFwkNodeResultCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vexFwkNodeResultCode.ordinal()]) == 1) {
                        Object obj3 = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_HAS_TEXT.INSTANCE);
                        AbstractC6405j.m14275c(obj3);
                        zBooleanValue = ((Boolean) obj3).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                    AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                    Log.i(VexFwkImageOcrV2.TAG, "hasTextImpl X");
                    return boolValueOf;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th2);
                        throw th3;
                    }
                }
            }

            public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass2) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32721 extends AbstractC9534h implements Function2 {
        final /* synthetic */ T $buffer;
        final /* synthetic */ VexFwkImageOcrFuncType $funcType;
        final /* synthetic */ VexFwkOcrRecognizeOptions $options;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VexFwkImageOcrV2 this$0;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ T $buffer;
            final /* synthetic */ VexFwkImageOcrFuncType $funcType;
            final /* synthetic */ VexFwkOcrRecognizeOptions $validOptions;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1$1$1", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132501 extends AbstractC9534h implements Function3 {
                final /* synthetic */ T $buffer;
                final /* synthetic */ VexFwkImageOcrFuncType $funcType;
                final /* synthetic */ VexFwkOcrRecognizeOptions $validOptions;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132501(T t5, VexFwkImageOcrFuncType vexFwkImageOcrFuncType, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Continuation<? super C132501> continuation) {
                    super(3, continuation);
                    this.$buffer = t5;
                    this.$funcType = vexFwkImageOcrFuncType;
                    this.$validOptions = vexFwkOcrRecognizeOptions;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(Object obj, VexFwkSessionRequest.BufferSetter bufferSetter) {
                    bufferSetter.add(0, obj);
                    return Unit.f28134a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$2(VexFwkImageOcrFuncType vexFwkImageOcrFuncType, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE, VexFwkImageOcrV2.INSTANCE.isResultV3Supported() ? VexFwkImageOcrResultVersion.RESULT_V3 : VexFwkImageOcrResultVersion.RESULT_V2);
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_FUNCTION.INSTANCE, Integer.valueOf(vexFwkImageOcrFuncType.getValue()));
                    if (vexFwkOcrRecognizeOptions != null) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RECOGNIZE_OPTION.INSTANCE, vexFwkOcrRecognizeOptions);
                    }
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132501 c132501 = new C132501(this.$buffer, this.$funcType, this.$validOptions, continuation);
                    c132501.L$0 = vexFwkSessionRequest2;
                    return c132501.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    vexFwkSessionRequest.setInputBuffer(new C3277e(1, this.$buffer));
                    final VexFwkImageOcrFuncType vexFwkImageOcrFuncType = this.$funcType;
                    final VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions = this.$validOptions;
                    vexFwkSessionRequest.setSettingMetadata(new Function1() { // from class: com.samsung.android.vexfwk.sdk.ocr.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VexFwkImageOcrV2.C32721.AnonymousClass1.C132501.invokeSuspend$lambda$2(vexFwkImageOcrFuncType, vexFwkOcrRecognizeOptions, (VexFwkMetadataNative) obj2);
                        }
                    });
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(T t5, VexFwkImageOcrFuncType vexFwkImageOcrFuncType, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$buffer = t5;
                this.$funcType = vexFwkImageOcrFuncType;
                this.$validOptions = vexFwkOcrRecognizeOptions;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$buffer, this.$funcType, this.$validOptions, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperProcess.Request request, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(request, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperProcess.Request request = (VexFwkHelperProcess.Request) this.L$0;
                request.setUsecase(VexFwkUsecase.IMAGE_OCR);
                request.setOnRequestSetup(new C132501(this.$buffer, this.$funcType, this.$validOptions, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32721(VexFwkImageOcrFuncType vexFwkImageOcrFuncType, VexFwkImageOcrV2 vexFwkImageOcrV2, VexFwkOcrRecognizeOptions vexFwkOcrRecognizeOptions, T t5, Continuation<? super C32721> continuation) {
            super(2, continuation);
            this.$funcType = vexFwkImageOcrFuncType;
            this.this$0 = vexFwkImageOcrV2;
            this.$options = vexFwkOcrRecognizeOptions;
            this.$buffer = t5;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32721 c32721 = new C32721(this.$funcType, this.this$0, this.$options, this.$buffer, continuation);
            c32721.L$0 = obj;
            return c32721;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Result> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32721) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageOcrV2.TAG, "processOcrImpl E: funcType=" + this.$funcType);
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$buffer, this.$funcType, this.this$0.checkOptionSupport(this.$options), null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(this.this$0, null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2$Result;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2$processOcrImpl$1$2", m18691f = "VexFwkImageOcrV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VexFwkImageOcrV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(VexFwkImageOcrV2 vexFwkImageOcrV2, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = vexFwkImageOcrV2;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super Result>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((kotlin.Result) this.L$0).f28133a;
                Throwable thM14262a = kotlin.Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request: ", VexFwkImageOcrV2.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) obj2;
                try {
                    Result resultProcessResult = this.this$0.processResult(vexFwkSessionTotalResult);
                    AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                    Log.i(VexFwkImageOcrV2.TAG, "processOcrImpl X");
                    return resultProcessResult;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th2);
                        throw th3;
                    }
                }
            }

            public final Object invoke(Object obj, Continuation<? super Result> continuation) {
                return ((AnonymousClass2) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    public VexFwkImageOcrV2(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkImageOcrCapabilities capabilities_delegate$lambda$4() {
        VexFwkImageOcrCapabilities vexFwkImageOcrCapabilities = (VexFwkImageOcrCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.IMAGE_OCR).getOrElse(VexFwkMetadataKey.PROPERTY_IMAGE_OCR_CAPABILITIES.INSTANCE, new C1029k(26));
        AbstractC0073a.m145A("capabilities : ", AbstractC7332o.m15727O(vexFwkImageOcrCapabilities, null, null, null, null, 63), TAG);
        return vexFwkImageOcrCapabilities;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkImageOcrCapabilities capabilities_delegate$lambda$4$lambda$2$lambda$1() {
        return new VexFwkImageOcrCapabilities(new int[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VexFwkOcrRecognizeOptions checkOptionSupport(VexFwkOcrRecognizeOptions options) {
        VexFwkImageOcrOptionVersion vexFwkImageOcrOptionVersion;
        if (options == null) {
            return null;
        }
        if (options instanceof VexFwkOcrRecognizeOptions.C3198V1) {
            vexFwkImageOcrOptionVersion = VexFwkImageOcrOptionVersion.V1;
        } else {
            if (!(options instanceof VexFwkOcrRecognizeOptions.C3199V2)) {
                throw new C0436e0(7);
            }
            vexFwkImageOcrOptionVersion = VexFwkImageOcrOptionVersion.V2;
        }
        Companion companion = INSTANCE;
        if (companion.getOcrOptionVersion().contains(vexFwkImageOcrOptionVersion)) {
            return options;
        }
        Log.w(TAG, vexFwkImageOcrOptionVersion + " OCR options are not supported on this device. Supported versions: " + AbstractC7332o.m15727O(companion.getOcrOptionVersion(), null, null, null, null, 63) + ". Running without options.");
        return null;
    }

    private final ListenableFuture configureImpl(VexFwkOcrProcessMode mode, VexFwkOcrRecognizeOptions.C3199V2 options) {
        return supplyAsyncConfiguration(new C32671(options, mode, null));
    }

    private final <T> ListenableFuture detectTextRegionsImpl(T buffer) {
        return detectTextRegionsImpl(buffer, null);
    }

    public static final List<VexFwkImageOcrCapabilityType> getCapabilities() {
        return INSTANCE.getCapabilities();
    }

    public static final List<VexFwkImageOcrOptionVersion> getOcrOptionVersion() {
        return INSTANCE.getOcrOptionVersion();
    }

    public static final List<VexFwkImageOcrResultVersion> getOcrResultVersion() {
        return INSTANCE.getOcrResultVersion();
    }

    private final <T> ListenableFuture hasTextImpl(T buffer) {
        return hasTextImpl(buffer, null);
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    private final boolean isDetectTextRegionsSupported() {
        return INSTANCE.getCapabilities().contains(VexFwkImageOcrCapabilityType.DETECT_TEXT_REGIONS_ONLY);
    }

    public static final boolean isResultV3Supported() {
        return INSTANCE.isResultV3Supported();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTaggedDataSerializationSupported() {
        return INSTANCE.getCapabilities().contains(VexFwkImageOcrCapabilityType.TAGGED_DATA_SERIALIZATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ocrOptionVersion_delegate$lambda$7() {
        List list = (List) VexFwkHelperBase.INSTANCE.getPropertiesOrElse(VexFwkUsecase.IMAGE_OCR, VexFwkMetadataKey.PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES.INSTANCE, new C2848a(23));
        Log.d(TAG, "options : " + list);
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ocrResultVersion_delegate$lambda$10() {
        List list = (List) VexFwkHelperBase.INSTANCE.getPropertiesOrElse(VexFwkUsecase.IMAGE_OCR, VexFwkMetadataKey.PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES.INSTANCE, new C2848a(22));
        Log.d(TAG, "result versions : " + list);
        return list;
    }

    private final <T> ListenableFuture processOcrImpl(T buffer, VexFwkImageOcrFuncType funcType, VexFwkOcrRecognizeOptions options) {
        return supplyAsyncProcess(new C32721(funcType, this, options, buffer, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result processResult(VexFwkSessionTotalResult totalResult) {
        VexFwkOcrResultMetaV3 vexFwkOcrResultMetaV3;
        VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) totalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
        if ((vexFwkNodeResultCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vexFwkNodeResultCode.ordinal()]) != 1) {
            return new Result.Error(VexFwkImageOcrResultCode.ERR_UNKNOWN);
        }
        if (INSTANCE.isResultV3Supported() && (vexFwkOcrResultMetaV3 = (VexFwkOcrResultMetaV3) totalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_RESULT_V3.INSTANCE)) != null) {
            return new Result.SuccessWithData(vexFwkOcrResultMetaV3.toResult());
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

    public final ListenableFuture configure() {
        return configure(VexFwkOcrProcessMode.SINGLE);
    }

    public final ListenableFuture decodeTaggedOcrData(String encodedOcr, int width, int height) {
        AbstractC6405j.m14278f(encodedOcr, "encodedOcr");
        return supplyAsyncProcess(new C32681(encodedOcr, width, height, null));
    }

    public final ListenableFuture detectTextRegions(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return detectTextRegionsImpl(bitmap);
    }

    public final ListenableFuture encodeTaggedOcrData(String[] ocrTags, VexFwkOcrResultV2 ocrResult, int width, int height) {
        AbstractC6405j.m14278f(ocrTags, "ocrTags");
        AbstractC6405j.m14278f(ocrResult, "ocrResult");
        return supplyAsyncProcess(new C32701(ocrTags, ocrResult, width, height, null));
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase
    public Context getContext() {
        return this.context;
    }

    public final ListenableFuture hasText(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return hasTextImpl(bitmap);
    }

    public final ListenableFuture recognize(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return processOcrImpl(bitmap, VexFwkImageOcrFuncType.RECOGNIZE, null);
    }

    private final <T> ListenableFuture detectTextRegionsImpl(T buffer, VexFwkOcrRecognizeOptions options) {
        if (!isDetectTextRegionsSupported()) {
            Log.e(TAG, "detectTextRegions API is not supported");
            return supplyAsyncProcess(new C32691(null));
        }
        if (options instanceof VexFwkOcrRecognizeOptions.C3199V2) {
            Log.w(TAG, "V2 options are not supported in detectTextRegions, ignoring options");
        }
        return processOcrImpl(buffer, VexFwkImageOcrFuncType.DETECT_REGIONS, options);
    }

    private final <T> ListenableFuture hasTextImpl(T buffer, VexFwkOcrRecognizeOptions options) {
        return supplyAsyncProcess(new C32711(options, this, buffer, null));
    }

    public final ListenableFuture configure(VexFwkOcrProcessMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        return configureImpl(mode, null);
    }

    public final ListenableFuture detectTextRegions(Bitmap bitmap, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(options, "options");
        return detectTextRegionsImpl(bitmap, options);
    }

    public final ListenableFuture hasText(Bitmap bitmap, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(options, "options");
        return hasTextImpl(bitmap, options);
    }

    public final ListenableFuture recognize(Bitmap bitmap, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(options, "options");
        return processOcrImpl(bitmap, VexFwkImageOcrFuncType.RECOGNIZE, options);
    }

    public final ListenableFuture configure(VexFwkOcrProcessMode mode, VexFwkOcrRecognizeOptions.C3199V2 options) {
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(options, "options");
        return configureImpl(mode, options);
    }

    public final ListenableFuture detectTextRegions(Image image) {
        AbstractC6405j.m14278f(image, "image");
        return detectTextRegionsImpl(image);
    }

    public final ListenableFuture hasText(Image image) {
        AbstractC6405j.m14278f(image, "image");
        return hasTextImpl(image);
    }

    public final ListenableFuture recognize(Image image) {
        AbstractC6405j.m14278f(image, "image");
        return processOcrImpl(image, VexFwkImageOcrFuncType.RECOGNIZE, null);
    }

    public final ListenableFuture detectTextRegions(Image image, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(options, "options");
        return detectTextRegionsImpl(image, options);
    }

    public final ListenableFuture hasText(Image image, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(options, "options");
        return hasTextImpl(image, options);
    }

    public final ListenableFuture recognize(Image image, VexFwkOcrRecognizeOptions options) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(options, "options");
        return processOcrImpl(image, VexFwkImageOcrFuncType.RECOGNIZE, options);
    }
}
