package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/TranslateRecentlyUsedLanguageManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateRecentlyUsedLanguageManager {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f10856a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f10857b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f10858c;

    /* JADX INFO: renamed from: d */
    public final SharedPreferences f10859d;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/TranslateRecentlyUsedLanguageManager$Companion;", "", "<init>", "()V", "RECENTLY_USED_LANGUAGE_SEPARATOR", "", "RECENTLY_USED_LANGUAGE_PREFERENCE", "RECENTLY_USED_SOURCE_LANGUAGES", "RECENTLY_USED_TARGET_LANGUAGES", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public TranslateRecentlyUsedLanguageManager(Context context) {
        Logger.f13199a.getClass();
        LoggerBase loggerBaseM6513b = Logger.Companion.m6513b("TranslateRecentlyUsedLanguage");
        this.f10856a = loggerBaseM6513b;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.samsung.android.app.smartcapture.aiassist.RECENTLY_USED_LANGUAGES", 0);
        AbstractC6405j.m14277e(sharedPreferences, "getSharedPreferences(...)");
        this.f10859d = sharedPreferences;
        String string = sharedPreferences.getString("RECENTLY_USED_SOURCE_LANGUAGES", "");
        string = string == null ? "" : string;
        String string2 = sharedPreferences.getString("RECENTLY_USED_TARGET_LANGUAGES", "");
        String str = string2 != null ? string2 : "";
        ArrayList arrayList = string.length() == 0 ? new ArrayList() : AbstractC7332o.m15766x0(AbstractC12165o.m21661P(string, new String[]{";"}, 6));
        this.f10857b = arrayList;
        ArrayList arrayList2 = str.length() == 0 ? new ArrayList() : AbstractC7332o.m15766x0(AbstractC12165o.m21661P(str, new String[]{";"}, 6));
        this.f10858c = arrayList2;
        loggerBaseM6513b.mo6511c(AbstractC2834b.m8493j("Recently used source languages: \"", AbstractC7332o.m15727O(arrayList, null, null, null, null, 63), "\""), new Object[0]);
        loggerBaseM6513b.mo6511c(AbstractC2834b.m8493j("Recently used target languages: \"", AbstractC7332o.m15727O(arrayList2, null, null, null, null, 63), "\""), new Object[0]);
    }
}
