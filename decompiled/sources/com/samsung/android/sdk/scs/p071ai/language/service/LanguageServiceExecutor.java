package com.samsung.android.sdk.scs.p071ai.language.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.connection.ServiceExecutor;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.BaseConstants;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class LanguageServiceExecutor<T extends IInterface> extends ServiceExecutor {
    public final Context context;
    private final IBinder.DeathRecipient deathRecipient;
    private IBinder linkedBinder;
    private T service;
    private final String serviceAction;
    private final Function<IBinder, T> serviceFactory;
    private final String tag;

    public LanguageServiceExecutor(Context context, String str, String str2, Function<IBinder, T> function) {
        super(context, 1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.deathRecipient = new IBinder.DeathRecipient() { // from class: com.samsung.android.sdk.scs.ai.language.service.LanguageServiceExecutor.1
            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                Log.m9289d(LanguageServiceExecutor.this.tag, "binderDied deathRecipient callback");
                LanguageServiceExecutor.this.unlinkToDeath();
                LanguageServiceExecutor.this.setService(null);
            }
        };
        this.context = context.getApplicationContext();
        this.tag = str;
        this.serviceAction = str2;
        this.serviceFactory = function;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void unlinkToDeath() {
        IBinder iBinder = this.linkedBinder;
        if (iBinder == null) {
            return;
        }
        iBinder.unlinkToDeath(this.deathRecipient, 0);
        this.linkedBinder = null;
    }

    public <R> Task<R> executeRequest(LlmServiceRunnable<R> llmServiceRunnable) throws Throwable {
        boolean z9;
        try {
            execute(llmServiceRunnable);
            try {
                return llmServiceRunnable.getTask();
            } catch (Throwable th2) {
                th = th2;
                z9 = true;
                if (!z9) {
                    llmServiceRunnable.closeResources();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            z9 = false;
        }
    }

    public synchronized T getService() {
        return this.service;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.ServiceExecutor
    public Intent getServiceIntent() {
        Intent intent = new Intent(this.serviceAction);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_SIVS_SERVICES);
        return intent;
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public synchronized void onConnected(ComponentName componentName, IBinder iBinder) {
        Log.m9289d(this.tag, "onServiceConnected");
        unlinkToDeath();
        setService(this.serviceFactory.apply(iBinder));
        if (getService() == null) {
            Log.m9291e(this.tag, "Service is null");
            return;
        }
        IBinder iBinderAsBinder = getService().asBinder();
        try {
            iBinderAsBinder.linkToDeath(this.deathRecipient, 0);
            this.linkedBinder = iBinderAsBinder;
        } catch (RemoteException e2) {
            Log.m9291e(this.tag, "RemoteException");
            e2.printStackTrace();
        }
    }

    @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
    public synchronized void onDisconnected(ComponentName componentName) {
        unlinkToDeath();
        setService(null);
    }

    public synchronized void setService(T t5) {
        this.service = t5;
    }
}
