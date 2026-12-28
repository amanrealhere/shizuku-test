package com.samsung.android.sdk.scs.p071ai.core;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.visual.VisualErrorCode;

/* JADX INFO: loaded from: classes2.dex */
class GenericInferenceInferenceRunnable extends TaskRunnable<GenericInferenceResult> {
    private static final String TAG = "GenericInferenceInferenceRunnable";
    private String mFeatureName;
    private final ExtensionServiceExecutor mServiceExecutor;
    private final Bundle mRequestBundle = new Bundle();
    private int mMode = 1000;

    public GenericInferenceInferenceRunnable(ExtensionServiceExecutor extensionServiceExecutor) {
        this.mServiceExecutor = extensionServiceExecutor;
    }

    private int getMode() {
        return this.mMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void setResult(Bundle bundle) {
        if (bundle == null) {
            Log.m9291e(TAG, "generate(). retBundle is null!!");
            AbstractC2834b.m8505v(5, "retBundle is null", this.mSource);
            return;
        }
        bundle.setClassLoader(TaskRunnable.class.getClassLoader());
        GenericInferenceResult genericInferenceResult = new GenericInferenceResult();
        int i11 = bundle.getInt("resultCode");
        genericInferenceResult.setResult(i11);
        if (i11 == 1) {
            genericInferenceResult.setBundle(bundle);
            this.mSource.setResult((TResult) genericInferenceResult);
            return;
        }
        AbstractC2834b.m8506w(i11, "generate(). Abnormal resultCode!!! resultCode: ", TAG);
        if (i11 == 500) {
            AbstractC2834b.m8504u(500, this.mSource);
        } else {
            AbstractC2834b.m8505v(bundle.getInt("errorCode", VisualErrorCode.NOT_SPECIFIED.getCode()), bundle.getString("errorMessage", ""), this.mSource);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        if (getBundle() == null) {
            Log.m9291e(TAG, "invalid input error. bundle is null");
            AbstractC2834b.m8504u(700, this.mSource);
            return;
        }
        try {
            ExtensionParamUtils.transformBitmapsInBundle(getBundle());
            ExtensionParamUtils.setBundleFeature(getBundle(), getFeatureName());
            ExtensionParamUtils.setBundleTaskId(getBundle(), getTask().getTaskId());
            setResult(this.mServiceExecutor.getExtensionService().generate(getMode(), getBundle()));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    public Bundle getBundle() {
        return this.mRequestBundle;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return this.mFeatureName;
    }

    public void setBundle(Bundle bundle) {
        this.mRequestBundle.putAll(bundle);
    }

    public void setFeatureName(String str) {
        this.mFeatureName = str;
    }

    public void setInputData(Bundle bundle) {
        setBundle(bundle);
    }
}
