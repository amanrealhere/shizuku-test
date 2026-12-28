package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.INeuralTranslationService;

/* JADX INFO: loaded from: classes2.dex */
public class IsTaggedTranslationSupportedRunnable extends TaskRunnable<Boolean> {
    private static final String CLASS_NAME = "IsTaggedTranslationSupported";
    private static final String TAG = "ScsApi@NeuralTranslator";
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;
    private final String sourceLanguageCode;
    private final String targetLanguageCode;

    public IsTaggedTranslationSupportedRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, String str, String str2) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.sourceLanguageCode = str;
        this.targetLanguageCode = str2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            INeuralTranslationService translationService = this.neuralTranslationServiceExecutor.getTranslationService();
            Log.m9289d(TAG, "isTaggedTranslationSupported is calling : " + this.sourceLanguageCode + " " + this.targetLanguageCode);
            this.mSource.setResult((TResult) Boolean.valueOf(translationService.isTaggedTranslationSupported(this.sourceLanguageCode, this.targetLanguageCode)));
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "IsTaggedTranslationSupported -- Exception: " + e2);
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_NEURAL_TRANSLATION_TAG_SUPPORTED";
    }
}
