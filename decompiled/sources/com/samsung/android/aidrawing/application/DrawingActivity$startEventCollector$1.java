package com.samsung.android.aidrawing.application;

import af.DialogInterfaceOnClickListenerC0245c;
import android.app.AlertDialog;
import android.content.Intent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.MOCRLang;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.C4426x0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p308mf.DialogInterfaceOnCancelListenerC7265b;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.application.DrawingActivity$startEventCollector$1", m18691f = "DrawingActivity.kt", m18692l = {308}, m18693m = "invokeSuspend", m18694v = 1)
final class DrawingActivity$startEventCollector$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f8389e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ DrawingActivity f8390f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawingActivity$startEventCollector$1(DrawingActivity drawingActivity, Continuation continuation) {
        super(2, continuation);
        this.f8390f = drawingActivity;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new DrawingActivity$startEventCollector$1(this.f8390f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DrawingActivity$startEventCollector$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f8389e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            FlowFactory.f8474a.getClass();
            final C4426x0 c4426x0 = FlowFactory.f8476c.f8553e.f8547a;
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.aidrawing.application.DrawingActivity$startEventCollector$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.aidrawing.application.DrawingActivity$startEventCollector$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class AnonymousClass2<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f8393a;

                    /* JADX INFO: renamed from: com.samsung.android.aidrawing.application.DrawingActivity$startEventCollector$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.application.DrawingActivity$startEventCollector$1$invokeSuspend$$inlined$filter$1$2", m18691f = "DrawingActivity.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f8394e;

                        /* JADX INFO: renamed from: f */
                        public int f8395f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f8394e = obj;
                            this.f8395f |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.mo2071h(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4390k interfaceC4390k) {
                        this.f8393a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f8395f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f8395f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f8394e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f8395f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            FlowEvent flowEvent = (FlowEvent) obj;
                            if (AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowRootView.f8527a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.MakeDrawingActivityLayoutParams.f8500a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.FinishDrawingPad.f8488a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.FinishBatchTest.f8487a)) {
                                anonymousClass1.f8395f = 1;
                                if (this.f8393a.mo2071h(obj, anonymousClass1) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                        } else {
                            if (i12 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC11267qe.m20542b(obj2);
                        }
                        return Unit.f28134a;
                    }
                }

                @Override // p131ey.InterfaceC4387j
                /* JADX INFO: renamed from: c */
                public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
                    Object objMo2086c = c4426x0.mo2086c(new AnonymousClass2(interfaceC4390k), continuation);
                    return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
                }
            };
            final DrawingActivity drawingActivity = this.f8390f;
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.application.DrawingActivity$startEventCollector$1.2
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) throws IOException {
                    FlowEvent flowEvent = (FlowEvent) obj2;
                    int i12 = DrawingActivity.f8378B2;
                    boolean zM14274b = AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowRootView.f8527a);
                    DrawingActivity drawingActivity2 = drawingActivity;
                    if (zM14274b) {
                        FlowFactory.f8474a.getClass();
                        FlowFactory.f8475b.f8631P.m4820a(drawingActivity2.getWindow().getDecorView().getLayoutParams());
                        Intent intent = drawingActivity2.getIntent();
                        if (intent != null && intent.getBooleanExtra("StartAutoBatchTest", false)) {
                            C6237f c6237f = AbstractC0899k0.f3948a;
                            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new DrawingActivity$handleEvent$1(2, null), 3);
                        }
                    } else if (AbstractC6405j.m14274b(flowEvent, FlowEvent.MakeDrawingActivityLayoutParams.f8500a)) {
                        FlowFactory.f8474a.getClass();
                        FlowFactory.f8475b.f8631P.m4820a(drawingActivity2.getWindow().getDecorView().getLayoutParams());
                    } else if (AbstractC6405j.m14274b(flowEvent, FlowEvent.FinishDrawingPad.f8488a)) {
                        drawingActivity2.finish();
                    } else if (AbstractC6405j.m14274b(flowEvent, FlowEvent.FinishBatchTest.f8487a)) {
                        AiDrawingDialog.f9872h.getClass();
                        AiDrawingDialog aiDrawingDialogM5175a = AiDrawingDialog.Companion.m5175a();
                        AlertDialog alertDialogCreate = new AlertDialog.Builder(drawingActivity2).setTitle(AiDrawingDialog.m5170a(drawingActivity2)).setPositiveButton(R.string.ai_drawing_close, new DialogInterfaceOnClickListenerC0245c(3, drawingActivity2, aiDrawingDialogM5175a)).setOnCancelListener(new DialogInterfaceOnCancelListenerC7265b(aiDrawingDialogM5175a, 3)).create();
                        AbstractC6405j.m14277e(alertDialogCreate, "create(...)");
                        aiDrawingDialogM5175a.f9879f = alertDialogCreate;
                        alertDialogCreate.show();
                    } else {
                        drawingActivity2.f8380s2.m4852c("not defined flow event", new Object[0]);
                    }
                    return Unit.f28134a;
                }
            };
            this.f8389e = 1;
            if (interfaceC4387j.mo2086c(interfaceC4390k, this) == enumC9174a) {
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
