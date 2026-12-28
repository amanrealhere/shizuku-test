package com.samsung.android.sdk.scs.base.connection;

import android.content.Context;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.feature.FeatureStatusCache;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ProviderExecutor extends ThreadPoolExecutor implements AutoCloseable {
    private static final String TAG = "ScsApi@ProviderExecutor";
    private final Context context;
    private final AtomicInteger taskCount;

    public ProviderExecutor(Context context, int i11, int i12, long j11, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i11, i12, j11, timeUnit, blockingQueue);
        this.taskCount = new AtomicInteger(0);
        allowCoreThreadTimeOut(true);
        this.context = context;
        Log.m9289d(TAG, "ProviderExecutor constructor()");
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th2) {
        super.afterExecute(runnable, th2);
        this.taskCount.getAndDecrement();
        Log.m9289d(TAG, "afterExecute(). mTaskCount: " + this.taskCount);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        Log.objectInfo(TAG, "task", this, runnable);
        if (runnable instanceof TaskRunnable) {
            String featureName = ((TaskRunnable) runnable).getFeatureName();
            int status = FeatureStatusCache.getStatus(featureName);
            if (status == -1000 || status == 2000) {
                Log.m9289d(TAG, "beforeExecute(). First check for " + featureName + ". status: " + Feature.checkFeature(this.context, featureName));
            }
        } else {
            Log.m9291e(TAG, "Unexpected runnable!!!!");
        }
        this.taskCount.getAndIncrement();
        Log.m9289d(TAG, "beforeExecute(). mTaskCount: " + this.taskCount);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z9 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z9) {
                    shutdownNow();
                    z9 = true;
                }
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
    }
}
