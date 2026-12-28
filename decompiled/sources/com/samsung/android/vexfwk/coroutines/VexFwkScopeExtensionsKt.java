package com.samsung.android.vexfwk.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m14256d2 = {"T", "Lcom/samsung/android/vexfwk/coroutines/VexFwkBaseScope;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/CoroutineStart;", "start", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "block", "Lkotlinx/coroutines/Deferred;", "async", "(Lcom/samsung/android/vexfwk/coroutines/VexFwkBaseScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Deferred;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkScopeExtensionsKt {
    public static final <T> Deferred async(VexFwkBaseScope vexFwkBaseScope, CoroutineContext context, CoroutineStart start, Function2 block) {
        AbstractC6405j.m14278f(vexFwkBaseScope, "<this>");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(start, "start");
        AbstractC6405j.m14278f(block, "block");
        return AbstractC0878d0.m2364f(vexFwkBaseScope.getCoroutineScope(), context, start, block);
    }

    public static /* synthetic */ Deferred async$default(VexFwkBaseScope vexFwkBaseScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = C8703g.f36530a;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return async(vexFwkBaseScope, coroutineContext, coroutineStart, function2);
    }
}
