package com.samsung.android.app.smartcapture.aiassist.controller.state;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.aiassist.controller.event.ActivityEvent;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p131ey.InterfaceC4390k;
import p131ey.InterfaceC4430z0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeScreenCaptureState$1", m18691f = "AiSelectStateObserver.kt", m18692l = {47}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectStateObserver$observeScreenCaptureState$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11799e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectStateObserver f11800f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeScreenCaptureState$1$1 */
    @Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "state", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeScreenCaptureState$1$1", m18691f = "AiSelectStateObserver.kt", m18692l = {48}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22981 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public int f11801e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f11802f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ AiSelectStateObserver f11803s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22981(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
            super(2, continuation);
            this.f11803s = aiSelectStateObserver;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C22981 c22981 = new C22981(this.f11803s, continuation);
            c22981.f11802f = obj;
            return c22981;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22981) create((ScreenCaptureState) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4430z0 eventFlow;
            ScreenCaptureState screenCaptureState = (ScreenCaptureState) this.f11802f;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f11801e;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                final AiSelectStateObserver aiSelectStateObserver = this.f11803s;
                PreInteractionView preInteractionView = (PreInteractionView) aiSelectStateObserver.f11782i.invoke(screenCaptureState);
                if (preInteractionView == null || (eventFlow = preInteractionView.getEventFlow()) == null) {
                    return Unit.f28134a;
                }
                InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver.observeScreenCaptureState.1.1.1
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj2, Continuation continuation) {
                        aiSelectStateObserver.f11781h.invoke((ActivityEvent) obj2);
                        return Unit.f28134a;
                    }
                };
                this.f11802f = null;
                this.f11801e = 1;
                if (eventFlow.mo2086c(interfaceC4390k, this) == enumC9174a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectStateObserver$observeScreenCaptureState$1(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
        super(2, continuation);
        this.f11800f = aiSelectStateObserver;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectStateObserver$observeScreenCaptureState$1(this.f11800f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectStateObserver$observeScreenCaptureState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11799e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AiSelectStateObserver aiSelectStateObserver = this.f11800f;
            C4410q1 c4410q1 = aiSelectStateObserver.f11775b.f10666e;
            C22981 c22981 = new C22981(aiSelectStateObserver, null);
            this.f11799e = 1;
            if (AbstractC4374e1.m11842i(c4410q1, c22981, this) == enumC9174a) {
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
