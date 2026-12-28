package com.samsung.android.app.smartcapture.aiassist.controller;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4371d1;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$collectTextExtractionResult$1", m18691f = "ScreenAiViewModel.kt", m18692l = {172}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$collectTextExtractionResult$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10625e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiViewModel f10626f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C2267c f10627s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$collectTextExtractionResult$1(ScreenAiViewModel screenAiViewModel, C2267c c2267c, Continuation continuation) {
        super(2, continuation);
        this.f10626f = screenAiViewModel;
        this.f10627s = c2267c;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$collectTextExtractionResult$1(this.f10626f, this.f10627s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$collectTextExtractionResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10625e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4371d1 c4371d1 = this.f10626f.f10561c;
            final C2267c c2267c = this.f10627s;
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$collectTextExtractionResult$1.1
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    Pair pair = (Pair) obj2;
                    ScreenAiOption screenAiOption = (ScreenAiOption) pair.f28131a;
                    List list = (List) pair.f28132b;
                    if (screenAiOption.f16502a == ScreenAiFeature.TEXT_EXTRACTION) {
                        c2267c.invoke(list);
                    }
                    return Unit.f28134a;
                }
            };
            this.f10625e = 1;
            c4371d1.getClass();
            if (C4371d1.m11818n(c4371d1, interfaceC4390k, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        throw new C0436e0(6);
    }
}
