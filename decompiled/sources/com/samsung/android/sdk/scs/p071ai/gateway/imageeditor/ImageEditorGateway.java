package com.samsung.android.sdk.scs.p071ai.gateway.imageeditor;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.samsung.android.aicore.sdkcommon.IOnDeviceService;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.gateway.aidl.IImageEditorService;

/* JADX INFO: loaded from: classes2.dex */
public class ImageEditorGateway implements IImageEditorService {
    private final AiServiceExecutor<? extends IInterface> mServiceExecutor;

    public ImageEditorGateway(AiServiceExecutor<? extends IInterface> aiServiceExecutor) {
        this.mServiceExecutor = aiServiceExecutor;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.aidl.IImageEditorService
    public Bundle cancel(int i11, Bundle bundle) throws RemoteException {
        return this.mServiceExecutor.getService() instanceof IOnDeviceService ? ((IOnDeviceService) this.mServiceExecutor.getService()).cancel(i11, bundle) : ((com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService) this.mServiceExecutor.getService()).cancel(i11, bundle);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.aidl.IImageEditorService
    public Bundle generate(int i11, Bundle bundle) throws RemoteException {
        return this.mServiceExecutor.getService() instanceof IOnDeviceService ? ((IOnDeviceService) this.mServiceExecutor.getService()).generate(i11, bundle) : ((com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService) this.mServiceExecutor.getService()).generate(i11, bundle);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.aidl.IImageEditorService
    public void prepare(int i11) throws RemoteException {
        if (this.mServiceExecutor.getService() instanceof IOnDeviceService) {
            ((IOnDeviceService) this.mServiceExecutor.getService()).prepare(i11);
        } else {
            ((com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService) this.mServiceExecutor.getService()).prepare(i11);
        }
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.aidl.IImageEditorService
    public void release(int i11) throws RemoteException {
        if (this.mServiceExecutor.getService() instanceof IOnDeviceService) {
            ((IOnDeviceService) this.mServiceExecutor.getService()).release(i11);
        } else {
            ((com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService) this.mServiceExecutor.getService()).release(i11);
        }
    }
}
