package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService;

/* JADX INFO: loaded from: classes2.dex */
public final class SpacCancelRunnable extends TaskRunnable<Boolean> {
    private final String requestId;
    private final LanguageServiceExecutor<ISpacClientService> serviceExecutor;

    public SpacCancelRunnable(LanguageServiceExecutor<ISpacClientService> languageServiceExecutor, String str) {
        this.serviceExecutor = languageServiceExecutor;
        this.requestId = str;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        ISpacClientService iSpacClientService = (ISpacClientService) this.serviceExecutor.getService();
        if (iSpacClientService == null) {
            this.serviceExecutor.deInit();
            throw new ResultException(5, "SPAC client service is not connected");
        }
        try {
            int iCancel = iSpacClientService.cancel(this.requestId);
            if (iCancel == 0) {
                this.mSource.setResult((TResult) Boolean.TRUE);
                return;
            }
            if (iCancel == 1 || iCancel == 2) {
                this.mSource.setResult((TResult) Boolean.FALSE);
            } else if (iCancel != 3) {
                this.mSource.setException(new ResultException(500, "Unknown SPAC cancel result"));
            } else {
                this.mSource.setException(new ResultException(700, "Invalid SPAC request ID"));
            }
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_SIS_SPAC_CLIENT";
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable, java.lang.Runnable
    public void run() {
        Thread.interrupted();
        super.run();
    }
}
