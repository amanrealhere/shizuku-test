package com.samsung.android.lvmmanager.p065ai.type;

/* JADX INFO: loaded from: classes.dex */
public class ClientInfo {
    private String clientId;
    private String clientKey;
    private String packageName;
    private String packageSigningKey;
    private String sspServer;
    private String sspToken;

    public ClientInfo(String clientId, String clientKey, String packageName, String packageSigningKey, String sspToken, String sspServer) {
        this.clientId = clientId;
        this.clientKey = clientKey;
        this.packageName = packageName;
        this.packageSigningKey = packageSigningKey;
        this.sspToken = sspToken;
        this.sspServer = sspServer;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getClientKey() {
        return this.clientKey;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPackageSigningKey() {
        return this.packageSigningKey;
    }

    public String getSspServer() {
        return this.sspServer;
    }

    public String getSspToken() {
        return this.sspToken;
    }

    public void setSspServer(String sspServer) {
        this.sspServer = sspServer;
    }

    public void setSspToken(String sspToken) {
        this.sspToken = sspToken;
    }
}
