package com.samsung.android.sdk.scs.p071ai.language.service;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.service.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC3028g implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return SpacServiceRunnable.DeadlineScheduler.lambda$create$0(runnable);
    }
}
