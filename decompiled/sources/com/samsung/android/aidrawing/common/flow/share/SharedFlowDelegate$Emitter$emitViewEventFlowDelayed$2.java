package com.samsung.android.aidrawing.common.flow.share;

import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate$Emitter$emitViewEventFlowDelayed$2", m18691f = "SharedFlowDelegate.kt", m18692l = {MOCRLang.KOREAN}, m18693m = "invokeSuspend", m18694v = 1)
final class SharedFlowDelegate$Emitter$emitViewEventFlowDelayed$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f8564H;

    /* JADX INFO: renamed from: e */
    public int f8565e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SharedFlowDelegate f8566f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ViewEvent.ResetViewEvent f8567s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedFlowDelegate$Emitter$emitViewEventFlowDelayed$2(SharedFlowDelegate sharedFlowDelegate, ViewEvent.ResetViewEvent resetViewEvent, String str, Continuation continuation) {
        super(2, continuation);
        this.f8566f = sharedFlowDelegate;
        this.f8567s = resetViewEvent;
        this.f8564H = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SharedFlowDelegate$Emitter$emitViewEventFlowDelayed$2(this.f8566f, this.f8567s, this.f8564H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedFlowDelegate$Emitter$emitViewEventFlowDelayed$2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f8565e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            SharedFlowDelegate sharedFlowDelegate = this.f8566f;
            LoggerBase loggerBase = sharedFlowDelegate.f8549a;
            ViewEvent.ResetViewEvent resetViewEvent = this.f8567s;
            loggerBase.m4853d(AbstractC2834b.m8494k("emitViewEventFlowDelayed: ", ViewEvent.m4810a(resetViewEvent), " ", this.f8564H, " d=1500"), new Object[0]);
            AdSharedFlow.ViewEventFlow viewEventFlow = sharedFlowDelegate.f8551c;
            this.f8565e = 1;
            if (viewEventFlow.f8477a.mo2071h(resetViewEvent, this) == enumC9174a) {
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
