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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.executor.ScribbleAutoBatchTestExecutor$execute$1$job$1", m18691f = "ScribbleAutoBatchTestExecutor.kt", m18692l = {27}, m18693m = "invokeSuspend", m18694v = 1)
final class ScribbleAutoBatchTestExecutor$execute$1$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9219H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9220L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9221M;

    /* JADX INFO: renamed from: e */
    public int f9222e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9223f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScribbleAutoBatchTestExecutor f9224s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScribbleAutoBatchTestExecutor$execute$1$job$1(ScribbleAutoBatchTestExecutor scribbleAutoBatchTestExecutor, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f9224s = scribbleAutoBatchTestExecutor;
        this.f9219H = str;
        this.f9220L = str2;
        this.f9221M = str3;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ScribbleAutoBatchTestExecutor$execute$1$job$1 scribbleAutoBatchTestExecutor$execute$1$job$1 = new ScribbleAutoBatchTestExecutor$execute$1$job$1(this.f9224s, this.f9219H, this.f9220L, this.f9221M, continuation);
        scribbleAutoBatchTestExecutor$execute$1$job$1.f9223f = obj;
        return scribbleAutoBatchTestExecutor$execute$1$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScribbleAutoBatchTestExecutor$execute$1$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f9223f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9222e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ScribbleAutoBatchTestExecutor scribbleAutoBatchTestExecutor = this.f9224s;
            ControlNetTestManager controlNetTestManager = new ControlNetTestManager(scribbleAutoBatchTestExecutor.f9210b, scribbleAutoBatchTestExecutor.f9211c, scribbleAutoBatchTestExecutor.f9212d);
            this.f9223f = null;
            this.f9222e = 1;
            if (controlNetTestManager.m4941b(coroutineScope, this.f9219H, this.f9220L, this.f9221M, this) == enumC9174a) {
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
