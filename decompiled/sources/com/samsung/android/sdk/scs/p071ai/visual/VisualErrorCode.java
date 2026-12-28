package com.samsung.android.sdk.scs.p071ai.visual;

import com.samsung.android.scs.p069ai.sdkcommon.asr.C2843a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum VisualErrorCode {
    MODEL_NOT_FOUND(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.MODEL_NOT_FOUND.getCode()),
    NOT_SPECIFIED(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.NOT_SPECIFIED.getCode()),
    RESOURCE_BUSY(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.RESOURCE_BUSY.getCode()),
    REQUEST_CANCELED(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.REQUEST_CANCELED.getCode()),
    TIME_OUT(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.TIME_OUT.getCode()),
    NETWORK_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.NETWORK_ERROR.getCode()),
    INPUT_DATA_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.INPUT_DATA_ERROR.getCode()),
    MISSING_MANDATORY_FIELD(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.MISSING_MANDATORY_FIELD.getCode()),
    EXCEED_RATE_LIMIT(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.EXCEED_RATE_LIMIT.getCode()),
    SERVICE_EXCEPTION(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.SERVICE_EXCEPTION.getCode()),
    CLIENT_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.CLIENT_ERROR.getCode()),
    AUTH_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.AUTH_ERROR.getCode()),
    AUTH_SA_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.AUTH_SA_ERROR.getCode()),
    SERVER_QUOTA_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.SERVER_QUOTA_ERROR.getCode()),
    SAFETY_FILTER_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.SAFETY_FILTER_ERROR.getCode()),
    SERVER_ERROR(com.samsung.android.visual.p074ai.sdkcommon.VisualErrorCode.SERVER_ERROR.getCode());

    private final int code;

    VisualErrorCode(int i11) {
        this.code = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$toCoreErrorCode$0(int i11, VisualErrorCode visualErrorCode) {
        return visualErrorCode.code == i11;
    }

    public static VisualErrorCode toCoreErrorCode(int i11) {
        return (VisualErrorCode) Arrays.stream(values()).filter(new C2843a(i11, 1)).findFirst().orElse(SERVER_ERROR);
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
