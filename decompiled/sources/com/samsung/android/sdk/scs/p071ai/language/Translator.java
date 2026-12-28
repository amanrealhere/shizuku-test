package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.base.tasks.TaskStreamingCompletionSource;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sdk.scs.p071ai.language.service.TranslationRunnable2;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ITranslationService;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Translator {
    private static final String TAG = "Translator";
    private final LanguageServiceExecutor<ITranslationService> mServiceExecutor;

    public Translator(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.translation(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$interpret$0(AppInfo appInfo, String str, String str2, String str3, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ITranslationService) this.mServiceExecutor.getService()).interpret(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, str2, str3, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Task<String> identifyLanguage(String str) {
        Log.m9293i(TAG, "identifyLanguage: " + str);
        return AiServices.getNeuralTranslator(this.mServiceExecutor.context).identifyLanguage(str);
    }

    public Task<Result> interpret(AppInfo appInfo, String str, Locale locale, Locale locale2) {
        return interpret(appInfo, str, locale.toLanguageTag(), locale2.toLanguageTag(), new HashMap());
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public Task<List<Result>> translate(AppInfo appInfo, List<String> list, Locale locale, Locale locale2) {
        return translate(appInfo, list, locale.toLanguageTag(), locale2.toLanguageTag());
    }

    public Task<Result> interpret(AppInfo appInfo, String str, Locale locale, Locale locale2, Map<String, String> map) {
        return interpret(appInfo, str, locale.toLanguageTag(), locale2.toLanguageTag(), map);
    }

    public Task<List<Result>> translate(AppInfo appInfo, List<String> list, String str, String str2) {
        return translate(appInfo, list, str, str2, null);
    }

    public Task<Result> interpret(AppInfo appInfo, String str, String str2, String str3) {
        return interpret(appInfo, str, str2, str3, new HashMap());
    }

    public Task<List<Result>> translate(AppInfo appInfo, List<String> list, String str, String str2, Map<String, String> map) {
        TranslationRunnable2 translationRunnable2 = new TranslationRunnable2(this.mServiceExecutor, appInfo.isStreamingMode() ? new TaskStreamingCompletionSource() : new TaskCompletionSource());
        Log.m9293i(TAG, "created: " + translationRunnable2.hashCode());
        translationRunnable2.setAppInfo(appInfo);
        translationRunnable2.setInputText(list);
        translationRunnable2.setFromLanguage(str);
        translationRunnable2.setToLanguage(str2);
        if (map != null) {
            translationRunnable2.setExtraPrompt(map);
        }
        this.mServiceExecutor.execute(translationRunnable2);
        Log.m9293i(TAG, "executed: " + translationRunnable2.hashCode());
        return translationRunnable2.getTask();
    }

    public Task<Result> interpret(AppInfo appInfo, String str, String str2, String str3, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_CLOUD_LLM_INTERPRETATION", appInfo.isStreamingMode(), new C3032v(this, appInfo, str, str2, str3, map), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
