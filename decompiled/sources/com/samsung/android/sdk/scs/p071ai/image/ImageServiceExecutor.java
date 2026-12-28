package com.samsung.android.sdk.scs.p071ai.image;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.samsung.android.scs.p069ai.sdkcommon.image.IImageService;
import com.samsung.android.sdk.scs.base.connection.ServiceExecutor;
import com.samsung.android.sdk.scs.base.utils.ConnectionHelper;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class ImageServiceExecutor extends ServiceExecutor {
    private static final String TAG = "ScsApi@ImageServiceExecutor";
    private IBinder.DeathRecipient deathRecipient;
    private IImageService mImageService;

    public ImageServiceExecutor(Context context) {
        super(context, 1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.deathRecipient = new IBinder.DeathRecipient() { // from class: com.samsung.android.sdk.scs.ai.image.ImageServiceExecutor.1
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                Log.m9289d(ImageServiceExecutor.TAG, "binderDied deathRecipient callback");
                ImageServiceExecutor.this.mImageService.asBinder().unlinkToDeath(ImageServiceExecutor.this.deathRecipient, 0);
            }
        };
    }

    public IImageService getImageService() {
        return this.mImageService;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.ServiceExecutor
    public Intent getServiceIntent() {
        return ConnectionHelper.getVisionServiceIntent();
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onConnected(ComponentName componentName, IBinder iBinder) {
        Log.m9289d(TAG, "onServiceConnected");
        IImageService iImageServiceAsInterface = IImageService.Stub.asInterface(iBinder);
        this.mImageService = iImageServiceAsInterface;
        try {
            iImageServiceAsInterface.asBinder().linkToDeath(this.deathRecipient, 0);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "RemoteException");
            e2.printStackTrace();
        }
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onDisconnected(ComponentName componentName) {
        Log.m9289d(TAG, "onServiceDisconnected " + componentName);
        this.mImageService = null;
    }
}
