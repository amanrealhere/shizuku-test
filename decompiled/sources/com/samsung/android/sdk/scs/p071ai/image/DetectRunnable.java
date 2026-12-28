package com.samsung.android.sdk.scs.p071ai.image;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.image.localization.BoundaryInternal;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DetectRunnable extends TaskRunnable<List<Boundary>> {
    private static final String TAG = "ScsApi@DetectLargestRunnable";
    Bitmap mBitmap;
    List<Boundary> mBoundaryList;
    ImageServiceExecutor mServiceExecutor;
    Uri mUri;

    public DetectRunnable(ImageServiceExecutor imageServiceExecutor) {
        this.mServiceExecutor = imageServiceExecutor;
    }

    private void generateResult(List<BoundaryInternal> list) {
        for (BoundaryInternal boundaryInternal : list) {
            if (boundaryInternal.getChildBlocks() != null) {
                generateResult(boundaryInternal.getChildBlocks());
            }
            this.mBoundaryList.add(Boundary.create().setRect(boundaryInternal.getBlockRect()).setType(BoundaryType.get(boundaryInternal.getBlockType())));
        }
    }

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
            Bundle bundleDetectBoundaries = this.mServiceExecutor.getImageService().detectBoundaries(bundle);
            if (bundleDetectBoundaries == null) {
                Log.m9291e(TAG, "detectBoundaries(). retBundle is null!!");
                this.mSource.setException(new ResultException(5, "retBundle is null"));
                return;
            }
            bundleDetectBoundaries.setClassLoader(BoundaryInternal.class.getClassLoader());
            int i11 = bundleDetectBoundaries.getInt("resultCode");
            if (i11 == 1) {
                ArrayList parcelableArrayList = bundleDetectBoundaries.getParcelableArrayList(ImageConst.KEY_BOUNDARY_LIST);
                this.mBoundaryList = new ArrayList();
                generateResult(parcelableArrayList);
                this.mSource.setResult((TResult) this.mBoundaryList);
                return;
            }
            Log.m9291e(TAG, "detectBoundaries(). Abnormal resultCode!!! resultCode: " + i11);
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
        return "FEATURE_IMAGE_GET_BOUNDARIES";
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setUri(Uri uri) {
        this.mUri = uri;
    }
}
