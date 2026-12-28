package com.samsung.android.sdk.scs.p071ai.translation;

import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.translation.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3054c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TaskRunnable f18450b;

    public /* synthetic */ RunnableC3054c(TaskRunnable taskRunnable, int i11) {
        this.f18449a = i11;
        this.f18450b = taskRunnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18449a;
        TaskRunnable taskRunnable = this.f18450b;
        switch (i11) {
            case 0:
                ((NeuralTranslationByChunkRunnable) taskRunnable).lambda$execute$1();
                break;
            default:
                ((NeuralTranslationRunnable) taskRunnable).lambda$execute$0();
                break;
        }
    }
}
