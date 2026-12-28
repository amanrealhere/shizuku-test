package com.samsung.android.app.smartcapture.aiassist.controller;

import com.samsung.android.app.smartcapture.aiassist.controller.state.GuideViewUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4410q1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel$hideGuideIcon$1", m18691f = "AiSelectUiViewModel.kt", m18692l = {94}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectUiViewModel$hideGuideIcon$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10453e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectUiViewModel f10454f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectUiViewModel$hideGuideIcon$1(AiSelectUiViewModel aiSelectUiViewModel, Continuation continuation) {
        super(2, continuation);
        this.f10454f = aiSelectUiViewModel;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectUiViewModel$hideGuideIcon$1(this.f10454f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectUiViewModel$hideGuideIcon$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10453e;
        Unit unit = Unit.f28134a;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        C4410q1 c4410q1 = this.f10454f.f10450d;
        GuideViewUiState.UpdateIcon updateIcon = new GuideViewUiState.UpdateIcon(8, false);
        this.f10453e = 1;
        c4410q1.getClass();
        c4410q1.m11857m(null, updateIcon);
        return unit == enumC9174a ? enumC9174a : unit;
    }
}
