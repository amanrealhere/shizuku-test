package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$selectionHandlerInterface$1;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextKt;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import ng.C7548a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler$setOverlayView$1$1$1", m18691f = "SelectionHandler.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SelectionHandler$setOverlayView$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SelectionHandler f11641e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextData f11642f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RectF f11643s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionHandler$setOverlayView$1$1$1(SelectionHandler selectionHandler, TextData textData, RectF rectF, Continuation continuation) {
        super(2, continuation);
        this.f11641e = selectionHandler;
        this.f11642f = textData;
        this.f11643s = rectF;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectionHandler$setOverlayView$1$1$1(this.f11641e, this.f11642f, this.f11643s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionHandler$setOverlayView$1$1$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        AiAssistSmartSelectActivity$selectionHandlerInterface$1 aiAssistSmartSelectActivity$selectionHandlerInterface$1 = this.f11641e.f11616d;
        if (aiAssistSmartSelectActivity$selectionHandlerInterface$1 == null) {
            AbstractC6405j.m14283k("selectionHandlerInterface");
            throw null;
        }
        Rect rect = new Rect();
        this.f11643s.roundOut(rect);
        TextData textData = this.f11642f;
        AbstractC6405j.m14278f(textData, "textData");
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiAssistSmartSelectActivity$selectionHandlerInterface$1.f10427a;
        AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
        ScreenAnalysis screenAnalysisM5642p = aiAssistSmartSelectActivity.m5600R().m5642p();
        ScreenAiFeature screenAiFeature = ScreenAiFeature.NAMED_TEXT_EXTRACTION;
        Rune.f13043a.getClass();
        List listMo7833d = ((ScreenAnalysisImpl) screenAnalysisM5642p).f16398a.m7815a(screenAiFeature).mo7833d(new ScreenAiOption(screenAiFeature, Rune.m6392k() ? ScreenAiSubFeature.NAMED_TEXT_FULL : ScreenAiSubFeature.NAMED_TEXT_ESSENTIAL, true), ScreenAiContextKt.m7841a(new C7548a(8, rect, textData)));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listMo7833d) {
            if (obj2 instanceof NamedTextEntity) {
                arrayList.add(obj2);
            }
        }
        OcrData ocrData = textData.getOcrData();
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((NamedTextEntity) it.next()).f16697c);
        }
        return new TextData(ocrData, new EntityData(AbstractC7332o.m15766x0(arrayList2), null, 2, null));
    }
}
