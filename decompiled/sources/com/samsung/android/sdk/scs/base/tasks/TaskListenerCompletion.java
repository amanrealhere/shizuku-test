package com.samsung.android.sdk.scs.base.tasks;

/* JADX INFO: loaded from: classes2.dex */
interface TaskListenerCompletion<TResult> {
    void cancel();

    void onComplete(Task<TResult> task);
}
