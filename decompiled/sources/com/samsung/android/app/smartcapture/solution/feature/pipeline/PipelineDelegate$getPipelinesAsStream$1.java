package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p106dy.InterfaceC4077z;
import p131ey.InterfaceC4422v0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14256d2 = {"Ldy/z;", "Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/Snapshot;", "", "<anonymous>", "(Ldy/z;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$getPipelinesAsStream$1", m18691f = "PipelineDelegate.kt", m18692l = {109}, m18693m = "invokeSuspend", m18694v = 1)
final class PipelineDelegate$getPipelinesAsStream$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f16540H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ScreenAiOption f16541L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Bitmap f16542M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScreenAiContext f16543Q;

    /* JADX INFO: renamed from: e */
    public int f16544e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f16545f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PipelineDelegate f16546s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineDelegate$getPipelinesAsStream$1(PipelineDelegate pipelineDelegate, int i11, ScreenAiOption screenAiOption, Bitmap bitmap, ScreenAiContext screenAiContext, Continuation continuation) {
        super(2, continuation);
        this.f16546s = pipelineDelegate;
        this.f16540H = i11;
        this.f16541L = screenAiOption;
        this.f16542M = bitmap;
        this.f16543Q = screenAiContext;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        PipelineDelegate$getPipelinesAsStream$1 pipelineDelegate$getPipelinesAsStream$1 = new PipelineDelegate$getPipelinesAsStream$1(this.f16546s, this.f16540H, this.f16541L, this.f16542M, this.f16543Q, continuation);
        pipelineDelegate$getPipelinesAsStream$1.f16545f = obj;
        return pipelineDelegate$getPipelinesAsStream$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PipelineDelegate$getPipelinesAsStream$1) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4077z interfaceC4077z = (InterfaceC4077z) this.f16545f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16544e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            int i12 = this.f16540H;
            PipelineDelegate pipelineDelegate = this.f16546s;
            ScreenAiOption screenAiOption = this.f16541L;
            InterfaceC4422v0 interfaceC4422v0M7851b = PipelineDelegate.m7851b(pipelineDelegate, i12, screenAiOption);
            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(pipelineDelegate.f16518e, null, null, new PipelineDelegate$getPipelinesAsStream$1$job$1(pipelineDelegate, this.f16542M, this.f16541L, this.f16543Q, interfaceC4422v0M7851b, interfaceC4077z, null), 3);
            pipelineDelegate.f16521h.put(screenAiOption, c0915p1M2345C);
            this.f16545f = null;
            this.f16544e = 1;
            if (c0915p1M2345C.mo2426l(this) == enumC9174a) {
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
