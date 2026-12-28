package com.samsung.android.sdk.scs.p071ai.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.samsung.android.aicore.sdkcommon.IOnDeviceService;
import com.samsung.android.sdk.scs.base.connection.ServiceExecutor;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.BaseConstants;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class ExtensionServiceExecutor extends ServiceExecutor {
    private static final String TAG = "CoreServiceExecutor";
    public final Context context;
    private final IBinder.DeathRecipient deathRecipient;
    private volatile IOnDeviceService onDeviceService;

    public ExtensionServiceExecutor(Context context) {
        super(context, 1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.deathRecipient = new IBinder.DeathRecipient() { // from class: com.samsung.android.sdk.scs.ai.core.ExtensionServiceExecutor.1
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                Log.m9289d(ExtensionServiceExecutor.TAG, "binderDied deathRecipient callback");
                IOnDeviceService iOnDeviceService = ExtensionServiceExecutor.this.onDeviceService;
                ExtensionServiceExecutor.this.onDeviceService = null;
                if (iOnDeviceService != null) {
                    iOnDeviceService.asBinder().unlinkToDeath(ExtensionServiceExecutor.this.deathRecipient, 0);
                }
            }
        };
        this.context = context.getApplicationContext();
    }

    public IOnDeviceService getExtensionService() {
        return this.onDeviceService;
    }

    public IOnDeviceService getService() {
        return this.onDeviceService;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.ServiceExecutor
    public Intent getServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_ON_DEVICE_SERVICE);
        intent.setPackage(Feature.getQueryService(this.context, intent, BaseConstants.PACKAGE_INFO.PACKAGE_AICORE_SERVICES));
        return intent;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onConnected(ComponentName componentName, IBinder iBinder) {
        Log.m9289d(TAG, "onServiceConnected");
        IOnDeviceService iOnDeviceServiceAsInterface = IOnDeviceService.Stub.asInterface(iBinder);
        this.onDeviceService = iOnDeviceServiceAsInterface;
        try {
            iOnDeviceServiceAsInterface.asBinder().linkToDeath(this.deathRecipient, 0);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "linkToDeath failed. " + e2.getMessage());
        }
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public void onDisconnected(ComponentName componentName) {
        this.onDeviceService = null;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.ServiceExecutor
    public boolean supportsGatewaySession() {
        return true;
    }
}
