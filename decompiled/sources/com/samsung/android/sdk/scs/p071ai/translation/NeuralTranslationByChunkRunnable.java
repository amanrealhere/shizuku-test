package com.samsung.android.sdk.scs.p071ai.translation;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.ChunkPair;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.INeuralTranslationCallback;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
class NeuralTranslationByChunkRunnable extends TaskRunnable<Void> {
    private static final String CLASS_NAME = "NeuralTranslationByChunkRunnable";
    private static final String TAG = "ScsApi@NeuralTranslator";
    Map<String, String> authHeader;
    int chunkBaseLen;
    Bundle mBundle;
    List<ChunkPair> mTextChunks;
    NeuralTranslationServiceExecutor neuralTranslationServiceExecutor;
    NeuralTranslationRequest request;

    /* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.translation.NeuralTranslationByChunkRunnable$1 */
    public class BinderC30491 extends INeuralTranslationCallback.Stub {
        final /* synthetic */ String val$translationId;
        final /* synthetic */ Handler val$translationResultHandler;

        public BinderC30491(String str, Handler handler) {
            this.val$translationId = str;
            this.val$translationResultHandler = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$2(NeuralTranslationErrorCode neuralTranslationErrorCode) {
            NeuralTranslationByChunkRunnable.this.request.getOnFailure().accept(neuralTranslationErrorCode);
            NeuralTranslationByChunkRunnable.this.request.deRegisterCallback();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$3(NeuralTranslationErrorCode neuralTranslationErrorCode) {
            NeuralTranslationByChunkRunnable.this.request.getOnFailure().accept(neuralTranslationErrorCode);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(NeuralTranslationResult neuralTranslationResult) {
            NeuralTranslationByChunkRunnable.this.request.getOnSuccess().accept(neuralTranslationResult);
            NeuralTranslationByChunkRunnable.this.request.deRegisterCallback();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$1(NeuralTranslationResult neuralTranslationResult) {
            NeuralTranslationByChunkRunnable.this.request.getOnSuccess().accept(neuralTranslationResult);
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.translation.INeuralTranslationCallback
        public void onFailure(int i11) {
            final NeuralTranslationErrorCode neuralTranslationErrorCodeFrom = NeuralTranslationErrorCode.from(i11);
            Log.m9291e(NeuralTranslationByChunkRunnable.TAG, "NeuralTranslationByChunkRunnable -- [" + this.val$translationId + "] Translation fails with error code " + neuralTranslationErrorCodeFrom);
            if (NeuralTranslationByChunkRunnable.this.mTextChunks.size() == 1) {
                final int i12 = 0;
                this.val$translationResultHandler.post(new Runnable(this) { // from class: com.samsung.android.sdk.scs.ai.translation.e

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ NeuralTranslationByChunkRunnable.BinderC30491 f18455b;

                    {
                        this.f18455b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                this.f18455b.lambda$onFailure$2(neuralTranslationErrorCodeFrom);
                                break;
                            default:
                                this.f18455b.lambda$onFailure$3(neuralTranslationErrorCodeFrom);
                                break;
                        }
                    }
                });
            } else {
                final int i13 = 1;
                this.val$translationResultHandler.post(new Runnable(this) { // from class: com.samsung.android.sdk.scs.ai.translation.e

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ NeuralTranslationByChunkRunnable.BinderC30491 f18455b;

                    {
                        this.f18455b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i13) {
                            case 0:
                                this.f18455b.lambda$onFailure$2(neuralTranslationErrorCodeFrom);
                                break;
                            default:
                                this.f18455b.lambda$onFailure$3(neuralTranslationErrorCodeFrom);
                                break;
                        }
                    }
                });
            }
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.translation.INeuralTranslationCallback
        public void onSuccess(Bundle bundle) {
            String string = bundle.getString("sourceLanguage");
            String string2 = bundle.getString("targetLanguage");
            Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("formality"));
            Log.m9293i(NeuralTranslationByChunkRunnable.TAG, "NeuralTranslationByChunkRunnable -- [" + this.val$translationId + "] Translate success");
            String string3 = bundle.getString("targetText");
            String delimiter = NeuralTranslationByChunkRunnable.this.mTextChunks.get(0).getDelimiter();
            final NeuralTranslationResult neuralTranslationResultBuild = NeuralTranslationResult.builder().sourceLanguage(string).targetLanguage(string2).sourceText(bundle.getString("sourceText") + delimiter).targetText(AbstractC10177l0.m19441g(string3, delimiter)).m9212id(bundle.getString("id")).verbose(Boolean.valueOf(bundle.getBoolean("verbose"))).appendMeta(Boolean.valueOf(bundle.getBoolean("appendMeta"))).formality(boolValueOf).forcePivot(Boolean.valueOf(bundle.getBoolean("forcePivot"))).interimResult(bundle.getString(TranslationConst.KEY_TEXT_TRANSLATION_RESULT.INTERIM_RESULT)).isComplete(Boolean.valueOf(NeuralTranslationByChunkRunnable.this.mTextChunks.size() == 1)).build();
            if (NeuralTranslationByChunkRunnable.this.mTextChunks.size() == 1) {
                final int i11 = 0;
                this.val$translationResultHandler.post(new Runnable(this) { // from class: com.samsung.android.sdk.scs.ai.translation.d

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ NeuralTranslationByChunkRunnable.BinderC30491 f18452b;

                    {
                        this.f18452b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                this.f18452b.lambda$onSuccess$0(neuralTranslationResultBuild);
                                break;
                            default:
                                this.f18452b.lambda$onSuccess$1(neuralTranslationResultBuild);
                                break;
                        }
                    }
                });
            } else {
                final int i12 = 1;
                this.val$translationResultHandler.post(new Runnable(this) { // from class: com.samsung.android.sdk.scs.ai.translation.d

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ NeuralTranslationByChunkRunnable.BinderC30491 f18452b;

                    {
                        this.f18452b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                this.f18452b.lambda$onSuccess$0(neuralTranslationResultBuild);
                                break;
                            default:
                                this.f18452b.lambda$onSuccess$1(neuralTranslationResultBuild);
                                break;
                        }
                    }
                });
            }
            if (NeuralTranslationByChunkRunnable.this.mTextChunks.size() > 1) {
                NeuralTranslationByChunkRunnable.this.mTextChunks.remove(0);
                NeuralTranslationByChunkRunnable neuralTranslationByChunkRunnable = NeuralTranslationByChunkRunnable.this;
                neuralTranslationByChunkRunnable.mBundle.putString("sourceText", neuralTranslationByChunkRunnable.mTextChunks.get(0).getSentence());
                try {
                    NeuralTranslationByChunkRunnable.this.neuralTranslationServiceExecutor.getTranslationService().translate(NeuralTranslationByChunkRunnable.this.mBundle, this);
                } catch (RemoteException e2) {
                    Log.m9291e(NeuralTranslationByChunkRunnable.TAG, "NeuralTranslationByChunkRunnable onSuccess recursive -- Exception : " + e2);
                    e2.printStackTrace();
                    ((TaskRunnable) NeuralTranslationByChunkRunnable.this).mSource.setException(e2);
                }
            }
        }
    }

    public NeuralTranslationByChunkRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, NeuralTranslationRequest neuralTranslationRequest, AppInfo appInfo) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.request = neuralTranslationRequest;
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.neuralTranslationServiceExecutor.context);
        this.chunkBaseLen = 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$0(NeuralTranslationResult neuralTranslationResult) {
        this.request.getOnSuccess().accept(neuralTranslationResult);
        this.request.deRegisterCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$1() {
        this.request.getOnFailure().accept(NeuralTranslationErrorCode.UNKNOWN);
        this.request.deRegisterCallback();
    }

    private Bundle makeTranslateBundle(String str, String str2, String str3, String str4, String str5, boolean z9, boolean z11, boolean z12, String str6, boolean z13, String str7, boolean z14, String str8, boolean z15, int i11, boolean z16) {
        Bundle bundle = new Bundle();
        bundle.putString("sourceText", str);
        bundle.putString("sourceLanguage", str2);
        bundle.putString("targetLanguage", str3);
        bundle.putString("id", str4);
        bundle.putString(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, str5);
        bundle.putBoolean("verbose", z9);
        bundle.putBoolean("appendMeta", z11);
        bundle.putBoolean("formality", z12);
        bundle.putString("mode", str6);
        bundle.putBoolean("forcePivot", z13);
        bundle.putString(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.REQUESTING_PACKAGE_NAME, str7);
        bundle.putBoolean(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.NEED_SENTENCE_SPLIT, z14);
        bundle.putString(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.REQUESTING_SOURCE_ID, str8);
        bundle.putBoolean(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.END_OF_CONTEXT, z15);
        bundle.putInt(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.CONTEXT_CANDIDATE, i11);
        bundle.putBoolean("safetyFilter", z16);
        for (Map.Entry<String, String> entry : this.authHeader.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        String str;
        Handler handler = new Handler(Looper.getMainLooper());
        try {
            NeuralTranslationSource source = this.request.getSource();
            String sourceText = source.getSourceText();
            String sourceLanguage = source.getSourceLanguage();
            String targetLanguage = source.getTargetLanguage();
            String id2 = source.getId();
            String string = UUID.randomUUID().toString();
            Boolean verbose = source.getVerbose();
            boolean zBooleanValue = verbose.booleanValue();
            Boolean appendMeta = source.getAppendMeta();
            boolean zBooleanValue2 = appendMeta.booleanValue();
            Boolean formality = source.getFormality();
            boolean zBooleanValue3 = formality.booleanValue();
            String mode = source.getMode();
            int contextCandidate = source.getContextCandidate();
            boolean endOfContext = source.getEndOfContext();
            boolean safetyFilter = source.getSafetyFilter();
            if (mode.equalsIgnoreCase("plain") || mode.equalsIgnoreCase("contextual")) {
                str = mode;
            } else {
                Log.m9294w(TAG, "splitTranslate is only for plain or contextual mode not ".concat(mode));
                Log.m9294w(TAG, "mode changed to plain");
                str = "plain";
            }
            Boolean forcePivot = source.getForcePivot();
            boolean zBooleanValue4 = forcePivot.booleanValue();
            String requestingPackageName = source.getRequestingPackageName();
            boolean sentenceSplit = source.getSentenceSplit();
            String requestingSourceId = source.getRequestingSourceId();
            String str2 = str;
            Log.m9293i(TAG, "NeuralTranslationByChunkRunnable -- [" + string + "] Translate requested");
            BinderC30491 binderC30491 = new BinderC30491(string, handler);
            this.mTextChunks = this.neuralTranslationServiceExecutor.getTranslationService().chunkText(sourceText, sourceLanguage, this.chunkBaseLen);
            Log.m9293i(TAG, "init chunk size: " + this.mTextChunks.size());
            if (this.mTextChunks.isEmpty()) {
                handler.post(new RunnableC3053b(0, this, NeuralTranslationResult.builder().sourceLanguage(sourceLanguage).targetLanguage(targetLanguage).sourceText(sourceText).targetText(sourceText).m9212id(id2).verbose(verbose).appendMeta(appendMeta).formality(formality).forcePivot(forcePivot).interimResult("").isComplete(Boolean.TRUE).build()));
                return;
            }
            try {
                this.mBundle = makeTranslateBundle(this.mTextChunks.get(0).getSentence(), sourceLanguage, targetLanguage, id2, string, zBooleanValue, zBooleanValue2, zBooleanValue3, str2, zBooleanValue4, requestingPackageName, sentenceSplit, requestingSourceId, endOfContext, contextCandidate, safetyFilter);
                this.neuralTranslationServiceExecutor.getTranslationService().translate(this.mBundle, binderC30491);
            } catch (RemoteException e2) {
                e = e2;
                Log.m9291e(TAG, "NeuralTranslationByChunkRunnable -- Exception : " + e);
                e.printStackTrace();
                handler.post(new RunnableC3054c(this, 0));
                this.mSource.setException(e);
            }
        } catch (RemoteException e11) {
            e = e11;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_NEURAL_TRANSLATION_BY_CHUNK";
    }

    public NeuralTranslationByChunkRunnable(NeuralTranslationServiceExecutor neuralTranslationServiceExecutor, NeuralTranslationRequest neuralTranslationRequest, AppInfo appInfo, int i11) {
        this.neuralTranslationServiceExecutor = neuralTranslationServiceExecutor;
        this.request = neuralTranslationRequest;
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.neuralTranslationServiceExecutor.context);
        this.chunkBaseLen = i11;
    }
}
