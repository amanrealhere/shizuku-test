package com.samsung.android.aidrawing.imagen.bitmap;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider$getSourceImageForScsAsync$1", m18691f = "BitmapProvider.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BitmapProvider$getSourceImageForScsAsync$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SpenDrawingView f9163e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ DrawingActivity f9164f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapProvider$getSourceImageForScsAsync$1(SpenDrawingView spenDrawingView, DrawingActivity drawingActivity, Continuation continuation) {
        super(2, continuation);
        this.f9163e = spenDrawingView;
        this.f9164f = drawingActivity;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BitmapProvider$getSourceImageForScsAsync$1(this.f9163e, this.f9164f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BitmapProvider$getSourceImageForScsAsync$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        SpenDrawingView spenDrawingView = this.f9163e;
        Bitmap bitmapM5133b = spenDrawingView.m5133b();
        if (bitmapM5133b == null) {
            return null;
        }
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        stateFlowDelegate.f8631P.m4841v(bitmapM5133b);
        RectF allObjectsOriginalRect = spenDrawingView.getAllObjectsOriginalRect();
        if (allObjectsOriginalRect == null) {
            return null;
        }
        BitmapProcessingUtil.f9315a.getClass();
        Bitmap bitmapM4975b = BitmapProcessingUtil.m4975b(bitmapM5133b, allObjectsOriginalRect);
        BitmapProvider.f9156a.getClass();
        DrawingActivity drawingActivity = this.f9164f;
        Bitmap bitmapM4950e = BitmapProvider.m4950e(drawingActivity, bitmapM4975b);
        BitmapProvider.f9157b.m4853d("from sketch", new Object[0]);
        if (((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
            BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
            bitmapSaveUtil.getClass();
            BitmapSaveUtil.m4983c(bitmapSaveUtil, drawingActivity, bitmapM4950e, BitmapSaveUtil.m4981a(false, new String[]{"bitmapForControlNet"}), null, 16);
        }
        return bitmapM4950e;
    }
}
