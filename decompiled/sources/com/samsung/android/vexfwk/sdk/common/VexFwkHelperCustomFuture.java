package com.samsung.android.vexfwk.sdk.common;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 \u000e*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u000eB-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\f\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\rR&\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperCustomFuture;", "T", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "resultSupplier", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "execute", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHelperCustomFuture<T> extends VexFwkHelperBaseFuture<T> {
    private static final String TAG = AbstractC6416u.f28156a.mo14287b(VexFwkHelperCustomFuture.class).mo14268k();
    private final Function1 resultSupplier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkHelperCustomFuture(CoroutineScope coroutineScope, Function1 resultSupplier) {
        super(coroutineScope);
        AbstractC6405j.m14278f(coroutineScope, "coroutineScope");
        AbstractC6405j.m14278f(resultSupplier, "resultSupplier");
        this.resultSupplier = resultSupplier;
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture
    public Object execute(Continuation<? super T> continuation) {
        AbstractC0878d0.m2374p(continuation.getContext());
        return this.resultSupplier.invoke(continuation);
    }
}
