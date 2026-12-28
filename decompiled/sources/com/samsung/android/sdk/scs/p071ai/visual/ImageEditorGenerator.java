package com.samsung.android.sdk.scs.p071ai.visual;

import af.C0254l;
import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorFactory;
import com.samsung.android.sdk.scs.p071ai.gateway.LvmServiceExecutorContainer;
import com.samsung.android.sdk.scs.p071ai.gateway.LvmServiceExecutorFactory;

/* JADX INFO: loaded from: classes2.dex */
public class ImageEditorGenerator extends LvmServiceExecutorContainer {
    private static final String TAG = "ScsApi@ImageEditorGenerator";
    private final int mMode;
    private final AiServiceExecutorFactory.ServiceType mServiceType;

    public ImageEditorGenerator(Context context, int i11) {
        this(context, i11, RequestType.CLOUD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0(Task task) {
        super.release();
    }

    public Task<Boolean> cancel(String str) {
        Log.m9289d(TAG, "cancel()");
        ImageEditorCancelRunnable imageEditorCancelRunnable = new ImageEditorCancelRunnable(getCancelServiceExecutor(this.mServiceType), this.mMode);
        imageEditorCancelRunnable.setTaskId(str);
        getCancelServiceExecutor(this.mServiceType).execute(imageEditorCancelRunnable);
        return imageEditorCancelRunnable.getTask();
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.LvmServiceExecutorContainer
    public AiServiceExecutor<? extends IInterface> createCancelServiceExecutor(AiServiceExecutorFactory.ServiceType serviceType) {
        return new LvmServiceExecutorFactory(getContext()).createImageEditor(serviceType, ImageEditorParamUtils.getFeatureName(this.mMode, serviceType));
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorContainer
    public AiServiceExecutor<? extends IInterface> createServiceExecutor(AiServiceExecutorFactory.ServiceType serviceType) {
        return new LvmServiceExecutorFactory(getContext()).createImageEditor(serviceType, ImageEditorParamUtils.getFeatureName(this.mMode, serviceType));
    }

    public Task<ImageEditorResult> generate(VisualAppInfo visualAppInfo, Bundle bundle) {
        Log.m9289d(TAG, "generate())");
        ImageEditorGenerateRunnable imageEditorGenerateRunnable = new ImageEditorGenerateRunnable(getServiceExecutor(this.mServiceType), this.mMode);
        imageEditorGenerateRunnable.setAppInfo(visualAppInfo);
        imageEditorGenerateRunnable.setBundle(bundle);
        getServiceExecutor(this.mServiceType).execute(imageEditorGenerateRunnable);
        return imageEditorGenerateRunnable.getTask();
    }

    public Task<Boolean> prepare() {
        Log.m9289d(TAG, "prepare()");
        ImageEditorPrepareRunnable imageEditorPrepareRunnable = new ImageEditorPrepareRunnable(getServiceExecutor(this.mServiceType), this.mMode);
        getServiceExecutor(this.mServiceType).execute(imageEditorPrepareRunnable);
        return imageEditorPrepareRunnable.getTask();
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.LvmServiceExecutorContainer, com.samsung.android.sdk.scs.p071ai.gateway.executor.TemplateContainer
    public Task<Boolean> release() {
        Log.m9289d(TAG, "release()");
        ImageEditorReleaseRunnable imageEditorReleaseRunnable = new ImageEditorReleaseRunnable(getServiceExecutor(this.mServiceType), this.mMode);
        getServiceExecutor(this.mServiceType).execute(imageEditorReleaseRunnable);
        imageEditorReleaseRunnable.getTask().addOnCompleteListener(new C0254l(15, this));
        return imageEditorReleaseRunnable.getTask();
    }

    public ImageEditorGenerator(Context context, int i11, RequestType requestType) {
        super(context);
        Log.m9289d(TAG, "ImageEditorGenerator");
        this.mMode = i11;
        this.mServiceType = getServiceType(requestType);
    }
}
