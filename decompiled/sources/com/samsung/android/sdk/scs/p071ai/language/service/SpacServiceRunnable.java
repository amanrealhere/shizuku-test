package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.tasks.TaskStreamingCompletionSource;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.SpacResult;
import com.samsung.android.sdk.scs.p071ai.language.SpacResultErrorException;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongSupplier;
import p316n5.ExecutorC7483d;

/* JADX INFO: loaded from: classes2.dex */
public final class SpacServiceRunnable extends TaskRunnable<SpacResult> {
    private static final long REQUEST_TIMEOUT_NANOS = TimeUnit.MINUTES.toNanos(10);
    private Runnable cleanup;
    private boolean configured;
    private ScheduledFuture<?> deadline;
    private final ScheduledExecutorService deadlineScheduler;
    private final Object deliveryLock;
    private Bundle envelope;
    private final LongSupplier nanoTime;
    private final ILlmServiceObserver2 observer;
    private SpacResult pendingResult;
    private final Map<String, String> requestHeader;
    private final String requestId;
    private final long requestStartedNanos;
    private long resultReceivedNanos;
    private boolean sending;
    private IBinder serviceBinder;
    private final IBinder.DeathRecipient serviceDeath;
    private final LanguageServiceExecutor<ISpacClientService> serviceExecutor;
    private final boolean streaming;
    private final AtomicBoolean terminal;
    private final Executor timeoutExecutor;

    public static final class DeadlineScheduler {
        private static final ScheduledThreadPoolExecutor INSTANCE = create();

        private DeadlineScheduler() {
        }

        private static ScheduledThreadPoolExecutor create() {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC3028g());
            scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
            scheduledThreadPoolExecutor.setKeepAliveTime(1L, TimeUnit.MINUTES);
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
            return scheduledThreadPoolExecutor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Thread lambda$create$0(Runnable runnable) {
            Thread thread = new Thread(runnable, "scs-spac-deadline");
            thread.setDaemon(true);
            return thread;
        }
    }

