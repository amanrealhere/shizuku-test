package com.samsung.android.sdk.scs.p071ai.downloader;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ModelDownloaderDownloadRunnable extends TaskRunnable<Integer> {
    private static final String TAG = "ModelDownloaderDownloadRunnable";
    private String mFeature = null;
    private final ModelDownloaderExecutor mServiceExecutor;

    public ModelDownloaderDownloadRunnable(ModelDownloaderExecutor modelDownloaderExecutor) {
        this.mServiceExecutor = modelDownloaderExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(TAG, "execute");
        try {
            this.mSource.getTask().getTaskId();
            this.mSource.setResult((TResult) Integer.valueOf(this.mServiceExecutor.getDownloadService().downloadModelPackages(this.mFeature)));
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
        this.mFeature = str;
    }
}
