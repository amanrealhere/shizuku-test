package com.samsung.android.sdk.scs.p071ai.asr.safety;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.safety.i */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC2959i implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return WatchDogService.watchdogThread(runnable);
    }
}
