package com.samsung.android.sdk.scs.p071ai.visual;

import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class WallpaperReleaseRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "WallpaperReleaseRunnable";
    WallpaperServiceExecutor mServiceExecutor;

    public WallpaperReleaseRunnable(WallpaperServiceExecutor wallpaperServiceExecutor) {
        this.mServiceExecutor = wallpaperServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(TAG, "execute");
        try {
            this.mServiceExecutor.getWallpaperService().release();
            this.mSource.setResult((TResult) Boolean.TRUE);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "Exception : " + e2);
            throw new RuntimeException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_WALLPAPER";
    }
}
