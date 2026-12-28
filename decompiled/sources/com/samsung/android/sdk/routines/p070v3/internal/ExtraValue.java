package com.samsung.android.sdk.routines.p070v3.internal;

import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;

/* JADX INFO: loaded from: classes2.dex */
public enum ExtraValue {
    UNKNOWN(ModelDownloader.MODEL_FEATURE_UNKNOWN),
    CALL_TYPE_CONDITION("condition"),
    CALL_TYPE_ACTION(CommandContract.KEY_ACTION);


    /* JADX INFO: renamed from: a */
    public final String f18063a;

    ExtraValue(String str) {
        this.f18063a = str;
    }

    public String getValue() {
        return this.f18063a;
    }
}
