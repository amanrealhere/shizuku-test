package com.samsung.android.sdk.scs.p071ai.asr.safety;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
class WatchDogService {
    private static final long CHECK_INTERVAL;
    private static final String TAG = "WatchDogService";
    static final ScheduledThreadPoolExecutor TIMER;
    private static final AtomicBoolean mIsObserving;
    private static final AtomicLong sThreadCnt;
    static final Map<Thread, WatchDog> watchDogHolders = new ConcurrentHashMap();
    private static final long WATCHDOG_MAX_ALIVE_TIME = TimeUnit.HOURS.toMillis(6);

    public static class RepeatableTask {
        private static final AtomicLong mCounting = new AtomicLong(0);
        private final Runnable mExec;
        private final ScheduledExecutorService mExecutor;
        private final long mPeriodInMs;
        private final Runnable mPost;
        private final Runnable mPre;
        private final BooleanSupplier mUntil;

        private synchronized void close() {
            try {
                Runnable runnable = this.mPost;
                if (runnable != null) {
                    runnable.run();
                }
                Log.m9293i(WatchDogService.TAG, "dec- " + mCounting.decrementAndGet());
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void exec() {
            Runnable runnable = this.mPre;
            if (runnable != null) {
                runnable.run();
            }
            iteration();
        }

        private boolean hasNext() {
            return this.mUntil.getAsBoolean();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void iteration() {
            try {
                this.mExec.run();
                if (hasNext()) {
                    this.mExecutor.schedule(new RunnableC2957g(this, 1), this.mPeriodInMs, TimeUnit.MILLISECONDS);
                } else {
                    close();
                }
            } catch (Exception e2) {
                Log.m9292e(WatchDogService.TAG, "error on iteration. so finish iteration.", e2);
                close();
            }
        }

        private RepeatableTask(ScheduledExecutorService scheduledExecutorService, Runnable runnable, Runnable runnable2, Runnable runnable3, long j11, BooleanSupplier booleanSupplier) {
            this.mExecutor = scheduledExecutorService;
            this.mPre = runnable;
            this.mExec = runnable2;
            this.mPost = runnable3;
            this.mPeriodInMs = j11;
            this.mUntil = booleanSupplier;
            Log.m9293i(WatchDogService.TAG, "inc+ " + mCounting.incrementAndGet() + " with interval: " + j11);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        CHECK_INTERVAL = timeUnit.toMillis(1L);
        mIsObserving = new AtomicBoolean(false);
        sThreadCnt = new AtomicLong(0L);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC2959i());
        TIMER = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(30L, timeUnit);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    private static void checkState() {
        Map<Thread, WatchDog> map = watchDogHolders;
        if (map.isEmpty()) {
            return;
        }
        Log.m9293i(TAG, "checkState " + map.size());
        for (Map.Entry<Thread, WatchDog> entry : map.entrySet()) {
            try {
                Log.m9293i(TAG, entry.getKey() + " : " + entry.getValue());
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkWatchDog() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<Thread, WatchDog>> it = watchDogHolders.entrySet().iterator();
        while (it.hasNext()) {
            try {
                WatchDog value = it.next().getValue();
                if (value != null) {
                    if (jCurrentTimeMillis - value.getCreateTime() > WATCHDOG_MAX_ALIVE_TIME) {
                        it.remove();
                        Log.m9291e(TAG, "remove watchdog with expired " + value);
                    } else {
                        value.executeWatchDog();
                    }
                }
            } catch (Exception e2) {
                if (WatchDog.isDevelop) {
                    Log.m9292e(TAG, "error to handle watch dog", e2);
                }
            }
        }
    }

    public static WatchDog create(final boolean z9) {
        return watchDogHolders.computeIfAbsent(Thread.currentThread(), new Function() { // from class: com.samsung.android.sdk.scs.ai.asr.safety.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return WatchDogService.lambda$create$0(z9, (Thread) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWatching() {
        return watchDogHolders.values().stream().anyMatch(new C2958h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WatchDog lambda$create$0(boolean z9, Thread thread) {
        return new WatchDogImpl(z9, thread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onStopSchedule() {
        Log.m9293i(TAG, "onStopSchedule " + watchDogHolders.size());
        mIsObserving.set(false);
    }

    public static void remove(Thread thread) {
        WatchDog watchDogRemove;
        if (thread != null && (watchDogRemove = watchDogHolders.remove(thread)) != null) {
            Log.m9293i(TAG, "Remove watchdog on " + thread + " = " + watchDogRemove);
        }
        checkState();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.samsung.android.sdk.scs.ai.asr.safety.e] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.samsung.android.sdk.scs.ai.asr.safety.e] */
    public static void triggerSchedule() {
        if (mIsObserving.compareAndSet(false, true)) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = TIMER;
            final int i11 = 0;
            ?? r5 = new Runnable() { // from class: com.samsung.android.sdk.scs.ai.asr.safety.e
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i11) {
                        case 0:
                            WatchDogService.checkWatchDog();
                            break;
                        default:
                            WatchDogService.onStopSchedule();
                            break;
                    }
                }
            };
            final int i12 = 1;
            scheduledThreadPoolExecutor.execute(new RunnableC2957g(new RepeatableTask(scheduledThreadPoolExecutor, r5, new Runnable() { // from class: com.samsung.android.sdk.scs.ai.asr.safety.e
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i12) {
                        case 0:
                            WatchDogService.checkWatchDog();
                            break;
                        default:
                            WatchDogService.onStopSchedule();
                            break;
                    }
                }
            }, CHECK_INTERVAL, new C2956f()), 0));
        }
    }

    public static Thread watchdogThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.setName("WatchDog#" + sThreadCnt.getAndIncrement());
        return thread;
    }
}
