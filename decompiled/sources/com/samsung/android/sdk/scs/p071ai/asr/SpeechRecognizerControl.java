package com.samsung.android.sdk.scs.p071ai.asr;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.IdleTask;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.SttRecognitionTask;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class SpeechRecognizerControl {
    private static final Duration DEFAULT_DURATION;
    private static final ExpiringData<RemoteServiceExecutor> sServiceExecutorPool;
    private final String TAG;
    private boolean isReleased;
    private final String mCallerPackage;
    private final Context mContext;
    private SpeechRecognitionListener mListener;
    private final RemoteServiceExecutor mServiceExecutor;
    private SttRecognitionTask mSttTask;

    static {
        Duration durationOfHours = ExpiringData.isDevelop ? Duration.ofHours(1L) : Duration.ofDays(1L);
        DEFAULT_DURATION = durationOfHours;
        sServiceExecutorPool = new ExpiringData.Builder("Executor", new C2945h(2)).setTimeout(durationOfHours).setCleanupCallback(new C2949l()).build();
    }

    public SpeechRecognizerControl(Context context, SpeechRecognitionListener speechRecognitionListener) {
        String str = "SpeechRecognizerControl@" + hashCode();
        this.TAG = str;
        this.isReleased = false;
        this.mContext = context;
        this.mCallerPackage = context.getPackageName();
        this.mListener = speechRecognitionListener;
        this.mServiceExecutor = sServiceExecutorPool.getOrCompute(new C2950m(0, context));
        ASRLog.m8691i(str, "created", speechRecognitionListener);
    }

    private static Context getGlobalContext() {
        try {
            return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private boolean initInternal() {
        if (Feature.checkFeature(this.mContext, "FEATURE_SPEECH_RECOGNITION") != 0) {
            this.mListener.onError(-1, "SpeechRecognizerService is UNAVAILABLE", new Bundle());
            return false;
        }
        if (isReleased()) {
            this.mListener.onError(15, "SpeechRecognizer is UNINITIALIZED", new Bundle());
            return false;
        }
        if (this.mServiceExecutor.isConnected()) {
            return true;
        }
        IdleTask idleTask = new IdleTask();
        RemoteServiceExecutor remoteServiceExecutor = this.mServiceExecutor;
        Objects.requireNonNull(remoteServiceExecutor);
        idleTask.setCompleteCallback(new C2948k(0, remoteServiceExecutor));
        this.mServiceExecutor.execute(idleTask);
        return true;
    }

    private boolean isReleased() {
        return this.isReleased;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RemoteServiceExecutor lambda$new$2(Context context) {
        return new RemoteServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RemoteServiceExecutor lambda$static$0() {
        return new RemoteServiceExecutor(getGlobalContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1(RemoteServiceExecutor remoteServiceExecutor) {
        if (remoteServiceExecutor != null) {
            remoteServiceExecutor.deInitWhenIdle();
        }
    }

    public void cancel() {
        Log.m9293i(this.TAG, Contract.COMMAND_ID_CANCEL);
        SttRecognitionTask sttRecognitionTask = this.mSttTask;
        if (sttRecognitionTask == null || sttRecognitionTask.isComplete()) {
            return;
        }
        this.mSttTask.cancel();
    }

    public void init() {
        ASRLog.m8691i(this.TAG, "init", this.mListener, Boolean.valueOf(initInternal()));
    }

    public void release() {
        this.isReleased = true;
        Log.m9293i(this.TAG, "release");
        cancel();
        SttRecognitionTask sttRecognitionTask = this.mSttTask;
        if (sttRecognitionTask != null) {
            sttRecognitionTask.release();
        }
        this.mSttTask = null;
    }

    public void start(RecognitionConfig recognitionConfig, InputStream inputStream) {
        if (!initInternal()) {
            Log.m9294w(this.TAG, "start failed");
            return;
        }
        Log.m9293i(this.TAG, "start");
        SttRecognitionTask sttRecognitionTask = new SttRecognitionTask(recognitionConfig, inputStream, this.mCallerPackage, this.mListener);
        this.mSttTask = sttRecognitionTask;
        RemoteServiceExecutor remoteServiceExecutor = this.mServiceExecutor;
        Objects.requireNonNull(remoteServiceExecutor);
        sttRecognitionTask.setCompleteCallback(new C2948k(0, remoteServiceExecutor));
        this.mServiceExecutor.execute(this.mSttTask);
    }
}
