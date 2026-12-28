package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.ResultErrorException;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ITranslationService;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TranslationRunnable extends TaskRunnable<String> {
    private static final String TAG = "TranslationRunnable";
    Map<String, String> authHeader;
    String fromLanguage;
    String inputText;
    LanguageServiceExecutor<ITranslationService> mServiceExecutor;
    String toLanguage;

    public TranslationRunnable(LanguageServiceExecutor<ITranslationService> languageServiceExecutor) {
        this.mServiceExecutor = languageServiceExecutor;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            ((ITranslationService) this.mServiceExecutor.getService()).translateWithHeader(this.authHeader, this.inputText, this.fromLanguage, this.toLanguage, new LlmServiceObserver() { // from class: com.samsung.android.sdk.scs.ai.language.service.TranslationRunnable.1
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onComplete() {
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onError(Bundle bundle) {
                    if (bundle == null) {
                        Log.m9291e(TranslationRunnable.TAG, "onError= error is null");
                        AbstractC2834b.m8505v(5, "error is null", ((TaskRunnable) TranslationRunnable.this).mSource);
                        return;
                    }
                    Log.m9291e(TranslationRunnable.TAG, "onError= " + bundle.getInt("error_code") + bundle.getString("error_message"));
                    ((TaskRunnable) TranslationRunnable.this).mSource.setException(new ResultErrorException(500, bundle.getInt("error_code"), bundle.getString("error_message")));
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onNext(String str) {
                    ((TaskRunnable) TranslationRunnable.this).mSource.setResult(str);
                }
            });
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_AI_GEN_TRANSLATION";
    }

    public void setAppInfo(AppInfo appInfo) {
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context);
    }

    public void setFromLanguage(String str) {
        this.fromLanguage = str;
    }

    public void setInputText(String str) {
        this.inputText = str;
    }

    public void setToLanguage(String str) {
        this.toLanguage = str;
    }
}
