package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GetSpeechLlmSupportedSourceLanguageRunnable extends TaskRunnable<List<String>> {
    private static final String CLASS_NAME = "GetSpeechLLMSupportedSourceLanguageRunnable";
    private static final String TAG = "ScsApi@NeuralTranslator";
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;

    public GetSpeechLlmSupportedSourceLanguageRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            this.mSource.setResult((TResult) this.neuralTranslationServiceExecutor.getTranslationService().getSpeechLlmSupportedSourceLanguage());
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "GetSpeechLLMSupportedSourceLanguageRunnable -- Exception: " + e2);
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_NEURAL_TRANSLATION_SPEECH_LLM";
    }
}
