package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.app.bixby2.Constants;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import p316n5.ExecutorC7483d;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
final class SpacStreamingTaskImpl<T> implements SpacStreamingTask<T> {
    private static final Executor DIRECT = new ExecutorC7483d(0);
    private final Supplier<Task<Boolean>> cancel;
    private final List<SpacStreamingTaskImpl<T>.Callback<Void>> completions;
    private final Supplier<String> diagnosticRequestId;
    private final Map<Executor, SpacStreamingTaskImpl<T>.Dispatcher> dispatchers;
    private Exception failure;
    private final List<SpacStreamingTaskImpl<T>.Callback<Exception>> failures;
    private final Object lock;
    private final List<SpacStreamingTaskImpl<T>.Callback<T>> next;
    private final List<T> pending;
    private Terminal terminal;

    public final class Callback<V> {
        private final Consumer<V> consumer;
        private final SpacStreamingTaskImpl<T>.Dispatcher dispatcher;
        private final String event;

        public /* synthetic */ Callback(SpacStreamingTaskImpl spacStreamingTaskImpl, Dispatcher dispatcher, Consumer consumer, String str, int i11) {
            this(dispatcher, consumer, str);
        }

        /* JADX INFO: renamed from: b */
        public static /* bridge */ /* synthetic */ void m8941b(Object obj, Callback callback) {
            callback.enqueue(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void enqueue(V v5) {
            this.dispatcher.enqueue(new RunnableC3010q(1, this, v5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enqueue$0(Object obj) {
            String str = "callback." + this.event + " listener=" + Integer.toHexString(System.identityHashCode(this));
            SpacStreamingTaskImpl.this.diagnostic(AbstractC10177l0.m19441g(str, " begin"));
            try {
                this.consumer.accept(obj);
                SpacStreamingTaskImpl.this.diagnostic(str + " end");
            } catch (RuntimeException e2) {
                SpacStreamingTaskImpl spacStreamingTaskImpl = SpacStreamingTaskImpl.this;
                StringBuilder sbM8500q = AbstractC2834b.m8500q(str, " failed type=");
                sbM8500q.append(e2.getClass().getSimpleName());
                spacStreamingTaskImpl.diagnostic(sbM8500q.toString());
                throw e2;
            }
        }

        private Callback(SpacStreamingTaskImpl<T>.Dispatcher dispatcher, Consumer<V> consumer, String str) {
            this.dispatcher = dispatcher;
            this.consumer = consumer;
            this.event = str;
        }
    }

    public final class Dispatcher {
        private final Executor executor;
        private final ArrayDeque<Runnable> queue;
        private boolean running;

        public /* synthetic */ Dispatcher(SpacStreamingTaskImpl spacStreamingTaskImpl, Executor executor, int i11) {
            this(executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void dispatch() {
            synchronized (this) {
                if (!this.running && !this.queue.isEmpty()) {
                    this.running = true;
                    try {
                        this.executor.execute(new RunnableC2998e(2, this));
                    } catch (RuntimeException e2) {
                        SpacStreamingTaskImpl.this.diagnostic("executor.rejected type=".concat(e2.getClass().getSimpleName()));
                        synchronized (this) {
                            this.queue.clear();
                            this.running = false;
                        }
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void drain() {
            Runnable runnablePoll;
            while (true) {
                synchronized (this) {
                    try {
                        runnablePoll = this.queue.poll();
                        if (runnablePoll == null) {
                            this.running = false;
                            return;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    runnablePoll.run();
                } catch (RuntimeException unused) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void enqueue(Runnable runnable) {
            this.queue.add(runnable);
        }

        private Dispatcher(Executor executor) {
            this.queue = new ArrayDeque<>();
            this.executor = executor;
        }
    }

    public enum Terminal {
        ACTIVE,
        SUCCESS,
        FAILURE
    }

    public SpacStreamingTaskImpl(Supplier<Task<Boolean>> supplier) {
        this(supplier, new C3030t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void diagnostic(String str) {
        Log.m9289d("SpacStreamDiag", "SCS requestId=" + this.diagnosticRequestId.get() + " " + str);
    }

    private void dispatch() {
        ArrayList arrayList;
        synchronized (this.lock) {
            arrayList = new ArrayList(this.dispatchers.values());
        }
        arrayList.forEach(new C3012s(0));
    }

    private SpacStreamingTaskImpl<T>.Dispatcher dispatcher(Executor executor) {
        Objects.requireNonNull(executor, "executor must not be null");
        return this.dispatchers.computeIfAbsent(executor, new Function() { // from class: com.samsung.android.sdk.scs.ai.language.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f18414a.lambda$dispatcher$5((Executor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Dispatcher lambda$dispatcher$5(Executor executor) {
        return new Dispatcher(this, executor, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$new$0() {
        return "unbound";
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public SpacStreamingTask<T> addOnCompleteListener(Runnable runnable) {
        return addOnCompleteListener(DIRECT, runnable);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public SpacStreamingTask<T> addOnFailureListener(Consumer<Exception> consumer) {
        return addOnFailureListener(DIRECT, consumer);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public SpacStreamingTask<T> addOnNextListener(Consumer<T> consumer) {
        return addOnNextListener(DIRECT, consumer);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public Task<Boolean> cancel() {
        diagnostic("handle.cancel");
        return this.cancel.get();
    }

    public void complete() {
        synchronized (this.lock) {
            try {
                diagnostic("typed.terminal complete previous=" + this.terminal + " listeners=" + this.completions.size());
                if (this.terminal != Terminal.ACTIVE) {
                    return;
                }
                this.terminal = Terminal.SUCCESS;
                this.completions.forEach(new C3012s(1));
                dispatch();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void fail(Exception exc) {
        synchronized (this.lock) {
            try {
                StringBuilder sb2 = new StringBuilder("typed.terminal failure previous=");
                sb2.append(this.terminal);
                sb2.append(" listeners=");
                sb2.append(this.failures.size());
                sb2.append(" type=");
                sb2.append(exc == null ? "none" : exc.getClass().getSimpleName());
                diagnostic(sb2.toString());
                if (this.terminal != Terminal.ACTIVE) {
                    return;
                }
                this.terminal = Terminal.FAILURE;
                this.failure = exc;
                this.failures.forEach(new C3011r(2, exc));
                dispatch();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public boolean isComplete() {
        boolean z9;
        synchronized (this.lock) {
            z9 = this.terminal != Terminal.ACTIVE;
        }
        return z9;
    }

    public void next(T t5) {
        synchronized (this.lock) {
            try {
                if (this.terminal != Terminal.ACTIVE) {
                    diagnostic("next.dropped terminal=" + this.terminal);
                } else if (!this.next.isEmpty()) {
                    this.next.forEach(new C3011r(3, t5));
                    dispatch();
                } else {
                    this.pending.add(t5);
                    diagnostic("next.buffered pending=" + this.pending.size());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public SpacStreamingTaskImpl(Supplier<Task<Boolean>> supplier, Supplier<String> supplier2) {
        this.lock = new Object();
        this.next = new ArrayList();
        this.failures = new ArrayList();
        this.completions = new ArrayList();
        this.dispatchers = new IdentityHashMap();
        this.pending = new ArrayList();
        this.terminal = Terminal.ACTIVE;
        this.cancel = supplier;
        this.diagnosticRequestId = supplier2;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public SpacStreamingTask<T> addOnCompleteListener(Executor executor, Runnable runnable) {
        synchronized (this.lock) {
            try {
                SpacStreamingTaskImpl<T>.Callback<Void> callback = new Callback<>(this, dispatcher(executor), new C3011r(0, runnable), "complete", 0);
                this.completions.add(callback);
                if (this.terminal == Terminal.SUCCESS) {
                    callback.enqueue(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        dispatch();
        return this;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public SpacStreamingTask<T> addOnFailureListener(Executor executor, Consumer<Exception> consumer) {
        synchronized (this.lock) {
            try {
                SpacStreamingTaskImpl<T>.Callback<Exception> callback = new Callback<>(this, dispatcher(executor), consumer, Constants.BixbyResponse.RESULT_FAIL, 0);
                this.failures.add(callback);
                if (this.terminal == Terminal.FAILURE) {
                    callback.enqueue(this.failure);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        dispatch();
        return this;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask
    public SpacStreamingTask<T> addOnNextListener(Executor executor, Consumer<T> consumer) {
        synchronized (this.lock) {
            try {
                SpacStreamingTaskImpl<T>.Callback<T> callback = new Callback<>(this, dispatcher(executor), consumer, "next", 0);
                this.next.add(callback);
                diagnostic("listener.next registered=" + this.next.size() + " pending=" + this.pending.size());
                if (this.next.size() == 1) {
                    this.pending.forEach(new C3011r(1, callback));
                    this.pending.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        dispatch();
        return this;
    }
}
