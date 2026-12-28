package com.samsung.android.sdk.scs.base.connection;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.feature.FeatureStatusCache;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.Objects;
import java.util.TimerTask;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p015ak.RunnableC0272g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ServiceExecutor extends ThreadPoolExecutor implements InternalServiceConnectionListener, Application.ActivityLifecycleCallbacks, AutoCloseable {
    private static final boolean CONNECTION_TIMER_ON = false;
    private static final long DEFERRED_DEINIT_TIME_SECONDS = 30;
    private static final String TAG = "ScsApi@ServiceExecutor";
    private final Condition mConnectionCondition;
    private final InternalServiceConnectionListener mConnectionListener;
    private final ReentrantLock mConnectionLock;
    private TimerTask mConnectionManagementTask;
    protected ConnectionManager mConnectionManager;
    protected final Context mContext;
    private Handler mDeInitHandler;
    private GatewayConnectionManager mGatewayConnectionManager;
    private boolean mIsConnected;
    private final AtomicInteger mTaskCount;

    public ServiceExecutor(Context context, int i11, int i12, long j11, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i11, i12, j11, timeUnit, blockingQueue);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mConnectionLock = reentrantLock;
        this.mConnectionCondition = reentrantLock.newCondition();
        this.mIsConnected = false;
        this.mConnectionListener = new InternalServiceConnectionListener() { // from class: com.samsung.android.sdk.scs.base.connection.ServiceExecutor.1
            @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
            public void onConnected(ComponentName componentName, IBinder iBinder) {
                Log.m9289d(ServiceExecutor.TAG, "onConnected");
                ServiceExecutor.this.onConnected(componentName, iBinder);
                ServiceExecutor.this.unlockConnection(true, "connected, signal all");
            }

            @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
            public void onDisconnected(ComponentName componentName) {
                Log.m9289d(ServiceExecutor.TAG, "onDisconnected");
                ServiceExecutor.this.onDisconnected(componentName);
                ServiceExecutor.this.unlockConnection(false, "disconnected, signal all");
            }

            @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
            public void onError() {
                Log.m9289d(ServiceExecutor.TAG, "onError");
                ServiceExecutor.this.onError();
                ServiceExecutor.this.unlockConnection(false, "onError, signal all");
            }
        };
        allowCoreThreadTimeOut(true);
        Log.m9289d(TAG, "use application context");
        this.mContext = context.getApplicationContext();
        this.mTaskCount = new AtomicInteger(0);
        this.mConnectionManager = new ConnectionManager();
        Log.m9289d(TAG, "ServiceExecutor. ctor()");
    }

    private boolean connect(Context context, Intent intent, InternalServiceConnectionListener internalServiceConnectionListener) {
        Log.m9289d(TAG, "connect");
        if (!shouldUseGatewaySession()) {
            if (this.mConnectionManager.isServiceConnected()) {
                return true;
            }
            return this.mConnectionManager.connect(context, intent, internalServiceConnectionListener);
        }
        if (GatewaySessionSupport.isGatewaySessionAllowed(this.mContext)) {
            return getGatewayConnectionManager().connect(context, intent, internalServiceConnectionListener);
        }
        Log.m9291e(TAG, "connect() : gateway session required in PCC but not available");
        return false;
    }

    private void disconnectManagers() {
        synchronized (this) {
            try {
                GatewayConnectionManager gatewayConnectionManager = this.mGatewayConnectionManager;
                if (gatewayConnectionManager != null) {
                    gatewayConnectionManager.disconnect();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ConnectionManager connectionManager = this.mConnectionManager;
        if (connectionManager != null) {
            connectionManager.disconnect();
        }
    }

    private GatewayConnectionManager getGatewayConnectionManager() {
        GatewayConnectionManager gatewayConnectionManager;
        synchronized (this) {
            try {
                if (this.mGatewayConnectionManager == null) {
                    this.mGatewayConnectionManager = new GatewayConnectionManager();
                }
                gatewayConnectionManager = this.mGatewayConnectionManager;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gatewayConnectionManager;
    }

    private void initDeferredDeInitHandler() {
        Handler handler = this.mDeInitHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Objects.requireNonNull(looperMyLooper);
        this.mDeInitHandler = new Handler(looperMyLooper);
    }

    private void removeRegisteredDeInit() {
        synchronized (this) {
            try {
                if (this.mDeInitHandler != null) {
                    Log.m9289d(TAG, "remove registered deInit");
                    this.mDeInitHandler.removeCallbacksAndMessages(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean shouldUseGatewaySession() {
        return GatewaySessionSupport.shouldUseGatewaySession(supportsGatewaySession());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlockConnection(boolean z9, String str) {
        this.mConnectionLock.lock();
        try {
            this.mIsConnected = z9;
            Log.m9289d(TAG, str);
            this.mConnectionCondition.signalAll();
        } finally {
            this.mConnectionLock.unlock();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th2) {
        super.afterExecute(runnable, th2);
        this.mTaskCount.getAndDecrement();
        Log.m9289d(TAG, "afterExecute(). mTaskCount: " + this.mTaskCount);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        Log.objectInfo(TAG, "task", this, runnable);
        if (runnable instanceof TaskRunnable) {
            String featureName = ((TaskRunnable) runnable).getFeatureName();
            if (GatewaySessionSupport.isPrivateComputeCoreUid(Process.myUid())) {
                Log.m9289d(TAG, "beforeExecute(). skip feature check inside PCC for " + featureName);
            } else if (FeatureStatusCache.getStatus(featureName) == -1000) {
                Log.m9289d(TAG, "beforeExecute(). First check for " + featureName + ". status: " + Feature.checkFeature(this.mContext, featureName));
            }
        } else {
            Log.m9291e(TAG, "Unexpected runnable!!!!");
        }
        this.mConnectionLock.lock();
        try {
            try {
                if (!this.mIsConnected) {
                    Log.m9289d(TAG, "beforeExecute() : not connected, try to connect");
                    if (connect(this.mContext, getServiceIntent(), this.mConnectionListener)) {
                        Log.m9289d(TAG, "beforeExecute() : before wait");
                        if (!this.mIsConnected) {
                            this.mConnectionCondition.await();
                        }
                        Log.m9289d(TAG, "beforeExecute() : after wait");
                        if (!this.mIsConnected) {
                            thread.interrupt();
                        }
                    } else {
                        Log.m9291e(TAG, "beforeExecute() : failed to bind service");
                        thread.interrupt();
                    }
                }
            } catch (InterruptedException | SecurityException e2) {
                e2.printStackTrace();
                thread.interrupt();
            }
            this.mConnectionLock.unlock();
            removeRegisteredDeInit();
            this.mTaskCount.getAndIncrement();
            Log.m9289d(TAG, "beforeExecute(). mTaskCount: " + this.mTaskCount);
        } catch (Throwable th2) {
            this.mConnectionLock.unlock();
            throw th2;
        }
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

    public void deInit() {
        Log.m9289d(TAG, "deInit");
        removeRegisteredDeInit();
        disconnectManagers();
    }

    public void deferredDeInit() {
        initDeferredDeInitHandler();
        Log.m9289d(TAG, "deferredDeInit");
        this.mDeInitHandler.postDelayed(new RunnableC0272g(10, this), 30000L);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void finalize() {
        super.finalize();
        Log.m9289d(TAG, "finalize");
        disconnectManagers();
    }

    public abstract Intent getServiceIntent();

    public boolean isConnected() {
        boolean z9;
        if (!shouldUseGatewaySession()) {
            return this.mConnectionManager.isServiceConnected();
        }
        synchronized (this) {
            try {
                GatewayConnectionManager gatewayConnectionManager = this.mGatewayConnectionManager;
                z9 = gatewayConnectionManager != null && gatewayConnectionManager.isServiceConnected();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Log.m9289d(TAG, "onActivityDestroyed");
        deInit();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public boolean supportsGatewaySession() {
        return false;
    }

    public ServiceExecutor(Activity activity, int i11, int i12, long j11, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i11, i12, j11, timeUnit, blockingQueue);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mConnectionLock = reentrantLock;
        this.mConnectionCondition = reentrantLock.newCondition();
        this.mIsConnected = false;
        this.mConnectionListener = new InternalServiceConnectionListener() { // from class: com.samsung.android.sdk.scs.base.connection.ServiceExecutor.1
            @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
            public void onConnected(ComponentName componentName, IBinder iBinder) {
                Log.m9289d(ServiceExecutor.TAG, "onConnected");
                ServiceExecutor.this.onConnected(componentName, iBinder);
                ServiceExecutor.this.unlockConnection(true, "connected, signal all");
            }

            @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
            public void onDisconnected(ComponentName componentName) {
                Log.m9289d(ServiceExecutor.TAG, "onDisconnected");
                ServiceExecutor.this.onDisconnected(componentName);
                ServiceExecutor.this.unlockConnection(false, "disconnected, signal all");
            }

            @Override // com.samsung.android.sdk.scs.base.connection.InternalServiceConnectionListener
            public void onError() {
                Log.m9289d(ServiceExecutor.TAG, "onError");
                ServiceExecutor.this.onError();
                ServiceExecutor.this.unlockConnection(false, "onError, signal all");
            }
        };
        allowCoreThreadTimeOut(true);
        Log.m9289d(TAG, "use activity context");
        this.mContext = activity;
        activity.registerActivityLifecycleCallbacks(this);
        this.mTaskCount = new AtomicInteger(0);
        this.mConnectionManager = new ConnectionManager();
        Log.m9289d(TAG, "ServiceExecutor. ctor()");
    }
}
