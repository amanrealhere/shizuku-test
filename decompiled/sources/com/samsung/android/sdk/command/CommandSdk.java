package com.samsung.android.sdk.command;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.sdk.command.provider.ICommandActionHandler;
import com.samsung.android.sdk.command.util.LogWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class CommandSdk {
    private static final long HANDLER_TIMEOUT = 3000;
    private static final String TAG = "CommandSdk";
    private static Object sWaitLock = new Object();
    private ICommandActionHandler mActionHandler;

    public static class LazyHolder {
        private static final CommandSdk INSTANCE = new CommandSdk();

        private LazyHolder() {
        }
    }

    public static CommandSdk getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void clearHandler() {
        LogWrapper.m8534d(TAG, "clear action handler");
        this.mActionHandler = null;
    }

    public ICommandActionHandler getActionHandler() {
        synchronized (sWaitLock) {
            if (this.mActionHandler == null) {
                try {
                    LogWrapper.m8537w(TAG, "wait until the handler is set (timeout 3 seconds)");
                    sWaitLock.wait(HANDLER_TIMEOUT);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return this.mActionHandler;
    }

    public void notifyTriggerChanged(Context context, String str, Bundle bundle) {
        try {
            context.getContentResolver().acquireUnstableContentProviderClient("com.samsung.android.app.routines.trigger").call("method_TRIGGER", str, bundle);
        } catch (Exception e2) {
            LogWrapper.m8535e(TAG, "failed to transfer the trigger changed event to a specific app : " + e2.getMessage());
        }
    }

    public void setHandler(ICommandActionHandler iCommandActionHandler) {
        synchronized (sWaitLock) {
            try {
                if (iCommandActionHandler != null) {
                    this.mActionHandler = iCommandActionHandler;
                    LogWrapper.m8534d(TAG, "set the action handler");
                } else {
                    LogWrapper.m8535e(TAG, "set the invalid action handler");
                }
                sWaitLock.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private CommandSdk() {
    }
}
