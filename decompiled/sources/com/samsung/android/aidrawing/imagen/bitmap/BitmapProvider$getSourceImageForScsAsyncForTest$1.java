package com.samsung.android.aidrawing.imagen.bitmap;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider$getSourceImageForScsAsyncForTest$1", m18691f = "BitmapProvider.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BitmapProvider$getSourceImageForScsAsyncForTest$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bitmap f9165e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ DrawingActivity f9166f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f9167s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapProvider$getSourceImageForScsAsyncForTest$1(Bitmap bitmap, DrawingActivity drawingActivity, String str, Continuation continuation) {
        super(2, continuation);
        this.f9165e = bitmap;
        this.f9166f = drawingActivity;
        this.f9167s = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BitmapProvider$getSourceImageForScsAsyncForTest$1(this.f9165e, this.f9166f, this.f9167s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BitmapProvider$getSourceImageForScsAsyncForTest$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
        Bitmap bitmap = this.f9165e;
        emitter.m4841v(bitmap);
        BitmapProvider.f9156a.getClass();
        DrawingActivity drawingActivity = this.f9166f;
        Bitmap bitmapM4950e = BitmapProvider.m4950e(drawingActivity, bitmap);
        BitmapProvider.f9157b.m4853d("from AutoBatchImage", new Object[0]);
        if (((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
            BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
            bitmapSaveUtil.getClass();
            BitmapSaveUtil.m4983c(bitmapSaveUtil, drawingActivity, bitmapM4950e, BitmapSaveUtil.m4981a(false, new String[]{"bitmapForControlNet"}), this.f9167s, 16);
        }
        return bitmapM4950e;
    }
}
