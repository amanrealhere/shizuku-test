package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.tasks.TaskStreamingCompletionSource;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.sdk.scs.p071ai.language.ResultErrorException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public class LlmServiceRunnable<T> extends TaskRunnable<T> {
    private static final Runnable NO_CLEANUP = new RunnableC3023b();
    private static final String TAG = "LlmServiceRunnable";
    private final Runnable cleanup;
    private final AtomicBoolean cleanupDone;
    private final String featureName;
    private final LlmServiceObserver2 observer;
    private final Function<List<Bundle>, T> resultMapper;
    private final Consumer<LlmServiceObserver2> serviceRequest;

    public LlmServiceRunnable(String str, boolean z9, Consumer<LlmServiceObserver2> consumer, Function<List<Bundle>, T> function) {
        this(str, z9, consumer, function, NO_CLEANUP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0() {
    }

    public static List<Result> listResultMapper(List<Bundle> list) {
        return (List) list.stream().map(new C3022a(21)).collect(Collectors.toList());
    }

    public static Result singleResultMapper(List<Bundle> list) {
        return list.isEmpty() ? new Result(new Bundle()) : new Result(list.get(0));
    }

    public final void closeResources() {
        if (this.cleanupDone.compareAndSet(false, true)) {
            try {
                this.cleanup.run();
            } catch (RuntimeException e2) {
                Log.m9292e(TAG, "cleanup failure", e2);
            }
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        this.serviceRequest.accept(this.observer);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return this.featureName;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable, java.lang.Runnable
    public final void run() {
        try {
            super.run();
        } finally {
            closeResources();
        }
    }

    public LlmServiceRunnable(String str, boolean z9, Consumer<LlmServiceObserver2> consumer, Function<List<Bundle>, T> function, Runnable runnable) {
        super(z9 ? new TaskStreamingCompletionSource() : new TaskCompletionSource());
        this.cleanupDone = new AtomicBoolean(false);
        this.observer = new LlmServiceObserver2() { // from class: com.samsung.android.sdk.scs.ai.language.service.LlmServiceRunnable.1
            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
            public void onComplete() {
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
            public void onError(Bundle bundle) {
                if (bundle == null) {
                    Log.m9291e(LlmServiceRunnable.TAG, "onError= error is null");
                    AbstractC2834b.m8505v(5, "error is null", ((TaskRunnable) LlmServiceRunnable.this).mSource);
                    return;
                }
                Log.m9291e(LlmServiceRunnable.TAG, "onError= " + bundle.getInt("error_code") + bundle.getString("error_message"));
                ((TaskRunnable) LlmServiceRunnable.this).mSource.setException(new ResultErrorException(500, bundle.getInt("error_code"), bundle.getString("error_message")));
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
            public void onNext(List<Bundle> list) {
                ((TaskRunnable) LlmServiceRunnable.this).mSource.setResult(LlmServiceRunnable.this.resultMapper.apply(list));
            }
        };
        this.featureName = str;
        this.serviceRequest = consumer;
        this.resultMapper = function;
        this.cleanup = runnable;
    }
}
