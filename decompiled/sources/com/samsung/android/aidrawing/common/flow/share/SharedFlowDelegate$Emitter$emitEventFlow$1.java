package com.samsung.android.aidrawing.common.flow.share;

import com.samsung.android.aidrawing.common.logging.LoggerBase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate$Emitter$emitEventFlow$1", m18691f = "SharedFlowDelegate.kt", m18692l = {24}, m18693m = "invokeSuspend", m18694v = 1)
final class SharedFlowDelegate$Emitter$emitEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f8555H;

    /* JADX INFO: renamed from: e */
    public int f8556e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SharedFlowDelegate f8557f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ FlowEvent f8558s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedFlowDelegate$Emitter$emitEventFlow$1(SharedFlowDelegate sharedFlowDelegate, FlowEvent flowEvent, String str, Continuation continuation) {
        super(2, continuation);
        this.f8557f = sharedFlowDelegate;
        this.f8558s = flowEvent;
        this.f8555H = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SharedFlowDelegate$Emitter$emitEventFlow$1(this.f8557f, this.f8558s, this.f8555H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedFlowDelegate$Emitter$emitEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f8556e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            SharedFlowDelegate sharedFlowDelegate = this.f8557f;
            LoggerBase loggerBase = sharedFlowDelegate.f8549a;
            FlowEvent flowEvent = this.f8558s;
            flowEvent.getClass();
            loggerBase.m4853d(AbstractC0073a.m162n("emitEventFlow: ", FlowEvent.m4805a(flowEvent), " ", this.f8555H), new Object[0]);
            AdSharedFlow.EventFlow eventFlow = sharedFlowDelegate.f8550b;
            this.f8556e = 1;
            if (eventFlow.f8477a.mo2071h(flowEvent, this) == enumC9174a) {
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
}
