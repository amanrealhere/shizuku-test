package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;

/* JADX INFO: loaded from: classes2.dex */
class LanguageIdentificationRunnable extends TaskRunnable<String> {
    private static final String CLASS_NAME = "LanguageIdentificationRunnable";
    private static final String TAG = "ScsApi@NeuralTranslator";
    private final String fallbackLanguage;
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;
    private final String text;

    public LanguageIdentificationRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, String str, String str2) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.text = str;
        this.fallbackLanguage = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("text", this.text);
            bundle.putString(TranslationConst.KEY_LANGUAGE_IDENTIFICATION.FALLBACK_LANGUAGE, this.fallbackLanguage);
            String strIdentifyLanguage = this.neuralTranslationServiceExecutor.getTranslationService().identifyLanguage(bundle);
            Log.m9293i(TAG, "LanguageIdentificationRunnable -- identified language: " + strIdentifyLanguage);
            this.mSource.setResult((TResult) strIdentifyLanguage);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "LanguageIdentificationRunnable -- Exception: " + e2);
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return this.neuralTranslationServiceExecutor.isPublic() ? "FEATURE_NEURAL_TRANSLATION_FOR_EXTERNAL" : "FEATURE_NEURAL_TRANSLATION";
    }
}
