package com.samsung.android.app.smartcapture.aiassist.controller;

import com.samsung.android.app.smartcapture.aiassist.controller.state.GuideViewUiState;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4410q1;
import p471u6.C10037b;
import p471u6.C10038c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel$updateGuideTextCoordination$1", m18691f = "AiSelectUiViewModel.kt", m18692l = {LlmServiceConst.Error.Code.DEVICE_WATCH_DATA_LAYER_ERROR}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectUiViewModel$updateGuideTextCoordination$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10464e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectUiViewModel f10465f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C10038c f10466s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectUiViewModel$updateGuideTextCoordination$1(AiSelectUiViewModel aiSelectUiViewModel, C10038c c10038c, Continuation continuation) {
        super(2, continuation);
        this.f10465f = aiSelectUiViewModel;
        this.f10466s = c10038c;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectUiViewModel$updateGuideTextCoordination$1(this.f10465f, this.f10466s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectUiViewModel$updateGuideTextCoordination$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10464e;
        Unit unit = Unit.f28134a;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        C4410q1 c4410q1 = this.f10465f.f10450d;
        GuideViewUiState.UpdateTextCoordination updateTextCoordination = new GuideViewUiState.UpdateTextCoordination(this.f10466s.f41073c.equals(C10037b.f41066g));
        this.f10464e = 1;
        c4410q1.getClass();
        c4410q1.m11857m(null, updateTextCoordination);
        return unit == enumC9174a ? enumC9174a : unit;
    }
}
