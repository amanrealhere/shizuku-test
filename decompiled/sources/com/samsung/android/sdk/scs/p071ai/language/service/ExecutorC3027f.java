package com.samsung.android.sdk.scs.p071ai.language.service;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.service.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExecutorC3027f implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        SpacServiceRunnable.dispatchTimeout(runnable);
    }
}
