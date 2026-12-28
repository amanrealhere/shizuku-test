package com.samsung.android.sdk.scs.p071ai.visual;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.connection.ServiceExecutor;
import com.samsung.android.sdk.scs.base.utils.ConnectionHelper;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.visual.p074ai.sdkcommon.IWallpaperService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class WallpaperServiceExecutor extends ServiceExecutor {
    private static final String TAG = "ScsApi@WallpaperServiceExecutor";
    private IBinder.DeathRecipient deathRecipient;
    private IWallpaperService mWallpaperService;

    public WallpaperServiceExecutor(Context context) {
        super(context, 1, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.deathRecipient = new IBinder.DeathRecipient() { // from class: com.samsung.android.sdk.scs.ai.visual.WallpaperServiceExecutor.1
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                Log.m9289d(WallpaperServiceExecutor.TAG, "binderDied deathRecipient callback");
                WallpaperServiceExecutor.this.mWallpaperService.asBinder().unlinkToDeath(WallpaperServiceExecutor.this.deathRecipient, 0);
            }
        };
    }

    @Override // com.samsung.android.sdk.scs.base.connection.ServiceExecutor
    public Intent getServiceIntent() {
        return ConnectionHelper.getWallpaperServiceIntent();
    }

    public IWallpaperService getWallpaperService() {
        return this.mWallpaperService;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onConnected(ComponentName componentName, IBinder iBinder) {
        Log.m9289d(TAG, "onServiceConnected");
        IWallpaperService iWallpaperServiceAsInterface = IWallpaperService.Stub.asInterface(iBinder);
        this.mWallpaperService = iWallpaperServiceAsInterface;
        try {
            iWallpaperServiceAsInterface.asBinder().linkToDeath(this.deathRecipient, 0);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "RemoteException");
            e2.printStackTrace();
        }
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onDisconnected(ComponentName componentName) {
        Log.m9289d(TAG, "onServiceDisconnected " + componentName);
        this.mWallpaperService = null;
    }
}
