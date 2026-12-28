package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class C2paClientClearAllManifestsFromCacheRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "C2paClientSaveManifestsToCacheRunnable";
    String mParentPath;
    private final C2paServiceExecutor mServiceExecutor;

    public C2paClientClearAllManifestsFromCacheRunnable(C2paServiceExecutor c2paServiceExecutor) {
        this.mServiceExecutor = c2paServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9289d(TAG, "execute clearAllManifestsFromCache()");
        try {
            this.mServiceExecutor.getC2PAService().clearAllManifestsFromCache();
            this.mSource.setResult((TResult) Boolean.TRUE);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_C2PA";
    }

    public String getParentPath() {
        return this.mParentPath;
    }

    public void setParentPath(String str) {
        this.mParentPath = str;
    }
}
