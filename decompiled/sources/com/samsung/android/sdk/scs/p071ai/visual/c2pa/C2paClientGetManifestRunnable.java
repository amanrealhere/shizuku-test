package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public class C2paClientGetManifestRunnable extends TaskRunnable<C2paResult> {
    private static final String TAG = "C2paClientGetManifestRunnable";
    private C2paManifestsCallback mCallback = new C2paManifestsCallback() { // from class: com.samsung.android.sdk.scs.ai.visual.c2pa.C2paClientGetManifestRunnable.1
        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
        public void onError(String str) throws RemoteException {
            ((TaskRunnable) C2paClientGetManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(false).setError(str).build());
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
        public void onResult(String str, boolean z9, boolean z11) throws RemoteException {
            ((TaskRunnable) C2paClientGetManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(true).setTrusted(z9).setCompleted(z11).setManifestResult(str).build());
        }
    };
    private String mFilePath;
    private final C2paServiceExecutor mServiceExecutor;

    public C2paClientGetManifestRunnable(C2paServiceExecutor c2paServiceExecutor) {
        this.mServiceExecutor = c2paServiceExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closePfds(ParcelFileDescriptor parcelFileDescriptor) {
        C2paUtils.closePfd(parcelFileDescriptor);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9289d(TAG, "execute getManifestsAsString()");
        try {
            String str = this.mFilePath;
            if (str == null) {
                throw new NullPointerException("File path is NULL");
            }
            String fileExtension = C2paUtils.getFileExtension(str);
            final ParcelFileDescriptor parcelFileDescriptor = C2paUtils.getParcelFileDescriptor(this.mFilePath, 268435456);
            if (parcelFileDescriptor == null || fileExtension == null) {
                throw new NullPointerException("Target PFD/Extension is NULL");
            }
            this.mServiceExecutor.getC2PAService().getManifestsAsStringWithPfd(new C2paParam.ExtractParamBuilder().setPfd(parcelFileDescriptor).setExtensionType(fileExtension).setFilePath(this.mFilePath).build(), new C2paManifestsCallback() { // from class: com.samsung.android.sdk.scs.ai.visual.c2pa.C2paClientGetManifestRunnable.2
                @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
                public void onError(String str2) {
                    Log.m9291e(C2paClientGetManifestRunnable.TAG, "getManifestsAsStringWithPfd onError: " + str2);
                    try {
                        ((TaskRunnable) C2paClientGetManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(false).setError(str2).build());
                    } finally {
                        Log.m9289d(C2paClientGetManifestRunnable.TAG, "Closing PFDs after onError");
                        C2paClientGetManifestRunnable.this.closePfds(parcelFileDescriptor);
                    }
                }

                @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
                public void onResult(String str2, boolean z9, boolean z11) {
                    Log.m9289d(C2paClientGetManifestRunnable.TAG, "getManifestsAsStringWithPfd onResult()");
                    try {
                        ((TaskRunnable) C2paClientGetManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(true).setTrusted(z9).setCompleted(z11).setManifestResult(str2).build());
                    } finally {
                        Log.m9289d(C2paClientGetManifestRunnable.TAG, "Closing PFDs after onResult");
                        C2paClientGetManifestRunnable.this.closePfds(parcelFileDescriptor);
                    }
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
            closePfds(null);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_C2PA";
    }

    public void setFilePath(String str) {
        this.mFilePath = str;
    }
}
