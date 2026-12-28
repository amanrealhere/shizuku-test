package com.samsung.android.sdk.scs.p071ai.visual;

import af.C0254l;
import android.content.Context;
import android.os.Bundle;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class WallpaperGenerator {
    private static final String TAG = "ScsApi@WallpaperGenerator";
    private final WallpaperServiceExecutor mCancelServiceExecutor;
    private final WallpaperServiceExecutor mMainServiceExecutor;

    public WallpaperGenerator(Context context) {
        Log.m9289d(TAG, "WallpaperGenerator");
        this.mMainServiceExecutor = new WallpaperServiceExecutor(context);
        this.mCancelServiceExecutor = new WallpaperServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0(Task task) {
        this.mMainServiceExecutor.deInit();
        this.mCancelServiceExecutor.deInit();
    }

    public Task<Boolean> cancel(String str) {
        Log.m9289d(TAG, "cancel()");
        WallpaperCancelRunnable wallpaperCancelRunnable = new WallpaperCancelRunnable(this.mCancelServiceExecutor);
        wallpaperCancelRunnable.setTaskId(str);
        this.mCancelServiceExecutor.execute(wallpaperCancelRunnable);
        return wallpaperCancelRunnable.getTask();
    }

    public Task<WallpaperResult> generate(Bundle bundle) {
        Log.m9289d(TAG, "generate()");
        WallpaperGenerateRunnable wallpaperGenerateRunnable = new WallpaperGenerateRunnable(this.mMainServiceExecutor);
        wallpaperGenerateRunnable.setBundle(bundle);
        this.mMainServiceExecutor.execute(wallpaperGenerateRunnable);
        return wallpaperGenerateRunnable.getTask();
    }

    public Task<Boolean> prepare() {
        Log.m9289d(TAG, "prepare()");
        WallpaperPrepareRunnable wallpaperPrepareRunnable = new WallpaperPrepareRunnable(this.mMainServiceExecutor);
        this.mMainServiceExecutor.execute(wallpaperPrepareRunnable);
        return wallpaperPrepareRunnable.getTask();
    }

    public Task<Boolean> release() {
        Log.m9289d(TAG, "release()");
        WallpaperReleaseRunnable wallpaperReleaseRunnable = new WallpaperReleaseRunnable(this.mMainServiceExecutor);
        this.mMainServiceExecutor.execute(wallpaperReleaseRunnable);
        wallpaperReleaseRunnable.getTask().addOnCompleteListener(new C0254l(16, this));
        return wallpaperReleaseRunnable.getTask();
    }
}
