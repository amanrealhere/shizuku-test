package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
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
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.HeroHighlighter$highlightText$1", m18691f = "HeroHighlighter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class HeroHighlighter$highlightText$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ HeroHighlighter f10480e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ MotionEvent f10481f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Rect f10482s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeroHighlighter$highlightText$1(HeroHighlighter heroHighlighter, MotionEvent motionEvent, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.f10480e = heroHighlighter;
        this.f10481f = motionEvent;
        this.f10482s = rect;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new HeroHighlighter$highlightText$1(this.f10480e, this.f10481f, this.f10482s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        HeroHighlighter$highlightText$1 heroHighlighter$highlightText$1 = (HeroHighlighter$highlightText$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        heroHighlighter$highlightText$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        MotionEvent motionEvent = this.f10481f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        try {
            SelectionHandler selectionHandler = this.f10480e.f10470a;
            AbstractC6405j.m14275c(motionEvent);
            selectionHandler.m5885b(motionEvent, SelectionMethod.SELECTION_METHOD_AUTO_HIGHLIGHT_TAP, 200L, new BoundaryEntity(this.f10482s));
            return Unit.f28134a;
        } finally {
            motionEvent.recycle();
        }
    }
}
