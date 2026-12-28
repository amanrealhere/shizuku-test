package com.samsung.android.sdk.scs.p071ai.asr.tasks;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ISpeechRecognizerService;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RecognitionTask<T> extends TaskRunnable<T> {
    protected final String TAG;
    private Consumer<Runnable> completeCallback;
    private boolean mIsCancelled;
    protected ISpeechRecognizerService mService;

    private RecognitionTask() {
        this("RecognitionTask");
    }

    private void callResultCallback() {
        Consumer<Runnable> consumer = this.completeCallback;
        if (consumer != null) {
            this.completeCallback = null;
            Log.m9293i(this.TAG, "callResultCallback");
            consumer.accept(this);
        }
    }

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
            callResultCallback();
        } catch (IllegalStateException unused) {
            Log.m9291e(this.TAG, "cannot cancel, already completed");
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void complete(T t5) {
        if (isComplete()) {
            Log.m9293i(this.TAG, "already completed");
            return;
        }
        this.mSource.setResult((TResult) t5);
        this.mService = null;
        callResultCallback();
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

    public void setCompleteCallback(Consumer<Runnable> consumer) {
        this.completeCallback = consumer;
    }

    public void setError(Exception exc) {
        if (isComplete()) {
            Log.m9293i(this.TAG, "already completed");
            return;
        }
        this.mSource.setException(exc);
        this.mService = null;
        callResultCallback();
    }

    public String toString() {
        return this.TAG + "{cancelled=" + isCancelled() + ", isComplete=" + isComplete() + '}';
    }

    public RecognitionTask(String str) {
        this.mIsCancelled = false;
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, Log.TAG_SEPARATOR);
        sbM8500q.append(hashCode());
        this.TAG = sbM8500q.toString();
    }
}
