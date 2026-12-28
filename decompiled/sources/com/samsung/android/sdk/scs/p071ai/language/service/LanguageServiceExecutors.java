package com.samsung.android.sdk.scs.p071ai.language.service;

import android.content.Context;
import com.samsung.android.sdk.scs.base.utils.BaseConstants;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IClassificationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IEmojiAugmentationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IExtractionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IFormatConversionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IGenericService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.INotesOrganizationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IOnDeviceService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCaptureService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCoverService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartReplyService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISuggestionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISuggestionServiceForExternal;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISummarizationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IToneConvertService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ITranslationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IUsageService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService;

/* JADX INFO: loaded from: classes2.dex */
public final class LanguageServiceExecutors {
    private LanguageServiceExecutors() {
    }

    public static LanguageServiceExecutor<IClassificationService> classification(Context context) {
        return new LanguageServiceExecutor<>(context, "ClassificationServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_CLASSIFICATION_SERVICE, new C3022a(12));
    }

    public static LanguageServiceExecutor<IConfigurationService> configuration(Context context) {
        return new LanguageServiceExecutor<>(context, "ConfigurationServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_CONFIGURATION_SERVICE, new C3022a(14));
    }

    public static LanguageServiceExecutor<ICorrectionService> correction(Context context) {
        return correction(context, BaseConstants.SERVICE_ACTION.ACTION_CORRECTION_SERVICE);
    }

    public static LanguageServiceExecutor<ICorrectionService> correctionForExternal(Context context) {
        return correction(context, BaseConstants.SERVICE_ACTION.ACTION_CORRECTION_SERVICE_FOR_EXTERNAL);
    }

    public static LanguageServiceExecutor<IEmojiAugmentationService> emojiAugmentation(Context context) {
        return new LanguageServiceExecutor<>(context, "EmojiAugmentationServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_EMOJI_AUGMENTATION_SERVICE, new C3022a(9));
    }

    public static LanguageServiceExecutor<IExtractionService> extraction(Context context) {
        return extraction(context, BaseConstants.SERVICE_ACTION.ACTION_EXTRACTION_SERVICE);
    }

    public static LanguageServiceExecutor<IFormatConversionService> formatConversion(Context context) {
        return new LanguageServiceExecutor<>(context, "FormatConversionServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_FORMAT_CONVERSION_SERVICE, new C3022a(5));
    }

    public static LanguageServiceExecutor<IGenericService> generic(Context context) {
        return new LanguageServiceExecutor<>(context, "GenericServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_GENERIC_SERVICE, new C3022a(11));
    }

    public static LanguageServiceExecutor<ILlmClientService> llmClient(Context context) {
        return llmClient(context, BaseConstants.SERVICE_ACTION.ACTION_LLM_CLIENT_SERVICE);
    }

    public static LanguageServiceExecutor<ILlmClientService> llmClientForExternal(Context context) {
        return llmClient(context, BaseConstants.SERVICE_ACTION.ACTION_LLM_CLIENT_SERVICE_FOR_EXTERNAL);
    }

    public static LanguageServiceExecutor<INotesOrganizationService> notesOrganization(Context context) {
        return new LanguageServiceExecutor<>(context, "NotesOrganizationServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_NOTES_ORGANIZATION_SERVICE, new C3022a(18));
    }

    public static LanguageServiceExecutor<IOnDeviceService> onDevice(Context context) {
        return new LanguageServiceExecutor<>(context, "OnDeviceServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_LANGUAGE_ON_DEVICE_SERVICE, new C3022a(4));
    }

    public static LanguageServiceExecutor<ISmartCaptureService> smartCapture(Context context) {
        return new LanguageServiceExecutor<>(context, "SmartCaptureServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_SMART_CAPTURE_SERVICE, new C3022a(2));
    }

    public static LanguageServiceExecutor<ISmartCoverService> smartCover(Context context) {
        return new LanguageServiceExecutor<>(context, "SmartCoverExecutor", BaseConstants.SERVICE_ACTION.ACTION_SMART_COVER_SERVICE, new C3022a(0));
    }

    public static LanguageServiceExecutor<ISmartReplyService> smartReply(Context context) {
        return smartReply(context, BaseConstants.SERVICE_ACTION.ACTION_SMART_REPLY_SERVICE);
    }

    public static LanguageServiceExecutor<ISmartReplyService> smartReplyForExternal(Context context) {
        return smartReply(context, BaseConstants.SERVICE_ACTION.ACTION_SMART_REPLY_SERVICE_FOR_EXTERNAL);
    }

    public static LanguageServiceExecutor<ISpacClientService> spacClient(Context context) {
        return new LanguageServiceExecutor<>(context, "SpacClientServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_SPAC_CLIENT_SERVICE, new C3022a(16));
    }

    public static LanguageServiceExecutor<ISuggestionService> suggestion(Context context) {
        return new LanguageServiceExecutor<>(context, "SmartReplyServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_LANGUAGE_SUGGESTION_SERVICE, new C3022a(17));
    }

    public static LanguageServiceExecutor<ISuggestionServiceForExternal> suggestionForExternal(Context context) {
        return new LanguageServiceExecutor<>(context, "SuggestionServiceExecutorForExternal", BaseConstants.SERVICE_ACTION.ACTION_LANGUAGE_SUGGESTION_SERVICE_FOR_EXTERNAL, new C3022a(19));
    }

    public static LanguageServiceExecutor<ISummarizationService> summarization(Context context) {
        return summarization(context, BaseConstants.SERVICE_ACTION.ACTION_SUMMARIZATION_SERVICE);
    }

    public static LanguageServiceExecutor<ISummarizationService> summarizationForExternal(Context context) {
        return summarization(context, BaseConstants.SERVICE_ACTION.ACTION_SUMMARIZATION_SERVICE_FOR_EXTERNAL);
    }

    public static LanguageServiceExecutor<IToneConvertService> toneConvert(Context context) {
        return toneConvert(context, BaseConstants.SERVICE_ACTION.ACTION_TONE_CONVERT_SERVICE);
    }

    public static LanguageServiceExecutor<IToneConvertService> toneConvertForExternal(Context context) {
        return toneConvert(context, BaseConstants.SERVICE_ACTION.ACTION_TONE_CONVERT_SERVICE_FOR_EXTERNAL);
    }

    public static LanguageServiceExecutor<ITranslationService> translation(Context context) {
        return new LanguageServiceExecutor<>(context, "TranslationServiceExecutor", BaseConstants.SERVICE_ACTION.ACTION_LANGUAGE_TRANSLATION_SERVICE, new C3022a(7));
    }

    public static LanguageServiceExecutor<IUsageService> usage(Context context) {
        return new LanguageServiceExecutor<>(context, "UsageExecutor", BaseConstants.SERVICE_ACTION.ACTION_USAGE_SERVICE, new C3022a(15));
    }

    public static LanguageServiceExecutor<IWritingComposerService> writingComposer(Context context) {
        return writingComposer(context, BaseConstants.SERVICE_ACTION.ACTION_WRITING_COMPOSER_SERVICE);
    }

    public static LanguageServiceExecutor<IWritingComposerService> writingComposerForExternal(Context context) {
        return writingComposer(context, BaseConstants.SERVICE_ACTION.ACTION_WRITING_COMPOSER_SERVICE_FOR_EXTERNAL);
    }

    private static LanguageServiceExecutor<ICorrectionService> correction(Context context, String str) {
        return new LanguageServiceExecutor<>(context, "CorrectionServiceExecutor", str, new C3022a(13));
    }

    private static LanguageServiceExecutor<IExtractionService> extraction(Context context, String str) {
        return new LanguageServiceExecutor<>(context, "ExtractionServiceExecutor", str, new C3022a(1));
    }

    private static LanguageServiceExecutor<ILlmClientService> llmClient(Context context, String str) {
        return new LanguageServiceExecutor<>(context, "LlmClientServiceExecutor", str, new C3022a(6));
    }

    private static LanguageServiceExecutor<ISmartReplyService> smartReply(Context context, String str) {
        return new LanguageServiceExecutor<>(context, "SmartReplyServiceExecutor", str, new C3022a(3));
    }

    private static LanguageServiceExecutor<ISummarizationService> summarization(Context context, String str) {
        return new LanguageServiceExecutor<>(context, "SummarizationService", str, new C3022a(10));
    }

    private static LanguageServiceExecutor<IToneConvertService> toneConvert(Context context, String str) {
        return new LanguageServiceExecutor<>(context, "ToneConvertServiceExecutor", str, new C3022a(8));
    }

    private static LanguageServiceExecutor<IWritingComposerService> writingComposer(Context context, String str) {
        return new LanguageServiceExecutor<>(context, "WritingComposerServiceExecutor", str, new C3022a(20));
    }
}
