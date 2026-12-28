package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
class GetResourcePackPackageNameRunnable extends TaskRunnable<String> {
    private static final String CLASS_NAME = "GetResourcePackPackageNameRunnable";
    private static final String TAG = "ScsApi@NeuralTranslator";
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;
    private String sourceLanguageCode;
    private String targetLanguageCode;

    public GetResourcePackPackageNameRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, String str, String str2) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.sourceLanguageCode = str;
        this.targetLanguageCode = str2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            this.mSource.setResult((TResult) this.neuralTranslationServiceExecutor.getTranslationService().getResourcePackPackageName(this.sourceLanguageCode, this.targetLanguageCode));
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "GetResourcePackPackageNameRunnable -- Exception: " + e2);
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_NEURAL_TRANSLATION";
    }
}
