package com.samsung.android.sdk.scs.base.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Task<TResult> {
    public Task<TResult> addOnCompleteListener(OnCompleteListener<? super TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract Exception getException();

    public abstract TResult getResult();

    public abstract String getTaskId();

    public abstract boolean isCanceled();

    public abstract boolean isComplete();

    public abstract boolean isSuccessful();

    public Task<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<? super TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }
}
