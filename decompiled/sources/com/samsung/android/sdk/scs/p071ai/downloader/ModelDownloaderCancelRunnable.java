package com.samsung.android.sdk.scs.p071ai.downloader;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ModelDownloaderCancelRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "ModelDownloaderCancelRunnable";
    private final ModelDownloaderCoreExecutor mServiceExecutor;
    private String mTaskId = null;

    public ModelDownloaderCancelRunnable(ModelDownloaderCoreExecutor modelDownloaderCoreExecutor) {
        this.mServiceExecutor = modelDownloaderCoreExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(TAG, "execute");
        try {
            if (this.mServiceExecutor.getDownloadService().cancel(this.mTaskId)) {
                this.mSource.setResult((TResult) Boolean.TRUE);
                return;
            }
            this.mSource.setException(new Exception("Task ID not exists: " + this.mTaskId));
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "Exception : " + e2);
            throw new RuntimeException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_DOWNLOAD";
    }

    public void setParameters(String str) {
        this.mTaskId = str;
    }
}
