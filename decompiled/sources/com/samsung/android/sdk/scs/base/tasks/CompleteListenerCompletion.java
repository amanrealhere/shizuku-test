package com.samsung.android.sdk.scs.base.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class CompleteListenerCompletion<TResult> implements TaskListenerCompletion<TResult> {
    private final Executor mExecutor;
    private OnCompleteListener<TResult> mListener;
    private final Object mLock = new Object();

    public CompleteListenerCompletion(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.mExecutor = executor;
        this.mListener = onCompleteListener;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskListenerCompletion
    public final void cancel() {
        synchronized (this.mLock) {
            this.mListener = null;
        }
    }

    public final OnCompleteListener<TResult> getCompeteListener() {
        return this.mListener;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskListenerCompletion
    public final void onComplete(Task<TResult> task) {
        synchronized (this.mLock) {
            try {
                if (this.mListener == null) {
                    return;
                }
                this.mExecutor.execute(new CompleteListenerRunnable(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
