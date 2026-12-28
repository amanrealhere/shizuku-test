package com.samsung.android.vexfwk.sdk.common;

import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessTask$1$onRequestProgressed$1$1", m18691f = "VexFwkHelperProcessTask.kt", m18692l = {39}, m18693m = "invokeSuspend")
public final class VexFwkHelperProcessTask$1$onRequestProgressed$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Function2 $it;
    final /* synthetic */ VexFwkSessionPartialResult $partialResult;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkHelperProcessTask$1$onRequestProgressed$1$1(Function2 function2, VexFwkSessionPartialResult vexFwkSessionPartialResult, Continuation<? super VexFwkHelperProcessTask$1$onRequestProgressed$1$1> continuation) {
        super(2, continuation);
        this.$it = function2;
        this.$partialResult = vexFwkSessionPartialResult;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VexFwkHelperProcessTask$1$onRequestProgressed$1$1(this.$it, this.$partialResult, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            Function2 function2 = this.$it;
            VexFwkSessionPartialResult vexFwkSessionPartialResult = this.$partialResult;
            this.label = 1;
            if (function2.invoke(vexFwkSessionPartialResult, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VexFwkHelperProcessTask$1$onRequestProgressed$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
