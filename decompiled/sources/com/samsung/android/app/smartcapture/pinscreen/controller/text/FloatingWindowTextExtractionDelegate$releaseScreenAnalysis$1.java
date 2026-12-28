package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7329l;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$releaseScreenAnalysis$1", m18691f = "FloatingWindowTextExtractionDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class FloatingWindowTextExtractionDelegate$releaseScreenAnalysis$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ FloatingWindowTextExtractionDelegate f13716e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingWindowTextExtractionDelegate$releaseScreenAnalysis$1(FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate, Continuation continuation) {
        super(2, continuation);
        this.f13716e = floatingWindowTextExtractionDelegate;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new FloatingWindowTextExtractionDelegate$releaseScreenAnalysis$1(this.f13716e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FloatingWindowTextExtractionDelegate$releaseScreenAnalysis$1 floatingWindowTextExtractionDelegate$releaseScreenAnalysis$1 = (FloatingWindowTextExtractionDelegate$releaseScreenAnalysis$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        floatingWindowTextExtractionDelegate$releaseScreenAnalysis$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ((ScreenAnalysisImpl) ((ScreenAnalysis) this.f13716e.f13683e.getValue())).m7829f(AbstractC7329l.m15683Q(new ScreenAiOption[]{new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true), new ScreenAiOption(ScreenAiFeature.NAMED_TEXT_EXTRACTION), new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION, ScreenAiSubFeature.DEFAULT, true)}));
        return Unit.f28134a;
    }
}
