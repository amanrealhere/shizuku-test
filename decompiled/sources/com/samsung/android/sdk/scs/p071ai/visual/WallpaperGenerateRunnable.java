package com.samsung.android.sdk.scs.p071ai.visual;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;

/* JADX INFO: loaded from: classes2.dex */
public class WallpaperGenerateRunnable extends TaskRunnable<WallpaperResult> {
    private static final String TAG = "WallpaperGenerateRunnable";
    private Bitmap mAlphaBitmap;
    private Bitmap mInputBitmap;
    private Bundle mInputBundle;
    private String mInputType;
    private int mPriority;
    private final WallpaperServiceExecutor mServiceExecutor;
    private String mTime;
    private String mWeather;

    public WallpaperGenerateRunnable(WallpaperServiceExecutor wallpaperServiceExecutor) {
        this.mServiceExecutor = wallpaperServiceExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void setResult(Bundle bundle) {
        if (bundle == null) {
            Log.m9291e(TAG, "generate(). retBundle is null!!");
            AbstractC2834b.m8505v(5, "retBundle is null", this.mSource);
            return;
        }
        WallpaperResult wallpaperResult = new WallpaperResult();
        int i11 = bundle.getInt("resultCode");
        wallpaperResult.setResult(i11);
        if (i11 == 1) {
            wallpaperResult.setBundle(bundle);
            this.mSource.setResult((TResult) wallpaperResult);
            return;
        }
        AbstractC2834b.m8506w(i11, "generate(). Abnormal resultCode!!! resultCode: ", TAG);
        if (i11 == 500) {
            AbstractC2834b.m8504u(500, this.mSource);
        } else {
            this.mSource.setException(new ResultException(StatusCodes.ERROR, Integer.toString(i11)));
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            if (getBundle() == null && this.mInputBitmap == null) {
                this.mSource.setException(new ResultException(700));
                return;
            }
            if (getBundle() == null) {
                Bundle bundle = new Bundle();
                bundle.putString(ImageConst.KEY_PARAM_TIME, this.mTime);
                bundle.putString(ImageConst.KEY_PARAM_WEATHER, this.mWeather);
                bundle.putInt("priority", this.mPriority);
                bundle.putString("inputType", this.mInputType);
                bundle.putParcelable("inputBitmap", this.mInputBitmap);
                bundle.putParcelable("alphaBitmap", this.mAlphaBitmap);
                setBundle(bundle);
            }
            Log.m9289d(TAG, "execute(), mInputType : " + getBundle().getString("inputType"));
            getBundle().putString("taskId", getTask().getTaskId());
            ImageEditorParamUtils.transformBitmapsInBundle(getBundle());
            setResult(this.mServiceExecutor.getWallpaperService().generate(new Bundle(getBundle())));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    public Bundle getBundle() {
        return this.mInputBundle;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_WALLPAPER";
    }

    public void setBundle(Bundle bundle) {
        this.mInputBundle = bundle;
    }

    public void setInBitmap(Bitmap bitmap, Bitmap bitmap2, String str, String str2, int i11) {
        this.mInputBitmap = bitmap;
        this.mAlphaBitmap = bitmap2;
        this.mTime = str;
        this.mWeather = str2;
        this.mPriority = i11;
        this.mInputType = "bitmap";
    }
}
