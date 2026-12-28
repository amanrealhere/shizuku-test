package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$onTextButtonClicked$1", m18691f = "ScreenAiViewModel.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$onTextButtonClicked$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ScreenAiViewModel f10651e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bitmap f10652f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$onTextButtonClicked$1(ScreenAiViewModel screenAiViewModel, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f10651e = screenAiViewModel;
        this.f10652f = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$onTextButtonClicked$1(this.f10651e, this.f10652f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenAiViewModel$onTextButtonClicked$1 screenAiViewModel$onTextButtonClicked$1 = (ScreenAiViewModel$onTextButtonClicked$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        screenAiViewModel$onTextButtonClicked$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ScreenAiViewModel screenAiViewModel = this.f10651e;
        screenAiViewModel.f10553L.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ScreenAiOptionBuildDelegate.m5630c(linkedHashSet, true);
        ScreenAiViewModel.m5635j(screenAiViewModel, AbstractC7332o.m15770z0(linkedHashSet));
        Log.m6504d("ScreenAiViewModel", "analyze: " + linkedHashSet);
        for (Map.Entry entry : ((ScreenAnalysisImpl) screenAiViewModel.m5642p()).m7826c(this.f10652f, linkedHashSet, new ScreenAiContext(0)).entrySet()) {
            screenAiViewModel.f10560b.mo4803e(new Pair((ScreenAiOption) entry.getKey(), (List) entry.getValue()));
        }
        return Unit.f28134a;
    }
}
