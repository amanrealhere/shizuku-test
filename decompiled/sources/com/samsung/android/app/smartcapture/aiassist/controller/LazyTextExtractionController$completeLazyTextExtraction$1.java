package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import aq.C0731e;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import p434ry.C9275a1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.LazyTextExtractionController$completeLazyTextExtraction$1", m18691f = "LazyTextExtractionController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class LazyTextExtractionController$completeLazyTextExtraction$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ LazyTextExtractionController f10503e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ MotionEvent f10504f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RectF f10505s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyTextExtractionController$completeLazyTextExtraction$1(LazyTextExtractionController lazyTextExtractionController, MotionEvent motionEvent, RectF rectF, Continuation continuation) {
        super(2, continuation);
        this.f10503e = lazyTextExtractionController;
        this.f10504f = motionEvent;
        this.f10505s = rectF;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyTextExtractionController$completeLazyTextExtraction$1(this.f10503e, this.f10504f, this.f10505s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazyTextExtractionController$completeLazyTextExtraction$1 lazyTextExtractionController$completeLazyTextExtraction$1 = (LazyTextExtractionController$completeLazyTextExtraction$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        lazyTextExtractionController$completeLazyTextExtraction$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        LazyTextExtractionController lazyTextExtractionController = this.f10503e;
        TextExtractionViewModel textExtractionViewModel = lazyTextExtractionController.f10495h;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        textExtractionViewModel.m5946q();
        CropBoundaryHolder cropBoundaryHolder = lazyTextExtractionController.f10494g;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        RectF intersectRect = cropBoundaryHolder.f11653b;
        boolean zEquals = this.f10505s.equals(intersectRect);
        MotionEvent motionEvent = this.f10504f;
        if (zEquals) {
            C9275a1 c9275a1 = lazyTextExtractionController.f10501n;
            if (c9275a1 == null) {
                AbstractC6405j.m14283k("onSelectPreparedText");
                throw null;
            }
            c9275a1.invoke(motionEvent);
        } else {
            DataCollector dataCollector = lazyTextExtractionController.f10490c;
            dataCollector.getClass();
            AbstractC6405j.m14278f(intersectRect, "intersectRect");
            Rect rect = new Rect();
            intersectRect.roundOut(rect);
            ArrayList arrayListM5990b = dataCollector.m5990b(rect);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : arrayListM5990b) {
                if (obj2 instanceof TextEntity) {
                    arrayList.add(obj2);
                }
            }
            if (AbstractC7332o.m15763w(arrayList)) {
                lazyTextExtractionController.f10492e.f11632t = 0;
                GestureStateManager gestureStateManager = lazyTextExtractionController.f10491d;
                gestureStateManager.getClass();
                gestureStateManager.f11341b = GestureState.SelectedState.f11339a;
                TextExtractionViewModel textExtractionViewModel2 = lazyTextExtractionController.f10495h;
                if (textExtractionViewModel2 == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw null;
                }
                textExtractionViewModel2.f11890j2 = false;
                lazyTextExtractionController.f10488a.f10854a = 2;
                C0731e c0731e = lazyTextExtractionController.f10502o;
                if (c0731e == null) {
                    AbstractC6405j.m14283k("onSelectExtractedObject");
                    throw null;
                }
                CropBoundaryHolder cropBoundaryHolder2 = lazyTextExtractionController.f10494g;
                if (cropBoundaryHolder2 == null) {
                    AbstractC6405j.m14283k("cropBoundaryHolder");
                    throw null;
                }
                c0731e.invoke(motionEvent, cropBoundaryHolder2.f11653b);
                CapsuleUiViewModel capsuleUiViewModel = lazyTextExtractionController.f10496i;
                if (capsuleUiViewModel == null) {
                    AbstractC6405j.m14283k("capsuleUiViewModel");
                    throw null;
                }
                capsuleUiViewModel.m5698q();
                CropHandlerViewModel cropHandlerViewModel = lazyTextExtractionController.f10498k;
                if (cropHandlerViewModel == null) {
                    AbstractC6405j.m14283k("cropHandlerViewModel");
                    throw null;
                }
                cropHandlerViewModel.m5907f();
            }
        }
        CapsuleUiViewModel capsuleUiViewModel2 = lazyTextExtractionController.f10496i;
        if (capsuleUiViewModel2 != null) {
            capsuleUiViewModel2.m5698q();
            return Unit.f28134a;
        }
        AbstractC6405j.m14283k("capsuleUiViewModel");
        throw null;
    }
}
