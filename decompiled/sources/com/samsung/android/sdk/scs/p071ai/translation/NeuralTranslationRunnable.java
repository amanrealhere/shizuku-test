package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.INeuralTranslationCallback;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
class NeuralTranslationRunnable extends TaskRunnable<Void> {
    private static final String CLASS_NAME = "NeuralTranslationRunnable";
    private static final String TAG = "ScsApi@NeuralTranslator";
    Map<String, String> authHeader;
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;
    NeuralTranslationRequest request;
    Bundle speechLlmRequest;

    /* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.translation.NeuralTranslationRunnable$1 */
    public class BinderC30501 extends INeuralTranslationCallback.Stub {
        final /* synthetic */ String val$translationId;
        final /* synthetic */ Handler val$translationResultHandler;

        public BinderC30501(String str, Handler handler) {
            this.val$translationId = str;
            this.val$translationResultHandler = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$1(NeuralTranslationErrorCode neuralTranslationErrorCode) {
            NeuralTranslationRunnable.this.request.getOnFailure().accept(neuralTranslationErrorCode);
            NeuralTranslationRunnable.this.request.deRegisterCallback();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(NeuralTranslationResult neuralTranslationResult) {
            NeuralTranslationRunnable.this.request.getOnSuccess().accept(neuralTranslationResult);
            NeuralTranslationRunnable.this.request.deRegisterCallback();
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.translation.INeuralTranslationCallback
        public void onFailure(int i11) {
            NeuralTranslationErrorCode neuralTranslationErrorCodeFrom = NeuralTranslationErrorCode.from(i11);
            Log.m9291e(NeuralTranslationRunnable.TAG, "NeuralTranslationRunnable -- [" + this.val$translationId + "] Translation fails with error code " + neuralTranslationErrorCodeFrom);
            this.val$translationResultHandler.post(new RunnableC3053b(2, this, neuralTranslationErrorCodeFrom));
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.translation.INeuralTranslationCallback
        public void onSuccess(Bundle bundle) {
            String string = bundle.getString("sourceLanguage");
            String string2 = bundle.getString("targetLanguage");
            Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("formality"));
            Log.m9293i(NeuralTranslationRunnable.TAG, "NeuralTranslationRunnable -- [" + this.val$translationId + "] Translate success");
            this.val$translationResultHandler.post(new RunnableC3053b(1, this, NeuralTranslationResult.builder().sourceLanguage(string).targetLanguage(string2).sourceText(bundle.getString("sourceText")).targetText(bundle.getString("targetText")).m9212id(bundle.getString("id")).verbose(Boolean.valueOf(bundle.getBoolean("verbose"))).appendMeta(Boolean.valueOf(bundle.getBoolean("appendMeta"))).formality(boolValueOf).forcePivot(Boolean.valueOf(bundle.getBoolean("forcePivot"))).interimResult(bundle.getString(TranslationConst.KEY_TEXT_TRANSLATION_RESULT.INTERIM_RESULT)).isComplete(Boolean.TRUE).build()));
        }
    }

    public NeuralTranslationRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, NeuralTranslationRequest neuralTranslationRequest, AppInfo appInfo) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.request = neuralTranslationRequest;
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.neuralTranslationServiceExecutor.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$0() {
        this.request.getOnFailure().accept(NeuralTranslationErrorCode.UNKNOWN);
        this.request.deRegisterCallback();
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Handler handler = new Handler(Looper.getMainLooper());
        try {
            NeuralTranslationSource source = this.request.getSource();
            Bundle bundle = new Bundle();
            String string = UUID.randomUUID().toString();
            String sourceLanguage = source.getSourceLanguage();
            String targetLanguage = source.getTargetLanguage();
            Boolean formality = source.getFormality();
            String mode = source.getMode();
            boolean sentenceSplit = source.getSentenceSplit();
            Log.m9293i(TAG, "NeuralTranslationRunnable -- [" + string + "] Translate requested");
            bundle.putString("sourceLanguage", sourceLanguage);
            bundle.putString("targetLanguage", targetLanguage);
            bundle.putString("sourceText", source.getSourceText());
            bundle.putString("id", source.getId());
            bundle.putString(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, string);
            bundle.putBoolean("verbose", source.getVerbose().booleanValue());
            bundle.putBoolean("appendMeta", source.getAppendMeta().booleanValue());
            bundle.putBoolean("formality", formality.booleanValue());
            bundle.putString("mode", mode);
            bundle.putBoolean("forcePivot", source.getForcePivot().booleanValue());
            bundle.putString(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.REQUESTING_PACKAGE_NAME, source.getRequestingPackageName());
            bundle.putBoolean(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.NEED_SENTENCE_SPLIT, sentenceSplit);
            bundle.putString(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.REQUESTING_SOURCE_ID, source.getRequestingSourceId());
            bundle.putBoolean(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.END_OF_CONTEXT, source.getEndOfContext());
            bundle.putInt(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.CONTEXT_CANDIDATE, source.getContextCandidate());
            bundle.putBoolean("safetyFilter", source.getSafetyFilter());
            bundle.putBundle(TranslationConst.KEY_SPEECH_LLM.KEY_SPEECH_LLM_BUNDLE, this.speechLlmRequest);
            for (Map.Entry<String, String> entry : this.authHeader.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            this.neuralTranslationServiceExecutor.getTranslationService().translate(bundle, new BinderC30501(string, handler));
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "NeuralTranslationRunnable -- Exception : " + e2);
            e2.printStackTrace();
            this.mSource.setException(e2);
            handler.post(new RunnableC3054c(this, 1));
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return this.neuralTranslationServiceExecutor.isPublic() ? "FEATURE_NEURAL_TRANSLATION_FOR_EXTERNAL" : "FEATURE_NEURAL_TRANSLATION";
    }

    public NeuralTranslationRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, NeuralTranslationRequest neuralTranslationRequest, Bundle bundle, AppInfo appInfo) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.request = neuralTranslationRequest;
        this.speechLlmRequest = bundle;
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.neuralTranslationServiceExecutor.context);
    }
}
