package com.samsung.android.vexfwk.sdk.common;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture$job$1", m18691f = "VexFwkHelperBaseFuture.kt", m18692l = {25}, m18693m = "invokeSuspend")
public final class VexFwkHelperBaseFuture$job$1 extends AbstractC9534h implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VexFwkHelperBaseFuture<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkHelperBaseFuture$job$1(VexFwkHelperBaseFuture<T> vexFwkHelperBaseFuture, Continuation<? super VexFwkHelperBaseFuture$job$1> continuation) {
        super(2, continuation);
        this.this$0 = vexFwkHelperBaseFuture;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VexFwkHelperBaseFuture$job$1 vexFwkHelperBaseFuture$job$1 = new VexFwkHelperBaseFuture$job$1(this.this$0, continuation);
        vexFwkHelperBaseFuture$job$1.L$0 = obj;
        return vexFwkHelperBaseFuture$job$1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        VexFwkHelperBaseFuture vexFwkHelperBaseFuture;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AbstractC0878d0.m2374p(((CoroutineScope) this.L$0).mo1514d());
            VexFwkHelperBaseFuture vexFwkHelperBaseFuture2 = this.this$0;
            this.L$0 = vexFwkHelperBaseFuture2;
            this.label = 1;
            Object objExecute = vexFwkHelperBaseFuture2.execute(this);
            if (objExecute == enumC9174a) {
                return enumC9174a;
            }
            obj = objExecute;
            vexFwkHelperBaseFuture = vexFwkHelperBaseFuture2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vexFwkHelperBaseFuture = (VexFwkHelperBaseFuture) this.L$0;
            AbstractC11267qe.m20542b(obj);
        }
        return Boolean.valueOf(vexFwkHelperBaseFuture.set(obj));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((VexFwkHelperBaseFuture$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
