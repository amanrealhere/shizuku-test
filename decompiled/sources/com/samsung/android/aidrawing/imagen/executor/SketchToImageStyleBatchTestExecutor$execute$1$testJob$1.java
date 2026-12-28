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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.executor.SketchToImageStyleBatchTestExecutor$execute$1$testJob$1", m18691f = "SketchToImageStyleBatchTestExecutor.kt", m18692l = {29}, m18693m = "invokeSuspend", m18694v = 1)
final class SketchToImageStyleBatchTestExecutor$execute$1$testJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9264H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9265L;

    /* JADX INFO: renamed from: e */
    public int f9266e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9267f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ SketchToImageStyleBatchTestExecutor f9268s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SketchToImageStyleBatchTestExecutor$execute$1$testJob$1(SketchToImageStyleBatchTestExecutor sketchToImageStyleBatchTestExecutor, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9268s = sketchToImageStyleBatchTestExecutor;
        this.f9264H = str;
        this.f9265L = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        SketchToImageStyleBatchTestExecutor$execute$1$testJob$1 sketchToImageStyleBatchTestExecutor$execute$1$testJob$1 = new SketchToImageStyleBatchTestExecutor$execute$1$testJob$1(this.f9268s, this.f9264H, this.f9265L, continuation);
        sketchToImageStyleBatchTestExecutor$execute$1$testJob$1.f9267f = obj;
        return sketchToImageStyleBatchTestExecutor$execute$1$testJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SketchToImageStyleBatchTestExecutor$execute$1$testJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f9267f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9266e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            SketchToImageStyleBatchTestExecutor sketchToImageStyleBatchTestExecutor = this.f9268s;
            ControlNetTestManager controlNetTestManager = new ControlNetTestManager(sketchToImageStyleBatchTestExecutor.f9257b, sketchToImageStyleBatchTestExecutor.f9258c, sketchToImageStyleBatchTestExecutor.f9259d);
            this.f9267f = null;
            this.f9266e = 1;
            if (controlNetTestManager.m4942c(coroutineScope, this.f9264H, this.f9265L, this) == enumC9174a) {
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
