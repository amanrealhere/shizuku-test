package com.samsung.android.sdk.scs.p071ai.image;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class DetectLargestRunnable extends TaskRunnable<Boundary> {
    private static final String TAG = "ScsApi@DetectLargestRunnable";
    Bitmap mBitmap;
    Boundary mLargestBoundary;
    ImageServiceExecutor mServiceExecutor;
    Uri mUri;

    public DetectLargestRunnable(ImageServiceExecutor imageServiceExecutor) {
        this.mServiceExecutor = imageServiceExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        if (this.mUri == null && this.mBitmap == null) {
            Log.m9291e(TAG, "RESULT_MISSING_MANDATORY_FIELD!!!");
            this.mSource.setException(new IllegalArgumentException("input is null"));
            return;
        }
        try {
            Bundle bundle = new Bundle();
            Uri uri = this.mUri;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            } else {
                bundle.putParcelable("bmp", this.mBitmap);
            }
            Bundle bundleDetectLargestBoundary = this.mServiceExecutor.getImageService().detectLargestBoundary(bundle);
            if (bundleDetectLargestBoundary == null) {
                Log.m9291e(TAG, "detectLargestBoundary(). retBundle is null!!");
                this.mSource.setException(new ResultException(5, "retBundle is null"));
                return;
            }
            int i11 = bundleDetectLargestBoundary.getInt("resultCode");
            if (i11 == 1) {
                Boundary rect = Boundary.create().setRect((Rect) bundleDetectLargestBoundary.getParcelable(ImageConst.KEY_RECT));
                this.mLargestBoundary = rect;
                this.mSource.setResult((TResult) rect);
                return;
            }
            Log.m9291e(TAG, "detectLargestBoundary(). Abnormal resultCode!!! resultCode: " + i11);
            if (i11 == 500) {
                this.mSource.setException(new ResultException(500));
            } else {
                this.mSource.setException(new ResultException(StatusCodes.ERROR, Integer.toString(i11)));
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_IMAGE_GET_LARGEST_BOUNDARY";
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setUri(Uri uri) {
        this.mUri = uri;
    }
}
