package com.samsung.android.sdk.scs.p071ai.downloader;

import af.C0254l;
import android.util.Log;
import android.util.Pair;
import com.samsung.android.sdk.scs.base.connection.ServiceExecutor;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class ModelDownloaderSequentialRunnable<TResult> extends TaskRunnable<TResult> {
    private static final int RUNNABLE_TIMEOUT_SECONDS = 60;
    private static final String TAG = "ModelDownloaderSequentialRunnable";
    private TResult mDefault;
    private final ArrayList<Pair<TaskRunnable<TResult>, ServiceExecutor>> mTasks = new ArrayList<>();

    public void addTask(TaskRunnable<TResult> taskRunnable, ServiceExecutor serviceExecutor) {
        Log.d(TAG, "addTask: " + taskRunnable.getTask().getTaskId());
        this.mTasks.add(new Pair<>(taskRunnable, serviceExecutor));
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        boolean zAwait;
        String str = TAG;
        Log.d(str, "execute");
        if (this.mTasks.isEmpty()) {
            this.mSource.setException(new Exception("Empty task"));
            Log.e(str, "execute: Empty task");
            return;
        }
        Exception exc = null;
        for (Pair<TaskRunnable<TResult>, ServiceExecutor> pair : this.mTasks) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            TaskRunnable taskRunnable = (TaskRunnable) pair.first;
            ServiceExecutor serviceExecutor = (ServiceExecutor) pair.second;
            Task<TResult> task = taskRunnable.getTask();
            task.addOnCompleteListener(new C0254l(14, countDownLatch));
            Log.d(TAG, "execute: task=" + task.getTaskId());
            serviceExecutor.execute(taskRunnable);
            try {
                zAwait = countDownLatch.await(60L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
                zAwait = false;
            }
            if (!zAwait) {
                Log.e(TAG, "execute: timeout or interrupted: " + task.getTaskId());
                break;
            }
            if (task.isSuccessful()) {
                this.mSource.setResult(task.getResult());
                Log.d(TAG, "execute: result: " + task.getTaskId());
                return;
            }
            Exception exception = task.getException();
            if (exception != null) {
                exc = exception;
            }
        }
        if (exc != null) {
            this.mSource.setException(exc);
            Log.e(TAG, "execute: set exception: " + exc);
            return;
        }
        this.mSource.setResult(this.mDefault);
        Log.e(TAG, "execute: set default: " + this.mDefault);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_DOWNLOAD";
    }

    public void setDefaultResult(TResult tresult) {
        this.mDefault = tresult;
    }
}
