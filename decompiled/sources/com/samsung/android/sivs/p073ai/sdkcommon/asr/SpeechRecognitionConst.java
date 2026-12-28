package com.samsung.android.sivs.p073ai.sdkcommon.asr;

/* JADX INFO: loaded from: classes2.dex */
public class SpeechRecognitionConst {
    public static final String SERVICE_BIND_ACTION = "android.intellivoiceservice.speech.RecognitionService";
    public static final String SERVICE_SYSTEM_BIND_ACTION = "android.intellivoiceservice.speech.RecognitionSystemService";
    public static final String SYSTEM_PERMISSION_BIND_SERVICE = "com.samsung.android.intellivoiceservice.ai.asr.permission.SYSTEM_BIND_SPEECH_RECOGNITION_SERVICE";
    public static final String SYSTEM_PERMISSION_QUERY_CP = "com.samsung.android.intellivoiceservice.ai.asr.permission.SYSTEM_SPEECH_RECOGNITION_SERVICE_CONFIG_PROVIDER";
    public static final String SYSTEM_URI_STRING = "com.samsung.android.intellivoiceservice.ai.speech2";
    public static final String URI_STRING = "com.samsung.android.intellivoiceservice.ai.speech";
    public static final long VOICE_FILTER_ID_CONFIGURE_BY_SIVS = 0;
    public static final long VOICE_FILTER_ID_NOT_CONFIGURED = -1;
    public static final Integer VERSION = 9;
    public static final Integer SINCE_SPEECH_RECOGNITION = 1;
    public static final Integer SINCE_SPEAKER_DIARISATION = 5;
    public static final Integer SINCE_SPEECH_LOCALE_RECOGNITION = 7;
    public static final Integer SINCE_AUDIO_TO_TRANSLATION = 7;
    public static final Integer SINCE_FEATURE_FAST_SOUND_RECOGNITION = 7;
    public static final Integer SINCE_STREAMING_LANGUAGE_IDENTIFICATION = 9;
    public static final Integer SINCE_OVERLAP_SPEAKER_DIARISATION = 10;

