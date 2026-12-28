package com.samsung.android.sdk.scs.p071ai.asr_6_0.tasks;

import android.util.Log;
import com.samsung.android.scs.p069ai.sdkcommon.asr.ISpeechRecognizerService;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RecognitionTask<T> extends TaskRunnable<T> {
    private static final String TAG = "RecognitionTask";
    private boolean mIsCancelled = false;
    protected ISpeechRecognizerService mService;

    public void active(ISpeechRecognizerService iSpeechRecognizerService) {
        this.mService = iSpeechRecognizerService;
    }

    public void cancel() {
        if (isComplete() || isCancelled()) {
            return;
        }
        this.mIsCancelled = true;
        try {
            this.mSource.setException(new InterruptedException("cancelled"));
        } catch (IllegalStateException unused) {
            Log.e(TAG, "cannot cancel, already completed");
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void complete(T t5) {
        if (isComplete()) {
            Log.i(TAG, "already completed");
        } else {
            this.mSource.setResult((TResult) t5);
            this.mService = null;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_SPEECH_RECOGNITION";
    }

    public boolean isCancelled() {
        return this.mIsCancelled;
    }

    public boolean isComplete() {
        return this.mSource.getTask().isComplete();
    }

    public void setError(Exception exc) {
        if (isComplete()) {
            Log.i(TAG, "already completed");
        } else {
            this.mSource.setException(exc);
            this.mService = null;
        }
    }
}
