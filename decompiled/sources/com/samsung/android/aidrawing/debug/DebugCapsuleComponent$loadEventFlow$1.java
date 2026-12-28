package com.samsung.android.aidrawing.debug;

import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.C0533f0;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.databinding.AiDrawingDebugCapsuleLayoutBinding;
import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p131ey.C4426x0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.debug.DebugCapsuleComponent$loadEventFlow$1", m18691f = "DebugCapsuleComponent.kt", m18692l = {58}, m18693m = "invokeSuspend", m18694v = 1)
final class DebugCapsuleComponent$loadEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f8915e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ DebugCapsuleComponent f8916f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugCapsuleComponent$loadEventFlow$1(DebugCapsuleComponent debugCapsuleComponent, Continuation continuation) {
        super(2, continuation);
        this.f8916f = debugCapsuleComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new DebugCapsuleComponent$loadEventFlow$1(this.f8916f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DebugCapsuleComponent$loadEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f8915e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final DebugCapsuleComponent debugCapsuleComponent = this.f8916f;
            final C4426x0 c4426x0 = debugCapsuleComponent.f8398b.f8547a;
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.aidrawing.debug.DebugCapsuleComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.aidrawing.debug.DebugCapsuleComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class AnonymousClass2<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f8919a;

                    /* JADX INFO: renamed from: com.samsung.android.aidrawing.debug.DebugCapsuleComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.debug.DebugCapsuleComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2", m18691f = "DebugCapsuleComponent.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f8920e;

                        /* JADX INFO: renamed from: f */
                        public int f8921f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f8920e = obj;
                            this.f8921f |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.mo2071h(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4390k interfaceC4390k) {
                        this.f8919a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f8921f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f8921f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f8920e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f8921f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            FlowEvent flowEvent = (FlowEvent) obj;
                            if (AbstractC6405j.m14274b(flowEvent, FlowEvent.InitComponents.f8496a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ChangeDebugMode.f8478a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SetDebugCommand.f8519a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateDescription.f8537a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.DestroyComponents.f8482a)) {
                                anonymousClass1.f8921f = 1;
                                if (this.f8919a.mo2071h(obj, anonymousClass1) == enumC9174a) {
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
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.debug.DebugCapsuleComponent$loadEventFlow$1.2
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    TextView textView;
                    EditText editText;
                    EditText editText2;
                    DebugCapsuleView debugCapsuleView;
                    DebugCapsuleView debugCapsuleView2;
                    FlowEvent event = (FlowEvent) obj2;
                    DebugCapsuleComponent debugCapsuleComponent2 = debugCapsuleComponent;
                    DebugCapsuleViewModel debugCapsuleViewModel = debugCapsuleComponent2.f8912f;
                    AbstractC6405j.m14278f(event, "event");
                    debugCapsuleComponent2.f8911e.m4853d("handleEvent() ".concat(FlowEvent.m4805a(event)), new Object[0]);
                    if (event.equals(FlowEvent.InitComponents.f8496a)) {
                        AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding = debugCapsuleComponent2.f8910d;
                        aiDrawingDebugCapsuleLayoutBinding.getClass();
                        debugCapsuleViewModel.getClass();
                        debugCapsuleViewModel.f8924b.m4853d("set bindingView", new Object[0]);
                        debugCapsuleViewModel.f8925c = aiDrawingDebugCapsuleLayoutBinding;
                        aiDrawingDebugCapsuleLayoutBinding.m13167o(debugCapsuleComponent2.f8914h);
                    } else if (event.equals(FlowEvent.ChangeDebugMode.f8478a)) {
                        boolean zBooleanValue = ((Boolean) debugCapsuleComponent2.f8399c.f8587H.f21943a.getValue()).booleanValue();
                        FlowFactory.f8474a.getClass();
                        FlowFactory.f8475b.f8631P.m4826g(!zBooleanValue);
                        C0533f0 c0533f0 = debugCapsuleViewModel.f8926d;
                        LoggerBase loggerBase = debugCapsuleViewModel.f8924b;
                        if (zBooleanValue) {
                            loggerBase.m4853d("Debug View Hide.", new Object[0]);
                            c0533f0.mo1501d(8);
                            AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding2 = debugCapsuleViewModel.f8925c;
                            if (aiDrawingDebugCapsuleLayoutBinding2 != null && (debugCapsuleView = aiDrawingDebugCapsuleLayoutBinding2.f8819l2) != null) {
                                loggerBase.m4853d("Set to GONE with binding", new Object[0]);
                                debugCapsuleView.setVisibility(8);
                            }
                        } else {
                            loggerBase.m4853d("Debug View Visible.", new Object[0]);
                            c0533f0.mo1501d(0);
                            AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding3 = debugCapsuleViewModel.f8925c;
                            if (aiDrawingDebugCapsuleLayoutBinding3 != null && (debugCapsuleView2 = aiDrawingDebugCapsuleLayoutBinding3.f8819l2) != null) {
                                loggerBase.m4853d("Set to VISIBLE with binding", new Object[0]);
                                debugCapsuleView2.setVisibility(0);
                            }
                        }
                    } else if (event.equals(FlowEvent.SetDebugCommand.f8519a)) {
                        AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding4 = debugCapsuleViewModel.f8925c;
                        Editable text = null;
                        String strValueOf = String.valueOf((aiDrawingDebugCapsuleLayoutBinding4 == null || (editText2 = aiDrawingDebugCapsuleLayoutBinding4.f8818k2) == null) ? null : editText2.getText());
                        AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding5 = debugCapsuleViewModel.f8925c;
                        if (aiDrawingDebugCapsuleLayoutBinding5 != null && (editText = aiDrawingDebugCapsuleLayoutBinding5.f8817j2) != null) {
                            text = editText.getText();
                        }
                        String strValueOf2 = String.valueOf(text);
                        debugCapsuleViewModel.f8924b.m4853d(AbstractC0073a.m162n("setDebugCommand style=", strValueOf, ", negative=", strValueOf2), new Object[0]);
                        FlowFactory.f8474a.getClass();
                        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
                        stateFlowDelegate.f8631P.m4816F(strValueOf);
                        stateFlowDelegate.f8631P.m4839t(strValueOf2);
                    } else if (event.equals(FlowEvent.UpdateDescription.f8537a)) {
                        debugCapsuleViewModel.getClass();
                        FlowFactory.f8474a.getClass();
                        String str = (String) FlowFactory.f8475b.f8632Q.f8599j.f21943a.getValue();
                        AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding6 = debugCapsuleViewModel.f8925c;
                        if (aiDrawingDebugCapsuleLayoutBinding6 != null && (textView = aiDrawingDebugCapsuleLayoutBinding6.f8816i2) != null) {
                            textView.setText(str);
                        }
                    } else if (event.equals(FlowEvent.DestroyComponents.f8482a)) {
                        debugCapsuleComponent2.mo4789a();
                    }
                    return Unit.f28134a;
                }
            };
            this.f8915e = 1;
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
