package com.samsung.android.app.sdk.deepsky.textextraction.util;

import com.samsung.android.ocr.MOCRLang;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher$Chain$start$1", m18691f = "SingleThreadCoroutineSwitcher.kt", m18692l = {MOCRLang.SERBIAN}, m18693m = "invokeSuspend")
public final class SingleThreadCoroutineSwitcher$Chain$start$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Function1 $onError;
    final /* synthetic */ Function1 $onSuccess;
    int label;
    final /* synthetic */ SingleThreadCoroutineSwitcher.Chain<Param> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleThreadCoroutineSwitcher$Chain$start$1(SingleThreadCoroutineSwitcher.Chain<? extends Param> chain, Function1 function1, Function1 function2, Continuation<? super SingleThreadCoroutineSwitcher$Chain$start$1> continuation) {
        super(2, continuation);
        this.this$0 = chain;
        this.$onSuccess = function1;
        this.$onError = function2;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleThreadCoroutineSwitcher$Chain$start$1(this.this$0, this.$onSuccess, this.$onError, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Function1 function1 = ((SingleThreadCoroutineSwitcher.Chain) this.this$0).priorTask;
                this.label = 1;
                obj = function1.invoke(this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            Function1 function2 = this.$onSuccess;
            if (function2 != null) {
                function2.invoke(obj);
            }
        } catch (Throwable th2) {
            Function1 function3 = this.$onError;
            if (function3 != null) {
                function3.invoke(th2);
            }
        }
        return Unit.f28134a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SingleThreadCoroutineSwitcher$Chain$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
