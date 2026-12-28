package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.base.tasks.TaskStreamingCompletionSource;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sdk.scs.p071ai.language.service.SuggestionRunnableForExternal;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISuggestionServiceForExternal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SuggesterForExternal {
    private static final String TAG = "SuggesterForExternal";
    private final String featureName = "FEATURE_AI_GEN_SUGGESTION";
    private final LanguageServiceExecutor<ISuggestionServiceForExternal> mServiceExecutor;

    public SuggesterForExternal(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.suggestionForExternal(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISuggestionServiceForExternal) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_SUGGESTION", false, new C3011r(11, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(8, this));
    }

    public Task<Result> suggestion(AppInfo appInfo, String str) {
        return suggestion(appInfo, str, new HashMap());
    }

    public Task<Result> suggestion(AppInfo appInfo, String str, Map<String, String> map) {
        SuggestionRunnableForExternal suggestionRunnableForExternal = new SuggestionRunnableForExternal(this.mServiceExecutor, appInfo.isStreamingMode() ? new TaskStreamingCompletionSource() : new TaskCompletionSource());
        Log.m9293i(TAG, "created: " + suggestionRunnableForExternal.hashCode());
        suggestionRunnableForExternal.setAppInfo(appInfo);
        suggestionRunnableForExternal.setInputText(str);
        suggestionRunnableForExternal.setExtraPrompt(map);
        this.mServiceExecutor.execute(suggestionRunnableForExternal);
        Log.m9293i(TAG, "executed: " + suggestionRunnableForExternal.hashCode());
        return suggestionRunnableForExternal.getTask();
    }
}
