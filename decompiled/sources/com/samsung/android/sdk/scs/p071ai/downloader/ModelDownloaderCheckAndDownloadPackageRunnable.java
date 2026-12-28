package com.samsung.android.sdk.scs.p071ai.downloader;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ModelDownloaderCheckAndDownloadPackageRunnable extends TaskRunnable<Integer> {
    private static final String TAG = "ModelDownloaderCheckAndDownloadPackageRunnable";
    private boolean mCheckOnly;
    private boolean mLaunchStore;
    private String mPackageName;
    private final ModelDownloaderExecutor mServiceExecutor;

    public ModelDownloaderCheckAndDownloadPackageRunnable(ModelDownloaderExecutor modelDownloaderExecutor) {
        this.mServiceExecutor = modelDownloaderExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        String str = TAG;
        Log.m9293i(str, "execute");
        try {
            int iCheckAndDownload = this.mServiceExecutor.getDownloadService().checkAndDownload(ModelDownloader.MODEL_FEATURE_LITERT, new String[]{this.mPackageName}, this.mCheckOnly, this.mLaunchStore);
            Log.m9289d(str, "execute: result=" + iCheckAndDownload);
            if (iCheckAndDownload == 0) {
                throw new RemoteException("Non-existent interface");
            }
            if (iCheckAndDownload > 9000) {
                iCheckAndDownload -= 10000;
            }
            this.mSource.setResult((TResult) Integer.valueOf(iCheckAndDownload));
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "execute: " + e2);
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_DOWNLOAD";
    }

    public void setParameter(String str, boolean z9, boolean z11) {
        this.mPackageName = str;
        this.mCheckOnly = z9;
        this.mLaunchStore = z11;
    }
}
