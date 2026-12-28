package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import mu.AbstractC7329l;
import p021ay.C0918q1;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p160fy.C4927q;
import p522w9.AbstractC11075gb;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, m14256d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ley/j;", "kotlinx-coroutines-core"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PipelineStage$process$$inlined$combine$1 implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4387j[] f16603a;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$$inlined$combine$1$3 */
    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m14256d2 = {"R", "T", "Ley/k;", "", "it", "", "<anonymous>", "(Ley/k;Lkotlin/Array;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$$inlined$combine$1$3", m18691f = "PipelineStage.kt", m18692l = {288}, m18693m = "invokeSuspend", m18694v = 1)
    public final class C26203 extends AbstractC9534h implements Function3 {

        /* JADX INFO: renamed from: e */
        public int f16605e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ InterfaceC4390k f16606f;

        /* JADX INFO: renamed from: s */
        public /* synthetic */ Object[] f16607s;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C26203 c26203 = new C26203(3, (Continuation) obj3);
            c26203.f16606f = (InterfaceC4390k) obj;
            c26203.f16607s = (Object[]) obj2;
            return c26203.invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f16605e;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                InterfaceC4390k interfaceC4390k = this.f16606f;
                List listM15681O = AbstractC7329l.m15681O((Snapshot[]) this.f16607s);
                this.f16606f = null;
                this.f16607s = null;
                this.f16605e = 1;
                if (interfaceC4390k.mo2071h(listM15681O, this) == enumC9174a) {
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

    public PipelineStage$process$$inlined$combine$1(InterfaceC4387j[] interfaceC4387jArr) {
        this.f16603a = interfaceC4387jArr;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        final InterfaceC4387j[] interfaceC4387jArr = this.f16603a;
        C4927q c4927q = new C4927q(interfaceC4387jArr, new Function0() { // from class: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$$inlined$combine$1.2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new Snapshot[interfaceC4387jArr.length];
            }
        }, new C26203(3, null), interfaceC4390k, null);
        C0918q1 c0918q1 = new C0918q1(continuation.getContext(), continuation, 1);
        Object objM20388a = AbstractC11075gb.m20388a(c0918q1, c0918q1, c4927q);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        Unit unit = Unit.f28134a;
        if (objM20388a != enumC9174a) {
            objM20388a = unit;
        }
        return objM20388a == enumC9174a ? objM20388a : unit;
    }
}
