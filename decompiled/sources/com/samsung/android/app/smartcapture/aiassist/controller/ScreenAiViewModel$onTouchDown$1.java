package com.samsung.android.app.smartcapture.aiassist.controller;

import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$onTouchDown$1", m18691f = "ScreenAiViewModel.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$onTouchDown$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ScreenAiViewModel f10653e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$onTouchDown$1(ScreenAiViewModel screenAiViewModel, Continuation continuation) {
        super(2, continuation);
        this.f10653e = screenAiViewModel;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$onTouchDown$1(this.f10653e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenAiViewModel$onTouchDown$1 screenAiViewModel$onTouchDown$1 = (ScreenAiViewModel$onTouchDown$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        screenAiViewModel$onTouchDown$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ScreenAiViewModel screenAiViewModel = this.f10653e;
        screenAiViewModel.f10553L.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ScreenAiOptionBuildDelegate.m5628a(linkedHashSet, ScreenAiSubFeature.DEFAULT);
        Rune.f13043a.getClass();
        if (Rune.m6397p()) {
            linkedHashSet.add(new ScreenAiOption(ScreenAiFeature.MULTIMODAL_INFERENCE, ScreenAiSubFeature.MULTIMODAL_EXTRACTION, true));
        }
        ScreenAiViewModel.m5635j(screenAiViewModel, AbstractC7332o.m15770z0(linkedHashSet));
        return Unit.f28134a;
    }
}
