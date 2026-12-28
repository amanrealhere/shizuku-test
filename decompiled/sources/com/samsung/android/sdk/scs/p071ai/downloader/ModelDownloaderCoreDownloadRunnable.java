package com.samsung.android.sdk.scs.p071ai.downloader;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.visual.p074ai.sdkcommon.IDownloadCallback;

/* JADX INFO: loaded from: classes2.dex */
public class ModelDownloaderCoreDownloadRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "ModelDownloaderCoreDownloadRunnable";
    private final ModelDownloaderCoreExecutor mServiceExecutor;
    private String mName = null;
    private final IDownloadCallback.Stub mCallback = new IDownloadCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.downloader.ModelDownloaderCoreDownloadRunnable.1
        @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadCallback
        public void onError(String str, String str2) throws RemoteException {
            ModelDownloaderCoreDownloadRunnable.this.mServiceExecutor.removeCallback(str);
            Log.m9289d(ModelDownloaderCoreDownloadRunnable.TAG, "removeCallback: " + str + " : " + str2);
            ((TaskRunnable) ModelDownloaderCoreDownloadRunnable.this).mSource.setException(new Exception(str2));
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadCallback
        public void onSuccess(String str) throws RemoteException {
            ModelDownloaderCoreDownloadRunnable.this.mServiceExecutor.removeCallback(str);
            Log.m9289d(ModelDownloaderCoreDownloadRunnable.TAG, "removeCallback: " + str);
            ((TaskRunnable) ModelDownloaderCoreDownloadRunnable.this).mSource.setResult(Boolean.TRUE);
        }
    };

    public ModelDownloaderCoreDownloadRunnable(ModelDownloaderCoreExecutor modelDownloaderCoreExecutor) {
        this.mServiceExecutor = modelDownloaderCoreExecutor;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        String str = TAG;
        Log.m9293i(str, "execute");
        try {
            String taskId = this.mSource.getTask().getTaskId();
            this.mServiceExecutor.getDownloadService().download(this.mName, taskId, this.mCallback);
            this.mServiceExecutor.addCallback(taskId, this.mCallback);
            Log.m9289d(str, "addCallback: " + taskId);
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
        this.mName = str;
    }
}
