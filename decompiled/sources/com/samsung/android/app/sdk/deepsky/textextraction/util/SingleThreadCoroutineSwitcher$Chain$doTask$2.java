package com.samsung.android.app.sdk.deepsky.textextraction.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher$Chain$doTask$2", m18691f = "SingleThreadCoroutineSwitcher.kt", m18692l = {}, m18693m = "invokeSuspend")
public final class SingleThreadCoroutineSwitcher$Chain$doTask$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Param $param;
    final /* synthetic */ Function1 $task;
    final /* synthetic */ C6415t $tempResult;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleThreadCoroutineSwitcher$Chain$doTask$2(C6415t c6415t, Function1 function1, Param param, Continuation<? super SingleThreadCoroutineSwitcher$Chain$doTask$2> continuation) {
        super(2, continuation);
        this.$tempResult = c6415t;
        this.$task = function1;
        this.$param = param;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleThreadCoroutineSwitcher$Chain$doTask$2(this.$tempResult, this.$task, this.$param, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        try {
            this.$tempResult.f28155a = this.$task.invoke(this.$param);
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (th == null) {
            return null;
        }
        throw th;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SingleThreadCoroutineSwitcher$Chain$doTask$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
