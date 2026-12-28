package com.samsung.android.app.smartcapture.aiassist.controller.state;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.aiassist.controller.event.ActivityEvent;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4426x0;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeOverlayEvent$1", m18691f = "AiSelectStateObserver.kt", m18692l = {65}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectStateObserver$observeOverlayEvent$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11796e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectStateObserver f11797f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectStateObserver$observeOverlayEvent$1(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
        super(2, continuation);
        this.f11797f = aiSelectStateObserver;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectStateObserver$observeOverlayEvent$1(this.f11797f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectStateObserver$observeOverlayEvent$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C4426x0 c4426x0;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11796e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final AiSelectStateObserver aiSelectStateObserver = this.f11797f;
            OverlayViewController overlayViewController = aiSelectStateObserver.f11777d;
            if (overlayViewController == null || (c4426x0 = overlayViewController.f12745k) == null) {
                return Unit.f28134a;
            }
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeOverlayEvent$1.1
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    ActivityEvent event = (ActivityEvent) obj2;
                    AiSelectStateHandler aiSelectStateHandler = aiSelectStateObserver.f11783j;
                    if (aiSelectStateHandler != null) {
                        AbstractC6405j.m14278f(event, "event");
                        if (!(event instanceof ActivityEvent.FinishAnimation) && (event instanceof ActivityEvent.StartNewSelection)) {
                            aiSelectStateHandler.f11761c.m5614f(true);
                        }
                    }
                    return Unit.f28134a;
                }
            };
            this.f11796e = 1;
            if (c4426x0.f21939a.mo2086c(interfaceC4390k, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        throw new C0436e0(6);
    }
}
