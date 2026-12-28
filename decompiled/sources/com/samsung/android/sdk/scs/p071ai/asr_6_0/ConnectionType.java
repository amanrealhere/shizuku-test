package com.samsung.android.sdk.scs.p071ai.asr_6_0;

/* JADX INFO: loaded from: classes2.dex */
public enum ConnectionType {
    LOCAL(1),
    NETWORK(2);

    private final int type;

    ConnectionType(int i11) {
        this.type = i11;
    }

    public int getTypeInt() {
        return this.type;
    }
}
