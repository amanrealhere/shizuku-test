package com.samsung.android.lvmmanager.utils;

import io.grpc.ManagedChannel;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class GrpcUtils {
    private static final int SHUTDOWN_RETRY_CNT = 3;
    private static final int SHUTDOWN_RETRY_SLEEP_MS = 3;
    private static final String TAG = "GrpcUtils";

    public static void shutDown(final ManagedChannel channel) {
        if (channel == null || channel.mo13219R()) {
            LogFilter.m8460i(TAG, "@shutDown, already shutdown");
        } else {
            new Thread(new Runnable() { // from class: com.samsung.android.lvmmanager.utils.GrpcUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    LogFilter.m8460i(GrpcUtils.TAG, "@shutDown, try to shutdown at " + Thread.currentThread());
                    channel.mo13222U();
                    for (int i11 = 0; i11 < 3; i11++) {
                        try {
                            ManagedChannel managedChannel = channel;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (managedChannel.mo13216O()) {
                                LogFilter.m8460i(GrpcUtils.TAG, "@shutDown, shutdown completed(" + i11 + ")");
                                return;
                            }
                            LogFilter.m8459e(GrpcUtils.TAG, "@shutDown, channel didn't shutdown(" + i11 + ")");
                        } catch (InterruptedException e2) {
                            LogFilter.m8459e(GrpcUtils.TAG, e2.getMessage());
                            LogFilter.m8460i(GrpcUtils.TAG, "@shutDown.catch, shutdown failed, and try to shutDownNow");
                            channel.mo13223V();
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    LogFilter.m8460i(GrpcUtils.TAG, "@shutDown, shutdown failed, and try to shutDownNow");
                    channel.mo13223V();
                }
            }).start();
        }
    }
}
