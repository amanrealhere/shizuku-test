package com.samsung.android.app.sdk.deepsky.textextraction.onboarding;

import android.net.Uri;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/ConsentDocumentUrls;", "", "<init>", "()V", "", "clientId", "type", "language", "fragment", "createUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "byKey", "(Ljava/lang/String;)Ljava/util/Map;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ConsentDocumentUrls {
    public static final ConsentDocumentUrls INSTANCE = new ConsentDocumentUrls();

    private ConsentDocumentUrls() {
    }

    private final String createUrl(String clientId, String type, String language, String fragment) {
        String string = Uri.parse("https://policies.samsung.cn/terms").buildUpon().appendQueryParameter("appKey", clientId).appendQueryParameter("type", type).appendQueryParameter("applicationRegion", "CHN").appendQueryParameter("language", language).appendQueryParameter("region", "CHN").fragment(fragment).build().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String createUrl$default(ConsentDocumentUrls consentDocumentUrls, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        return consentDocumentUrls.createUrl(str, str2, str3, str4);
    }

    public final Map<String, String> byKey(String clientId) {
        AbstractC6405j.m14278f(clientId, "clientId");
        String languageTag = Locale.getDefault().toLanguageTag();
        AbstractC6405j.m14277e(languageTag, "toLanguageTag(...)");
        String strM21667V = AbstractC12165o.m21667V(languageTag, '-');
        return AbstractC7313b0.m15640g(new Pair("TERMS", createUrl$default(this, clientId, "TC", strM21667V, null, 8, null)), new Pair("PRIVACY", createUrl$default(this, clientId, "PN", strM21667V, null, 8, null)), new Pair("CHILDREN", createUrl(clientId, "PN", strM21667V, "pp_05")));
    }
}
