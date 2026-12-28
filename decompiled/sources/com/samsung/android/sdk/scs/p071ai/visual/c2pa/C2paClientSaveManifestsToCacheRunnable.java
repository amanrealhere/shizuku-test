package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.ParcelFileDescriptor;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class C2paClientSaveManifestsToCacheRunnable extends TaskRunnable<String> {
    private static final String TAG = "C2paClientSaveManifestsToCacheRunnable";
    private final C2paServiceExecutor mServiceExecutor;
    String mfilePath;

    public C2paClientSaveManifestsToCacheRunnable(C2paServiceExecutor c2paServiceExecutor) {
        this.mServiceExecutor = c2paServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9289d(TAG, "execute saveManifestsToCache()");
        try {
            try {
                String str = this.mfilePath;
                if (str == null) {
                    throw new NullPointerException("File path is NULL");
                }
                String fileExtension = C2paUtils.getFileExtension(str);
                ParcelFileDescriptor parcelFileDescriptor = C2paUtils.getParcelFileDescriptor(this.mfilePath, 268435456);
                if (parcelFileDescriptor == null || fileExtension == null) {
                    throw new NullPointerException("Target PFD/Extension is NULL");
                }
                this.mSource.setResult((TResult) this.mServiceExecutor.getC2PAService().saveManifestsToCacheWithPfd(new C2paParam.SaveToCacheParamBuilder().setPfd(parcelFileDescriptor).setExtensionType(fileExtension).setFilePath(this.mfilePath).build()));
                C2paUtils.closePfd(parcelFileDescriptor);
            } catch (Exception e2) {
                e2.printStackTrace();
                this.mSource.setException(e2);
                C2paUtils.closePfd(null);
            }
        } catch (Throwable th2) {
            C2paUtils.closePfd(null);
            throw th2;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_C2PA";
    }

    public void setFilePath(String str) {
        this.mfilePath = str;
    }
}
