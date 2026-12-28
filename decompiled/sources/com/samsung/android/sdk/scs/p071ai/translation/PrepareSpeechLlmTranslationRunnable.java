package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class PrepareSpeechLlmTranslationRunnable extends TaskRunnable<Boolean> {
    private static final String CLASS_NAME = "PrepareSpeechLLMTranslationRunnable";
    private static final String TAG = "ScsApi@NeuralTranslator";
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;
    SpeechLlmPrePareInfo prepareInfo;

    public PrepareSpeechLlmTranslationRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, SpeechLlmPrePareInfo speechLlmPrePareInfo) {
        this.prepareInfo = speechLlmPrePareInfo;
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("sourceLanguage", this.prepareInfo.getSourceLanguage());
            bundle.putString("targetLanguage", this.prepareInfo.getTargetLanguage());
            this.mSource.setResult((TResult) Boolean.valueOf(this.neuralTranslationServiceExecutor.getTranslationService().prepareSpeechLlmTranslation(bundle)));
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "PrepareSpeechLLMTranslationRunnable -- Exception: " + e2);
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_NEURAL_TRANSLATION_SPEECH_LLM";
    }
}
