package com.samsung.android.vexfwk.sdk.common;

import android.util.Log;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSession;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "session", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$closeInternal$1$1$1", m18691f = "VexFwkHelperBase.kt", m18692l = {}, m18693m = "invokeSuspend")
public final class VexFwkHelperBase$closeInternal$1$1$1 extends AbstractC9534h implements Function2 {
    final /* synthetic */ CoroutineScope $$this$runBlocking;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkHelperBase$closeInternal$1$1$1(CoroutineScope coroutineScope, Continuation<? super VexFwkHelperBase$closeInternal$1$1$1> continuation) {
        super(2, continuation);
        this.$$this$runBlocking = coroutineScope;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VexFwkHelperBase$closeInternal$1$1$1 vexFwkHelperBase$closeInternal$1$1$1 = new VexFwkHelperBase$closeInternal$1$1$1(this.$$this$runBlocking, continuation);
        vexFwkHelperBase$closeInternal$1$1$1.L$0 = obj;
        return vexFwkHelperBase$closeInternal$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(VexFwkSession vexFwkSession, Continuation<? super Unit> continuation) {
        return ((VexFwkHelperBase$closeInternal$1$1$1) create(vexFwkSession, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objM20541a;
        Unit unit = Unit.f28134a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        VexFwkSession vexFwkSession = (VexFwkSession) this.L$0;
        try {
            Log.i(VexFwkHelperBase.TAG, "closing session : usecase(" + vexFwkSession.getUsecase() + ")");
            vexFwkSession.flush();
            vexFwkSession.close();
            objM20541a = unit;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.e(VexFwkHelperBase.TAG, "failed to close session : usecase(" + vexFwkSession.getUsecase() + ")", thM14262a);
        }
        return unit;
    }
}
