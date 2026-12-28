package com.samsung.android.app.smartcapture.aiassist.p061vi;

import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.smartcapture.aiassist.view.GuideTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$showTextViewAnimation$2", m18691f = "AiSelectAnimator.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectAnimator$showTextViewAnimation$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ GuideTextView f12493e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LottieAnimationView f12494f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectAnimator$showTextViewAnimation$2(GuideTextView guideTextView, LottieAnimationView lottieAnimationView, Continuation continuation) {
        super(2, continuation);
        this.f12493e = guideTextView;
        this.f12494f = lottieAnimationView;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectAnimator$showTextViewAnimation$2(this.f12493e, this.f12494f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AiSelectAnimator$showTextViewAnimation$2 aiSelectAnimator$showTextViewAnimation$2 = (AiSelectAnimator$showTextViewAnimation$2) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        aiSelectAnimator$showTextViewAnimation$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        AiSelectAnimator.m6112e(AiSelectAnimator.f12476a, this.f12493e, this.f12494f);
        return Unit.f28134a;
    }
}
