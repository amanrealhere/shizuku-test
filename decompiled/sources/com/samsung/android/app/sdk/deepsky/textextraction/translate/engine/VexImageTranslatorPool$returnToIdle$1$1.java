package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslatorPool$returnToIdle$1$1", m18691f = "VexImageTranslatorPool.kt", m18692l = {96}, m18693m = "invokeSuspend")
public final class VexImageTranslatorPool$returnToIdle$1$1 extends AbstractC9534h implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VexImageTranslatorPool<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexImageTranslatorPool$returnToIdle$1$1(VexImageTranslatorPool<T> vexImageTranslatorPool, Continuation<? super VexImageTranslatorPool$returnToIdle$1$1> continuation) {
        super(2, continuation);
        this.this$0 = vexImageTranslatorPool;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VexImageTranslatorPool$returnToIdle$1$1 vexImageTranslatorPool$returnToIdle$1$1 = new VexImageTranslatorPool$returnToIdle$1$1(this.this$0, continuation);
        vexImageTranslatorPool$returnToIdle$1$1.L$0 = obj;
        return vexImageTranslatorPool$returnToIdle$1$1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            long j11 = ((VexImageTranslatorPool) this.this$0).idleTimeoutMs;
            this.L$0 = coroutineScope2;
            this.label = 1;
            if (AbstractC0878d0.m2373o(j11, this) == enumC9174a) {
                return enumC9174a;
            }
            coroutineScope = coroutineScope2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            AbstractC11267qe.m20542b(obj);
        }
        this.this$0.closeIdle(AbstractC0878d0.m2379u(coroutineScope.mo1514d()));
        return Unit.f28134a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VexImageTranslatorPool$returnToIdle$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
