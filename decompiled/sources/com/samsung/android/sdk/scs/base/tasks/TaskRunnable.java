package com.samsung.android.sdk.scs.base.tasks;

import android.os.Process;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.connection.GatewaySessionSupport;
import com.samsung.android.sdk.scs.base.feature.FeatureStatusCache;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TaskRunnable<TResult> implements Runnable {
    private static final String TAG = "ScsApi@TaskRunnable<>";
    private static final String TASK_DELIMITER = "#";
    private static final String THREAD_NAME_PREFIX = "scs";
    protected final TaskCompletionSource<TResult> mSource;

    public TaskRunnable() {
        this(new TaskCompletionSource());
    }

    private String createThreadName(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        String strConcat = str.split(TASK_DELIMITER)[0];
        if (!strConcat.startsWith(THREAD_NAME_PREFIX)) {
            strConcat = "scs-".concat(strConcat);
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(strConcat, TASK_DELIMITER);
        sbM8500q.append(getClass().getSimpleName());
        sbM8500q.append(Log.TAG_SEPARATOR);
        sbM8500q.append(Integer.toHexString(hashCode()));
        return sbM8500q.toString();
    }

    private boolean shouldSkipFeatureStatusCheck() {
        return GatewaySessionSupport.isPrivateComputeCoreUid(Process.myUid());
    }

    public abstract void execute();

    public abstract String getFeatureName();

    public TaskCompletionSource<TResult> getSource() {
        return this.mSource;
    }

    public Task<TResult> getTask() {
        return this.mSource.getTask();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            boolean zInterrupted = Thread.interrupted();
            Thread.currentThread().setName(createThreadName(Thread.currentThread().getName()));
            Log.m9293i(TAG, "run() - " + Thread.currentThread() + ", interrupt : " + zInterrupted);
            int status = shouldSkipFeatureStatusCheck() ? 0 : FeatureStatusCache.getStatus(getFeatureName());
            if (status == 0 && !zInterrupted) {
                execute();
                return;
            }
            ResultException resultException = new ResultException(status, getFeatureName() + " is not available. statusCode: " + status + ", isInterrupted: " + zInterrupted);
            Log.m9293i(TAG, resultException.getMessage());
            this.mSource.setException(resultException);
        } catch (Exception e2) {
            Log.m9292e(TAG, "Uncaught Exception!!!", e2);
            this.mSource.trySetException(e2);
        }
    }

    public TaskRunnable(TaskCompletionSource<TResult> taskCompletionSource) {
        this.mSource = taskCompletionSource;
    }
}
