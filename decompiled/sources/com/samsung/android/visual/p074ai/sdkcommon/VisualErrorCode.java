package com.samsung.android.visual.p074ai.sdkcommon;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.scs.p069ai.sdkcommon.asr.C2843a;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.TextToSpeechConst;
import com.samsung.android.visual.p074ai.sdkcommon.cloudcore.IDownloadService;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum VisualErrorCode {
    MODEL_NOT_FOUND(-2),
    NOT_SPECIFIED(2),
    RESOURCE_BUSY(16),
    REQUEST_CANCELED(17),
    TIME_OUT(101),
    NETWORK_ERROR(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR),
    INPUT_DATA_ERROR(Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER),
    EXCEED_RATE_LIMIT(LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT),
    MISSING_MANDATORY_FIELD(300),
    SERVICE_EXCEPTION(500),
    CLIENT_ERROR(1000),
    AUTH_ERROR(StatusCodes.ERROR),
    AUTH_SA_ERROR(2200),
    SERVER_QUOTA_ERROR(TextToSpeechConst.MAX_SPEECH_INPUT),
    SAFETY_FILTER_ERROR(5000),
    SERVER_ERROR(IDownloadService.RESULT_ADJUST_THREASHOLD);

    private final int code;

    VisualErrorCode(int i11) {
        this.code = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$toCoreErrorCode$0(int i11, VisualErrorCode visualErrorCode) {
        return visualErrorCode.code == i11;
    }

    public static VisualErrorCode toCoreErrorCode(int i11) {
        return (VisualErrorCode) Arrays.stream(values()).filter(new C2843a(i11, 2)).findFirst().orElse(SERVER_ERROR);
    }

    public static VisualErrorCode toErrorCode(int i11) {
        int i12 = i11 / 1000;
        if (i12 == 0) {
            return toCoreErrorCode(i11);
        }
        if (i12 == 1) {
            return CLIENT_ERROR;
        }
        if (i12 == 2) {
            return (i11 == 2200 || i11 == 2201) ? AUTH_SA_ERROR : AUTH_ERROR;
        }
        if (i12 == 4) {
            return SERVER_QUOTA_ERROR;
        }
        if (i12 != 5) {
            return (i12 == 8 || i12 == 9) ? SERVER_ERROR : SERVER_ERROR;
        }
        return SAFETY_FILTER_ERROR;
    }

    public int getCode() {
        return this.code;
    }
}
