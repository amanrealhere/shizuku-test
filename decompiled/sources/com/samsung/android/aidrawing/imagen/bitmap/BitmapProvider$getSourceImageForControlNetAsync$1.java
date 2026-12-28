package com.samsung.android.aidrawing.imagen.bitmap;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import com.samsung.android.aidrawing.imagen.utils.ImageDecoder;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider$getSourceImageForControlNetAsync$1", m18691f = "BitmapProvider.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BitmapProvider$getSourceImageForControlNetAsync$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ DrawingActivity f9158H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9159L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SpenDrawingView f9160e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bitmap f9161f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ControlNetFactory f9162s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapProvider$getSourceImageForControlNetAsync$1(SpenDrawingView spenDrawingView, Bitmap bitmap, ControlNetFactory controlNetFactory, DrawingActivity drawingActivity, String str, Continuation continuation) {
        super(2, continuation);
        this.f9160e = spenDrawingView;
        this.f9161f = bitmap;
        this.f9162s = controlNetFactory;
        this.f9158H = drawingActivity;
        this.f9159L = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BitmapProvider$getSourceImageForControlNetAsync$1(this.f9160e, this.f9161f, this.f9162s, this.f9158H, this.f9159L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BitmapProvider$getSourceImageForControlNetAsync$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Bitmap bitmap4 = this.f9161f;
        ControlNetFactory controlNetFactory = this.f9162s;
        DrawingActivity drawingActivity = this.f9158H;
        String str = this.f9159L;
        if (bitmap4 != null) {
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
            stateFlowDelegate.f8631P.m4841v(bitmap4);
            Bitmap bitmapMo4951a = controlNetFactory.mo4951a(bitmap4);
            if (((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
                BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
                bitmapSaveUtil.getClass();
                BitmapSaveUtil.m4983c(bitmapSaveUtil, drawingActivity, bitmap4, BitmapSaveUtil.m4981a(false, new String[]{"original"}), str, 16);
                bitmap3 = bitmapMo4951a;
                BitmapSaveUtil.m4983c(bitmapSaveUtil, drawingActivity, bitmap3, BitmapSaveUtil.m4981a(false, new String[]{"bitmapForControlNet"}), str, 16);
            } else {
                bitmap3 = bitmapMo4951a;
            }
            BitmapProvider.f9157b.m4853d("from AutoBatchImage", new Object[0]);
            ImageDecoder.f9331a.getClass();
            return ImageDecoder.m4987c(bitmap3);
        }
        SpenDrawingView spenDrawingView = this.f9160e;
        if (!spenDrawingView.m5139h()) {
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate2 = FlowFactory.f8475b;
            Bitmap bitmap5 = (Bitmap) stateFlowDelegate2.f8632Q.f8594e.f21943a.getValue();
            if (bitmap5 == null) {
                return null;
            }
            stateFlowDelegate2.f8631P.m4841v(bitmap5);
            Bitmap bitmapMo4951a2 = controlNetFactory.mo4951a(bitmap5);
            if (((Boolean) stateFlowDelegate2.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
                BitmapSaveUtil bitmapSaveUtil2 = BitmapSaveUtil.f9316a;
                bitmapSaveUtil2.getClass();
                String strM4981a = BitmapSaveUtil.m4981a(false, new String[]{"original"});
                String strM4981a2 = BitmapSaveUtil.m4981a(false, new String[]{"scaled"});
                BitmapSaveUtil.m4983c(bitmapSaveUtil2, drawingActivity, bitmap5, strM4981a, str, 16);
                bitmap = bitmapMo4951a2;
                BitmapSaveUtil.m4983c(bitmapSaveUtil2, drawingActivity, bitmap, strM4981a2, str, 16);
            } else {
                bitmap = bitmapMo4951a2;
            }
            BitmapProvider.f9157b.m4853d("from resultImage", new Object[0]);
            ImageDecoder.f9331a.getClass();
            return ImageDecoder.m4987c(bitmap);
        }
        Bitmap bitmapM5132a = spenDrawingView.m5132a();
        if (bitmapM5132a == null) {
            return null;
        }
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate3 = FlowFactory.f8475b;
        stateFlowDelegate3.f8631P.m4841v(bitmapM5132a);
        RectF allObjectsRect = spenDrawingView.getAllObjectsRect();
        if (allObjectsRect == null) {
            return null;
        }
        BitmapProcessingUtil.f9315a.getClass();
        Bitmap bitmapM4975b = BitmapProcessingUtil.m4975b(bitmapM5132a, allObjectsRect);
        Bitmap bitmapMo4951a3 = controlNetFactory.mo4951a(bitmapM4975b);
        if (((Boolean) stateFlowDelegate3.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
            Bitmap bitmapM4978e = BitmapProcessingUtil.m4978e(bitmapM4975b);
            BitmapSaveUtil bitmapSaveUtil3 = BitmapSaveUtil.f9316a;
            bitmapSaveUtil3.getClass();
            BitmapSaveUtil.m4983c(bitmapSaveUtil3, drawingActivity, bitmapM4978e, BitmapSaveUtil.m4981a(false, new String[]{"original"}), str, 16);
            bitmap2 = bitmapMo4951a3;
            BitmapSaveUtil.m4983c(bitmapSaveUtil3, drawingActivity, bitmap2, BitmapSaveUtil.m4981a(false, new String[]{"bitmapForControlNet"}), str, 16);
        } else {
            bitmap2 = bitmapMo4951a3;
        }
        BitmapProvider.f9157b.m4853d("from sketch", new Object[0]);
        ImageDecoder.f9331a.getClass();
        return ImageDecoder.m4987c(bitmap2);
    }
}
