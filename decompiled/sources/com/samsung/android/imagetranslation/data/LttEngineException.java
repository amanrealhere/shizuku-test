package com.samsung.android.imagetranslation.data;

/* JADX INFO: loaded from: classes.dex */
public class LttEngineException extends Exception {
    private int errorCode;

    public LttEngineException(int i11, String str) {
        super(str);
        this.errorCode = i11;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
