package com.samsung.android.sdk.scs.p071ai.downloader;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.connection.ServiceExecutor;
import com.samsung.android.sdk.scs.base.utils.ConnectionHelper;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.visual.p074ai.sdkcommon.cloudcore.IDownloadService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class ModelDownloaderExecutor extends ServiceExecutor {
    private static final String TAG = "ScsApi@ModelDownloaderExecutor";
    private IBinder.DeathRecipient deathRecipient;
    private IDownloadService mDownloadService;

    public ModelDownloaderExecutor(Context context) {
        super(context, 1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.deathRecipient = new IBinder.DeathRecipient() { // from class: com.samsung.android.sdk.scs.ai.downloader.ModelDownloaderExecutor.1
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                Log.m9289d(ModelDownloaderExecutor.TAG, "binderDied deathRecipient callback");
                ModelDownloaderExecutor.this.mDownloadService.asBinder().unlinkToDeath(ModelDownloaderExecutor.this.deathRecipient, 0);
            }
        };
    }

    public IDownloadService getDownloadService() {
        return this.mDownloadService;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.ServiceExecutor
    public Intent getServiceIntent() {
        return ConnectionHelper.getDownloadServiceIntent();
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onConnected(ComponentName componentName, IBinder iBinder) {
        Log.m9289d(TAG, "onServiceConnected");
        IDownloadService iDownloadServiceAsInterface = IDownloadService.Stub.asInterface(iBinder);
        this.mDownloadService = iDownloadServiceAsInterface;
        try {
            iDownloadServiceAsInterface.asBinder().linkToDeath(this.deathRecipient, 0);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "RemoteException");
            e2.printStackTrace();
        }
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onDisconnected(ComponentName componentName) {
        Log.m9289d(TAG, "onServiceDisconnected " + componentName);
        this.mDownloadService = null;
    }
}
