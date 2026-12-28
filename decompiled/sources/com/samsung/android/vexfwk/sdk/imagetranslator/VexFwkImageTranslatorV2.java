package com.samsung.android.vexfwk.sdk.imagetranslator;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.Size;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.imagetranslation.LanguagePackInstaller;
import com.samsung.android.vexfwk.imagetranslation.VexFwkAvailableLanguage;
import com.samsung.android.vexfwk.imagetranslation.VexFwkLanguagePackInfo;
import com.samsung.android.vexfwk.imagetranslation.VexFwkTranslationCommandType;
import com.samsung.android.vexfwk.imagetranslation.VexFwkTranslationResultCode;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkIImageTranslatorCapabilities;
import com.samsung.android.vexfwk.param.VexFwkLanguageCapabilities;
import com.samsung.android.vexfwk.param.VexFwkLanguageDirection;
import com.samsung.android.vexfwk.param.VexFwkLanguageDirections;
import com.samsung.android.vexfwk.param.VexFwkOcrAdditionalMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResult;
import com.samsung.android.vexfwk.param.VexFwkOcrResultKt;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import com.samsung.android.vexfwk.param.VexFwkRequiredLanguages;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfiguration;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcess;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionExtensionsKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p474u9.AbstractC10155j0;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00000\u0001:\u000223B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eJJ\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J6\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001d\u001a\u00020\u00122\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010 \u001a\u00020\u0017J6\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001d\u001a\u00020\u00122\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010 \u001a\u00020\u0019J@\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001d\u001a\u00020\u00122\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010 \u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u001bJ\u001c\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00032\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&J\"\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\u0006\u0010$\u001a\u00020\u00032\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u000e2\u0006\u0010+\u001a\u00020\u0014J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u000e2\u0006\u0010-\u001a\u00020\u0014J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\u000eJ\u0018\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000bH\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "defaultAvailableSize", "Landroid/util/Size;", "sizeLimitation", "", "availableSize", "configure", "Lcom/google/common/util/concurrent/ListenableFuture;", "translateImpl", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult;", "buffer", "Landroid/graphics/Bitmap;", "from", "", "to", "ocrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "ocrResultV2", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "isEnableSIS", "", ExtensionConst.VALUE_SCS_OP_TRANSLATE, "image", "fromLang", "toLang", "vexFwkOcrResult", "enableSIS", "showInstallPopup", "", "activityContext", "requiredLanguagePack", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "showInstallPopupAsync", "getAvailableTargetLanguageFrom", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "sourceLang", "getAvailableSourceLanguageTo", "targetLang", "getAvailableLanguages", "isAvailableSize", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "Companion", "TranslationResult", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageTranslatorV2 extends VexFwkHelperBase<VexFwkImageTranslatorV2> {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_IMAGE = 1;
    private Size availableSize;
    private final Context context;
    private final Size defaultAvailableSize;
    private int sizeLimitation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageTranslatorV2";
    private static final boolean isAvailable = VexFwkHelperBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_TRANSLATION);

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkImageTranslatorV2.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult;", "", "<init>", "()V", "Error", "Success", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Success;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class TranslationResult {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult;", "<init>", "()V", "InvalidDirection", "UnsupportedImageSize", "LanguagePackRequired", "SafetyFilterError", "SafetyFilterNetworkError", "SafetyFilterSATokenError", "Others", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$InvalidDirection;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$LanguagePackRequired;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$Others;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$SafetyFilterError;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$SafetyFilterNetworkError;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$SafetyFilterSATokenError;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$UnsupportedImageSize;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static abstract class Error extends TranslationResult {

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$InvalidDirection;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

            @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$LanguagePackRequired;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", "requiredLanguages", "", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "<init>", "(Ljava/util/List;)V", "getRequiredLanguages", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$Others;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$SafetyFilterError;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final /* data */ class SafetyFilterError extends Error {
                private final String message;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public SafetyFilterError(String message) {
                    super(null);
                    AbstractC6405j.m14278f(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ SafetyFilterError copy$default(SafetyFilterError safetyFilterError, String str, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        str = safetyFilterError.message;
                    }
                    return safetyFilterError.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final SafetyFilterError copy(String message) {
                    AbstractC6405j.m14278f(message, "message");
                    return new SafetyFilterError(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof SafetyFilterError) && AbstractC6405j.m14274b(this.message, ((SafetyFilterError) other).message);
                }

                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    return this.message.hashCode();
                }

                public String toString() {
                    return AbstractC2834b.m8493j("SafetyFilterError(message=", this.message, ")");
                }
            }

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$SafetyFilterNetworkError;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final /* data */ class SafetyFilterNetworkError extends Error {
                private final String message;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public SafetyFilterNetworkError(String message) {
                    super(null);
                    AbstractC6405j.m14278f(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ SafetyFilterNetworkError copy$default(SafetyFilterNetworkError safetyFilterNetworkError, String str, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        str = safetyFilterNetworkError.message;
                    }
                    return safetyFilterNetworkError.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final SafetyFilterNetworkError copy(String message) {
                    AbstractC6405j.m14278f(message, "message");
                    return new SafetyFilterNetworkError(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof SafetyFilterNetworkError) && AbstractC6405j.m14274b(this.message, ((SafetyFilterNetworkError) other).message);
                }

                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    return this.message.hashCode();
                }

                public String toString() {
                    return AbstractC2834b.m8493j("SafetyFilterNetworkError(message=", this.message, ")");
                }
            }

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$SafetyFilterSATokenError;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
            public static final /* data */ class SafetyFilterSATokenError extends Error {
                private final String message;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public SafetyFilterSATokenError(String message) {
                    super(null);
                    AbstractC6405j.m14278f(message, "message");
                    this.message = message;
                }

                public static /* synthetic */ SafetyFilterSATokenError copy$default(SafetyFilterSATokenError safetyFilterSATokenError, String str, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        str = safetyFilterSATokenError.message;
                    }
                    return safetyFilterSATokenError.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final SafetyFilterSATokenError copy(String message) {
                    AbstractC6405j.m14278f(message, "message");
                    return new SafetyFilterSATokenError(message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof SafetyFilterSATokenError) && AbstractC6405j.m14274b(this.message, ((SafetyFilterSATokenError) other).message);
                }

                public final String getMessage() {
                    return this.message;
                }

                public int hashCode() {
                    return this.message.hashCode();
                }

                public String toString() {
                    return AbstractC2834b.m8493j("SafetyFilterSATokenError(message=", this.message, ")");
                }
            }

            @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error$UnsupportedImageSize;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Error;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

        @Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult$Success;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult;", "image", "Landroid/graphics/Bitmap;", "translatedDirections", "", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection;", "vexFwkOcrResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "vexFwkOcrResultV2", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "<init>", "(Landroid/graphics/Bitmap;Ljava/util/List;Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;)V", "getImage", "()Landroid/graphics/Bitmap;", "getTranslatedDirections", "()Ljava/util/List;", "getVexFwkOcrResult", "()Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "getVexFwkOcrResultV2", "()Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32511 extends AbstractC9534h implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132421 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public C132421(Continuation<? super C132421> continuation) {
                    super(2, continuation);
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C132421 c132421 = new C132421(continuation);
                    c132421.L$0 = obj;
                    return c132421;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((C132421) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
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

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$1$2, reason: invalid class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$1$2", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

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
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkHelperConfiguration.BufferStream bufferStream = (VexFwkHelperConfiguration.BufferStream) this.L$0;
                    bufferStream.setId(new Integer(1));
                    bufferStream.setType(VexFwkStreamType.BUFFER);
                    bufferStream.setUsage(VexFwkStreamUsage.IMAGE);
                    return Unit.f28134a;
                }
            }

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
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
                session.setUsecase(VexFwkUsecase.IMAGE_TRANSLATION);
                session.setInputBufferStream(new C132421(null));
                session.setOutputBufferStream(new AnonymousClass2(null));
                return Unit.f28134a;
            }
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$configure$1$2", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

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
            public final Object invoke(VexFwkHelperConfiguration.Session session, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(session, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                ((VexFwkHelperConfiguration.Session) this.L$0).setUsecase(VexFwkUsecase.TRANSLATION_UTIL);
                return Unit.f28134a;
            }
        }

        public C32511(Continuation<? super C32511> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32511 c32511 = new C32511(continuation);
            c32511.L$0 = obj;
            return c32511;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperConfiguration vexFwkHelperConfiguration, Continuation<? super Unit> continuation) {
            return ((C32511) create(vexFwkHelperConfiguration, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperConfiguration vexFwkHelperConfiguration = (VexFwkHelperConfiguration) this.L$0;
            vexFwkHelperConfiguration.setSession(new AnonymousClass1(null));
            vexFwkHelperConfiguration.setSession(new AnonymousClass2(null));
            return Unit.f28134a;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32521 extends AbstractC9534h implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132431 extends AbstractC9534h implements Function3 {
                /* synthetic */ Object L$0;
                int label;

                public C132431(Continuation<? super C132431> continuation) {
                    super(3, continuation);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_LANGUAGE_LIST.getValue()));
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132431 c132431 = new C132431(continuation);
                    c132431.L$0 = vexFwkSessionRequest2;
                    return c132431.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    ((VexFwkSessionRequest) this.L$0).setSettingMetadata(new C3264h(0));
                    return Unit.f28134a;
                }
            }

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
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
                request.setUsecase(VexFwkUsecase.TRANSLATION_UTIL);
                request.setOnRequestSetup(new C132431(null));
                return Unit.f28134a;
            }
        }

        public C32521(Continuation<? super C32521> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32521 c32521 = new C32521(continuation);
            c32521.L$0 = obj;
            return c32521;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<VexFwkLanguageCapabilities> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32521) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageTranslatorV2.TAG, "get available languages E");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableLanguages$1$2", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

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
                return invoke(((Result) obj).f28133a, (Continuation<? super VexFwkLanguageCapabilities>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((Result) this.L$0).f28133a;
                Throwable thM14262a = Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageTranslatorV2.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities = (VexFwkLanguageCapabilities) ((VexFwkSessionTotalResult) obj2).getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_CAPABILITIES.INSTANCE);
                if (vexFwkLanguageCapabilities == null) {
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList());
                }
                Log.i(VexFwkImageTranslatorV2.TAG, "get available languages X");
                return vexFwkLanguageCapabilities;
            }

            public final Object invoke(Object obj, Continuation<? super VexFwkLanguageCapabilities> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32531 extends AbstractC9534h implements Function2 {
        final /* synthetic */ String $targetLang;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ String $targetLang;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132441 extends AbstractC9534h implements Function3 {
                final /* synthetic */ String $targetLang;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132441(String str, Continuation<? super C132441> continuation) {
                    super(3, continuation);
                    this.$targetLang = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(String str, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_LANGUAGE_LIST.getValue()));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.OUTPUT_PATH.INSTANCE, str);
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132441 c132441 = new C132441(this.$targetLang, continuation);
                    c132441.L$0 = vexFwkSessionRequest2;
                    return c132441.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    ((VexFwkSessionRequest) this.L$0).setSettingMetadata(new C3265i(0, this.$targetLang));
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$targetLang = str;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$targetLang, continuation);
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
                request.setUsecase(VexFwkUsecase.TRANSLATION_UTIL);
                request.setOnRequestSetup(new C132441(this.$targetLang, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32531(String str, Continuation<? super C32531> continuation) {
            super(2, continuation);
            this.$targetLang = str;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32531 c32531 = new C32531(this.$targetLang, continuation);
            c32531.L$0 = obj;
            return c32531;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<VexFwkLanguageCapabilities> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32531) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageTranslatorV2.TAG, "get available languages to " + this.$targetLang + " E");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$targetLang, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(this.$targetLang, null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableSourceLanguageTo$1$2", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            final /* synthetic */ String $targetLang;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$targetLang = str;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$targetLang, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Result) obj).f28133a, (Continuation<? super VexFwkLanguageCapabilities>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((Result) this.L$0).f28133a;
                Throwable thM14262a = Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageTranslatorV2.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkMetadataNative resultMetadata = ((VexFwkSessionTotalResult) obj2).getResultMetadata();
                String str = this.$targetLang;
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities2 = (VexFwkLanguageCapabilities) resultMetadata.get(VexFwkMetadataKey.TRANSLATION_CAPABILITIES.INSTANCE);
                if (vexFwkLanguageCapabilities2 == null) {
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList());
                } else {
                    List listM15712B = AbstractC7332o.m15712B(vexFwkLanguageCapabilities2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listM15712B) {
                        if (!AbstractC6405j.m14274b(((VexFwkAvailableLanguage) obj3).getLang(), str)) {
                            arrayList.add(obj3);
                        }
                    }
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList(arrayList));
                }
                Log.i(VexFwkImageTranslatorV2.TAG, "get available languages to " + this.$targetLang + " X");
                return vexFwkLanguageCapabilities;
            }

            public final Object invoke(Object obj, Continuation<? super VexFwkLanguageCapabilities> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32541 extends AbstractC9534h implements Function2 {
        final /* synthetic */ String $sourceLang;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ String $sourceLang;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132451 extends AbstractC9534h implements Function3 {
                final /* synthetic */ String $sourceLang;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132451(String str, Continuation<? super C132451> continuation) {
                    super(3, continuation);
                    this.$sourceLang = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(String str, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_LANGUAGE_LIST.getValue()));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.INPUT_PATH.INSTANCE, str);
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132451 c132451 = new C132451(this.$sourceLang, continuation);
                    c132451.L$0 = vexFwkSessionRequest2;
                    return c132451.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    ((VexFwkSessionRequest) this.L$0).setSettingMetadata(new C3265i(1, this.$sourceLang));
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$sourceLang = str;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sourceLang, continuation);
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
                request.setUsecase(VexFwkUsecase.TRANSLATION_UTIL);
                request.setOnRequestSetup(new C132451(this.$sourceLang, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32541(String str, Continuation<? super C32541> continuation) {
            super(2, continuation);
            this.$sourceLang = str;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32541 c32541 = new C32541(this.$sourceLang, continuation);
            c32541.L$0 = obj;
            return c32541;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<VexFwkLanguageCapabilities> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32541) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageTranslatorV2.TAG, "get available languages from " + this.$sourceLang + " E");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$sourceLang, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(this.$sourceLang, null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$getAvailableTargetLanguageFrom$1$2", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            final /* synthetic */ String $sourceLang;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$sourceLang = str;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$sourceLang, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Result) obj).f28133a, (Continuation<? super VexFwkLanguageCapabilities>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((Result) this.L$0).f28133a;
                Throwable thM14262a = Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageTranslatorV2.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkMetadataNative resultMetadata = ((VexFwkSessionTotalResult) obj2).getResultMetadata();
                String str = this.$sourceLang;
                VexFwkLanguageCapabilities vexFwkLanguageCapabilities2 = (VexFwkLanguageCapabilities) resultMetadata.get(VexFwkMetadataKey.TRANSLATION_CAPABILITIES.INSTANCE);
                if (vexFwkLanguageCapabilities2 == null) {
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList());
                } else {
                    List listM15712B = AbstractC7332o.m15712B(vexFwkLanguageCapabilities2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listM15712B) {
                        if (!AbstractC6405j.m14274b(((VexFwkAvailableLanguage) obj3).getLang(), str)) {
                            arrayList.add(obj3);
                        }
                    }
                    vexFwkLanguageCapabilities = new VexFwkLanguageCapabilities(new LinkedList(arrayList));
                }
                Log.i(VexFwkImageTranslatorV2.TAG, "get available languages from " + this.$sourceLang + " X");
                return vexFwkLanguageCapabilities;
            }

            public final Object invoke(Object obj, Continuation<? super VexFwkLanguageCapabilities> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32551 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Context $activityContext;
        final /* synthetic */ List<VexFwkLanguagePackInfo> $requiredLanguagePack;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ String $resourceKey;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132461 extends AbstractC9534h implements Function3 {
                final /* synthetic */ String $resourceKey;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132461(String str, Continuation<? super C132461> continuation) {
                    super(3, continuation);
                    this.$resourceKey = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(String str, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.TRANSLATION_COMMAND_TYPE.INSTANCE, Integer.valueOf(VexFwkTranslationCommandType.COMMAND_TYPE_STRING_RESOURCE.getValue()));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.STRING_RESOURCE_NAME.INSTANCE, str);
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132461 c132461 = new C132461(this.$resourceKey, continuation);
                    c132461.L$0 = vexFwkSessionRequest2;
                    return c132461.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    ((VexFwkSessionRequest) this.L$0).setSettingMetadata(new C3265i(2, this.$resourceKey));
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$resourceKey = str;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$resourceKey, continuation);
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
                request.setUsecase(VexFwkUsecase.TRANSLATION_UTIL);
                request.setOnRequestSetup(new C132461(this.$resourceKey, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32551(List<VexFwkLanguagePackInfo> list, Context context, Continuation<? super C32551> continuation) {
            super(2, continuation);
            this.$requiredLanguagePack = list;
            this.$activityContext = context;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32551 c32551 = new C32551(this.$requiredLanguagePack, this.$activityContext, continuation);
            c32551.L$0 = obj;
            return c32551;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Unit> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32551) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.i(VexFwkImageTranslatorV2.TAG, "showInstallPopupAsync");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(ExtensionConst.VALUE_SCS_OP_TRANSLATE, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(this.$requiredLanguagePack, this.$activityContext, ExtensionConst.VALUE_SCS_OP_TRANSLATE, null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$showInstallPopupAsync$1$2", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            final /* synthetic */ Context $activityContext;
            final /* synthetic */ List<VexFwkLanguagePackInfo> $requiredLanguagePack;
            final /* synthetic */ String $resourceKey;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(List<VexFwkLanguagePackInfo> list, Context context, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$requiredLanguagePack = list;
                this.$activityContext = context;
                this.$resourceKey = str;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$requiredLanguagePack, this.$activityContext, this.$resourceKey, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Result) obj).f28133a, (Continuation<? super Unit>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((Result) this.L$0).f28133a;
                Throwable thM14262a = Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageTranslatorV2.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkMetadataNative resultMetadata = ((VexFwkSessionTotalResult) obj2).getResultMetadata();
                String str = this.$resourceKey;
                String str2 = (String) resultMetadata.get(VexFwkMetadataKey.STRING_RESOURCE.INSTANCE);
                if (str2 != null) {
                    str = str2;
                }
                List<VexFwkLanguagePackInfo> list = this.$requiredLanguagePack;
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((VexFwkLanguagePackInfo) it.next()).getLanguagePackCode());
                }
                List listM15712B = AbstractC7332o.m15712B(arrayList);
                if (listM15712B.size() > 2) {
                    LanguagePackInstaller languagePackInstaller = new LanguagePackInstaller(this.$activityContext);
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    AbstractC7332o.m15757s0(listM15712B, arrayList2);
                    languagePackInstaller.goToLangPackDownload(arrayList2);
                } else {
                    new LanguagePackInstaller(this.$activityContext).requestLangPackDownload(AbstractC7332o.m15727O(listM15712B, ",", null, null, null, 62), str);
                }
                return Unit.f28134a;
            }

            public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32561 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Bitmap $buffer;
        final /* synthetic */ String $from;
        final /* synthetic */ boolean $isEnableSIS;
        final /* synthetic */ VexFwkOcrResult $ocrResult;
        final /* synthetic */ VexFwkOcrResultV2 $ocrResultV2;
        final /* synthetic */ String $to;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ Bitmap $buffer;
            final /* synthetic */ String $from;
            final /* synthetic */ boolean $isEnableSIS;
            final /* synthetic */ VexFwkOcrResult $ocrResult;
            final /* synthetic */ VexFwkOcrResultV2 $ocrResultV2;
            final /* synthetic */ String $to;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1$1$1", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132471 extends AbstractC9534h implements Function3 {
                final /* synthetic */ Bitmap $buffer;
                final /* synthetic */ String $from;
                final /* synthetic */ boolean $isEnableSIS;
                final /* synthetic */ VexFwkOcrResult $ocrResult;
                final /* synthetic */ VexFwkOcrResultV2 $ocrResultV2;
                final /* synthetic */ String $to;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132471(String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, boolean z9, Bitmap bitmap, Continuation<? super C132471> continuation) {
                    super(3, continuation);
                    this.$from = str;
                    this.$to = str2;
                    this.$ocrResult = vexFwkOcrResult;
                    this.$ocrResultV2 = vexFwkOcrResultV2;
                    this.$isEnableSIS = z9;
                    this.$buffer = bitmap;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$4(String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, boolean z9, VexFwkMetadataNative vexFwkMetadataNative) {
                    if (str != null) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.INPUT_PATH.INSTANCE, str);
                    }
                    if (str2 != null) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OUTPUT_PATH.INSTANCE, str2);
                    }
                    if (vexFwkOcrResult != null) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RESULT.INSTANCE, VexFwkOcrResultKt.toResultMeta(vexFwkOcrResult));
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_ADDITIONAL_RESULT.INSTANCE, VexFwkOcrResultKt.toAdditionalMeta(vexFwkOcrResult));
                    }
                    if (vexFwkOcrResultV2 != null) {
                        vexFwkMetadataNative.set(VexFwkMetadataKey.OCR_RESULT_V2.INSTANCE, vexFwkOcrResultV2.toResultMeta());
                    }
                    vexFwkMetadataNative.set(VexFwkMetadataKey.FLAG_ENABLE_SIS.INSTANCE, Boolean.valueOf(z9));
                    return Unit.f28134a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$5(Bitmap bitmap, VexFwkSessionRequest.BufferSetter bufferSetter) {
                    bufferSetter.add(0, bitmap);
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132471 c132471 = new C132471(this.$from, this.$to, this.$ocrResult, this.$ocrResultV2, this.$isEnableSIS, this.$buffer, continuation);
                    c132471.L$0 = vexFwkSessionRequest2;
                    return c132471.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    final String str = this.$from;
                    final String str2 = this.$to;
                    final VexFwkOcrResult vexFwkOcrResult = this.$ocrResult;
                    final VexFwkOcrResultV2 vexFwkOcrResultV2 = this.$ocrResultV2;
                    final boolean z9 = this.$isEnableSIS;
                    vexFwkSessionRequest.setSettingMetadata(new Function1() { // from class: com.samsung.android.vexfwk.sdk.imagetranslator.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VexFwkImageTranslatorV2.C32561.AnonymousClass1.C132471.invokeSuspend$lambda$4(str, str2, vexFwkOcrResult, vexFwkOcrResultV2, z9, (VexFwkMetadataNative) obj2);
                        }
                    });
                    vexFwkSessionRequest.setInputBuffer(new C3265i(5, this.$buffer));
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, boolean z9, Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$from = str;
                this.$to = str2;
                this.$ocrResult = vexFwkOcrResult;
                this.$ocrResultV2 = vexFwkOcrResultV2;
                this.$isEnableSIS = z9;
                this.$buffer = bitmap;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$from, this.$to, this.$ocrResult, this.$ocrResultV2, this.$isEnableSIS, this.$buffer, continuation);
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
                request.setUsecase(VexFwkUsecase.IMAGE_TRANSLATION);
                request.setOnRequestSetup(new C132471(this.$from, this.$to, this.$ocrResult, this.$ocrResultV2, this.$isEnableSIS, this.$buffer, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32561(String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, boolean z9, Bitmap bitmap, Continuation<? super C32561> continuation) {
            super(2, continuation);
            this.$from = str;
            this.$to = str2;
            this.$ocrResult = vexFwkOcrResult;
            this.$ocrResultV2 = vexFwkOcrResultV2;
            this.$isEnableSIS = z9;
            this.$buffer = bitmap;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32561 c32561 = new C32561(this.$from, this.$to, this.$ocrResult, this.$ocrResultV2, this.$isEnableSIS, this.$buffer, continuation);
            c32561.L$0 = obj;
            return c32561;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<TranslationResult> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32561) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$from, this.$to, this.$ocrResult, this.$ocrResultV2, this.$isEnableSIS, this.$buffer, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(this.$ocrResultV2, vexFwkHelperProcess, null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2$TranslationResult;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1$2", m18691f = "VexFwkImageTranslatorV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            final /* synthetic */ VexFwkHelperProcess<TranslationResult> $$this$supplyAsyncProcess;
            final /* synthetic */ VexFwkOcrResultV2 $ocrResultV2;
            /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2$translateImpl$1$2$WhenMappings */
            @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
                    try {
                        iArr[VexFwkTranslationResultCode.TEXT_TRANSLATOR_SAFETY_FILTER_ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[VexFwkTranslationResultCode.TEXT_TRANSLATOR_SAFETY_FILTER_NETWORK_ERROR.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[VexFwkTranslationResultCode.TEXT_TRANSLATOR_SAFETY_FILTER_SA_TOKEN_ERROR.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(VexFwkOcrResultV2 vexFwkOcrResultV2, VexFwkHelperProcess<TranslationResult> vexFwkHelperProcess, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$ocrResultV2 = vexFwkOcrResultV2;
                this.$$this$supplyAsyncProcess = vexFwkHelperProcess;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ocrResultV2, this.$$this$supplyAsyncProcess, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Result) obj).f28133a, (Continuation<? super TranslationResult>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                VexFwkOcrResult vexFwkOcrResult;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((Result) this.L$0).f28133a;
                Throwable thM14262a = Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageTranslatorV2.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) obj2;
                int i11 = WhenMappings.$EnumSwitchMapping$0[VexFwkTranslationResultCode.INSTANCE.fromInt(((Number) vexFwkSessionTotalResult.getResultMetadata().getOrThrow(VexFwkMetadataKey.TRANSLATION_RESULT_CODE.INSTANCE)).intValue()).ordinal()];
                List list = C7339v.f30921a;
                switch (i11) {
                    case 1:
                        VexFwkOcrResultMeta vexFwkOcrResultMeta = (VexFwkOcrResultMeta) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_RESULT.INSTANCE);
                        if (vexFwkOcrResultMeta != null) {
                            VexFwkOcrAdditionalMeta vexFwkOcrAdditionalMeta = (VexFwkOcrAdditionalMeta) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.OCR_ADDITIONAL_RESULT.INSTANCE);
                            vexFwkOcrResult = vexFwkOcrAdditionalMeta != null ? new VexFwkOcrResult(vexFwkOcrResultMeta, vexFwkOcrAdditionalMeta) : new VexFwkOcrResult(vexFwkOcrResultMeta);
                        } else {
                            vexFwkOcrResult = null;
                        }
                        Bitmap bitmap = VexFwkSessionExtensionsKt.getOutputBufferOrThrow(vexFwkSessionTotalResult, 1).getBitmap();
                        VexFwkLanguageDirections vexFwkLanguageDirections = (VexFwkLanguageDirections) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.LANGUAGE_DIRECTIONS.INSTANCE);
                        if (vexFwkLanguageDirections != null) {
                            list = vexFwkLanguageDirections;
                        }
                        return new TranslationResult.Success(bitmap, list, vexFwkOcrResult, this.$ocrResultV2);
                    case 2:
                        String str = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_ERROR_MESSAGE.INSTANCE);
                        return new TranslationResult.Error.InvalidDirection(str != null ? str : "Unknown error");
                    case 3:
                        VexFwkRequiredLanguages vexFwkRequiredLanguages = (VexFwkRequiredLanguages) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.REQUIRED_LANGUAGES.INSTANCE);
                        if (vexFwkRequiredLanguages != null) {
                            list = vexFwkRequiredLanguages;
                        }
                        return new TranslationResult.Error.LanguagePackRequired(list);
                    case 4:
                        String str2 = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_ERROR_MESSAGE.INSTANCE);
                        return new TranslationResult.Error.SafetyFilterError(str2 != null ? str2 : "Unknown error");
                    case 5:
                        String str3 = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_ERROR_MESSAGE.INSTANCE);
                        return new TranslationResult.Error.SafetyFilterNetworkError(str3 != null ? str3 : "Unknown error");
                    case 6:
                        String str4 = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_ERROR_MESSAGE.INSTANCE);
                        return new TranslationResult.Error.SafetyFilterSATokenError(str4 != null ? str4 : "Unknown error");
                    default:
                        String str5 = (String) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.TRANSLATION_ERROR_MESSAGE.INSTANCE);
                        return new TranslationResult.Error.Others(str5 != null ? str5 : "Unknown error");
                }
            }

            public final Object invoke(Object obj, Continuation<? super TranslationResult> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    public VexFwkImageTranslatorV2(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        Size size = new Size(5000, 5000);
        this.defaultAvailableSize = size;
        this.sizeLimitation = size.getHeight() * size.getWidth();
        this.availableSize = new Size(0, 0);
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    private final boolean isAvailableSize(int width, int height) {
        if (this.availableSize.getWidth() == 0 || this.availableSize.getHeight() == 0) {
            VexFwkIImageTranslatorCapabilities vexFwkIImageTranslatorCapabilities = (VexFwkIImageTranslatorCapabilities) VexFwkHelperBase.INSTANCE.getPropertiesOrElse(VexFwkUsecase.IMAGE_TRANSLATION, VexFwkMetadataKey.PROPERTY_IMAGE_TRANSLATION_CAPABILITIES.INSTANCE, new C3263g());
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
    public static final VexFwkIImageTranslatorCapabilities isAvailableSize$lambda$0() {
        return new VexFwkIImageTranslatorCapabilities(new int[]{0, 0});
    }

    public static /* synthetic */ ListenableFuture translate$default(VexFwkImageTranslatorV2 vexFwkImageTranslatorV2, Bitmap bitmap, String str, String str2, VexFwkOcrResult vexFwkOcrResult, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            vexFwkOcrResult = new VexFwkOcrResult(C7339v.f30921a, null, false, 6, null);
        }
        return vexFwkImageTranslatorV2.translate(bitmap, str, str2, vexFwkOcrResult);
    }

    private final ListenableFuture translateImpl(Bitmap buffer, String from, String to, VexFwkOcrResult ocrResult, VexFwkOcrResultV2 ocrResultV2, boolean isEnableSIS) {
        if (isAvailableSize(buffer.getWidth(), buffer.getHeight())) {
            return supplyAsyncProcess(new C32561(from, to, ocrResult, ocrResultV2, isEnableSIS, buffer, null));
        }
        Log.w(TAG, "Maximum pixel size: " + this.sizeLimitation);
        return AbstractC10155j0.m19408b(new TranslationResult.Error.UnsupportedImageSize(AbstractC8471a.m17545f(this.sizeLimitation, "Maximum pixel size: ")));
    }

    public static /* synthetic */ ListenableFuture translateImpl$default(VexFwkImageTranslatorV2 vexFwkImageTranslatorV2, Bitmap bitmap, String str, String str2, VexFwkOcrResult vexFwkOcrResult, VexFwkOcrResultV2 vexFwkOcrResultV2, boolean z9, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            vexFwkOcrResult = null;
        }
        if ((i11 & 16) != 0) {
            vexFwkOcrResultV2 = null;
        }
        return vexFwkImageTranslatorV2.translateImpl(bitmap, str, str2, vexFwkOcrResult, vexFwkOcrResultV2, z9);
    }

    public final ListenableFuture configure() {
        return supplyAsyncConfiguration(new C32511(null));
    }

    public final ListenableFuture getAvailableLanguages() {
        return supplyAsyncProcess(new C32521(null));
    }

    public final ListenableFuture getAvailableSourceLanguageTo(String targetLang) {
        AbstractC6405j.m14278f(targetLang, "targetLang");
        return supplyAsyncProcess(new C32531(targetLang, null));
    }

    public final ListenableFuture getAvailableTargetLanguageFrom(String sourceLang) {
        AbstractC6405j.m14278f(sourceLang, "sourceLang");
        return supplyAsyncProcess(new C32541(sourceLang, null));
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase
    public Context getContext() {
        return this.context;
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

    public final ListenableFuture showInstallPopupAsync(Context activityContext, List<VexFwkLanguagePackInfo> requiredLanguagePack) {
        AbstractC6405j.m14278f(activityContext, "activityContext");
        AbstractC6405j.m14278f(requiredLanguagePack, "requiredLanguagePack");
        return supplyAsyncProcess(new C32551(requiredLanguagePack, activityContext, null));
    }

    public final ListenableFuture translate(Bitmap image, String fromLang, String toLang, VexFwkOcrResult vexFwkOcrResult) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(vexFwkOcrResult, "vexFwkOcrResult");
        return translateImpl$default(this, image, fromLang, toLang, vexFwkOcrResult, null, false, 16, null);
    }

    public final ListenableFuture translate(Bitmap image, String fromLang, String toLang, VexFwkOcrResultV2 vexFwkOcrResult) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(vexFwkOcrResult, "vexFwkOcrResult");
        return translateImpl$default(this, image, fromLang, toLang, null, vexFwkOcrResult, false, 8, null);
    }

    public static /* synthetic */ ListenableFuture translate$default(VexFwkImageTranslatorV2 vexFwkImageTranslatorV2, Bitmap bitmap, String str, String str2, VexFwkOcrResultV2 vexFwkOcrResultV2, int i11, Object obj) {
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
        return vexFwkImageTranslatorV2.translate(bitmap, str, str2, vexFwkOcrResultV2);
    }

    public final ListenableFuture translate(Bitmap image, String fromLang, String toLang, VexFwkOcrResultV2 vexFwkOcrResult, boolean enableSIS) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(vexFwkOcrResult, "vexFwkOcrResult");
        return translateImpl$default(this, image, fromLang, toLang, null, vexFwkOcrResult, enableSIS, 8, null);
    }

    public static /* synthetic */ ListenableFuture translate$default(VexFwkImageTranslatorV2 vexFwkImageTranslatorV2, Bitmap bitmap, String str, String str2, VexFwkOcrResultV2 vexFwkOcrResultV2, boolean z9, int i11, Object obj) {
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
        if ((i11 & 16) != 0) {
            z9 = true;
        }
        return vexFwkImageTranslatorV2.translate(bitmap, str, str2, vexFwkOcrResultV2, z9);
    }
}
