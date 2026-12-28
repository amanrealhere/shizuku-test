package com.samsung.android.sdk.scs.base.tasks;

import com.samsung.android.sdk.scs.base.utils.Preconditions;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class TaskImpl<TResult> extends Task<TResult> {
    protected volatile boolean mCanceled;
    protected boolean mComplete;
    protected Exception mException;
    protected final TaskListenersManager<TResult> mListenersManager;
    protected final Object mLock;
    protected TResult mResult;
    protected String mTaskId;

    public TaskImpl() {
        this(new TaskListenersManager());
    }

    private void checkComplete() {
        Preconditions.checkState(this.mComplete, "Task is not yet complete");
    }

    private void checkNotComplete() {
        Preconditions.checkState(!this.mComplete, "Task is already complete");
    }

    private void process() {
        synchronized (this.mLock) {
            try {
                if (this.mComplete) {
                    this.mListenersManager.processCompletion(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public Task<TResult> addOnCompleteListener(OnCompleteListener<? super TResult> onCompleteListener) {
        return addOnCompleteListener(TaskExecutors.MAIN_THREAD, onCompleteListener);
    }

    public boolean cancel() {
        synchronized (this.mLock) {
            try {
                if (this.mComplete) {
                    return false;
                }
                this.mComplete = true;
                this.mCanceled = true;
                this.mListenersManager.processCompletion(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void checkCanceled() {
        if (this.mCanceled) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public Exception getException() {
        Exception exc;
        synchronized (this.mLock) {
            exc = this.mException;
        }
        return exc;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public TResult getResult() {
        TResult tresult;
        synchronized (this.mLock) {
            try {
                checkComplete();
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

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public String getTaskId() {
        return this.mTaskId;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public boolean isCanceled() {
        return this.mCanceled;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public boolean isComplete() {
        boolean z9;
        synchronized (this.mLock) {
            z9 = this.mComplete;
        }
        return z9;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public boolean isSuccessful() {
        boolean z9;
        synchronized (this.mLock) {
            try {
                z9 = this.mComplete && !this.mCanceled && this.mException == null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }

    public void setException(Exception exc) {
        Preconditions.checkNotNull(exc, "Exception must not be null");
        synchronized (this.mLock) {
            checkNotComplete();
            this.mComplete = true;
            this.mException = exc;
        }
        this.mListenersManager.processCompletion(this);
    }

    public void setResult(TResult tresult) {
        synchronized (this.mLock) {
            checkNotComplete();
            this.mComplete = true;
            this.mResult = tresult;
        }
        this.mListenersManager.processCompletion(this);
    }

    public boolean trySetException(Exception exc) {
        Preconditions.checkNotNull(exc, "Exception must not be null");
        synchronized (this.mLock) {
            try {
                if (this.mComplete) {
                    return false;
                }
                this.mComplete = true;
                this.mException = exc;
                this.mListenersManager.processCompletion(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean trySetResult(TResult tresult) {
        synchronized (this.mLock) {
            try {
                if (this.mComplete) {
                    return false;
                }
                this.mComplete = true;
                this.mResult = tresult;
                this.mListenersManager.processCompletion(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public TaskImpl(TaskListenersManager<TResult> taskListenersManager) {
        this.mLock = new Object();
        this.mListenersManager = taskListenersManager;
        this.mTaskId = UUID.randomUUID().toString();
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.Task
    public Task<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<? super TResult> onCompleteListener) {
        this.mListenersManager.add(new CompleteListenerCompletion(executor, onCompleteListener));
        process();
        return this;
    }
}
