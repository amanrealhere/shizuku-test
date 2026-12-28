package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.DetectionCandidate;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LanguageIdentificationAndGetCandidateRunnable extends TaskRunnable<List<DetectionCandidate>> {
    private static final String CLASS_NAME = "LanguageIdentificationAndGetCandidateRunnable";
    private static final String TAG = "ScsApi@NeuralTranslator";
    private final boolean differentiate;
    private final Integer maxCandidate;
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;
    private final String text;
    private final boolean verbose;

    public LanguageIdentificationAndGetCandidateRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, String str, Integer num, boolean z9, boolean z11) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.text = str;
        this.maxCandidate = num;
        this.differentiate = z9;
        this.verbose = z11;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("text", this.text);
            bundle.putInt(TranslationConst.KEY_LANGUAGE_IDENTIFICATION.MAX_CANDIDATES, this.maxCandidate.intValue());
            bundle.putBoolean(TranslationConst.KEY_LANGUAGE_IDENTIFICATION.DIFFERENTIATE, this.differentiate);
            bundle.putBoolean("verbose", this.verbose);
            List<DetectionCandidate> listIdentifyLanguageAndGetCandidate = this.neuralTranslationServiceExecutor.getTranslationService().identifyLanguageAndGetCandidate(bundle);
            Log.m9293i(TAG, "LanguageIdentificationAndGetCandidateRunnable -- identified language: " + listIdentifyLanguageAndGetCandidate.toString());
            this.mSource.setResult((TResult) listIdentifyLanguageAndGetCandidate);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "LanguageIdentificationAndGetCandidateRunnable -- Exception: " + e2);
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return this.neuralTranslationServiceExecutor.isPublic() ? "FEATURE_NEURAL_TRANSLATION_FOR_EXTERNAL" : "FEATURE_LANGUAGE_IDENTIFICATION_AND_GET_CANDIDATE";
    }
}
