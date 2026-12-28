package com.samsung.android.aidrawing.sketchedit;

import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6862k;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.sketchedit.SGEComponent$loadEventFlow$1", m18691f = "SGEComponent.kt", m18692l = {121}, m18693m = "invokeSuspend", m18694v = 1)
final class SGEComponent$loadEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f9498e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SGEComponent f9499f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGEComponent$loadEventFlow$1(SGEComponent sGEComponent, Continuation continuation) {
        super(2, continuation);
        this.f9499f = sGEComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SGEComponent$loadEventFlow$1(this.f9499f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SGEComponent$loadEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9498e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final SGEComponent sGEComponent = this.f9499f;
            final C4426x0 c4426x0 = sGEComponent.f8398b.f8547a;
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.aidrawing.sketchedit.SGEComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.aidrawing.sketchedit.SGEComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2 */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class C20862<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f9502a;

                    /* JADX INFO: renamed from: com.samsung.android.aidrawing.sketchedit.SGEComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.sketchedit.SGEComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2", m18691f = "SGEComponent.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f9503e;

                        /* JADX INFO: renamed from: f */
                        public int f9504f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f9503e = obj;
                            this.f9504f |= Integer.MIN_VALUE;
                            return C20862.this.mo2071h(null, this);
                        }
                    }

                    public C20862(InterfaceC4390k interfaceC4390k) {
                        this.f9502a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f9504f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f9504f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f9503e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f9504f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            FlowEvent flowEvent = (FlowEvent) obj;
                            if (AbstractC6405j.m14274b(flowEvent, FlowEvent.ResetComponents.f8505a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.DestroyComponents.f8482a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.InitComponents.f8496a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SketchGuidedEdit.f8532a)) {
                                anonymousClass1.f9504f = 1;
                                if (this.f9502a.mo2071h(obj, anonymousClass1) == enumC9174a) {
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
                    Object objMo2086c = c4426x0.mo2086c(new C20862(interfaceC4390k), continuation);
                    return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
                }
            };
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.sketchedit.SGEComponent$loadEventFlow$1.2
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    FlowEvent event = (FlowEvent) obj2;
                    AbstractC6405j.m14278f(event, "event");
                    SGEComponent sGEComponent2 = sGEComponent;
                    sGEComponent2.f9485d.m4853d("handleEvent() ".concat(FlowEvent.m4805a(event)), new Object[0]);
                    if (event.equals(FlowEvent.InitComponents.f8496a)) {
                        sGEComponent2.m5043d();
                    } else {
                        if (event.equals(FlowEvent.ResetComponents.f8505a)) {
                            throw new C6862k("An operation is not implemented: Not yet implemented");
                        }
                        if (event.equals(FlowEvent.DestroyComponents.f8482a)) {
                            sGEComponent2.mo4789a();
                        }
                    }
                    return Unit.f28134a;
                }
            };
            this.f9498e = 1;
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
