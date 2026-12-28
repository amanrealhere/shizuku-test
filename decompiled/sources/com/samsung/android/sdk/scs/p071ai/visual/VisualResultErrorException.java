package com.samsung.android.sdk.scs.p071ai.visual;

import com.samsung.android.sdk.scs.base.ResultException;

/* JADX INFO: loaded from: classes2.dex */
public class VisualResultErrorException extends ResultException {
    private final VisualErrorCode mErrorCode;

    public VisualResultErrorException(int i11, String str) {
        super(i11, str);
        this.mErrorCode = VisualErrorCode.toErrorCode(i11);
    }

    public VisualErrorCode getErrorCode() {
        return this.mErrorCode;
    }

    public int getServerErrorCode() {
        return getResultCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ", errorCode=" + this.mErrorCode + ", serverErrorCode=" + getServerErrorCode();
    }
}
