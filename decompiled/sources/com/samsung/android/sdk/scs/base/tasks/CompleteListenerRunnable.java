package com.samsung.android.sdk.scs.base.tasks;

/* JADX INFO: loaded from: classes2.dex */
final class CompleteListenerRunnable implements Runnable {
    private CompleteListenerCompletion mCompletion;
    private Task mTask;

    public CompleteListenerRunnable(CompleteListenerCompletion completeListenerCompletion, Task task) {
        this.mCompletion = completeListenerCompletion;
        this.mTask = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.mCompletion) {
            try {
                if (this.mCompletion.getCompeteListener() != null) {
                    this.mCompletion.getCompeteListener().onComplete(this.mTask);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
