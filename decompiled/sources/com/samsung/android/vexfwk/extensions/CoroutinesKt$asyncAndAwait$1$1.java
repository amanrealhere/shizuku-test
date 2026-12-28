package com.samsung.android.vexfwk.extensions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0884f0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.extensions.CoroutinesKt$asyncAndAwait$1$1", m18691f = "Coroutines.kt", m18692l = {44}, m18693m = "invokeSuspend")
public final class CoroutinesKt$asyncAndAwait$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Function2 $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesKt$asyncAndAwait$1$1(Function2 function2, Continuation<? super CoroutinesKt$asyncAndAwait$1$1> continuation) {
        super(2, continuation);
        this.$block = function2;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesKt$asyncAndAwait$1$1 coroutinesKt$asyncAndAwait$1$1 = new CoroutinesKt$asyncAndAwait$1$1(this.$block, continuation);
        coroutinesKt$asyncAndAwait$1$1.L$0 = obj;
        return coroutinesKt$asyncAndAwait$1$1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g((CoroutineScope) this.L$0, null, null, this.$block, 3);
        this.label = 1;
        Object objM2433u = c0884f0M2365g.m2433u(this);
        return objM2433u == enumC9174a ? enumC9174a : objM2433u;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((CoroutinesKt$asyncAndAwait$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
