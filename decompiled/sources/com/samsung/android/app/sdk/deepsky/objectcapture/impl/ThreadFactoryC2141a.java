package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.control.SCPMPolicyHandler;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.impl.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC2141a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9898a;

    public /* synthetic */ ThreadFactoryC2141a(int i11) {
        this.f9898a = i11;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f9898a) {
            case 0:
                return ReusableSession.executor_delegate$lambda$3$lambda$1(runnable);
            default:
                SCPMPolicyHandler.Companion companion = SCPMPolicyHandler.f12899g;
                return new Thread(runnable, "SCPMPolicyHandlerThread");
        }
    }
}
