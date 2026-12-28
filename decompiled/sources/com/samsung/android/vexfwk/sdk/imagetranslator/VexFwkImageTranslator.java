package com.samsung.android.vexfwk.sdk.imagetranslator;

import ai.C0261d;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import android.util.Size;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmapHardware;
import com.samsung.android.vexfwk.imagetranslation.LanguagePackInstaller;
import com.samsung.android.vexfwk.imagetranslation.VexFwkAvailableLanguage;
import com.samsung.android.vexfwk.imagetranslation.VexFwkLanguagePackInfo;
import com.samsung.android.vexfwk.imagetranslation.VexFwkTranslationCommandType;
import com.samsung.android.vexfwk.imagetranslation.VexFwkTranslationResultCode;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrResultVersion;
import com.samsung.android.vexfwk.param.VexFwkIImageTranslatorCapabilities;
import com.samsung.android.vexfwk.param.VexFwkLanguageCapabilities;
import com.samsung.android.vexfwk.param.VexFwkLanguageDirection;
import com.samsung.android.vexfwk.param.VexFwkLanguageDirections;
import com.samsung.android.vexfwk.param.VexFwkOcrAdditionalMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResult;
import com.samsung.android.vexfwk.param.VexFwkOcrResultConverterKt;
import com.samsung.android.vexfwk.param.VexFwkOcrResultKt;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMetaV2;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import com.samsung.android.vexfwk.param.VexFwkRequiredLanguages;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12489ke;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 52\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0000JM\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u0002H\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010\u0016J \u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010 \u001a\u00020\u0013J6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010 \u001a\u00020\u0015J\u001c\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&J\"\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u000b2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u000b2\u0006\u0010,\u001a\u00020\u0010J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u000b2\u0006\u0010.\u001a\u00020\u0010J\f\u0010/\u001a\b\u0012\u0004\u0012\u00020+0\u000bJ\u0018\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007H\u0002J\b\u00104\u001a\u000201H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "defaultAvailableSize", "Landroid/util/Size;", "sizeLimitation", "", "availableSize", "configure", "translateImpl", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult;", "T", "buffer", "from", "", "to", "ocrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "ocrResultV2", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;)Ljava/util/concurrent/CompletableFuture;", "processOcrResponse", "Lkotlin/Pair;", "resultMetadata", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", ExtensionConst.VALUE_SCS_OP_TRANSLATE, "image", "Landroid/graphics/Bitmap;", "fromLang", "toLang", "vexFwkOcrResult", "showInstallPopup", "", "activityContext", "Landroid/content/Context;", "requiredLanguagePack", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "showInstallPopupAsync", "Ljava/lang/Void;", "getAvailableTargetLanguageFrom", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "sourceLang", "getAvailableSourceLanguageTo", "targetLang", "getAvailableLanguages", "isAvailableSize", "", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "doesSupportV2", "Companion", "TranslationResult", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageTranslator extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_IMAGE = 1;
    private Size availableSize;
    private final Size defaultAvailableSize;
    private int sizeLimitation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageTranslator";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_TRANSLATION);

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkImageTranslator.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult;", "", "<init>", "()V", "Error", "Success", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Success;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class TranslationResult {

        @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult;", "<init>", "()V", "InvalidDirection", "UnsupportedImageSize", "LanguagePackRequired", "Others", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$InvalidDirection;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$LanguagePackRequired;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$Others;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$UnsupportedImageSize;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static abstract class Error extends TranslationResult {

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$InvalidDirection;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final /* data */ class InvalidDirection extends Error {
                private final String message;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public InvalidDirection(String message) {
                    super(null);
                    AbstractC6405j.m14278f(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ InvalidDirection copy$default(InvalidDirection invalidDirection, String str, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        str = invalidDirection.message;
                    }
                    return invalidDirection.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final InvalidDirection copy(String message) {
                    AbstractC6405j.m14278f(message, "message");
                    return new InvalidDirection(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof InvalidDirection) && AbstractC6405j.m14274b(this.message, ((InvalidDirection) other).message);
                }

                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    return this.message.hashCode();
                }

                public String toString() {
                    return AbstractC2834b.m8493j("InvalidDirection(message=", this.message, ")");
                }
            }

            @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$LanguagePackRequired;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error;", "requiredLanguages", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "<init>", "(Ljava/util/List;)V", "getRequiredLanguages", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final /* data */ class LanguagePackRequired extends Error {
                private final List<VexFwkLanguagePackInfo> requiredLanguages;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public LanguagePackRequired(List<VexFwkLanguagePackInfo> requiredLanguages) {
                    super(null);
                    AbstractC6405j.m14278f(requiredLanguages, "requiredLanguages");
                    this.requiredLanguages = requiredLanguages;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ LanguagePackRequired copy$default(LanguagePackRequired languagePackRequired, List list, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        list = languagePackRequired.requiredLanguages;
                    }
                    return languagePackRequired.copy(list);
                }

                public final List<VexFwkLanguagePackInfo> component1() {
                    return this.requiredLanguages;
                }

                public final LanguagePackRequired copy(List<VexFwkLanguagePackInfo> requiredLanguages) {
                    AbstractC6405j.m14278f(requiredLanguages, "requiredLanguages");
                    return new LanguagePackRequired(requiredLanguages);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof LanguagePackRequired) && AbstractC6405j.m14274b(this.requiredLanguages, ((LanguagePackRequired) other).requiredLanguages);
                }

                public final List<VexFwkLanguagePackInfo> getRequiredLanguages() {
                    return this.requiredLanguages;
                }

                public int hashCode() {
                    return this.requiredLanguages.hashCode();
                }

                public String toString() {
                    return AbstractC8471a.m17549j("LanguagePackRequired(requiredLanguages=", ")", this.requiredLanguages);
                }
            }

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$Others;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final /* data */ class Others extends Error {
                private final String message;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Others(String message) {
                    super(null);
                    AbstractC6405j.m14278f(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ Others copy$default(Others others, String str, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        str = others.message;
                    }
                    return others.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final Others copy(String message) {
                    AbstractC6405j.m14278f(message, "message");
                    return new Others(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Others) && AbstractC6405j.m14274b(this.message, ((Others) other).message);
                }

                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    return this.message.hashCode();
                }

                public String toString() {
                    return AbstractC2834b.m8493j("Others(message=", this.message, ")");
                }
            }

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error$UnsupportedImageSize;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final /* data */ class UnsupportedImageSize extends Error {
                private final String message;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public UnsupportedImageSize(String message) {
                    super(null);
                    AbstractC6405j.m14278f(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ UnsupportedImageSize copy$default(UnsupportedImageSize unsupportedImageSize, String str, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        str = unsupportedImageSize.message;
                    }
                    return unsupportedImageSize.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final UnsupportedImageSize copy(String message) {
                    AbstractC6405j.m14278f(message, "message");
                    return new UnsupportedImageSize(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof UnsupportedImageSize) && AbstractC6405j.m14274b(this.message, ((UnsupportedImageSize) other).message);
                }

                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    return this.message.hashCode();
                }

                public String toString() {
                    return AbstractC2834b.m8493j("UnsupportedImageSize(message=", this.message, ")");
                }
            }

            public /* synthetic */ Error(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Error() {
                super(null);
            }
        }

        @Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult$Success;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator$TranslationResult;", "image", "Landroid/graphics/Bitmap;", "translatedDirections", "", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection;", "vexFwkOcrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "vexFwkOcrResultV2", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "<init>", "(Landroid/graphics/Bitmap;Ljava/util/List;Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;)V", "getImage", "()Landroid/graphics/Bitmap;", "getTranslatedDirections", "()Ljava/util/List;", "getVexFwkOcrResult", "()Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "getVexFwkOcrResultV2", "()Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Success extends TranslationResult {
            private final Bitmap image;
            private final List<VexFwkLanguageDirection> translatedDirections;
            private final VexFwkOcrResult vexFwkOcrResult;
            private final VexFwkOcrResultV2 vexFwkOcrResultV2;

            public /* synthetic */ Success(Bitmap bitmap, List list, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(bitmap, list, (i11 & 4) != 0 ? null : vexFwkOcrResult, (i11 & 8) != 0 ? null : vexFwkOcrResultV2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, Bitmap bitmap, List list, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    bitmap = success.image;
                }
                if ((i11 & 2) != 0) {
                    list = success.translatedDirections;
                }
                if ((i11 & 4) != 0) {
                    vexFwkOcrResult = success.vexFwkOcrResult;
                }
                if ((i11 & 8) != 0) {
                    vexFwkOcrResultV2 = success.vexFwkOcrResultV2;
                }
                return success.copy(bitmap, list, vexFwkOcrResult, vexFwkOcrResultV2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Bitmap getImage() {
                return this.image;
            }

            public final List<VexFwkLanguageDirection> component2() {
                return this.translatedDirections;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final VexFwkOcrResult getVexFwkOcrResult() {
                return this.vexFwkOcrResult;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final VexFwkOcrResultV2 getVexFwkOcrResultV2() {
                return this.vexFwkOcrResultV2;
            }

            public final Success copy(Bitmap image, List<VexFwkLanguageDirection> translatedDirections, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2) {
                AbstractC6405j.m14278f(image, "image");
                AbstractC6405j.m14278f(translatedDirections, "translatedDirections");
                return new Success(image, translatedDirections, vexFwkOcrResult, vexFwkOcrResultV2);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return AbstractC6405j.m14274b(this.image, success.image) && AbstractC6405j.m14274b(this.translatedDirections, success.translatedDirections) && AbstractC6405j.m14274b(this.vexFwkOcrResult, success.vexFwkOcrResult) && AbstractC6405j.m14274b(this.vexFwkOcrResultV2, success.vexFwkOcrResultV2);
            }

            public final Bitmap getImage() {
                return this.image;
            }

            public final List<VexFwkLanguageDirection> getTranslatedDirections() {
                return this.translatedDirections;
            }

            public final VexFwkOcrResult getVexFwkOcrResult() {
                return this.vexFwkOcrResult;
            }

            public final VexFwkOcrResultV2 getVexFwkOcrResultV2() {
                return this.vexFwkOcrResultV2;
            }

            public int hashCode() {
                int iM17541b = AbstractC8471a.m17541b(this.image.hashCode() * 31, 31, this.translatedDirections);
                VexFwkOcrResult vexFwkOcrResult = this.vexFwkOcrResult;
                int iHashCode = (iM17541b + (vexFwkOcrResult == null ? 0 : vexFwkOcrResult.hashCode())) * 31;
                VexFwkOcrResultV2 vexFwkOcrResultV2 = this.vexFwkOcrResultV2;
                return iHashCode + (vexFwkOcrResultV2 != null ? vexFwkOcrResultV2.hashCode() : 0);
            }

            public String toString() {
                return "Success(image=" + this.image + ", translatedDirections=" + this.translatedDirections + ", vexFwkOcrResult=" + this.vexFwkOcrResult + ", vexFwkOcrResultV2=" + this.vexFwkOcrResultV2 + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(Bitmap image, List<VexFwkLanguageDirection> translatedDirections, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2) {
                super(null);
                AbstractC6405j.m14278f(image, "image");
                AbstractC6405j.m14278f(translatedDirections, "translatedDirections");
                this.image = image;
                this.translatedDirections = translatedDirections;
                this.vexFwkOcrResult = vexFwkOcrResult;
                this.vexFwkOcrResultV2 = vexFwkOcrResultV2;
            }
        }

        public /* synthetic */ TranslationResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TranslationResult() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VexFwkTranslationResultCode.values().length];
            try {
                iArr[VexFwkTranslationResultCode.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VexFwkTranslationResultCode.INVALID_DIRECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VexFwkTranslationResultCode.LANGUAGE_PACK_REQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VexFwkImageOcrResultVersion.values().length];
            try {
                iArr2[VexFwkImageOcrResultVersion.RESULT_V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[VexFwkImageOcrResultVersion.RESULT_V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[VexFwkImageOcrResultVersion.RESULT_V3.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public VexFwkImageTranslator() {
        Size size = new Size(5000, 5000);
        this.defaultAvailableSize = size;
        this.sizeLimitation = size.getHeight() * size.getWidth();
        this.availableSize = new Size(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2(VexFwkImageTranslator configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.IMAGE_TRANSLATION, new C3264h(5));
        configureWith.createSession(VexFwkUsecase.TRANSLATION_UTIL, new C3264h(1));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$2$lambda$1(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        return Unit.f28134a;
    }

    private final boolean doesSupportV2() {
        VexFwkImageOcrResultVersion vexFwkImageOcrResultVersion = (VexFwkImageOcrResultVersion) VexFwkProvider.fetchProperties(VexFwkUsecase.IMAGE_TRANSLATION).getOrElse(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE, new C3257a(0));
        Log.d(TAG, "ocrResultType : " + vexFwkImageOcrResultVersion);
        return vexFwkImageOcrResultVersion == VexFwkImageOcrResultVersion.RESULT_V2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkLanguageCapabilities getAvailableLanguages$lambda$55(VexFwkImageTranslator this$0) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.i(str, "get available languages E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(new VexFwkSessionRequest.Sync.Builder(), new C3264h(2))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.TRANSLATION_UTIL).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities = (VexFwkLanguageCapabilities) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_CAPABILITIES.INSTANCE);
                if (vexFwkLanguageCapabilities == null) {
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList());
                }
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.i(str, "get available languages X");
                return vexFwkLanguageCapabilities;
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
    public static final Unit getAvailableLanguages$lambda$55$lambda$48(VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_LANGUAGE_LIST.getValue()));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkLanguageCapabilities getAvailableSourceLanguageTo$lambda$47(String targetLang, VexFwkImageTranslator this$0) throws Throwable {
        VexFwkLanguageCapabilities vexFwkLanguageCapabilities;
        AbstractC6405j.m14278f(targetLang, "$targetLang");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.i(str, "get available languages to " + targetLang + " E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(new VexFwkSessionRequest.Sync.Builder(), new C3265i(3, targetLang))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.TRANSLATION_UTIL).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities2 = (VexFwkLanguageCapabilities) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_CAPABILITIES.INSTANCE);
                if (vexFwkLanguageCapabilities2 == null) {
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList());
                } else {
                    List listM15712B = AbstractC7332o.m15712B(vexFwkLanguageCapabilities2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM15712B) {
                        if (!AbstractC6405j.m14274b(((VexFwkAvailableLanguage) obj).getLang(), targetLang)) {
                            arrayList.add(obj);
                        }
                    }
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList(arrayList));
                }
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.i(TAG, "get available languages to " + targetLang + " X");
                return vexFwkLanguageCapabilities;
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
    public static final Unit getAvailableSourceLanguageTo$lambda$47$lambda$39(String targetLang, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(targetLang, "$targetLang");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_LANGUAGE_LIST.getValue()));
        setSettingMetadata.set(VexFwkMetadataKey.OUTPUT_PATH.INSTANCE, targetLang);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkLanguageCapabilities getAvailableTargetLanguageFrom$lambda$38(String sourceLang, VexFwkImageTranslator this$0) throws Throwable {
        VexFwkLanguageCapabilities vexFwkLanguageCapabilities;
        AbstractC6405j.m14278f(sourceLang, "$sourceLang");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.i(str, "get available languages from " + sourceLang + " E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(new VexFwkSessionRequest.Sync.Builder(), new C3265i(4, sourceLang))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.TRANSLATION_UTIL).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities2 = (VexFwkLanguageCapabilities) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_CAPABILITIES.INSTANCE);
                if (vexFwkLanguageCapabilities2 == null) {
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList());
                } else {
                    List listM15712B = AbstractC7332o.m15712B(vexFwkLanguageCapabilities2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM15712B) {
                        if (!AbstractC6405j.m14274b(((VexFwkAvailableLanguage) obj).getLang(), sourceLang)) {
                            arrayList.add(obj);
                        }
                    }
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList(arrayList));
                }
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.i(TAG, "get available languages from " + sourceLang + " X");
                return vexFwkLanguageCapabilities;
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
    public static final Unit getAvailableTargetLanguageFrom$lambda$38$lambda$30(String sourceLang, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(sourceLang, "$sourceLang");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_LANGUAGE_LIST.getValue()));
        setSettingMetadata.set(VexFwkMetadataKey.INPUT_PATH.INSTANCE, sourceLang);
        return Unit.f28134a;
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    private final boolean isAvailableSize(int width, int height) {
        if (this.availableSize.getWidth() == 0 || this.availableSize.getHeight() == 0) {
            VexFwkIImageTranslatorCapabilities vexFwkIImageTranslatorCapabilities = (VexFwkIImageTranslatorCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.IMAGE_TRANSLATION).getOrElse(VexFwkMetadataKey.PROPERTY_IMAGE_TRANSLATION_CAPABILITIES.INSTANCE, new C3257a(1));
            Log.d(TAG, "imageTranslatorCapabilities : " + vexFwkIImageTranslatorCapabilities);
            Integer num = vexFwkIImageTranslatorCapabilities.get(0);
            AbstractC6405j.m14277e(num, "get(...)");
            int iIntValue = num.intValue();
            Integer num2 = vexFwkIImageTranslatorCapabilities.get(1);
            AbstractC6405j.m14277e(num2, "get(...)");
            Size size = new Size(iIntValue, num2.intValue());
            this.availableSize = size;
            if (size.getWidth() != 0 && this.availableSize.getHeight() != 0) {
                this.sizeLimitation = this.availableSize.getHeight() * this.availableSize.getWidth();
            }
        }
        return width * height <= this.sizeLimitation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkIImageTranslatorCapabilities isAvailableSize$lambda$58$lambda$56() {
        return new VexFwkIImageTranslatorCapabilities(new int[]{0, 0});
    }

    private final Pair processOcrResponse(VexFwkMetadataNative resultMetadata) {
        VexFwkOcrResult vexFwkOcrResult;
        VexFwkImageOcrResultVersion vexFwkImageOcrResultVersion = (VexFwkImageOcrResultVersion) resultMetadata.get(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE);
        if (vexFwkImageOcrResultVersion == null) {
            vexFwkImageOcrResultVersion = VexFwkImageOcrResultVersion.RESULT_V1;
        }
        Log.i(TAG, "ocr result version : " + vexFwkImageOcrResultVersion);
        int i11 = WhenMappings.$EnumSwitchMapping$1[vexFwkImageOcrResultVersion.ordinal()];
        if (i11 == 1) {
            VexFwkOcrResultMeta vexFwkOcrResultMeta = (VexFwkOcrResultMeta) resultMetadata.get(VexFwkMetadataKey.OCR_RESULT.INSTANCE);
            if (vexFwkOcrResultMeta != null) {
                VexFwkOcrAdditionalMeta vexFwkOcrAdditionalMeta = (VexFwkOcrAdditionalMeta) resultMetadata.get(VexFwkMetadataKey.OCR_ADDITIONAL_RESULT.INSTANCE);
                vexFwkOcrResult = vexFwkOcrAdditionalMeta != null ? new VexFwkOcrResult(vexFwkOcrResultMeta, vexFwkOcrAdditionalMeta) : new VexFwkOcrResult(vexFwkOcrResultMeta);
            } else {
                vexFwkOcrResult = null;
            }
            return new Pair(vexFwkOcrResult, null);
        }
        if (i11 != 2 && i11 != 3) {
            throw new C0436e0(7);
        }
        VexFwkOcrResultMetaV2 vexFwkOcrResultMetaV2 = (VexFwkOcrResultMetaV2) resultMetadata.get(VexFwkMetadataKey.OCR_RESULT_V2.INSTANCE);
        VexFwkOcrResultV2 result = vexFwkOcrResultMetaV2 != null ? vexFwkOcrResultMetaV2.toResult() : null;
        if (result != null) {
            VexFwkOcrResultConverterKt.toV1(result);
        }
        return new Pair(null, result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String showInstallPopupAsync$lambda$26(VexFwkImageTranslator this$0) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.i(str, "showInstallPopupAsync E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(new VexFwkSessionRequest.Sync.Builder(), new C3264h(4))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.TRANSLATION_UTIL).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                String str2 = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.STRING_RESOURCE.INSTANCE);
                if (str2 == null) {
                    str2 = ExtensionConst.VALUE_SCS_OP_TRANSLATE;
                }
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                return str2;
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
    public static final Unit showInstallPopupAsync$lambda$26$lambda$20(String resourceKey, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(resourceKey, "$resourceKey");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_STRING_RESOURCE.getValue()));
        setSettingMetadata.set(VexFwkMetadataKey.STRING_RESOURCE_NAME.INSTANCE, resourceKey);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showInstallPopupAsync$lambda$28(List requiredLanguagePack, Context activityContext, String str) {
        AbstractC6405j.m14278f(requiredLanguagePack, "$requiredLanguagePack");
        AbstractC6405j.m14278f(activityContext, "$activityContext");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(requiredLanguagePack, 10));
        Iterator it = requiredLanguagePack.iterator();
        while (it.hasNext()) {
            arrayList.add(((VexFwkLanguagePackInfo) it.next()).getLanguagePackCode());
        }
        List listM15712B = AbstractC7332o.m15712B(arrayList);
        if (listM15712B.size() > 2) {
            LanguagePackInstaller languagePackInstaller = new LanguagePackInstaller(activityContext);
            ArrayList<String> arrayList2 = new ArrayList<>();
            AbstractC7332o.m15757s0(listM15712B, arrayList2);
            languagePackInstaller.goToLangPackDownload(arrayList2);
        } else {
            LanguagePackInstaller languagePackInstaller2 = new LanguagePackInstaller(activityContext);
            String strM15727O = AbstractC7332o.m15727O(listM15712B, ",", null, null, null, 62);
            AbstractC6405j.m14275c(str);
            languagePackInstaller2.requestLangPackDownload(strM15727O, str);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInstallPopupAsync$lambda$29(Function1 tmp0, Object obj) {
        AbstractC6405j.m14278f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static /* synthetic */ CompletableFuture translate$default(VexFwkImageTranslator vexFwkImageTranslator, Bitmap bitmap, String str, String str2, VexFwkOcrResult vexFwkOcrResult, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            vexFwkOcrResult = new VexFwkOcrResult(C7339v.f30921a, null, false, 6, null);
        }
        return vexFwkImageTranslator.translate(bitmap, str, str2, vexFwkOcrResult);
    }

    private final <T> CompletableFuture<TranslationResult> translateImpl(final T buffer, final String from, final String to, final VexFwkOcrResult ocrResult, final VexFwkOcrResultV2 ocrResultV2) {
        CompletableFuture<TranslationResult> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: com.samsung.android.vexfwk.sdk.imagetranslator.f
            @Override // java.util.function.Supplier
            public final Object get() {
                return VexFwkImageTranslator.translateImpl$lambda$16(buffer, this, from, to, ocrResult, ocrResultV2);
            }
        });
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public static /* synthetic */ CompletableFuture translateImpl$default(VexFwkImageTranslator vexFwkImageTranslator, Object obj, String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, Object obj2) {
        if ((i11 & 8) != 0) {
            vexFwkOcrResult = null;
        }
        if ((i11 & 16) != 0) {
            vexFwkOcrResultV2 = null;
        }
        return vexFwkImageTranslator.translateImpl(obj, str, str2, vexFwkOcrResult, vexFwkOcrResultV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranslationResult translateImpl$lambda$16(Object obj, VexFwkImageTranslator this$0, String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2) throws Throwable {
        Size size;
        VexFwkBitmapHardware vexFwkBitmapHardware;
        TranslationResult success;
        TranslationResult unsupportedImageSize;
        AbstractC6405j.m14278f(this$0, "this$0");
        String str3 = TAG;
        Log.i(str3, "image translation E");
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
        VexFwkBitmapHardware vexFwkBitmapHardware2 = new VexFwkBitmapHardware(size.getWidth(), size.getHeight(), 1, null);
        boolean zIsAvailableSize = this$0.isAvailableSize(vexFwkBitmapHardware2.getWidth(), vexFwkBitmapHardware2.getHeight());
        if (!zIsAvailableSize) {
            Log.w(str3, "Maximum pixel size: " + this$0.sizeLimitation);
            unsupportedImageSize = new TranslationResult.Error.UnsupportedImageSize(AbstractC8471a.m17545f(this$0.sizeLimitation, "Maximum pixel size: "));
            vexFwkBitmapHardware = vexFwkBitmapHardware2;
        } else {
            if (!zIsAvailableSize) {
                throw new C0436e0(7);
            }
            VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addOutputBuffer(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj), 1, vexFwkBitmapHardware2.getBitmap()), new C3261e(str, str2, vexFwkOcrResult, vexFwkOcrResultV2, this$0, 0))).build();
            try {
                Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_TRANSLATION).m22730processRequestIoAF18A(syncBuild);
                AbstractC12489ke.m21999a(syncBuild, null);
                Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", str3, thM14262a);
                    throw thM14262a;
                }
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
                try {
                    Object obj2 = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_RESULT_CODE.INSTANCE);
                    AbstractC6405j.m14275c(obj2);
                    int i11 = WhenMappings.$EnumSwitchMapping$0[VexFwkTranslationResultCode.INSTANCE.fromInt(((Number) obj2).intValue()).ordinal()];
                    List list = C7339v.f30921a;
                    if (i11 != 1) {
                        String str4 = "Unknown error";
                        if (i11 == 2) {
                            String str5 = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_ERROR_MESSAGE.INSTANCE);
                            if (str5 != null) {
                                str4 = str5;
                            }
                            success = new TranslationResult.Error.InvalidDirection(str4);
                        } else if (i11 != 3) {
                            String str6 = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_ERROR_MESSAGE.INSTANCE);
                            if (str6 != null) {
                                str4 = str6;
                            }
                            success = new TranslationResult.Error.Others(str4);
                        } else {
                            VexFwkRequiredLanguages vexFwkRequiredLanguages = (VexFwkRequiredLanguages) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.REQUIRED_LANGUAGES.INSTANCE);
                            if (vexFwkRequiredLanguages != null) {
                                list = vexFwkRequiredLanguages;
                            }
                            success = new TranslationResult.Error.LanguagePackRequired(list);
                        }
                        vexFwkBitmapHardware = vexFwkBitmapHardware2;
                    } else {
                        vexFwkBitmapHardware = vexFwkBitmapHardware2;
                        Bitmap bitmapCropped = vexFwkBitmapHardware.toBitmapCropped(0, 0, vexFwkBitmapHardware2.getWidth(), vexFwkBitmapHardware2.getHeight(), Bitmap.Config.ARGB_8888);
                        Pair pairProcessOcrResponse = this$0.processOcrResponse(vexFwkSessionTotalResult.getResultMetadata());
                        VexFwkOcrResult vexFwkOcrResult2 = (VexFwkOcrResult) pairProcessOcrResponse.f28131a;
                        VexFwkOcrResultV2 vexFwkOcrResultV3 = (VexFwkOcrResultV2) pairProcessOcrResponse.f28132b;
                        VexFwkLanguageDirections vexFwkLanguageDirections = (VexFwkLanguageDirections) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.LANGUAGE_DIRECTIONS.INSTANCE);
                        if (vexFwkLanguageDirections != null) {
                            list = vexFwkLanguageDirections;
                        }
                        success = new TranslationResult.Success(bitmapCropped, list, vexFwkOcrResult2, vexFwkOcrResultV3);
                    }
                    AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                    Log.i(str3, "image translation X");
                    unsupportedImageSize = success;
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
        vexFwkBitmapHardware.close();
        return unsupportedImageSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit translateImpl$lambda$16$lambda$8(String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, VexFwkImageTranslator this$0, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        if (str != null) {
            setSettingMetadata.set(VexFwkMetadataKey.INPUT_PATH.INSTANCE, str);
        }
        if (str2 != null) {
            setSettingMetadata.set(VexFwkMetadataKey.OUTPUT_PATH.INSTANCE, str2);
        }
        if (vexFwkOcrResult != null) {
            setSettingMetadata.set(VexFwkMetadataKey.OCR_RESULT.INSTANCE, VexFwkOcrResultKt.toResultMeta(vexFwkOcrResult));
            setSettingMetadata.set(VexFwkMetadataKey.OCR_ADDITIONAL_RESULT.INSTANCE, VexFwkOcrResultKt.toAdditionalMeta(vexFwkOcrResult));
            setSettingMetadata.set(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE, VexFwkImageOcrResultVersion.RESULT_V1);
        }
        if (vexFwkOcrResultV2 != null) {
            if (this$0.doesSupportV2()) {
                setSettingMetadata.set(VexFwkMetadataKey.OCR_RESULT_V2.INSTANCE, vexFwkOcrResultV2.toResultMeta());
                setSettingMetadata.set(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE, VexFwkImageOcrResultVersion.RESULT_V2);
            } else {
                setSettingMetadata.set(VexFwkMetadataKey.OCR_RESULT.INSTANCE, VexFwkOcrResultKt.toResultMeta(VexFwkOcrResultConverterKt.toV1(vexFwkOcrResultV2)));
                setSettingMetadata.set(VexFwkMetadataKey.OCR_ADDITIONAL_RESULT.INSTANCE, VexFwkOcrResultKt.toAdditionalMeta(VexFwkOcrResultConverterKt.toV1(vexFwkOcrResultV2)));
                setSettingMetadata.set(VexFwkMetadataKey.OCR_RESULT_VERSION.INSTANCE, VexFwkImageOcrResultVersion.RESULT_V1);
            }
        }
        return Unit.f28134a;
    }

    public final VexFwkImageTranslator configure() {
        return (VexFwkImageTranslator) configureWith(this, new C3264h(3));
    }

    public final CompletableFuture<VexFwkLanguageCapabilities> getAvailableLanguages() {
        CompletableFuture<VexFwkLanguageCapabilities> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3259c(this, 1));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final CompletableFuture<VexFwkLanguageCapabilities> getAvailableSourceLanguageTo(String targetLang) {
        AbstractC6405j.m14278f(targetLang, "targetLang");
        CompletableFuture<VexFwkLanguageCapabilities> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3258b(targetLang, this, 0));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final CompletableFuture<VexFwkLanguageCapabilities> getAvailableTargetLanguageFrom(String sourceLang) {
        AbstractC6405j.m14278f(sourceLang, "sourceLang");
        CompletableFuture<VexFwkLanguageCapabilities> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3258b(sourceLang, this, 1));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final void showInstallPopup(Context activityContext, List<VexFwkLanguagePackInfo> requiredLanguagePack) {
        AbstractC6405j.m14278f(activityContext, "activityContext");
        AbstractC6405j.m14278f(requiredLanguagePack, "requiredLanguagePack");
        try {
            showInstallPopupAsync(activityContext, requiredLanguagePack).get(5L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            Log.w(TAG, "showInstallPopup: ", e2);
        }
    }

    public final CompletableFuture<Void> showInstallPopupAsync(Context activityContext, List<VexFwkLanguagePackInfo> requiredLanguagePack) {
        AbstractC6405j.m14278f(activityContext, "activityContext");
        AbstractC6405j.m14278f(requiredLanguagePack, "requiredLanguagePack");
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3259c(this, 0));
        final C0261d c0261d = new C0261d(4, requiredLanguagePack, activityContext);
        CompletableFuture<Void> completableFutureThenAccept = completableFutureSupplyAsync.thenAccept(new Consumer() { // from class: com.samsung.android.vexfwk.sdk.imagetranslator.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                VexFwkImageTranslator.showInstallPopupAsync$lambda$29(c0261d, obj);
            }
        });
        AbstractC6405j.m14277e(completableFutureThenAccept, "thenAccept(...)");
        return completableFutureThenAccept;
    }

    public final CompletableFuture<TranslationResult> translate(Bitmap image, String fromLang, String toLang, VexFwkOcrResult vexFwkOcrResult) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(vexFwkOcrResult, "vexFwkOcrResult");
        return translateImpl$default(this, image, fromLang, toLang, vexFwkOcrResult, null, 16, null);
    }

    public final CompletableFuture<TranslationResult> translate(Bitmap image, String fromLang, String toLang, VexFwkOcrResultV2 vexFwkOcrResult) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(vexFwkOcrResult, "vexFwkOcrResult");
        return translateImpl$default(this, image, fromLang, toLang, null, vexFwkOcrResult, 8, null);
    }

    public static /* synthetic */ CompletableFuture translate$default(VexFwkImageTranslator vexFwkImageTranslator, Bitmap bitmap, String str, String str2, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            C7339v c7339v = C7339v.f30921a;
            vexFwkOcrResultV2 = new VexFwkOcrResultV2(c7339v, c7339v, false);
        }
        return vexFwkImageTranslator.translate(bitmap, str, str2, vexFwkOcrResultV2);
    }
}
