package com.samsung.android.sdk.scs.p071ai.asr;

/* JADX INFO: loaded from: classes2.dex */
public enum SDRecordingType {
    TYPE_NORMAL(0),
    TYPE_CALL(1);

    private final int type;

    SDRecordingType(int i11) {
        this.type = i11;
    }

    public int getTypeInt() {
        return this.type;
    }
}
