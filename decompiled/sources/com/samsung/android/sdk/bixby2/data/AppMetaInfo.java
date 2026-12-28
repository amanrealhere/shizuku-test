package com.samsung.android.sdk.bixby2.data;

/* JADX INFO: loaded from: classes2.dex */
public class AppMetaInfo {
    int appVersionCode;
    String capsuleId;

    public AppMetaInfo(String str, int i11) {
        this.capsuleId = str;
        this.appVersionCode = i11;
    }

    public int getAppVersionCode() {
        return this.appVersionCode;
    }

    public String getCapsuleId() {
        return this.capsuleId;
    }

    public void setAppVersionCode(int i11) {
        this.appVersionCode = i11;
    }

    public void setCapsuleId(String str) {
        this.capsuleId = str;
    }
}
