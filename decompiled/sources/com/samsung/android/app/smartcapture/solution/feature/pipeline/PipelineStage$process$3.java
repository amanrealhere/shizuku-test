package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$3", m18691f = "PipelineStage.kt", m18692l = {98}, m18693m = "invokeSuspend", m18694v = 1)
final class PipelineStage$process$3 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Bitmap f16629H;

    /* JADX INFO: renamed from: e */
    public int f16630e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ PipelineStage$process$$inlined$map$1 f16631f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PipelineStage f16632s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$3$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    final class C26231<T> implements InterfaceC4390k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PipelineStage f16633a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Bitmap f16634b;

        public C26231(PipelineStage pipelineStage, Bitmap bitmap) {
            this.f16633a = pipelineStage;
            this.f16634b = bitmap;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        @Override // p131ey.InterfaceC4390k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo2071h(List list, Continuation continuation) {
            PipelineStage$process$3$1$emit$1 pipelineStage$process$3$1$emit$1;
            if (continuation instanceof PipelineStage$process$3$1$emit$1) {
                pipelineStage$process$3$1$emit$1 = (PipelineStage$process$3$1$emit$1) continuation;
                int i11 = pipelineStage$process$3$1$emit$1.f16637s;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    pipelineStage$process$3$1$emit$1.f16637s = i11 - Integer.MIN_VALUE;
                } else {
                    pipelineStage$process$3$1$emit$1 = new PipelineStage$process$3$1$emit$1(this, continuation);
                }
            } else {
                pipelineStage$process$3$1$emit$1 = new PipelineStage$process$3$1$emit$1(this, continuation);
            }
            PipelineStage$process$3$1$emit$1 pipelineStage$process$3$1$emit$2 = pipelineStage$process$3$1$emit$1;
            Object objM7860a = pipelineStage$process$3$1$emit$2.f16635e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = pipelineStage$process$3$1$emit$2.f16637s;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM7860a);
                PipelineStage pipelineStage = this.f16633a;
                ScreenAiOption screenAiOption = pipelineStage.f16577b;
                ScreenAiContext screenAiContext = pipelineStage.f16578c;
                pipelineStage$process$3$1$emit$2.f16637s = 1;
                objM7860a = pipelineStage.m7860a(screenAiOption, screenAiContext, list, this.f16634b, pipelineStage$process$3$1$emit$2);
                if (objM7860a == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM7860a);
            }
            ((Boolean) objM7860a).getClass();
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineStage$process$3(PipelineStage$process$$inlined$map$1 pipelineStage$process$$inlined$map$1, PipelineStage pipelineStage, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f16631f = pipelineStage$process$$inlined$map$1;
        this.f16632s = pipelineStage;
        this.f16629H = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new PipelineStage$process$3(this.f16631f, this.f16632s, this.f16629H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PipelineStage$process$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16630e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C26231 c26231 = new C26231(this.f16632s, this.f16629H);
            this.f16630e = 1;
            if (this.f16631f.mo2086c(c26231, this) == enumC9174a) {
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
