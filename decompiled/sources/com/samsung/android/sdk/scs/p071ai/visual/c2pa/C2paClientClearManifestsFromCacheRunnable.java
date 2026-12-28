package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class C2paClientClearManifestsFromCacheRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "C2paClientSaveManifestsToCacheRunnable";
    String mParentPath;
    private final C2paServiceExecutor mServiceExecutor;

    public C2paClientClearManifestsFromCacheRunnable(C2paServiceExecutor c2paServiceExecutor) {
        this.mServiceExecutor = c2paServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9289d(TAG, "execute clearManifestsFromCache()");
        try {
            this.mSource.setResult((TResult) Boolean.valueOf(this.mServiceExecutor.getC2PAService().clearManifestsFromCache(this.mParentPath)));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_C2PA";
    }

    public void setFilePath(String str) {
        this.mParentPath = str;
    }
}
