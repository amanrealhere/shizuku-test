package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.sdk.scs.p071ai.language.ResultErrorException;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISuggestionServiceForExternal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SuggestionRunnableForExternal extends TaskRunnable<Result> {
    private static final String TAG = "SuggestionRunnableForExternal";
    Map<String, String> authHeader;
    private final Map<String, String> extraPrompt;
    String inputText;
    LanguageServiceExecutor<ISuggestionServiceForExternal> mServiceExecutor;

    public SuggestionRunnableForExternal(LanguageServiceExecutor<ISuggestionServiceForExternal> languageServiceExecutor, TaskCompletionSource<Result> taskCompletionSource) {
        super(taskCompletionSource);
        this.extraPrompt = new HashMap();
        this.mServiceExecutor = languageServiceExecutor;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            ((ISuggestionServiceForExternal) this.mServiceExecutor.getService()).suggestionWithHeaderForExternal(this.authHeader, this.inputText, new LlmServiceObserver2() { // from class: com.samsung.android.sdk.scs.ai.language.service.SuggestionRunnableForExternal.1
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onComplete() {
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onError(Bundle bundle) {
                    if (bundle == null) {
                        Log.m9291e(SuggestionRunnableForExternal.TAG, "onError= error is null");
                        AbstractC2834b.m8505v(5, "error is null", ((TaskRunnable) SuggestionRunnableForExternal.this).mSource);
                        return;
                    }
                    Log.m9291e(SuggestionRunnableForExternal.TAG, "onError= " + bundle.getInt("error_code") + bundle.getString("error_message"));
                    ((TaskRunnable) SuggestionRunnableForExternal.this).mSource.setException(new ResultErrorException(500, bundle.getInt("error_code"), bundle.getString("error_message")));
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onNext(List<Bundle> list) {
                    ((TaskRunnable) SuggestionRunnableForExternal.this).mSource.setResult(new Result(list.get(0)));
                }
            }, this.extraPrompt);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_AI_GEN_SUGGESTION";
    }

    public void setAppInfo(AppInfo appInfo) {
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context);
    }

    public void setExtraPrompt(Map<String, String> map) {
        this.extraPrompt.putAll(map);
    }

    public void setInputText(String str) {
        this.inputText = str;
    }
}
