package com.samsung.android.sdk.scs.base.tasks;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class TaskStreamingImpl<TResult> extends TaskImpl<TResult> implements Cloneable {
    private static final String TAG = "ScsApi@TaskStreamingImpl";

    public TaskStreamingImpl() {
        super(new TaskStreamingListenersManager());
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public /* bridge */ /* synthetic */ Task addOnCompleteListener(OnCompleteListener onCompleteListener) {
        return super.addOnCompleteListener(onCompleteListener);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl
    public /* bridge */ /* synthetic */ boolean cancel() {
        return super.cancel();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public /* bridge */ /* synthetic */ Exception getException() {
        return super.getException();
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public TResult getResult() {
        TResult tresult;
        synchronized (this.mLock) {
            try {
                checkCanceled();
                if (this.mException != null) {
                    throw new RuntimeException(this.mException);
                }
                tresult = this.mResult;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public /* bridge */ /* synthetic */ String getTaskId() {
        return super.getTaskId();
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public /* bridge */ /* synthetic */ boolean isCanceled() {
        return super.isCanceled();
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public /* bridge */ /* synthetic */ boolean isComplete() {
        return super.isComplete();
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public final boolean isSuccessful() {
        boolean z9;
        synchronized (this.mLock) {
            try {
                z9 = !this.mCanceled && this.mException == null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl
    public /* bridge */ /* synthetic */ void setException(Exception exc) {
        super.setException(exc);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl
    public void setResult(TResult tresult) {
        synchronized (this.mLock) {
            this.mResult = tresult;
        }
        try {
            this.mListenersManager.processCompletion((Task) clone());
        } catch (Exception e2) {
            Log.m9293i(TAG, "setResult, e : " + e2.getMessage());
            this.mListenersManager.processCompletion(this);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl
    public /* bridge */ /* synthetic */ boolean trySetException(Exception exc) {
        return super.trySetException(exc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl
    public /* bridge */ /* synthetic */ boolean trySetResult(Object obj) {
        return super.trySetResult(obj);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskImpl, com.samsung.android.sdk.scs.base.tasks.Task
    public /* bridge */ /* synthetic */ Task addOnCompleteListener(Executor executor, OnCompleteListener onCompleteListener) {
        return super.addOnCompleteListener(executor, onCompleteListener);
    }
}
