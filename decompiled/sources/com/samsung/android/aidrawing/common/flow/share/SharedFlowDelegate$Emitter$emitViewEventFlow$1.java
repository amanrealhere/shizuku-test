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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate$Emitter$emitViewEventFlow$1", m18691f = "SharedFlowDelegate.kt", m18692l = {31}, m18693m = "invokeSuspend", m18694v = 1)
final class SharedFlowDelegate$Emitter$emitViewEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f8559H;

    /* JADX INFO: renamed from: e */
    public int f8560e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SharedFlowDelegate f8561f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ViewEvent f8562s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedFlowDelegate$Emitter$emitViewEventFlow$1(SharedFlowDelegate sharedFlowDelegate, ViewEvent viewEvent, String str, Continuation continuation) {
        super(2, continuation);
        this.f8561f = sharedFlowDelegate;
        this.f8562s = viewEvent;
        this.f8559H = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SharedFlowDelegate$Emitter$emitViewEventFlow$1(this.f8561f, this.f8562s, this.f8559H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedFlowDelegate$Emitter$emitViewEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f8560e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            SharedFlowDelegate sharedFlowDelegate = this.f8561f;
            LoggerBase loggerBase = sharedFlowDelegate.f8549a;
            ViewEvent viewEvent = this.f8562s;
            loggerBase.m4853d(AbstractC0073a.m162n("emitViewEventFlow: ", ViewEvent.m4810a(viewEvent), " ", this.f8559H), new Object[0]);
            AdSharedFlow.ViewEventFlow viewEventFlow = sharedFlowDelegate.f8551c;
            this.f8560e = 1;
            if (viewEventFlow.f8477a.mo2071h(viewEvent, this) == enumC9174a) {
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
