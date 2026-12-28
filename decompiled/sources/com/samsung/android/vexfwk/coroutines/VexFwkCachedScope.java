package com.samsung.android.vexfwk.coroutines;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import p021ay.AbstractC0878d0;
import p021ay.C0929u0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/coroutines/VexFwkCachedScope;", "Lcom/samsung/android/vexfwk/coroutines/VexFwkBaseScope;", "executorService", "Ljava/util/concurrent/ExecutorService;", "dispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "<init>", "(Ljava/util/concurrent/ExecutorService;Lkotlinx/coroutines/ExecutorCoroutineDispatcher;)V", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkCachedScope extends VexFwkBaseScope {
    private final ExecutorCoroutineDispatcher dispatcher;
    private final ExecutorService executorService;

    public VexFwkCachedScope() {
        this(null, null, 3, null);
    }

    @Override // com.samsung.android.vexfwk.coroutines.VexFwkBaseScope
    public void close() {
        super.close();
        this.dispatcher.close();
        this.executorService.shutdown();
        this.executorService.awaitTermination(3000L, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VexFwkCachedScope(ExecutorService executorService, ExecutorCoroutineDispatcher executorCoroutineDispatcher, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        executorService = (i11 & 1) != 0 ? Executors.newCachedThreadPool() : executorService;
        this(executorService, (i11 & 2) != 0 ? new C0929u0(executorService) : executorCoroutineDispatcher);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkCachedScope(ExecutorService executorService, ExecutorCoroutineDispatcher dispatcher) {
        super(AbstractC0878d0.m2363e(), dispatcher);
        AbstractC6405j.m14278f(executorService, "executorService");
        AbstractC6405j.m14278f(dispatcher, "dispatcher");
        this.executorService = executorService;
        this.dispatcher = dispatcher;
    }
}
