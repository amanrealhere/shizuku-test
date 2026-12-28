package com.samsung.android.vexfwk.extensions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.extensions.CollectionsKt$asyncEach$2$1$1", m18691f = "Collections.kt", m18692l = {31}, m18693m = "invokeSuspend")
public final class CollectionsKt$asyncEach$2$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ T $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionsKt$asyncEach$2$1$1(Function2 function2, T t5, Continuation<? super CollectionsKt$asyncEach$2$1$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$it = t5;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectionsKt$asyncEach$2$1$1(this.$block, this.$it, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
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
        Function2 function2 = this.$block;
        Object obj2 = this.$it;
        this.label = 1;
        Object objInvoke = function2.invoke(obj2, this);
        return objInvoke == enumC9174a ? enumC9174a : objInvoke;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
        return ((CollectionsKt$asyncEach$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
