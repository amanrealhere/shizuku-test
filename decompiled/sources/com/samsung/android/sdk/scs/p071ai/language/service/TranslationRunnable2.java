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
import com.samsung.android.sivs.p073ai.sdkcommon.language.ITranslationService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TranslationRunnable2 extends TaskRunnable<List<Result>> {
    private static final String TAG = "TranslationRunnable2";
    Map<String, String> authHeader;
    private final Map<String, String> extraPrompt;
    String fromLanguage;
    List<String> inputTextList;
    LanguageServiceExecutor<ITranslationService> mServiceExecutor;
    String toLanguage;

    public TranslationRunnable2(LanguageServiceExecutor<ITranslationService> languageServiceExecutor, TaskCompletionSource<List<Result>> taskCompletionSource) {
        super(taskCompletionSource);
        this.extraPrompt = new HashMap();
        this.mServiceExecutor = languageServiceExecutor;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            ((ITranslationService) this.mServiceExecutor.getService()).translateWithHeader2(this.authHeader, this.inputTextList, this.fromLanguage, this.toLanguage, new LlmServiceObserver2() { // from class: com.samsung.android.sdk.scs.ai.language.service.TranslationRunnable2.1
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onComplete() {
                    Log.m9289d(TranslationRunnable2.TAG, "onComplete()");
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onError(Bundle bundle) {
                    if (bundle == null) {
                        Log.m9291e(TranslationRunnable2.TAG, "onError= error is null");
                        AbstractC2834b.m8505v(5, "error is null", ((TaskRunnable) TranslationRunnable2.this).mSource);
                        return;
                    }
                    Log.m9291e(TranslationRunnable2.TAG, "onError= " + bundle.getInt("error_code") + bundle.getString("error_message"));
                    ((TaskRunnable) TranslationRunnable2.this).mSource.setException(new ResultErrorException(500, bundle.getInt("error_code"), bundle.getString("error_message")));
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onNext(List<Bundle> list) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Bundle> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Result(it.next()));
                    }
                    ((TaskRunnable) TranslationRunnable2.this).mSource.setResult(arrayList);
                }
            }, this.extraPrompt);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return AppInfo.RequestType.ONDEVICE.name().equals(this.authHeader.get("request-type")) ? "FEATURE_AI_GEN_TRANSLATION_ONDEVICE" : "FEATURE_AI_GEN_TRANSLATION";
    }

    public void setAppInfo(AppInfo appInfo) {
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context);
    }

    public void setExtraPrompt(Map<String, String> map) {
        this.extraPrompt.putAll(map);
    }

    public void setFromLanguage(String str) {
        this.fromLanguage = str;
    }

    public void setInputText(List<String> list) {
        this.inputTextList = new ArrayList(list);
    }

    public void setToLanguage(String str) {
        this.toLanguage = str;
    }
}
