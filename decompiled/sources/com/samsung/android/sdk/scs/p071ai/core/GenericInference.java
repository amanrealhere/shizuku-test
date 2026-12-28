package com.samsung.android.sdk.scs.p071ai.core;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionFeatureConst;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class GenericInference {
    private static final String TAG = "GenericInference";
    private final ExtensionServiceExecutor mServiceExecutor;

    public GenericInference(Context context) {
        this.mServiceExecutor = new ExtensionServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getFeature$1(Task task) {
        Log.m9293i(TAG, "release runnable complete");
        this.mServiceExecutor.deferredDeInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inference$0(Task task) {
        Log.m9293i(TAG, "release runnable complete");
        this.mServiceExecutor.deferredDeInit();
    }

    public Task<GenericInferenceResult> getFeature(String str) {
        Log.m9289d(TAG, "getFeature()");
        GenericInferenceInferenceRunnable genericInferenceInferenceRunnable = new GenericInferenceInferenceRunnable(this.mServiceExecutor);
        if (str.isEmpty()) {
            Log.m9294w(TAG, "feature is empty");
            return null;
        }
        genericInferenceInferenceRunnable.setFeatureName(ExtensionFeatureConst.FEATURE_GET_FEATURE);
        genericInferenceInferenceRunnable.getBundle().putString(ExtensionConst.KEY_PARAM_FEATURE_NAME, str);
        this.mServiceExecutor.execute(genericInferenceInferenceRunnable);
        genericInferenceInferenceRunnable.getTask().addOnCompleteListener(new C2979a(this, 1));
        return genericInferenceInferenceRunnable.getTask();
    }

    public Task<GenericInferenceResult> inference(Bundle bundle) {
        Log.m9289d(TAG, "inference()");
        GenericInferenceInferenceRunnable genericInferenceInferenceRunnable = new GenericInferenceInferenceRunnable(this.mServiceExecutor);
        String bundleFeature = ExtensionParamUtils.getBundleFeature(bundle);
        if (bundleFeature.isEmpty()) {
            Log.m9294w(TAG, "feature is empty");
            return null;
        }
        genericInferenceInferenceRunnable.setFeatureName(bundleFeature);
        genericInferenceInferenceRunnable.setInputData(bundle);
        this.mServiceExecutor.execute(genericInferenceInferenceRunnable);
        genericInferenceInferenceRunnable.getTask().addOnCompleteListener(new C2979a(this, 0));
        return genericInferenceInferenceRunnable.getTask();
    }
}
