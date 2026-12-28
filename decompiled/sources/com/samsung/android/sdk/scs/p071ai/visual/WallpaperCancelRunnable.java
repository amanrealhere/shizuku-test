package com.samsung.android.sdk.scs.p071ai.visual;

import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class WallpaperCancelRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "WallpaperCancelRunnable";
    WallpaperServiceExecutor mServiceExecutor;
    private String mTaskId;

    public WallpaperCancelRunnable(WallpaperServiceExecutor wallpaperServiceExecutor) {
        this.mServiceExecutor = wallpaperServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void setResult(Bundle bundle) {
        if (bundle == null) {
            Log.m9291e(TAG, "generate(). retBundle is null!!");
            AbstractC2834b.m8505v(5, "retBundle is null", this.mSource);
            return;
        }
        int i11 = bundle.getInt("resultCode");
        if (i11 == 1) {
            this.mSource.setResult((TResult) Boolean.TRUE);
            return;
        }
        AbstractC2834b.m8506w(i11, "cancel(). Abnormal resultCode!!! resultCode: ", TAG);
        if (i11 == 500) {
            AbstractC2834b.m8504u(500, this.mSource);
        } else {
            this.mSource.setException(new ResultException(StatusCodes.ERROR, Integer.toString(i11)));
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(TAG, "execute");
        try {
            Bundle bundle = new Bundle();
            bundle.putString("taskId", this.mTaskId);
            setResult(this.mServiceExecutor.getWallpaperService().cancel(bundle));
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "Exception : " + e2);
            throw new RuntimeException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_WALLPAPER";
    }

    public void setTaskId(String str) {
        this.mTaskId = str;
    }
}