    public SpacServiceRunnable(LanguageServiceExecutor<ISpacClientService> languageServiceExecutor, boolean z9, Map<String, String> map) {
        this(languageServiceExecutor, z9, map, null, null, new C3024c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDeadline() {
        ScheduledFuture<?> scheduledFuture = this.deadline;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.deadline = null;
    }

    private void cancelRemote() {
        try {
            LanguageServiceExecutor<ISpacClientService> languageServiceExecutor = this.serviceExecutor;
            languageServiceExecutor.execute(new SpacCancelRunnable(languageServiceExecutor, this.requestId));
        } catch (RuntimeException unused) {
        }
    }

    private void clearPendingResult() {
        SpacResult spacResult = this.pendingResult;
        if (spacResult == null) {
            return;
        }
        spacResult.close();
        this.pendingResult = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dispatchTimeout(Runnable runnable) {
        Thread thread = new Thread(new FutureTask(runnable, null), "scs-spac-timeout");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fail(String str, String str2, boolean z9, String str3, String str4, String str5) {
        synchronized (this.deliveryLock) {
            try {
                if (this.terminal.compareAndSet(false, true)) {
                    clearPendingResult();
                    cancelDeadline();
                    unlinkServiceDeath();
                    if (!this.streaming) {
                        closeInput();
                    }
                    this.mSource.trySetException(new SpacResultErrorException(500, str, str2, z9, str3, str4, str5));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invalidResult(String str) {
        synchronized (this.deliveryLock) {
            try {
                if (this.terminal.get()) {
                    return;
                }
                cancelRemote();
                fail("INVALID_SPAC_RESULT", "delivery", false, null, null, str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        fail("SERVICE_DISCONNECTED", "delivery", false, null, null, "SPAC client service disconnected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(LanguageServiceExecutor languageServiceExecutor, Task task) {
        synchronized (this.deliveryLock) {
            this.terminal.set(true);
            languageServiceExecutor.remove(this);
            clearPendingResult();
            cancelDeadline();
            unlinkServiceDeath();
            closeInput();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startDeadline$2() {
        synchronized (this.deliveryLock) {
            try {
                if (this.terminal.get()) {
                    return;
                }
                if (this.serviceBinder != null) {
                    cancelRemote();
                }
                fail("TIMEOUT", "timeout", false, null, null, "SPAC one-shot request deadline exceeded");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startDeadline$3() {
        this.timeoutExecutor.execute(new RunnableC3025d(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unlinkServiceDeath() {
        IBinder iBinder = this.serviceBinder;
        if (iBinder == null) {
            return;
        }
        this.serviceBinder = null;
        try {
            iBinder.unlinkToDeath(this.serviceDeath, 0);
        } catch (NoSuchElementException unused) {
        }
    }

    public void closeInput() {
        Runnable runnable;
        synchronized (this.deliveryLock) {
            try {
                if (!this.sending && (runnable = this.cleanup) != null) {
                    this.cleanup = null;
                    this.envelope = null;
                    runnable.run();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void configure(Bundle bundle, Runnable runnable) {
        if (this.configured) {
            throw new IllegalStateException("SPAC runnable is already configured");
        }
        this.configured = true;
        this.envelope = bundle;
        this.cleanup = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() throws Throwable {
        SpacServiceRunnable spacServiceRunnable;
        if (this.terminal.get()) {
            return;
        }
        if (this.envelope == null || this.cleanup == null) {
            throw new IllegalStateException("SPAC runnable is not configured");
        }
        ISpacClientService iSpacClientService = (ISpacClientService) this.serviceExecutor.getService();
        if (iSpacClientService == null) {
            this.serviceExecutor.deInit();
            throw new ResultException(5, "SPAC client service is not connected");
        }
        try {
            try {
                try {
                    synchronized (this.deliveryLock) {
                        if (this.terminal.get()) {
                            synchronized (this.deliveryLock) {
                                this.sending = false;
                                closeInput();
                            }
                            return;
                        }
                        IBinder iBinderAsBinder = iSpacClientService.asBinder();
                        this.serviceBinder = iBinderAsBinder;
                        if (iBinderAsBinder != null) {
                            iBinderAsBinder.linkToDeath(this.serviceDeath, 0);
                        }
                        if (this.terminal.get()) {
                            synchronized (this.deliveryLock) {
                                this.sending = false;
                                closeInput();
                            }
                            return;
                        }
                        this.sending = true;
                        if (this.terminal.get()) {
                            synchronized (this.deliveryLock) {
                                this.sending = false;
                                closeInput();
                            }
                            return;
                        }
                        iSpacClientService.requestWithAppInfo(this.requestHeader, this.requestId, this.envelope, this.observer);
                        synchronized (this.deliveryLock) {
                            this.sending = false;
                            closeInput();
                        }
                    }
                } catch (RuntimeException e2) {
                    synchronized (this.deliveryLock) {
                        this.terminal.set(true);
                        clearPendingResult();
                        cancelDeadline();
                        unlinkServiceDeath();
                        throw e2;
                    }
                }
            } catch (RemoteException e11) {
                spacServiceRunnable = this;
                try {
                    spacServiceRunnable.fail("SERVICE_DISCONNECTED", "delivery", false, null, null, "SPAC service request failed: " + e11.getMessage());
                    synchronized (spacServiceRunnable.deliveryLock) {
                        spacServiceRunnable.sending = false;
                        spacServiceRunnable.closeInput();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    synchronized (spacServiceRunnable.deliveryLock) {
                        spacServiceRunnable.sending = false;
                        spacServiceRunnable.closeInput();
                        throw th;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            spacServiceRunnable = this;
            synchronized (spacServiceRunnable.deliveryLock) {
                spacServiceRunnable.sending = false;
                spacServiceRunnable.closeInput();
            }
            throw th;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_SIS_SPAC_CLIENT";
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void release() {
        if (this.streaming) {
            return;
        }
        fail("CANCELLED", Contract.COMMAND_ID_CANCEL, false, null, null, "SPAC client released before completion");
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable, java.lang.Runnable
    public void run() {
        Thread.interrupted();
        try {
            if (this.terminal.get()) {
                return;
            }
            super.run();
        } finally {
            closeInput();
        }
    }

    public void startDeadline() {
        synchronized (this.deliveryLock) {
            try {
                if (!this.streaming && !this.terminal.get() && this.deadline == null) {
                    ScheduledExecutorService scheduledExecutorService = this.deadlineScheduler;
                    if (scheduledExecutorService == null) {
                        scheduledExecutorService = DeadlineScheduler.INSTANCE;
                    }
                    this.deadline = scheduledExecutorService.schedule(new RunnableC3025d(this, 0), Math.max(0L, REQUEST_TIMEOUT_NANOS - (this.nanoTime.getAsLong() - this.requestStartedNanos)), TimeUnit.NANOSECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public SpacServiceRunnable(LanguageServiceExecutor<ISpacClientService> languageServiceExecutor, boolean z9, Map<String, String> map, ScheduledExecutorService scheduledExecutorService, Executor executor, LongSupplier longSupplier) {
        super(z9 ? new TaskStreamingCompletionSource() : new TaskCompletionSource());
        this.terminal = new AtomicBoolean(false);
        this.deliveryLock = new Object();
        this.serviceDeath = new C3026e(0, this);
        this.observer = new ILlmServiceObserver2.Stub() { // from class: com.samsung.android.sdk.scs.ai.language.service.SpacServiceRunnable.1
            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
            public void onComplete() {
                synchronized (SpacServiceRunnable.this.deliveryLock) {
                    try {
                        if (SpacServiceRunnable.this.terminal.get()) {
                            return;
                        }
                        if (SpacServiceRunnable.this.streaming) {
                            SpacServiceRunnable.this.terminal.set(true);
                            SpacServiceRunnable.this.unlinkServiceDeath();
                            ((TaskRunnable) SpacServiceRunnable.this).mSource.setResult(SpacResult.complete(SpacServiceRunnable.this.requestId));
                            return;
                        }
                        if (SpacServiceRunnable.this.pendingResult == null) {
                            SpacServiceRunnable.this.invalidResult("SPAC one-shot completed without a result");
                            return;
                        }
                        SpacResult spacResult = SpacServiceRunnable.this.pendingResult;
                        SpacServiceRunnable.this.pendingResult = null;
                        SpacServiceRunnable.this.terminal.set(true);
                        SpacServiceRunnable.this.cancelDeadline();
                        SpacServiceRunnable.this.unlinkServiceDeath();
                        Log.m9289d("SpacStreamDiag", "SCS requestId=" + SpacServiceRunnable.this.requestId + " oneShot.complete elapsedMs=" + TimeUnit.NANOSECONDS.toMillis(SpacServiceRunnable.this.nanoTime.getAsLong() - SpacServiceRunnable.this.resultReceivedNanos));
                        if (!((TaskRunnable) SpacServiceRunnable.this).mSource.trySetResult(spacResult)) {
                            spacResult.close();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
            public void onError(Bundle bundle) {
                String string = bundle == null ? "SPAC_FAILED" : bundle.getString("spac.error_code");
                String string2 = bundle == null ? "provider" : bundle.getString("spac.error_phase");
                String string3 = bundle == null ? "SPAC request failed" : bundle.getString("spac.error_message");
                boolean z11 = false;
                if (bundle != null && bundle.getBoolean("spac.error_retryable", false)) {
                    z11 = true;
                }
                SpacServiceRunnable.this.fail(string == null ? "SPAC_FAILED" : string, string2 == null ? "provider" : string2, z11, bundle == null ? null : bundle.getString("spac.provider_error_code"), bundle != null ? bundle.getString("spac.provider_error_type") : null, string3 == null ? "SPAC request failed" : string3);
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
            public void onNext(List<Bundle> list) {
                if (list == null || list.size() != 1) {
                    if (list != null) {
                        Iterator<Bundle> it = list.iterator();
                        while (it.hasNext()) {
                            try {
                                SpacResult.fromBundle(it.next()).close();
                            } catch (RuntimeException unused) {
                            }
                        }
                    }
                    SpacServiceRunnable.this.invalidResult("SPAC result list must contain one item");
                    return;
                }
                try {
                    SpacResult spacResultFromBundle = SpacResult.fromBundle(list.get(0));
                    if (!SpacServiceRunnable.this.requestId.equals(spacResultFromBundle.getRequestId())) {
                        spacResultFromBundle.close();
                        SpacServiceRunnable.this.invalidResult("SPAC result request ID mismatch");
                        return;
                    }
                    if (!(SpacServiceRunnable.this.streaming ? "chunk" : "result").equals(spacResultFromBundle.getEventType())) {
                        spacResultFromBundle.close();
                        SpacServiceRunnable.this.invalidResult("Unexpected SPAC event for request mode: " + spacResultFromBundle.getEventType());
                        return;
                    }
                    synchronized (SpacServiceRunnable.this.deliveryLock) {
                        try {
                            if (SpacServiceRunnable.this.terminal.get()) {
                                spacResultFromBundle.close();
                                return;
                            }
                            if (SpacServiceRunnable.this.streaming) {
                                try {
                                    ((TaskRunnable) SpacServiceRunnable.this).mSource.setResult(spacResultFromBundle);
                                } catch (RuntimeException e2) {
                                    spacResultFromBundle.close();
                                    SpacServiceRunnable.this.terminal.set(true);
                                    SpacServiceRunnable.this.unlinkServiceDeath();
                                    ((TaskRunnable) SpacServiceRunnable.this).mSource.trySetException(e2);
                                }
                                return;
                            }
                            if (SpacServiceRunnable.this.pendingResult != null) {
                                spacResultFromBundle.close();
                                SpacServiceRunnable.this.invalidResult("SPAC one-shot received multiple results");
                                return;
                            }
                            SpacServiceRunnable.this.pendingResult = spacResultFromBundle;
                            SpacServiceRunnable spacServiceRunnable = SpacServiceRunnable.this;
                            spacServiceRunnable.resultReceivedNanos = spacServiceRunnable.nanoTime.getAsLong();
                            Log.m9289d("SpacStreamDiag", "SCS requestId=" + SpacServiceRunnable.this.requestId + " oneShot.result.pending");
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (RuntimeException unused2) {
                    SpacServiceRunnable.this.invalidResult("SPAC result is invalid");
                }
            }
        };
        this.serviceExecutor = languageServiceExecutor;
        this.streaming = z9;
        this.requestId = getTask().getTaskId();
        Objects.requireNonNull(map);
        this.requestHeader = Collections.unmodifiableMap(new LinkedHashMap(map));
        this.deadlineScheduler = scheduledExecutorService;
        this.timeoutExecutor = executor == null ? new ExecutorC3027f() : executor;
        this.nanoTime = longSupplier;
        this.requestStartedNanos = longSupplier.getAsLong();
        if (z9) {
            return;
        }
        getTask().addOnCompleteListener(new ExecutorC7483d(0), new C2115b(1, this, languageServiceExecutor));
    }
}
