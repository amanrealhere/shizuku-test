package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import bd.C1116l;
import com.google.gson.JsonElement;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.C12163m;
import p610zc.C13112p;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\u00022\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00140\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonNormalizer;", "", "Lzc/q;", "rawJson", "Ljava/time/LocalDateTime;", "nowDateTime", "normalize", "(Lzc/q;Ljava/time/LocalDateTime;)Lzc/q;", "", "", "getNormalizedData", "(Lzc/q;)Ljava/util/Map;", "", "normalizedData", "toJsonObject", "(Ljava/util/Map;)Lzc/q;", "jsonObject", "", "getPriority", "(Lzc/q;Ljava/time/LocalDateTime;)I", "", "getKeyAliases", "()Ljava/util/Map;", "keyAliases", "Companion", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface JsonNormalizer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonNormalizer$Companion;", "", "<init>", "()V", "Lxx/m;", "FALSE_VALUE_REGEX", "Lxx/m;", "getFALSE_VALUE_REGEX", "()Lxx/m;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final C12163m FALSE_VALUE_REGEX = new C12163m("(\\(?Not specified\\)?|\\(?Not Explicitly Mentioned\\)?)");

        private Companion() {
        }

        public final C12163m getFALSE_VALUE_REGEX() {
            return FALSE_VALUE_REGEX;
        }
    }

    Map<String, List<String>> getKeyAliases();

    default Map<String, String> getNormalizedData(C13113q rawJson) {
        Object objM20541a;
        AbstractC6405j.m14278f(rawJson, "rawJson");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<String>> entry : getKeyAliases().entrySet()) {
            String key = entry.getKey();
            for (String str : entry.getValue()) {
                AbstractC6405j.m14277e(str, "next(...)");
                String str2 = str;
                if (((C1116l) rawJson.f48318a.keySet()).f4962b.containsKey(str2)) {
                    JsonElement jsonElementM22587A = rawJson.m22587A(str2);
                    jsonElementM22587A.getClass();
                    if (!(jsonElementM22587A instanceof C13112p)) {
                        try {
                            objM20541a = rawJson.m22587A(str2).mo3828t();
                        } catch (Throwable th2) {
                            objM20541a = AbstractC11267qe.m20541a(th2);
                        }
                        if (Result.m14262a(objM20541a) != null) {
                            try {
                                objM20541a = rawJson.m22587A(str2).toString();
                            } catch (Throwable th3) {
                                objM20541a = AbstractC11267qe.m20541a(th3);
                            }
                        }
                        if (objM20541a instanceof C6864m) {
                            objM20541a = null;
                        }
                        linkedHashMap.put(key, objM20541a);
                        break;
                    }
                    break;
                }
            }
        }
        return linkedHashMap;
    }

    default int getPriority(C13113q jsonObject, LocalDateTime nowDateTime) {
        AbstractC6405j.m14278f(jsonObject, "jsonObject");
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        return 0;
    }

    default C13113q normalize(C13113q rawJson, LocalDateTime nowDateTime) {
        AbstractC6405j.m14278f(rawJson, "rawJson");
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        return toJsonObject(getNormalizedData(rawJson));
    }

    default C13113q toJsonObject(Map<String, String> normalizedData) {
        AbstractC6405j.m14278f(normalizedData, "normalizedData");
        C13113q c13113q = new C13113q();
        Iterator<Map.Entry<String, List<String>>> it = getKeyAliases().entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            String str = normalizedData.get(key);
            String str2 = "";
            if (str == null) {
                str = "";
            }
            if (!INSTANCE.getFALSE_VALUE_REGEX().m21642d(str)) {
                str2 = str;
            }
            c13113q.m22593y(key, str2);
        }
        return c13113q;
    }
}
