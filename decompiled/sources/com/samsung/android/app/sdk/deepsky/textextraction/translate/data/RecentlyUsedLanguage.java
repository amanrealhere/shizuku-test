package com.samsung.android.app.sdk.deepsky.textextraction.translate.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/RecentlyUsedLanguage;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sourceLanguages", "", "", "targetLanguages", "sharedPreferences", "Landroid/content/SharedPreferences;", "splitToMutableList", "separator", "getRecentlyUsedLanguages", "", "isSource", "", "updateLanguages", "", "currentSourceLang", "currentTargetLang", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RecentlyUsedLanguage {
    private final Context context;
    private final SharedPreferences sharedPreferences;
    private final List<String> sourceLanguages;
    private final List<String> targetLanguages;

    public RecentlyUsedLanguage(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.samsung.android.app.deepsky.RECENTLY_USED_LANGUAGES", 0);
        AbstractC6405j.m14277e(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
        String string = sharedPreferences.getString("RECENTLY_USED_SOURCE_LANGUAGES", "");
        string = string == null ? "" : string;
        String string2 = sharedPreferences.getString("RECENTLY_USED_TARGET_LANGUAGES", "");
        String str = string2 != null ? string2 : "";
        List<String> listSplitToMutableList = splitToMutableList(string, ";");
        this.sourceLanguages = listSplitToMutableList;
        List<String> listSplitToMutableList2 = splitToMutableList(str, ";");
        this.targetLanguages = listSplitToMutableList2;
        LibLogger.m5344i("RecentlyUsedLanguage", "Recently used source languages: \"" + AbstractC7332o.m15727O(listSplitToMutableList, null, null, null, null, 63) + "\"");
        LibLogger.m5344i("RecentlyUsedLanguage", "Recently used target languages: \"" + AbstractC7332o.m15727O(listSplitToMutableList2, null, null, null, null, 63) + "\"");
    }

    private final List<String> splitToMutableList(String str, String str2) {
        return str.length() == 0 ? new ArrayList() : AbstractC7332o.m15766x0(AbstractC12165o.m21661P(str, new String[]{str2}, 6));
    }

    public final List<String> getRecentlyUsedLanguages(boolean isSource) {
        return AbstractC7332o.m15755q0(isSource ? this.sourceLanguages : this.targetLanguages, 5);
    }

    public final void updateLanguages(String currentSourceLang, String currentTargetLang) {
        AbstractC6405j.m14278f(currentSourceLang, "currentSourceLang");
        AbstractC6405j.m14278f(currentTargetLang, "currentTargetLang");
        if (!currentSourceLang.equals("Auto")) {
            List<String> list = this.sourceLanguages;
            list.remove(currentSourceLang);
            list.add(0, currentSourceLang);
        }
        List<String> list2 = this.targetLanguages;
        list2.remove(currentTargetLang);
        list2.add(0, currentTargetLang);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString("RECENTLY_USED_SOURCE_LANGUAGES", AbstractC7332o.m15727O(this.sourceLanguages, ";", null, null, null, 62));
        editorEdit.putString("RECENTLY_USED_TARGET_LANGUAGES", AbstractC7332o.m15727O(this.targetLanguages, ";", null, null, null, 62));
        editorEdit.apply();
    }
}
