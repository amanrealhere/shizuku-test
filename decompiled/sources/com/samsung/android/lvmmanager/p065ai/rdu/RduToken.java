package com.samsung.android.lvmmanager.p065ai.rdu;

/* JADX INFO: loaded from: classes.dex */
public class RduToken {
    public String accessToken;
    public String serverUrl;
    public String sspAppId;
    public long validTime;

    public RduToken(String sspAppId, String accessToken, String serverUrl, long validTime) {
        this.sspAppId = sspAppId;
        this.accessToken = accessToken;
        this.serverUrl = serverUrl;
        this.validTime = validTime;
    }
}
