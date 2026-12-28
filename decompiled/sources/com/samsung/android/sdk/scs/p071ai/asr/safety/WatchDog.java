package com.samsung.android.sdk.scs.p071ai.asr.safety;

import android.os.Build;
import java.io.Closeable;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public interface WatchDog extends AutoCloseable {
    public static final boolean isDevelop = !"user".equals(Build.TYPE);
    public static final String DEFAULT_DETAIL_FORMAT = "YYMMdd_HHmm_ss.SSS";
    public static final SimpleDateFormat formatter = new SimpleDateFormat(DEFAULT_DETAIL_FORMAT);

    static WatchDog create() {
        return create(false);
    }

    static String createTimeStr(long j11) {
        return formatter.format(new Date(j11));
    }

    @Override // java.lang.AutoCloseable
    void close();

    void executeWatchDog();

    long getCreateTime();

    boolean isWatching();

    /* JADX INFO: renamed from: unWatchBlocking, reason: merged with bridge method [inline-methods] */
    void lambda$wrapBlocking$0(WatchDogCallback watchDogCallback);

    void watchBlocking(WatchDogCallback watchDogCallback, long j11);

    default Closeable wrapBlocking(Runnable runnable, long j11) {
        final WatchDogCallback watchDogCallbackCreate = create(runnable);
        watchBlocking(watchDogCallbackCreate, j11);
        return new Closeable() { // from class: com.samsung.android.sdk.scs.ai.asr.safety.b
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.f18310a.lambda$wrapBlocking$0(watchDogCallbackCreate);
            }
        };
    }

    static WatchDog create(boolean z9) {
        return WatchDogService.create(z9);
    }

    static WatchDogCallback create(final Runnable runnable) {
        if (runnable == null) {
            return WatchDogCallback.doNothing;
        }
        return new WatchDogCallback() { // from class: com.samsung.android.sdk.scs.ai.asr.safety.a
            @Override // com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDogCallback
            public final void onTimeoutDetected() {
                runnable.run();
            }
        };
    }
}
