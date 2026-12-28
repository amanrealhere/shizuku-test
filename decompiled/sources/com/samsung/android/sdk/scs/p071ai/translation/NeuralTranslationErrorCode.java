package com.samsung.android.sdk.scs.p071ai.translation;

import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.sesl.token.SeslTokenTypography;

/* JADX INFO: loaded from: classes2.dex */
public enum NeuralTranslationErrorCode {
    UNKNOWN(-1),
    NOT_AVAILABLE_DIRECTION_ERROR(100),
    NONE(200),
    INTERRUPTED(300),
    COMPUTATION_ERROR(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular),
    RESOURCE_ACCESS_ERROR(500),
    ILLEGAL_RESOURCE_ERROR(501),
    UNAUTHORIZED_RESOURCE_ERROR(502),
    SPEECH_LLM_ERROR_NONE(1000),
    SPEECH_LLM_ERROR_INVALID_PARAMETER(1001),
    SPEECH_LLM_ERROR_FILE_NOT_FOUND(ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB),
    SPEECH_LLM_ERROR_CONFIG_ERROR(1003),
    SPEECH_LLM_ERROR_INVALID_STATE(1004),
    SPEECH_LLM_ERROR_INVALID_TYPE(1005),
    SPEECH_LLM_ERROR_INVALID_FILE(1006),
    SPEECH_LLM_ERROR_UNSUPPORTED(1007),
    SPEECH_LLM_ERROR_OVERFLOW(1008),
    SPEECH_LLM_ERROR_NOT_INITIALIZED(1009),
    SPEECH_LLM_ERROR_ALLOCATE_FAIL(1010),
    SPEECH_LLM_ERROR_INPUT_SOURCE(1011),
    SPEECH_LLM_ERROR_INSUFFICIENT_PERMISSIONS(1012),
    SPEECH_LLM_ERROR_RESULT_STREAM(1013),
    SPEECH_LLM_ERROR_TIMEOUT(1014),
    HIGH_TEMPERATURE_ERROR(1015),
    ABNORMAL_GENERATION_ERROR(1016),
    SAFETY_FILTER_ERROR(5000),
    SAFETY_FILTER_NETWORK_ERROR(5001),
    SAFETY_FILTER_SA_TOKEN_ERROR(5002);

    private final int codeValue;

    NeuralTranslationErrorCode(int i11) {
        this.codeValue = i11;
    }

    public static NeuralTranslationErrorCode from(int i11) {
        for (NeuralTranslationErrorCode neuralTranslationErrorCode : values()) {
            if (neuralTranslationErrorCode.code() == i11) {
                return neuralTranslationErrorCode;
            }
        }
        return UNKNOWN;
    }

    public int code() {
        return this.codeValue;
    }
}
