package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.InterfaceC4422v0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/Snapshot;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$getAnalysisAsyncJob$1", m18691f = "PipelineDelegate.kt", m18692l = {122, 124}, m18693m = "invokeSuspend", m18694v = 1)
final class PipelineDelegate$getAnalysisAsyncJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f16532H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Bitmap f16533L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ PipelineDelegate f16534M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScreenAiOption f16535Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ ScreenAiContext f16536X;

    /* JADX INFO: renamed from: e */
    public int f16537e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4422v0 f16538f;

    /* JADX INFO: renamed from: s */
    public long f16539s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineDelegate$getAnalysisAsyncJob$1(Bitmap bitmap, PipelineDelegate pipelineDelegate, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, Continuation continuation) {
        super(2, continuation);
        this.f16533L = bitmap;
        this.f16534M = pipelineDelegate;
        this.f16535Q = screenAiOption;
        this.f16536X = screenAiContext;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new PipelineDelegate$getAnalysisAsyncJob$1(this.f16533L, this.f16534M, this.f16535Q, this.f16536X, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PipelineDelegate$getAnalysisAsyncJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int iHashCode;
        InterfaceC4422v0 interfaceC4422v0;
        long j11;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16532H;
        ScreenAiOption screenAiOption = this.f16535Q;
        PipelineDelegate pipelineDelegate = this.f16534M;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            Bitmap bitmap = this.f16533L;
            iHashCode = bitmap.hashCode();
            InterfaceC4422v0 interfaceC4422v0M7851b = PipelineDelegate.m7851b(pipelineDelegate, iHashCode, screenAiOption);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f16538f = interfaceC4422v0M7851b;
            this.f16537e = iHashCode;
            this.f16539s = jCurrentTimeMillis;
            this.f16532H = 1;
            if (PipelineDelegate.m7852c(pipelineDelegate, bitmap, screenAiOption, this.f16536X, this) != enumC9174a) {
                interfaceC4422v0 = interfaceC4422v0M7851b;
                j11 = jCurrentTimeMillis;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        j11 = this.f16539s;
        iHashCode = this.f16537e;
        interfaceC4422v0 = this.f16538f;
        AbstractC11267qe.m20542b(obj);
        pipelineDelegate.f16516c.mo6511c("[" + screenAiOption + "] close - elapsed time : " + (System.currentTimeMillis() - j11) + " ms", new Object[0]);
        this.f16538f = null;
        this.f16537e = iHashCode;
        this.f16539s = j11;
        this.f16532H = 2;
        Object objM7850a = PipelineDelegate.m7850a(pipelineDelegate, interfaceC4422v0, screenAiOption, this);
        return objM7850a == enumC9174a ? enumC9174a : objM7850a;
    }
}
