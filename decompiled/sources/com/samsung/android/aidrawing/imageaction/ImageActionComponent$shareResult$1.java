package com.samsung.android.aidrawing.imageaction;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imageaction.ImageActionComponent$shareResult$1", m18691f = "ImageActionComponent.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ImageActionComponent$shareResult$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f8975e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ImageActionComponent f8976f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageActionComponent$shareResult$1(ImageActionComponent imageActionComponent, Continuation continuation) {
        super(2, continuation);
        this.f8976f = imageActionComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImageActionComponent$shareResult$1 imageActionComponent$shareResult$1 = new ImageActionComponent$shareResult$1(this.f8976f, continuation);
        imageActionComponent$shareResult$1.f8975e = obj;
        return imageActionComponent$shareResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageActionComponent$shareResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ImageActionComponent imageActionComponent = this.f8976f;
        LoggerBase loggerBase = imageActionComponent.f8972f;
        DrawingActivity drawingActivity = imageActionComponent.f8397a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4862b()) {
            if (ModeStateManager.m4864d()) {
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                AiDrawingSamsungAnalyticsUtils.m4796f(null);
            } else {
                AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
                Long l11 = new Long(imageActionComponent.f8973g.m5037c() + 1);
                aiDrawingSamsungAnalyticsUtils.getClass();
                AiDrawingSamsungAnalyticsUtils.m4796f(l11);
            }
            FlowFactory.f8474a.getClass();
            if (((Bitmap) FlowFactory.f8475b.f8632Q.f8594e.f21943a.getValue()) != null) {
                new FileShareTask(drawingActivity, (Bitmap) imageActionComponent.f8399c.f8594e.f21943a.getValue()).m4933a();
            } else {
                loggerBase.m4853d("shareResult : no sketch and result", new Object[0]);
            }
            return Unit.f28134a;
        }
        SpenDrawingView spenDrawingView = imageActionComponent.f8970d.f8783x2;
        FlowFactory.f8474a.getClass();
        if (((Bitmap) FlowFactory.f8475b.f8632Q.f8593d.f21943a.getValue()) != null) {
            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
            AiDrawingSamsungAnalyticsUtils.m4796f(null);
            Bitmap bitmapM5134c = spenDrawingView.m5134c();
            if (bitmapM5134c != null) {
                new FileShareTask(drawingActivity, bitmapM5134c).m4933a();
            } else {
                loggerBase.m4853d("shareResult : no capture", new Object[0]);
            }
        } else {
            AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils2 = AiDrawingSamsungAnalyticsUtils.f8400a;
            Long l12 = new Long(0L);
            aiDrawingSamsungAnalyticsUtils2.getClass();
            AiDrawingSamsungAnalyticsUtils.m4796f(l12);
            Bitmap bitmapM5133b = spenDrawingView.m5133b();
            if (bitmapM5133b != null) {
                BitmapProcessingUtil.f9315a.getClass();
                new FileShareTask(drawingActivity, BitmapProcessingUtil.m4976c(drawingActivity, bitmapM5133b)).m4933a();
            } else {
                loggerBase.m4853d("shareResult : no sketch", new Object[0]);
            }
        }
        AbstractC6405j.m14275c(spenDrawingView);
        return spenDrawingView;
    }
}
