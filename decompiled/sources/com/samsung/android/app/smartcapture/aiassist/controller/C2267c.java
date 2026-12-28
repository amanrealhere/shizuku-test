package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.lifecycle.C0561s;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityHandlerFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessor;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2267c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LazyTextExtractionController f10706a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MotionEvent f10707b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RectF f10708c;

    public /* synthetic */ C2267c(LazyTextExtractionController lazyTextExtractionController, MotionEvent motionEvent, RectF rectF) {
        this.f10706a = lazyTextExtractionController;
        this.f10707b = motionEvent;
        this.f10708c = rectF;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        AbstractC6405j.m14278f(list, "list");
        LazyTextExtractionController lazyTextExtractionController = this.f10706a;
        ScreenEntityProcessor screenEntityProcessor = lazyTextExtractionController.f10489b;
        screenEntityProcessor.getClass();
        ScreenEntityHandlerFactory screenEntityHandlerFactory = screenEntityProcessor.f11563a;
        screenEntityHandlerFactory.getClass();
        screenEntityHandlerFactory.f11557b.m5879c(list, false);
        C0561s c0561s = lazyTextExtractionController.f10499l;
        if (c0561s == null) {
            AbstractC6405j.m14283k("coroutineScope");
            throw null;
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(c0561s, AbstractC5528m.f25392a, null, new LazyTextExtractionController$completeLazyTextExtraction$1(lazyTextExtractionController, this.f10707b, this.f10708c, null), 2);
        if (lazyTextExtractionController.f10496i != null) {
            Rune.f13043a.getClass();
            return Unit.f28134a;
        }
        AbstractC6405j.m14283k("capsuleUiViewModel");
        throw null;
    }
}