    public static class Key {
        public static final String ALTERNATIVE_LOCALE = "preferredLocale";
        public static final String APP_SERVER_TYPE = "app_server_type";
        public static final String AUDIO_DURATION_MILLIS = "audio_duration_millis";
        public static final String BTC_LOCALE_INFO_LIST = "btc_locale_info_list";
        public static final String CALLER_PACKAGE = "caller_package";
        public static final String CONNECTION_TYPE = "connection_type";
        public static final String DELIVER_METADATA_ON_ARRIVAL = "deliver_metadata_on_arrival";
        public static final String DICTATION_TYPE = "dict_type";
        public static final String DISABLED_CONTINUOUS_LID = "disabled_continuos_lid";
        public static final String ENABLED_AUDIO_COMPRESSION = "enabled_audio_compression";
        public static final String ENABLED_DETAILED_SEGMENT = "enable_detailed_segment";
        public static final String ENABLED_MULTILINGUAL = "enabled_multilingual";
        public static final String ENABLED_OVERLAPPED_SPEAKER_DIARISATION = "overlapped_sd";
        public static final String ENABLED_PARTIAL = "enabled_partial";
        public static final String ENABLED_SPEAKER_DIARISATION = "enable_speaker_diarisation";
        public static final String ENABLE_CENSOR = "enabled_censor";
        public static final String ENABLE_PROGRESS = "enabled_progress";
        public static final String ERROR_CODE = "error_code";
        public static final String ERROR_MESSAGE = "error_message";
        public static final String EXTRA_RESULT = "extra";
        public static final String GET_AUDIO_TO_TRANSLATION_LOCALE_INFO_LIST = "audio_to_translation_locale_info_list";
        public static final String IGNORE_NON_DETECTED_LOCALE_RESULT = "ignore_non_detected_locale_result";
        public static final String INFO_API_LEVEL = "api_version";
        public static final String INFO_CALLER_PACKAGE = "caller_package";
        public static final String INFO_CREATE_CALL_TIMESTAMP = "create_timestamp";
        public static final String INFO_CREATE_CALL_TIMESTRING = "create_time";
        public static final String INFO_SDK_TYPE = "sdk_build_type";
        public static final String INFO_SDK_VERSION = "sdk_version";
        public static final String IS_AVAILABLE = "is_available";
        public static final String IS_BILINGUAL_ASR_SUPPORTED = "is_bilingual_asr_supported";
        public static final String IS_EXT_MODE_CALL_SUPPORTED = "is_ext_mode_call_supported";
        public static final String IS_FINAL = "is_final";
        public static final String IS_LID_VALID_PAIR = "is_lid_valid_pair";
        public static final String IS_LID_VALID_PAIR_SUPPORTED = "is_lid_valid_pair_supported";
        public static final String LANGPACK_CONFIG_JSON = "langpack_config_json";
        public static final String LARGE_RESULT_PFD = "large_result_pfd";
        public static final String LOCALE = "locale";
        public static final String LOCALES_TO_CHECK_LID = "locales_to_check_lid";
        public static final String LOCALE_INFO_LIST = "locale_info_list";
        public static final String LOCALE_LIST = "locale_list";
        public static final String METADATA_LID_DETECTED_LOCALE = "lid_detected_locale";
        public static final String METADATA_LID_PREFERRED_LOCALE = "lid_preferred_locale";
        public static final String METADATA_LID_SCORE = "lid_detected_locale_score";
        public static final String METADATA_RESULT_TYPE = "result_metadata_type";
        public static final String META_SUPPORTED_LOCAL_LOCALES = "local_supported_locales";
        public static final String META_SUPPORTED_NETWORK_LOCALES = "network_supported_locales";
        public static final String PRIMARY_LOCALE = "primaryLocale";
        public static final String RESULT = "result";
        public static final String RESULT_DIALOG_INFO = "dialog_info";
        public static final String RESULT_EXT_HYPOTHESIS = "result_ext_hypothesis";
        public static final String RESULT_IMMUTABLE_SENTENCE = "result_immutable_sentence";
        public static final String RESULT_MUTABLE_SENTENCE = "result_mutable_sentence";
        public static final String RESULT_NL_TEXT = "nl_text";
        public static final String RESULT_NL_TIMING_INFO = "nl_timing_info";
        public static final String RESULT_RAW_TEXT = "result_rawtext";
        public static final String RESULT_SERVER_LISTS = "result_server_list";
        public static final String RESULT_TIMING_INFO = "timing_info";
        public static final String RET_LOCALE_CHANGED = "ext_locale_changed";
        public static final String RET_PROGRESS = "ext_progress";
        public static final String RET_PROGRESS_EXTRA = "ext_progress_extra";
        public static final String SD_NOTIFY_INTERVAL_TIME = "sd_notify_interval_time";
        public static final String SD_RECORDING_TYPE = "sd_recording_type";
        public static final String SERVER_ASR_TOS_URL = "server_asr_tos_url";
        public static final String SERVER_INFO = "server_info";
        public static final String SERVER_TYPE = "server_type";
        public static final String SOURCE_SAMPLE_RATE = "source_sample_rate";
        public static final String TARGET_LANGPACK_RESOURCE_PACKAGE = "resource_package_name";
        public static final String TARGET_LOCALE = "target_locale";
        public static final String VOICE_FILTER_ID = "voice_filter_id";
    }

    public static class Method {
        public static final String CHECK_AVAILABILITY = "check_availability";
        public static final String CHECK_BILINGUAL_ASR_SUPPORT = "check_bilingual_asr_support";
        public static final String CHECK_EXT_MODE_CALL_SUPPORT = "check_ext_mode_call_support";
        public static final String CHECK_LID_VALID_PAIR = "check_lid_valid_pair";
        public static final String CHECK_LID_VALID_PAIR_SUPPORT = "check_lid_valid_pair_support";
        public static final String CHECK_SPEAKER_DIARIZATION_LANGUAGE_SUPPORT = "check_speaker_diarization_language_support";
        public static final String GET_AVAILABLE_AUDIO_TO_TRANSLATION_LOCALE_LIST = "get_available_audio_to_translation_locale_list";
        public static final String GET_BTC_LOCALE_LIST = "get_btc_locale_list";
        public static final String GET_LANGPACK_CONFIG = "get_langpack_config";
        public static final String GET_LOCALE_LIST = "get_locale_list";
        public static final String GET_SERVER_ASR_TOS_URL = "get_server_asr_tos_url";
        public static final String GET_SERVER_LISTS = "get_server_list";
        public static final String GET_TARGET_LOCAL_RESOURCE_PACKAGE_NAME = "get_target_local_package_name";
    }

    public @interface ServerType {
        public static final int DEV_ENG = 3;
        public static final int DEV_INT = 2;
        public static final int PROD = 0;
        public static final int STG = 1;
    }

    public static class Value {
        public static final String METADATA_TYPE_LID = "lid";
    }
}
