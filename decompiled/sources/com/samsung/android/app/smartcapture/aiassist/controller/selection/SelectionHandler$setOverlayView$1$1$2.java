package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "ocrResultEntityExtracted", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler$setOverlayView$1$1$2", m18691f = "SelectionHandler.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SelectionHandler$setOverlayView$1$1$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11644e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ OverlayViewController f11645f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionHandler$setOverlayView$1$1$2(OverlayViewController overlayViewController, Continuation continuation) {
        super(2, continuation);
        this.f11645f = overlayViewController;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        SelectionHandler$setOverlayView$1$1$2 selectionHandler$setOverlayView$1$1$2 = new SelectionHandler$setOverlayView$1$1$2(this.f11645f, continuation);
        selectionHandler$setOverlayView$1$1$2.f11644e = obj;
        return selectionHandler$setOverlayView$1$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SelectionHandler$setOverlayView$1$1$2 selectionHandler$setOverlayView$1$1$2 = (SelectionHandler$setOverlayView$1$1$2) create((TextData) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        selectionHandler$setOverlayView$1$1$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        TextData textData = (TextData) this.f11644e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        OverlayViewController overlayViewController = this.f11645f;
        overlayViewController.getClass();
        AbstractC6405j.m14278f(textData, "textData");
        overlayViewController.f12735a.setTextData(textData);
        return Unit.f28134a;
    }
}
