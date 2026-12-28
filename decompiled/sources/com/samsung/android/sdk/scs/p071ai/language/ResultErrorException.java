package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.ResultException;

/* JADX INFO: loaded from: classes2.dex */
public class ResultErrorException extends ResultException {
    public final int mErrorCode;

    public ResultErrorException(int i11) {
        super(i11);
        this.mErrorCode = ErrorClassifier.ErrorCode.DEVICE_UNKNOWN_ERROR.ordinal();
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public ErrorClassifier.ErrorCode getErrorCodeClassified() {
        return ErrorClassifier.getErrorCode(this.mErrorCode);
    }

    public ResultErrorException(int i11, String str) {
        super(i11, str);
        this.mErrorCode = ErrorClassifier.ErrorCode.DEVICE_UNKNOWN_ERROR.ordinal();
    }

    public ResultErrorException(int i11, int i12, String str) {
        super(i12, str);
        this.mErrorCode = i12;
    }
}
