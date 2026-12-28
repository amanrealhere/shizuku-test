package com.samsung.android.app.sdk.deepsky.textextraction.translate;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationTokenInfo;", "", "", "apiKey", "signingKey", "appId", "accessToken", "serverUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getApiKey", "getSigningKey", "getAppId", "getAccessToken", "getServerUrl", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC6854c
public final /* data */ class TranslationTokenInfo {
    private final String accessToken;
    private final String apiKey;
    private final String appId;
    private final String serverUrl;
    private final String signingKey;

    public TranslationTokenInfo(String apiKey, String signingKey, String appId, String accessToken, String serverUrl) {
        AbstractC6405j.m14278f(apiKey, "apiKey");
        AbstractC6405j.m14278f(signingKey, "signingKey");
        AbstractC6405j.m14278f(appId, "appId");
        AbstractC6405j.m14278f(accessToken, "accessToken");
        AbstractC6405j.m14278f(serverUrl, "serverUrl");
        this.apiKey = apiKey;
        this.signingKey = signingKey;
        this.appId = appId;
        this.accessToken = accessToken;
        this.serverUrl = serverUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationTokenInfo)) {
            return false;
        }
        TranslationTokenInfo translationTokenInfo = (TranslationTokenInfo) other;
        return AbstractC6405j.m14274b(this.apiKey, translationTokenInfo.apiKey) && AbstractC6405j.m14274b(this.signingKey, translationTokenInfo.signingKey) && AbstractC6405j.m14274b(this.appId, translationTokenInfo.appId) && AbstractC6405j.m14274b(this.accessToken, translationTokenInfo.accessToken) && AbstractC6405j.m14274b(this.serverUrl, translationTokenInfo.serverUrl);
    }

    public int hashCode() {
        return this.serverUrl.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.apiKey.hashCode() * 31, 31, this.signingKey), 31, this.appId), 31, this.accessToken);
    }

    public String toString() {
        String str = this.apiKey;
        String str2 = this.signingKey;
        String str3 = this.appId;
        String str4 = this.accessToken;
        String str5 = this.serverUrl;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("TranslationTokenInfo(apiKey=", str, ", signingKey=", str2, ", appId=");
        AbstractC0073a.m146B(sbM17555p, str3, ", accessToken=", str4, ", serverUrl=");
        return AbstractC0073a.m167s(sbM17555p, str5, ")");
    }
}
