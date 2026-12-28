package com.samsung.android.app.smartcapture.solution.feature;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate;
import java.util.Iterator;
import java.util.Set;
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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl$release$1", m18691f = "ScreenAnalysisImpl.kt", m18692l = {109}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAnalysisImpl$release$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f16413e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Set f16414f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScreenAnalysisImpl f16415s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAnalysisImpl$release$1(Set set, ScreenAnalysisImpl screenAnalysisImpl, Continuation continuation) {
        super(2, continuation);
        this.f16414f = set;
        this.f16415s = screenAnalysisImpl;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAnalysisImpl$release$1(this.f16414f, this.f16415s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAnalysisImpl$release$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ScreenAnalysisImpl screenAnalysisImpl;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16413e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            Iterator it = this.f16414f.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                screenAnalysisImpl = this.f16415s;
                if (!zHasNext) {
                    break;
                }
                screenAnalysisImpl.f16398a.m7815a(((ScreenAiOption) it.next()).f16502a).release();
            }
            PipelineDelegate pipelineDelegate = screenAnalysisImpl.f16399b;
            this.f16413e = 1;
            if (pipelineDelegate.m7857h(this) == enumC9174a) {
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
