package com.samsung.android.sdk.scs.p071ai.core;

import af.C0254l;
import android.content.Context;
import android.os.Bundle;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ActionParamExtraction {
    private static final String TAG = "ActionParamExtraction";
    private final ExtensionServiceExecutor mServiceExecutor;

    public ActionParamExtraction(Context context) {
        this.mServiceExecutor = new ExtensionServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0(Task task) {
        this.mServiceExecutor.deInit();
    }

    public Task<ActionParamExtractionResult> inference(String str, Bundle bundle) {
        Log.m9289d(TAG, "generate()");
        ActionParamExtractionInferenceRunnable actionParamExtractionInferenceRunnable = new ActionParamExtractionInferenceRunnable(this.mServiceExecutor);
        actionParamExtractionInferenceRunnable.setFeature("FEATURE_ACTION_PARAM_EXTRACTION");
        actionParamExtractionInferenceRunnable.setInputArg(str);
        actionParamExtractionInferenceRunnable.setInputData(bundle);
        this.mServiceExecutor.execute(actionParamExtractionInferenceRunnable);
        return actionParamExtractionInferenceRunnable.getTask();
    }

    public Task<Boolean> prepare() {
        Log.m9289d(TAG, "prepare()");
        ActionParamExtractionPrepareRunnable actionParamExtractionPrepareRunnable = new ActionParamExtractionPrepareRunnable(this.mServiceExecutor);
        this.mServiceExecutor.execute(actionParamExtractionPrepareRunnable);
        return actionParamExtractionPrepareRunnable.getTask();
    }

    public Task<Boolean> release() {
        Log.m9289d(TAG, "release()");
        ActionParamExtractionReleaseRunnable actionParamExtractionReleaseRunnable = new ActionParamExtractionReleaseRunnable(this.mServiceExecutor);
        this.mServiceExecutor.execute(actionParamExtractionReleaseRunnable);
        actionParamExtractionReleaseRunnable.getTask().addOnCompleteListener(new C0254l(12, this));
        return actionParamExtractionReleaseRunnable.getTask();
    }
}
