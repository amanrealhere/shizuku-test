package com.samsung.android.sdk.scs.p071ai.core;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.aicore.sdkcommon.IOnDeviceService;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.visual.VisualErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public class IntentQueryInferenceRunnable extends TaskRunnable<IntentQueryResult> {
    private static final String TAG = "IntentQueryInferenceRunnable";
    private String mFeature;
    private String mInputArg;
    private final ExtensionServiceExecutor mServiceExecutor;
    private final Bundle mRequestBundle = new Bundle();
    private int mMode = 1000;

    public IntentQueryInferenceRunnable(ExtensionServiceExecutor extensionServiceExecutor) {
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
        IntentQueryResult intentQueryResult = new IntentQueryResult();
        int i11 = bundle.getInt("resultCode");
        intentQueryResult.setResult(i11);
        if (i11 == 1) {
            intentQueryResult.setBundle(bundle);
            this.mSource.setResult((TResult) intentQueryResult);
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
        String str = TAG;
        Log.m9289d(str, "IntentQueryGenerateRunnable execute()");
        if (getFeatureName() == null || getBundle() == null) {
            AbstractC2834b.m8504u(700, this.mSource);
            return;
        }
        IOnDeviceService extensionService = this.mServiceExecutor.getExtensionService();
        if (extensionService == null) {
            Log.m9291e(str, "execute(). service is not connected!!");
            AbstractC2834b.m8505v(500, "service is not connected", this.mSource);
            return;
        }
        try {
            ExtensionParamUtils.transformBitmapsInBundle(getBundle());
            ExtensionParamUtils.setBundleFeature(getBundle(), getFeature());
            ExtensionParamUtils.setBundleInputArg(getBundle(), getInputArg());
            ExtensionParamUtils.setBundleTaskId(getBundle(), getTask().getTaskId());
            setResult(extensionService.generate(getMode(), new Bundle(getBundle())));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    public Bundle getBundle() {
        return this.mRequestBundle;
    }

    public String getFeature() {
        return this.mFeature;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_INTENT_QUERY";
    }

    public String getInputArg() {
        return this.mInputArg;
    }

    public void setBundle(Bundle bundle) {
        this.mRequestBundle.putAll(bundle);
    }

    public void setFeature(String str) {
        this.mFeature = str;
    }

    public void setInputArg(String str) {
        this.mInputArg = str;
    }

    public void setInputData(Bundle bundle) {
        setBundle(bundle);
    }
}
