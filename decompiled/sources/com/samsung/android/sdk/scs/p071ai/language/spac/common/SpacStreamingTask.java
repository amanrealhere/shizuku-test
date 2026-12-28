package com.samsung.android.sdk.scs.p071ai.language.spac.common;

import com.samsung.android.sdk.scs.base.tasks.Task;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public interface SpacStreamingTask<T> {
    SpacStreamingTask<T> addOnCompleteListener(Runnable runnable);

    SpacStreamingTask<T> addOnCompleteListener(Executor executor, Runnable runnable);

    SpacStreamingTask<T> addOnFailureListener(Executor executor, Consumer<Exception> consumer);

    SpacStreamingTask<T> addOnFailureListener(Consumer<Exception> consumer);

    SpacStreamingTask<T> addOnNextListener(Executor executor, Consumer<T> consumer);

    SpacStreamingTask<T> addOnNextListener(Consumer<T> consumer);

    Task<Boolean> cancel();

    boolean isComplete();
}
