package com.samsung.android.sdk.routines.p070v3.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.sdk.routines.v3.internal.BlockingCallDelegator$getResultFromMethodCall$2$1", m18691f = "BlockingCallDelegator.kt", m18692l = {}, m18693m = "invokeSuspend")
final class BlockingCallDelegator$getResultFromMethodCall$2$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Function1 f18054a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BlockingCallDelegator f18055b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockingCallDelegator$getResultFromMethodCall$2$1(Function1 function1, BlockingCallDelegator blockingCallDelegator, Continuation continuation) {
        super(2, continuation);
        this.f18054a = function1;
        this.f18055b = blockingCallDelegator;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlockingCallDelegator$getResultFromMethodCall$2$1(this.f18054a, this.f18055b, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f18054a.invoke(this.f18055b.f18046e);
        return Unit.f28134a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BlockingCallDelegator$getResultFromMethodCall$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
