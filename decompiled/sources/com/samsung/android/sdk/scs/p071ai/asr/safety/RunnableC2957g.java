package com.samsung.android.sdk.scs.p071ai.asr.safety;

import java.util.Map;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.safety.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC2957g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18314a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WatchDogService.RepeatableTask f18315b;

    public /* synthetic */ RunnableC2957g(WatchDogService.RepeatableTask repeatableTask, int i11) {
        this.f18314a = i11;
        this.f18315b = repeatableTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18314a;
        WatchDogService.RepeatableTask repeatableTask = this.f18315b;
        switch (i11) {
            case 0:
                Map<Thread, WatchDog> map = WatchDogService.watchDogHolders;
                repeatableTask.exec();
                break;
            default:
                repeatableTask.iteration();
                break;
        }
    }
}
