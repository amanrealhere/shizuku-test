package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.scs.p069ai.sdkcommon.ResultCode;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;

/* JADX INFO: loaded from: classes2.dex */
public class ErrorClassifier {

    public enum ErrorCode {
        DEVICE_ERROR(100),
        DEVICE_NETWORK_ERROR(101),
        DEVICE_INIT_ERROR(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR),
        DEVICE_WATCH_CONNECTION_ERROR(180),
        DEVICE_WATCH_DATA_LAYER_ERROR(LlmServiceConst.Error.Code.DEVICE_WATCH_DATA_LAYER_ERROR),
        DEVICE_WATCH_ON_DEVICE_PACKAGE_ERROR(LlmServiceConst.Error.Code.DEVICE_WATCH_ON_DEVICE_PACKAGE_ERROR),
        DEVICE_WATCH_INTERNAL_ERROR(LlmServiceConst.Error.Code.DEVICE_WATCH_INTERNAL_ERROR),
        DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR(LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR),
        DEVICE_UNKNOWN_ERROR(199),
        DEVICE_EXCEED_RATE_LIMIT(LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT),
        CLIENT_ERROR(200),
        CLIENT_ERROR_INVALID_REQUEST_TYPE(201),
        CLIENT_ERROR_MANDATORY_FIELD_MISSING(MOCRLang.ARMENIAN),
        CLIENT_ERROR_INPUT_TOO_LONG(211),
        CLIENT_ERROR_UNSUPPORTED_DEVICE(MOCRLang.LAO),
        CLIENT_ERROR_BUSY(221),
        CLIENT_ERROR_CANCEL(222),
        CLIENT_ERROR_UNSUPPORTED_LANGUAGE(230),
        CLIENT_ERROR_KERNEL_UPDATE_REQUIRED(240),
        CLIENT_ERROR_MODEL_UPDATE_REQUIRED(241),
        AUTH_ERROR(300),
        AUTH_SA_ERROR(ResultCode.RESULT_TERMS_NOT_ACCEPTED),
        SAFETY_FILTER_ERROR(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular),
        SAFETY_FILTER_UNSUPPORTED_LANGUAGE_ERROR(401),
        SAFETY_FILTER_RECITATION_ERROR(402),
        SAFETY_FILTER_TOXIC_ERROR(403),
        SERVER_ERROR(500),
        SERVER_QUOTA_ERROR(501),
        SERVER_INTERNAL_ERROR(502),
        SERVER_UNVAILABLE(503);

        private final int mError;

        ErrorCode(int i11) {
            this.mError = i11;
        }
    }

    public static ErrorCode getErrorCode(int i11) {
        int i12 = i11 / 1000;
        if (i11 >= 1 && i11 <= 16) {
            return ErrorCode.DEVICE_NETWORK_ERROR;
        }
        if (i11 == 102) {
            return ErrorCode.DEVICE_INIT_ERROR;
        }
        if (i11 == 180) {
            return ErrorCode.DEVICE_WATCH_CONNECTION_ERROR;
        }
        if (i11 == 181) {
            return ErrorCode.DEVICE_WATCH_DATA_LAYER_ERROR;
        }
        if (i11 == 182) {
            return ErrorCode.DEVICE_WATCH_ON_DEVICE_PACKAGE_ERROR;
        }
        if (i11 == 183) {
            return ErrorCode.DEVICE_WATCH_INTERNAL_ERROR;
        }
        if (i11 == 184) {
            return ErrorCode.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR;
        }
        if (i11 == 250) {
            return ErrorCode.DEVICE_EXCEED_RATE_LIMIT;
        }
        if (i12 == 1) {
            if (i11 == 1010) {
                return ErrorCode.CLIENT_ERROR_INVALID_REQUEST_TYPE;
            }
            if (i11 == 1024) {
                return ErrorCode.CLIENT_ERROR_MANDATORY_FIELD_MISSING;
            }
            if (i11 == 1026) {
                return ErrorCode.CLIENT_ERROR_INPUT_TOO_LONG;
            }
            if (i11 == 1900) {
                return ErrorCode.CLIENT_ERROR_UNSUPPORTED_LANGUAGE;
            }
            if (i11 == 1107) {
                return ErrorCode.CLIENT_ERROR_KERNEL_UPDATE_REQUIRED;
            }
            if (i11 == 1108) {
                return ErrorCode.CLIENT_ERROR_MODEL_UPDATE_REQUIRED;
            }
            switch (i11) {
                case 1097:
                    return ErrorCode.CLIENT_ERROR_UNSUPPORTED_DEVICE;
                case 1098:
                    return ErrorCode.CLIENT_ERROR_BUSY;
                case 1099:
                    return ErrorCode.CLIENT_ERROR_CANCEL;
                default:
                    return ErrorCode.CLIENT_ERROR;
            }
        }
        if (i12 == 2) {
            return (i11 == 2200 || i11 == 2201) ? ErrorCode.AUTH_SA_ERROR : ErrorCode.AUTH_ERROR;
        }
        if (i12 == 4) {
            return ErrorCode.SERVER_QUOTA_ERROR;
        }
        if (i12 != 5) {
            if (i12 != 8 && i12 != 9) {
                return ErrorCode.DEVICE_UNKNOWN_ERROR;
            }
            if (i11 != 9000) {
                return i11 != 9001 ? ErrorCode.SERVER_ERROR : ErrorCode.SERVER_UNVAILABLE;
            }
            return ErrorCode.SERVER_INTERNAL_ERROR;
        }
        if (i11 != 5120) {
            if (i11 != 5152) {
                if (i11 == 5210) {
                    return ErrorCode.SAFETY_FILTER_RECITATION_ERROR;
                }
                if (i11 != 5220) {
                    if (i11 != 5252) {
                        return ErrorCode.SAFETY_FILTER_ERROR;
                    }
                }
            }
            return ErrorCode.SAFETY_FILTER_TOXIC_ERROR;
        }
        return ErrorCode.SAFETY_FILTER_UNSUPPORTED_LANGUAGE_ERROR;
    }
}
