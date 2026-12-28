package com.samsung.android.aidrawing.executor;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import com.samsung.android.aidrawing.widget.DebugToast;
import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p131ey.C4426x0;
import p131ey.C4428y0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.executor.ExecutorComponent$startEventFlow$1", m18691f = "ExecutorComponent.kt", m18692l = {48}, m18693m = "invokeSuspend", m18694v = 1)
final class ExecutorComponent$startEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f8930e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ExecutorComponent f8931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExecutorComponent$startEventFlow$1(ExecutorComponent executorComponent, Continuation continuation) {
        super(2, continuation);
        this.f8931f = executorComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ExecutorComponent$startEventFlow$1(this.f8931f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ExecutorComponent$startEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f8930e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final ExecutorComponent executorComponent = this.f8931f;
            final C4426x0 c4426x0 = executorComponent.f8398b.f8547a;
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.aidrawing.executor.ExecutorComponent$startEventFlow$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.aidrawing.executor.ExecutorComponent$startEventFlow$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class AnonymousClass2<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f8934a;

                    /* JADX INFO: renamed from: com.samsung.android.aidrawing.executor.ExecutorComponent$startEventFlow$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.executor.ExecutorComponent$startEventFlow$1$invokeSuspend$$inlined$filter$1$2", m18691f = "ExecutorComponent.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f8935e;

                        /* JADX INFO: renamed from: f */
                        public int f8936f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f8935e = obj;
                            this.f8936f |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.mo2071h(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4390k interfaceC4390k) {
                        this.f8934a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f8936f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f8936f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f8935e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f8936f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            FlowEvent flowEvent = (FlowEvent) obj;
                            if (AbstractC6405j.m14274b(flowEvent, FlowEvent.InitComponents.f8496a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ResetComponents.f8505a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.DestroyComponents.f8482a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.Execute.f8486a)) {
                                anonymousClass1.f8936f = 1;
                                if (this.f8934a.mo2071h(obj, anonymousClass1) == enumC9174a) {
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
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.executor.ExecutorComponent$startEventFlow$1.2
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    FlowEvent event = (FlowEvent) obj2;
                    AbstractC6405j.m14278f(event, "event");
                    ExecutorComponent executorComponent2 = executorComponent;
                    LoggerBase loggerBase = executorComponent2.f8927d;
                    loggerBase.m4853d("handleEvent() ".concat(FlowEvent.m4805a(event)), new Object[0]);
                    if (!event.equals(FlowEvent.InitComponents.f8496a)) {
                        if (event.equals(FlowEvent.ResetComponents.f8505a)) {
                            FlowFactory.f8474a.getClass();
                            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
                            stateFlowDelegate.f8633a.m4853d("stateFlowDelegate reset()", new Object[0]);
                            StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
                            emitter.m4819I();
                            Bitmap bitmap = (Bitmap) stateFlowDelegate.f8632Q.f8593d.f21943a.getValue();
                            if (bitmap != null) {
                                emitter.m4815E(bitmap);
                            } else {
                                emitter.m4815E(null);
                            }
                            emitter.m4837r(null);
                            emitter.m4822c(0);
                            emitter.m4823d(0);
                            RectF rectF = new RectF(new RectF(0.0f, 0.0f, 0.0f, 0.0f));
                            StateFlowDelegate stateFlowDelegate2 = StateFlowDelegate.this;
                            stateFlowDelegate2.f8633a.m4853d("emitMaskingRect: Rect=" + rectF, new Object[0]);
                            stateFlowDelegate2.f8635c.mo4803e(rectF);
                            emitter.m4830k(false);
                            emitter.m4825f(-1);
                            emitter.m4811A(C7339v.f30921a);
                            emitter.m4844y(null);
                            emitter.m4845z(null);
                            emitter.m4843x(null);
                            emitter.m4842w(null);
                            emitter.m4836q(false);
                        } else if (event.equals(FlowEvent.DestroyComponents.f8482a)) {
                            executorComponent2.mo4789a();
                        } else if (event.equals(FlowEvent.Execute.f8486a)) {
                            AiDrawingSettingsProvider aiDrawingSettingsProvider = executorComponent2.f8929f;
                            DrawingActivity drawingActivity = executorComponent2.f8397a;
                            StateFlow stateFlow = executorComponent2.f8399c;
                            C4428y0 c4428y0 = stateFlow.f8594e;
                            C4428y0 c4428y1 = stateFlow.f8587H;
                            Bitmap bitmap2 = (Bitmap) c4428y0.f21943a.getValue();
                            String str = (String) stateFlow.f8590a.f21943a.getValue();
                            RectF rectF2 = (RectF) stateFlow.f8591b.f21943a.getValue();
                            int iIntValue = ((Number) stateFlow.f8598i.f21943a.getValue()).intValue();
                            loggerBase.m4853d("resultImage=" + bitmap2, new Object[0]);
                            loggerBase.m4853d("writtenText=" + str, new Object[0]);
                            loggerBase.m4853d("maskedRect=" + rectF2, new Object[0]);
                            if (bitmap2 == null) {
                                FlowFactory.f8474a.getClass();
                                SharedFlowDelegate.Emitter emitter2 = FlowFactory.f8476c.f8552d;
                                LoadingViewDelegate.f9753a.getClass();
                                LoadingViewDelegate.m5097b();
                                SharedFlowDelegate.Emitter.m4807c(emitter2, new ViewEvent.SetVisibilityEvent(Views.GenerateView.f8573a, 8));
                                SharedFlowDelegate.Emitter.m4807c(emitter2, new ViewEvent.SetVisibilityEvent(Views.StyleSpinner.f8578a, 8));
                                emitter2.m4809a(FlowEvent.HideStylePopup.f8494a, "");
                                ModeStateManager.f8683a.getClass();
                                if (ModeStateManager.m4866f() && iIntValue == 0) {
                                    DebugToast.f9881a.getClass();
                                    DebugToast.m5176a(drawingActivity, "Sketch To Image. - origin regeneration");
                                    AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
                                    long jM5037c = aiDrawingSettingsProvider.m5037c() + 1;
                                    aiDrawingSamsungAnalyticsUtils.getClass();
                                    Event.f8423a.getClass();
                                    String str2 = Event.f8445w.f8449a;
                                    aiDrawingSamsungAnalyticsUtils.getClass();
                                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(jM5037c, str2, AiDrawingSamsungAnalyticsUtils.m4793c()));
                                } else {
                                    DebugToast.f9881a.getClass();
                                    DebugToast.m5176a(drawingActivity, "Sketch To Image.");
                                    AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils2 = AiDrawingSamsungAnalyticsUtils.f8400a;
                                    long jM5037c2 = aiDrawingSettingsProvider.m5037c() + 1;
                                    aiDrawingSamsungAnalyticsUtils2.getClass();
                                    Event.f8423a.getClass();
                                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(jM5037c2, Event.f8434l.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                                }
                                if (((Boolean) c4428y1.f21943a.getValue()).booleanValue()) {
                                    emitter2.m4809a(FlowEvent.SetDebugCommand.f8519a, "");
                                }
                                emitter2.m4809a(FlowEvent.SketchToImage.f8533a, "");
                            } else if (rectF2.isEmpty()) {
                                ModeStateManager.f8683a.getClass();
                                if (ModeStateManager.m4866f() && iIntValue == 0 && rectF2.isEmpty()) {
                                    DebugToast.f9881a.getClass();
                                    DebugToast.m5176a(drawingActivity, "Sketch To Image. - origin regeneration");
                                    AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils3 = AiDrawingSamsungAnalyticsUtils.f8400a;
                                    long jM5037c3 = aiDrawingSettingsProvider.m5037c() + 1;
                                    aiDrawingSamsungAnalyticsUtils3.getClass();
                                    Event.f8423a.getClass();
                                    String str3 = Event.f8445w.f8449a;
                                    aiDrawingSamsungAnalyticsUtils3.getClass();
                                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(jM5037c3, str3, AiDrawingSamsungAnalyticsUtils.m4793c()));
                                    FlowFactory.f8474a.getClass();
                                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SketchToImage.f8533a, "");
                                } else {
                                    DebugToast.f9881a.getClass();
                                    DebugToast.m5176a(drawingActivity, "Sketch guided edit.");
                                    AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils4 = AiDrawingSamsungAnalyticsUtils.f8400a;
                                    aiDrawingSamsungAnalyticsUtils4.getClass();
                                    Event.f8423a.getClass();
                                    SaEvent saEvent = Event.f8446x;
                                    String str4 = saEvent.f8449a;
                                    String str5 = saEvent.f8450b;
                                    aiDrawingSamsungAnalyticsUtils4.getClass();
                                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(str4, str5));
                                    FlowFactory.f8474a.getClass();
                                    SharedFlowDelegate.Emitter emitter3 = FlowFactory.f8476c.f8552d;
                                    emitter3.m4809a(FlowEvent.MakeMaskingView.f8501a, "");
                                    emitter3.m4809a(FlowEvent.SketchGuidedEdit.f8532a, "");
                                    if (((Boolean) c4428y1.f21943a.getValue()).booleanValue()) {
                                        emitter3.m4809a(FlowEvent.SetDebugCommand.f8519a, "");
                                    }
                                }
                            } else {
                                DebugToast.f9881a.getClass();
                                DebugToast.m5176a(drawingActivity, "Sketch guided edit.");
                                ModeStateManager.f8683a.getClass();
                                if (ModeStateManager.m4861a()) {
                                    AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils5 = AiDrawingSamsungAnalyticsUtils.f8400a;
                                    aiDrawingSamsungAnalyticsUtils5.getClass();
                                    Event.f8423a.getClass();
                                    SaEvent saEvent2 = Event.f8446x;
                                    String str6 = saEvent2.f8449a;
                                    String str7 = saEvent2.f8450b;
                                    aiDrawingSamsungAnalyticsUtils5.getClass();
                                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(str6, str7));
                                } else if (ModeStateManager.m4864d() && iIntValue == 0) {
                                    AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                    Event.f8423a.getClass();
                                    SaEvent saEvent3 = Event.f8448z;
                                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent3.f8449a, saEvent3.f8450b));
                                }
                                FlowFactory.f8474a.getClass();
                                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                                sharedFlowDelegate.f8552d.m4809a(FlowEvent.MakeMaskingView.f8501a, "");
                                sharedFlowDelegate.f8552d.m4809a(FlowEvent.SketchGuidedEdit.f8532a, "");
                            }
                        }
                    }
                    return Unit.f28134a;
                }
            };
            this.f8930e = 1;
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
