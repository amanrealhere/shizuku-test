package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IOnDeviceService;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class OnDeviceRunnable extends TaskRunnable<Result> {
    private static final String TAG = "OnDeviceRunnable";
    Map<String, String> authHeader;
    LanguageServiceExecutor<IOnDeviceService> mServiceExecutor;

    public OnDeviceRunnable(LanguageServiceExecutor<IOnDeviceService> languageServiceExecutor) {
        this.mServiceExecutor = languageServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            ((IOnDeviceService) this.mServiceExecutor.getService()).unLoadModel();
            this.mSource.setResult((TResult) new Result(new Bundle()));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    public Map<String, String> getAuthHeader() {
        return this.authHeader;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_SIVS_CONFIGURATION";
    }

    public void setAppInfo(AppInfo appInfo) {
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context);
    }
}
