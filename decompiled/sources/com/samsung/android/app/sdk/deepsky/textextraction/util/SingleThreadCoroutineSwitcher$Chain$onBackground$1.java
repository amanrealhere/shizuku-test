package com.samsung.android.app.sdk.deepsky.textextraction.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, m14256d2 = {"<anonymous>", "Return"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher$Chain$onBackground$1", m18691f = "SingleThreadCoroutineSwitcher.kt", m18692l = {26}, m18693m = "invokeSuspend")
public final class SingleThreadCoroutineSwitcher$Chain$onBackground$1 extends AbstractC9534h implements Function1 {
    final /* synthetic */ Function1 $task;
    int label;
    final /* synthetic */ SingleThreadCoroutineSwitcher.Chain<Param> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleThreadCoroutineSwitcher$Chain$onBackground$1(SingleThreadCoroutineSwitcher.Chain<? extends Param> chain, Function1 function1, Continuation<? super SingleThreadCoroutineSwitcher$Chain$onBackground$1> continuation) {
        super(1, continuation);
        this.this$0 = chain;
        this.$task = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SingleThreadCoroutineSwitcher$Chain$onBackground$1(this.this$0, this.$task, continuation);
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
        SingleThreadCoroutineSwitcher.Chain<Param> chain = this.this$0;
        ExecutorCoroutineDispatcher executorCoroutineDispatcher = SingleThreadCoroutineSwitcher.threadContext;
        Function1 function1 = this.$task;
        this.label = 1;
        Object objDoTask = chain.doTask(executorCoroutineDispatcher, function1, this);
        return objDoTask == enumC9174a ? enumC9174a : objDoTask;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Return> continuation) {
        return ((SingleThreadCoroutineSwitcher$Chain$onBackground$1) create(continuation)).invokeSuspend(Unit.f28134a);
    }
}
