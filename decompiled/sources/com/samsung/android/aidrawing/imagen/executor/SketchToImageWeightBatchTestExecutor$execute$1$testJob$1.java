package com.samsung.android.aidrawing.imagen.executor;

import com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.executor.SketchToImageWeightBatchTestExecutor$execute$1$testJob$1", m18691f = "SketchToImageWeightBatchTestExecutor.kt", m18692l = {29}, m18693m = "invokeSuspend", m18694v = 1)
final class SketchToImageWeightBatchTestExecutor$execute$1$testJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9277H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9278L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ int f9279M;

    /* JADX INFO: renamed from: e */
    public int f9280e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9281f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ SketchToImageWeightBatchTestExecutor f9282s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SketchToImageWeightBatchTestExecutor$execute$1$testJob$1(SketchToImageWeightBatchTestExecutor sketchToImageWeightBatchTestExecutor, String str, String str2, int i11, Continuation continuation) {
        super(2, continuation);
        this.f9282s = sketchToImageWeightBatchTestExecutor;
        this.f9277H = str;
        this.f9278L = str2;
        this.f9279M = i11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        SketchToImageWeightBatchTestExecutor$execute$1$testJob$1 sketchToImageWeightBatchTestExecutor$execute$1$testJob$1 = new SketchToImageWeightBatchTestExecutor$execute$1$testJob$1(this.f9282s, this.f9277H, this.f9278L, this.f9279M, continuation);
        sketchToImageWeightBatchTestExecutor$execute$1$testJob$1.f9281f = obj;
        return sketchToImageWeightBatchTestExecutor$execute$1$testJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SketchToImageWeightBatchTestExecutor$execute$1$testJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f9281f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9280e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            SketchToImageWeightBatchTestExecutor sketchToImageWeightBatchTestExecutor = this.f9282s;
            ControlNetTestManager controlNetTestManager = new ControlNetTestManager(sketchToImageWeightBatchTestExecutor.f9269b, sketchToImageWeightBatchTestExecutor.f9270c, sketchToImageWeightBatchTestExecutor.f9271d);
            this.f9281f = null;
            this.f9280e = 1;
            if (controlNetTestManager.m4943d(coroutineScope, this.f9277H, this.f9278L, this.f9279M, this) == enumC9174a) {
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
