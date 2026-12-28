package com.samsung.android.sdk.scs.p071ai.asr.safety;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
final class WatchDogImpl implements WatchDog {
    private final String TAG;
    private final long createTime;
    private final boolean interrupt;
    private final Thread thread;
    private final List<TimeOutCheck> watchDogCallbacks;

    public static class TimeOutCheck {
        private final String TAG;
        private final WatchDogCallback callback;
        private final long startTime;
        private final long timeoutTime;

        public /* synthetic */ TimeOutCheck(String str, WatchDogCallback watchDogCallback, long j11, int i11) {
            this(str, watchDogCallback, j11);
        }

        /* JADX INFO: renamed from: b */
        public static /* bridge */ /* synthetic */ boolean m8750b(WatchDogCallback watchDogCallback, TimeOutCheck timeOutCheck) {
            return timeOutCheck.isMatched(watchDogCallback);
        }

        private boolean isMatched(WatchDogCallback watchDogCallback) {
            return this.callback == watchDogCallback;
        }

        public boolean isTimeout() {
            return System.currentTimeMillis() > this.timeoutTime;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("TimeCheck{callback=");
            sb2.append(this.callback);
            sb2.append(", timeoutTime=");
            sb2.append(WatchDog.createTimeStr(this.timeoutTime));
            sb2.append(", watchDog=");
            return AbstractC8471a.m17550k(sb2, this.TAG, '}');
        }

        private TimeOutCheck(String str, WatchDogCallback watchDogCallback, long j11) {
            this.TAG = str;
            this.callback = watchDogCallback;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.startTime = jCurrentTimeMillis;
            this.timeoutTime = jCurrentTimeMillis + j11;
        }
    }

    public WatchDogImpl(boolean z9, Thread thread) {
        String str = "WatchDog@" + hashCode();
        this.TAG = str;
        this.watchDogCallbacks = Collections.synchronizedList(new ArrayList());
        this.interrupt = z9;
        this.thread = thread;
        this.createTime = System.currentTimeMillis();
        Log.m9293i(str, "created " + z9);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDog, java.lang.AutoCloseable
    public void close() {
        this.watchDogCallbacks.clear();
        WatchDogService.remove(this.thread);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDog
    public void executeWatchDog() {
        for (TimeOutCheck timeOutCheck : this.watchDogCallbacks) {
            if (timeOutCheck != null) {
                try {
                    if (timeOutCheck.isTimeout() && this.watchDogCallbacks.remove(timeOutCheck)) {
                        Log.m9293i(this.TAG, "start to handle watchdog " + timeOutCheck + " , " + this.thread);
                        try {
                            if (this.interrupt) {
                                this.thread.interrupt();
                            }
                            timeOutCheck.callback.onTimeoutDetected();
                        } catch (Throwable th2) {
                            timeOutCheck.callback.onTimeoutDetected();
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    if (WatchDog.isDevelop) {
                        Log.m9292e(this.TAG, "error to handle watchdog execution", e2);
                    }
                }
            }
        }
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDog
    public long getCreateTime() {
        return this.createTime;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDog
    public boolean isWatching() {
        return !this.watchDogCallbacks.isEmpty();
    }

    public String toString() {
        return this.TAG + "{" + this.watchDogCallbacks.size() + ", createTime=" + WatchDog.createTimeStr(this.createTime) + '}';
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDog
    /* JADX INFO: renamed from: unWatchBlocking */
    public void lambda$wrapBlocking$0(final WatchDogCallback watchDogCallback) {
        if (watchDogCallback != null) {
            List<TimeOutCheck> list = this.watchDogCallbacks;
            if (!list.removeAll((Collection) list.stream().filter(new Predicate() { // from class: com.samsung.android.sdk.scs.ai.asr.safety.d
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return WatchDogImpl.TimeOutCheck.m8750b(watchDogCallback, (WatchDogImpl.TimeOutCheck) obj);
                }
            }).collect(Collectors.toSet()))) {
                Log.m9294w(this.TAG, "unWatchBlocking failed. already handled by watchdog service. " + watchDogCallback);
            }
        } else {
            Log.m9294w(this.TAG, "ignore unWatchdog because callback is null");
        }
        if (this.watchDogCallbacks.isEmpty()) {
            return;
        }
        Log.m9294w(this.TAG, "remained " + this.watchDogCallbacks.size());
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDog
    public void watchBlocking(WatchDogCallback watchDogCallback, long j11) {
        if (watchDogCallback == null) {
            Log.m9294w(this.TAG, "ignore watchdog because callback is null");
        } else {
            this.watchDogCallbacks.add(new TimeOutCheck(this.TAG, watchDogCallback, j11, 0));
            WatchDogService.triggerSchedule();
        }
    }
}
