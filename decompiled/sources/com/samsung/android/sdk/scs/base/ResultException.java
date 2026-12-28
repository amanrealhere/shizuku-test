package com.samsung.android.sdk.scs.base;

/* JADX INFO: loaded from: classes2.dex */
public class ResultException extends RuntimeException {
    public final int mResultCode;

    public ResultException(int i11) {
        this.mResultCode = i11;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public ResultException(int i11, String str) {
        super(str);
        this.mResultCode = i11;
    }
}
