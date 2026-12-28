package com.samsung.android.sdk.scs.p071ai.visual;

import android.os.IInterface;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.gateway.imageeditor.ImageEditorGateway;

/* JADX INFO: loaded from: classes2.dex */
public class ImageEditorPrepareRunnable extends TaskRunnable<Boolean> {
    private static final String TAG = "ImageEditorPrepareRunnable";
    private final int mMode;
    final AiServiceExecutor<? extends IInterface> mServiceExecutor;

    public ImageEditorPrepareRunnable(AiServiceExecutor<? extends IInterface> aiServiceExecutor, int i11) {
        this.mServiceExecutor = aiServiceExecutor;
        this.mMode = i11;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(TAG, "execute");
        try {
            new ImageEditorGateway(this.mServiceExecutor).prepare(getMode());
            this.mSource.setResult((TResult) Boolean.TRUE);
        } catch (RemoteException e2) {
            Log.m9291e(TAG, "Exception : " + e2);
            throw new RuntimeException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return ImageEditorParamUtils.getFeatureName(getMode(), this.mServiceExecutor.getServiceType());
    }

    public int getMode() {
        return this.mMode;
    }
}
