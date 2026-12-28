package com.samsung.android.app.smartcapture.aiassist.controller;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"T", "Ley/k;", "Lkotlin/Pair;", "", "<anonymous>", "(Ley/k;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$withPrevious$1", m18691f = "ScreenAiViewModel.kt", m18692l = {456}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$withPrevious$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10654e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f10655f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC4387j f10656s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$withPrevious$1$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    final class C22641<T> implements InterfaceC4390k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4390k f10657a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6415t f10658b;

        public C22641(InterfaceC4390k interfaceC4390k, C6415t c6415t) {
            this.f10657a = interfaceC4390k;
            this.f10658b = c6415t;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p131ey.InterfaceC4390k
        /* JADX INFO: renamed from: h */
        public final Object mo2071h(Object obj, Continuation continuation) {
            ScreenAiViewModel$withPrevious$1$1$emit$1 screenAiViewModel$withPrevious$1$1$emit$1;
            if (continuation instanceof ScreenAiViewModel$withPrevious$1$1$emit$1) {
                screenAiViewModel$withPrevious$1$1$emit$1 = (ScreenAiViewModel$withPrevious$1$1$emit$1) continuation;
                int i11 = screenAiViewModel$withPrevious$1$1$emit$1.f10659H;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    screenAiViewModel$withPrevious$1$1$emit$1.f10659H = i11 - Integer.MIN_VALUE;
                } else {
                    screenAiViewModel$withPrevious$1$1$emit$1 = new ScreenAiViewModel$withPrevious$1$1$emit$1(this, continuation);
                }
            } else {
                screenAiViewModel$withPrevious$1$1$emit$1 = new ScreenAiViewModel$withPrevious$1$1$emit$1(this, continuation);
            }
            Object obj2 = screenAiViewModel$withPrevious$1$1$emit$1.f10661f;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = screenAiViewModel$withPrevious$1$1$emit$1.f10659H;
            C6415t c6415t = this.f10658b;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj2);
                Pair pair = new Pair(c6415t.f28155a, obj);
                screenAiViewModel$withPrevious$1$1$emit$1.f10660e = obj;
                screenAiViewModel$withPrevious$1$1$emit$1.f10659H = 1;
                if (this.f10657a.mo2071h(pair, screenAiViewModel$withPrevious$1$1$emit$1) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = screenAiViewModel$withPrevious$1$1$emit$1.f10660e;
                AbstractC11267qe.m20542b(obj2);
            }
            c6415t.f28155a = obj;
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$withPrevious$1(InterfaceC4387j interfaceC4387j, Continuation continuation) {
        super(2, continuation);
        this.f10656s = interfaceC4387j;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenAiViewModel$withPrevious$1 screenAiViewModel$withPrevious$1 = new ScreenAiViewModel$withPrevious$1(this.f10656s, continuation);
        screenAiViewModel$withPrevious$1.f10655f = obj;
        return screenAiViewModel$withPrevious$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$withPrevious$1) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f10655f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10654e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C22641 c22641 = new C22641(interfaceC4390k, new C6415t());
            this.f10655f = null;
            this.f10654e = 1;
            if (this.f10656s.mo2086c(c22641, this) == enumC9174a) {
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
