package com.samsung.android.sdk.scs.base.tasks;

import com.samsung.android.sdk.scs.base.utils.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class Tasks {

    public static final class TaskCountDown implements OnCompleteListener<Object> {
        private final CountDownLatch mLatch;

        public /* synthetic */ TaskCountDown(int i11) {
            this();
        }

        public final void await() throws InterruptedException {
            this.mLatch.await();
        }

        @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
        public void onComplete(Task<Object> task) {
            this.mLatch.countDown();
        }

        private TaskCountDown() {
            this.mLatch = new CountDownLatch(1);
        }

        public final boolean await(long j11, TimeUnit timeUnit) throws InterruptedException {
            return this.mLatch.await(j11, timeUnit);
        }
    }

    public static <TResult> TResult await(Task<TResult> task) throws ExecutionException, InterruptedException {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotNull(task, "Task must not be null");
        if (task.isComplete()) {
            return (TResult) completeTask(task);
        }
        TaskCountDown taskCountDown = new TaskCountDown(0);
        task.addOnCompleteListener(TaskExecutors.EXECUTOR, taskCountDown);
        taskCountDown.await();
        return (TResult) completeTask(task);
    }

    private static <TResult> TResult completeTask(Task<TResult> task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.getException());
    }

    public static <TResult> TResult await(Task<TResult> task, long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotNull(task, "Task must not be null");
        Preconditions.checkNotNull(timeUnit, "TimeUnit must not be null");
        if (task.isComplete()) {
            return (TResult) completeTask(task);
        }
        TaskCountDown taskCountDown = new TaskCountDown(0);
        task.addOnCompleteListener(TaskExecutors.EXECUTOR, taskCountDown);
        if (taskCountDown.await(j11, timeUnit)) {
            return (TResult) completeTask(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }
}
