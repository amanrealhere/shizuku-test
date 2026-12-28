package com.samsung.android.sdk.scs.p071ai.core;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ActionParamExtractionReleaseRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "ActionParamExtractionReleaseRunnable";
    private final ExtensionServiceExecutor mServiceExecutor;

    public ActionParamExtractionReleaseRunnable(ExtensionServiceExecutor extensionServiceExecutor) {
        this.mServiceExecutor = extensionServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(TAG, "release runnable execute");
        try {
            this.mServiceExecutor.getExtensionService().release(1000);
            this.mSource.setResult((TResult) Boolean.TRUE);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "Exception : " + e2);
            throw new RuntimeException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_ACTION_PARAM_EXTRACTION";
    }
}
