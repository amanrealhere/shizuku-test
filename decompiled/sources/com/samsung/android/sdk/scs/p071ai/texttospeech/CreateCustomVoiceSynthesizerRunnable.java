package com.samsung.android.sdk.scs.p071ai.texttospeech;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback;

/* JADX INFO: loaded from: classes2.dex */
public class CreateCustomVoiceSynthesizerRunnable extends TaskRunnable<Integer> {
    private static final String TAG = "ScsApi@TTS:CreateCustomVoiceSynthesizerRunnable";
    private ISynthesizerInitCallback mListener;
    private TextToSpeechServiceExecutor mServiceExecutor;

    public CreateCustomVoiceSynthesizerRunnable(TextToSpeechServiceExecutor textToSpeechServiceExecutor, ISynthesizerInitCallback iSynthesizerInitCallback) {
        this.mServiceExecutor = textToSpeechServiceExecutor;
        this.mListener = iSynthesizerInitCallback;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        if (this.mListener == null) {
            this.mSource.setException(new IllegalArgumentException("createSynthesizer fail : invalid listener"));
            return;
        }
        try {
            int iCallerId = this.mServiceExecutor.callerId();
            int iCreateCustomVoiceSynthesizer = this.mServiceExecutor.getTTService().createCustomVoiceSynthesizer(this.mServiceExecutor.callerName(), iCallerId, this.mListener);
            if (iCreateCustomVoiceSynthesizer != 0) {
                this.mSource.setException(new IllegalArgumentException(String.format("createSynthesizer fail : %d", Integer.valueOf(iCreateCustomVoiceSynthesizer))));
            } else {
                this.mSource.setResult((TResult) 0);
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_AI_CUSTOM_TEXT_TO_SPEECH";
    }
}
