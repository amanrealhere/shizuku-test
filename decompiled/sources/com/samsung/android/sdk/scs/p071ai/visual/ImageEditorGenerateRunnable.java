package com.samsung.android.sdk.scs.p071ai.visual;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.gateway.imageeditor.ImageEditorGateway;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ImageEditorGenerateRunnable extends TaskRunnable<ImageEditorResult> {
    private static final String TAG = "ImageEditorGenerateRunnable";
    private VisualAppInfo mAppInfo;
    private final int mMode;
    private final Bundle mRequestBundle = new Bundle();
    private final AiServiceExecutor<? extends IInterface> mServiceExecutor;

    public ImageEditorGenerateRunnable(AiServiceExecutor<? extends IInterface> aiServiceExecutor, int i11) {
        this.mServiceExecutor = aiServiceExecutor;
        this.mMode = i11;
    }

    private void integrateSingleOutputToList(Bundle bundle) {
        Parcelable parcelable;
        if (bundle.containsKey(ImageConst.KEY_PARAM_OUTPUT_BITMAP) && (parcelable = bundle.getParcelable(ImageConst.KEY_PARAM_OUTPUT_BITMAP)) != null) {
            ArrayList<? extends Parcelable> parcelableArrayList = bundle.containsKey(ImageEditorConst.KEY_PARAM_OUTPUT_BITMAP_LIST) ? bundle.getParcelableArrayList(ImageEditorConst.KEY_PARAM_OUTPUT_BITMAP_LIST) : null;
            if (parcelableArrayList == null) {
                parcelableArrayList = new ArrayList<>();
            }
            parcelableArrayList.add(parcelable);
            bundle.putParcelableArrayList(ImageEditorConst.KEY_PARAM_OUTPUT_BITMAP_LIST, parcelableArrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void setResult(Bundle bundle) {
        if (bundle == null) {
            Log.m9291e(TAG, "generate(). retBundle is null!!");
            AbstractC2834b.m8505v(5, "retBundle is null", this.mSource);
            return;
        }
        ImageEditorResult imageEditorResult = new ImageEditorResult();
        int i11 = bundle.getInt("resultCode");
        imageEditorResult.setResult(i11);
        if (i11 == 1) {
            integrateSingleOutputToList(bundle);
            imageEditorResult.setBundle(bundle);
            this.mSource.setResult((TResult) imageEditorResult);
            return;
        }
        AbstractC2834b.m8506w(i11, "generate(). Abnormal resultCode!!! resultCode: ", TAG);
        if (i11 == 500) {
            AbstractC2834b.m8504u(500, this.mSource);
            return;
        }
        this.mSource.setException(new VisualResultErrorException(bundle.getInt("errorCode", VisualErrorCode.NOT_SPECIFIED.getCode()), bundle.getString("errorMessage", "")));
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9289d(TAG, "generate()");
        if (getBundle() == null) {
            AbstractC2834b.m8504u(700, this.mSource);
            return;
        }
        try {
            ImageEditorParamUtils.toBundle(getBundle(), this.mAppInfo);
            ImageEditorParamUtils.transformBitmapsInBundle(getBundle());
            getBundle().putString("taskId", getTask().getTaskId());
            setResult(new ImageEditorGateway(this.mServiceExecutor).generate(getMode(), new Bundle(getBundle())));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    public Bundle getBundle() {
        return this.mRequestBundle;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return ImageEditorParamUtils.getFeatureName(getMode(), this.mServiceExecutor.getServiceType(), getBundle());
    }

    public int getMode() {
        return this.mMode;
    }

    public void setAppInfo(VisualAppInfo visualAppInfo) {
        this.mAppInfo = visualAppInfo;
    }

    public void setBundle(Bundle bundle) {
        this.mRequestBundle.putAll(bundle);
    }
}
