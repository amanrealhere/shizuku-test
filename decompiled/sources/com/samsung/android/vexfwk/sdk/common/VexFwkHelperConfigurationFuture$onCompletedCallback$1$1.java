package com.samsung.android.vexfwk.sdk.common;

import java.util.Iterator;
import java.util.Map;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$onCompletedCallback$1$1", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {148}, m18693m = "invokeSuspend")
public final class VexFwkHelperConfigurationFuture$onCompletedCallback$1$1 extends AbstractC9534h implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkHelperConfigurationFuture$onCompletedCallback$1$1(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super VexFwkHelperConfigurationFuture$onCompletedCallback$1$1> continuation) {
        super(2, continuation);
        this.this$0 = vexFwkHelperConfigurationFuture;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VexFwkHelperConfigurationFuture$onCompletedCallback$1$1 vexFwkHelperConfigurationFuture$onCompletedCallback$1$1 = new VexFwkHelperConfigurationFuture$onCompletedCallback$1$1(this.this$0, continuation);
        vexFwkHelperConfigurationFuture$onCompletedCallback$1$1.L$0 = obj;
        return vexFwkHelperConfigurationFuture$onCompletedCallback$1$1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objM20541a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture = this.this$0;
                this.label = 1;
                obj = vexFwkHelperConfigurationFuture.awaitConfigMap(this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            objM20541a = (Map) obj;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (Result.m14262a(objM20541a) == null) {
            Iterator it = ((Map) objM20541a).values().iterator();
            while (it.hasNext()) {
                ((VexFwkHelperConfigurationFuture.Config) it.next()).getSession().mo2465L(new IllegalStateException("Session creation failed"));
            }
        }
        return Unit.f28134a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VexFwkHelperConfigurationFuture$onCompletedCallback$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
