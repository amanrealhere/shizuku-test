package com.samsung.android.sdk.scs.base.utils;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class BaseConstants {
    public static final long SERVICE_CONNECT_WAIT_TIME = TimeUnit.SECONDS.toMillis(5);

    public interface PACKAGE_INFO {
        public static final String PACKAGE_AICORE_SERVICES = "com.samsung.android.aicore";
        public static final String PACKAGE_CORE_SERVICES = "com.samsung.android.scs";
        public static final String PACKAGE_NATURALLANGUAGE_SERVICE = "com.samsung.android.scs.ai.text";
        public static final String PACKAGE_SIVS_SERVICES = "com.samsung.android.intellivoiceservice";
        public static final String PACKAGE_SUGGESTION_SERVICE = "com.samsung.android.scs.ai.suggestion";
        public static final String PACKAGE_TEXT_SERVICE = "com.samsung.android.scs.ai.text";
        public static final String PACKAGE_TRANSLATION = "com.samsung.android.intellivoiceservice.aitranslator";
        public static final String PACKAGE_VISION_SERVICE = "com.samsung.android.scs.ai.image";
        public static final String PACKAGE_VISUAL_CLOUD_CORE_SERVICES = "com.samsung.android.visual.cloudcore";
    }

    public interface SERVICE_ACTION {
        public static final String ACTION_CLASSIFICATION_SERVICE = "android.intellivoiceservice.ClassificationService";
        public static final String ACTION_CONFIGURATION_SERVICE = "android.intellivoiceservice.ConfigurationService";
        public static final String ACTION_CONTENT_AUTHENTICATION_SERVICE = "visual.intent.action.BIND_C2PA_SERVICE";
        public static final String ACTION_CORRECTION_SERVICE = "android.intellivoiceservice.CorrectionService";
        public static final String ACTION_CORRECTION_SERVICE_FOR_EXTERNAL = "android.intellivoiceservice.CorrectionServiceForExternal";
        public static final String ACTION_DOWNLOAD_SERVICE = "visual.intent.action.BIND_DOWNLOAD_SERVICE";
        public static final String ACTION_EMOJI_AUGMENTATION_SERVICE = "android.intellivoiceservice.EmojiAugmentationService";
        public static final String ACTION_EXTRACTION_SERVICE = "android.intellivoiceservice.ExtractionService";
        public static final String ACTION_FORMAT_CONVERSION_SERVICE = "android.intellivoiceservice.FormatConversionService";
        public static final String ACTION_GENERIC_SERVICE = "android.intellivoiceservice.GenericService";
        public static final String ACTION_IMAGE_EDITOR_SERVICE = "visual.intent.action.BIND_IMAGE_EDITOR_SERVICE";
        public static final String ACTION_LANGUAGE_ON_DEVICE_SERVICE = "android.intellivoiceservice.OnDeviceService";
        public static final String ACTION_LANGUAGE_SUGGESTION_SERVICE = "android.intellivoiceservice.SuggestionService";
        public static final String ACTION_LANGUAGE_SUGGESTION_SERVICE_FOR_EXTERNAL = "android.intellivoiceservice.SuggestionServiceForExternal";
        public static final String ACTION_LANGUAGE_TRANSLATION_SERVICE = "android.intellivoiceservice.TranslationService";
        public static final String ACTION_LLM_CLIENT_SERVICE = "android.intellivoiceservice.LlmClientService";
        public static final String ACTION_LLM_CLIENT_SERVICE_FOR_EXTERNAL = "android.intellivoiceservice.LlmClientServiceForExternal";
        public static final String ACTION_NOTES_ORGANIZATION_SERVICE = "android.intellivoiceservice.NotesOrganizationService";
        public static final String ACTION_ON_DEVICE_SERVICE = "visual.intent.action.BIND_ON_DEVICE_SERVICE";
        public static final String ACTION_PORTRAIT_SERVICE = "visual.intent.action.BIND_PORTRAIT_SERVICE";
        public static final String ACTION_PREREQUISITE_SERVICE = "visual.intent.action.BIND_PREREQUISITE_SERVICE";
        public static final String ACTION_SMART_CAPTURE_SERVICE = "android.intellivoiceservice.SmartCaptureService";
        public static final String ACTION_SMART_COVER_SERVICE = "android.intellivoiceservice.SmartCoverService";
        public static final String ACTION_SMART_REPLY_SERVICE = "android.intellivoiceservice.SmartReplyService";
        public static final String ACTION_SMART_REPLY_SERVICE_FOR_EXTERNAL = "android.intellivoiceservice.SmartReplyServiceForExternal";
        public static final String ACTION_SPAC_CLIENT_SERVICE = "android.intellivoiceservice.SpacClientService";
        public static final String ACTION_SUGGESTION_SERVICE = "scs.ai.intent.action.BIND_SUGGESTION_SERVICE";
        public static final String ACTION_SUMMARIZATION_SERVICE = "android.intellivoiceservice.SummarizationService";
        public static final String ACTION_SUMMARIZATION_SERVICE_FOR_EXTERNAL = "android.intellivoiceservice.SummarizationServiceForExternal";
        public static final String ACTION_TEXT_SERVICE = "scs.ai.intent.action.BIND_TEXT_SERVICE";
        public static final String ACTION_TEXT_TO_SPEECH_SERVICE = "intellivoiceservice.intent.action.BIND_TEXT_TO_SPEECH";
        public static final String ACTION_TEXT_TO_SPEECH_SERVICE_FOR_EXTERNAL = "intellivoiceservice.intent.action.BIND_TEXT_TO_SPEECH_FOR_EXTERNAL";
        public static final String ACTION_TONE_CONVERT_SERVICE = "android.intellivoiceservice.ToneConvertService";
        public static final String ACTION_TONE_CONVERT_SERVICE_FOR_EXTERNAL = "android.intellivoiceservice.ToneConvertServiceForExternal";
        public static final String ACTION_TRANSLATION_SERVICE = "intellivoiceservice.intent.action.BIND_TRANSLATION";
        public static final String ACTION_TRANSLATION_SERVICE_FOR_EXTERNAL = "intellivoiceservice.intent.action.BIND_TRANSLATION_FOR_EXTERNAL";
        public static final String ACTION_USAGE_SERVICE = "android.intellivoiceservice.UsageService";
        public static final String ACTION_VISION_SERVICE = "scs.ai.intent.action.BIND_IMAGE_SERVICE";
        public static final String ACTION_WALLPAPER_SERVICE = "visual.intent.action.BIND_WALLPAPER_SERVICE";
        public static final String ACTION_WRITING_COMPOSER_SERVICE = "android.intellivoiceservice.WritingComposerService";
        public static final String ACTION_WRITING_COMPOSER_SERVICE_FOR_EXTERNAL = "android.intellivoiceservice.WritingComposerServiceForExternal";
    }
}
