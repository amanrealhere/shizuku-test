package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.visual.p074ai.sdkcommon.IDpsC2pa;

/* JADX INFO: loaded from: classes2.dex */
public class C2paGetServiceRunnable extends TaskRunnable<IDpsC2pa> {
    private static final String TAG = "C2paGetServiceRunnable";
    private final C2paServiceExecutor mServiceExecutor;

    public C2paGetServiceRunnable(C2paServiceExecutor c2paServiceExecutor) {
        this.mServiceExecutor = c2paServiceExecutor;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        this.mSource.setResult((TResult) this.mServiceExecutor.getC2PAService());
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_C2PA";
    }
}
