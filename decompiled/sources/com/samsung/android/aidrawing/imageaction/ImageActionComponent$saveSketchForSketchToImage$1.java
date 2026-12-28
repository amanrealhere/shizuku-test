package com.samsung.android.aidrawing.imageaction;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imageaction.ImageActionComponent$saveSketchForSketchToImage$1", m18691f = "ImageActionComponent.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ImageActionComponent$saveSketchForSketchToImage$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ImageActionComponent f8974e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageActionComponent$saveSketchForSketchToImage$1(ImageActionComponent imageActionComponent, Continuation continuation) {
        super(2, continuation);
        this.f8974e = imageActionComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImageActionComponent$saveSketchForSketchToImage$1(this.f8974e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageActionComponent$saveSketchForSketchToImage$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ImageActionComponent imageActionComponent = this.f8974e;
        Bitmap bitmapM5133b = imageActionComponent.f8970d.f8783x2.m5133b();
        if (bitmapM5133b == null) {
            return null;
        }
        bitmapM5133b.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        BitmapProcessingUtil bitmapProcessingUtil = BitmapProcessingUtil.f9315a;
        DrawingActivity drawingActivity = imageActionComponent.f8397a;
        bitmapProcessingUtil.getClass();
        Bitmap bitmapM4976c = BitmapProcessingUtil.m4976c(drawingActivity, bitmapM5133b);
        imageActionComponent.f8972f.m4853d("saveSketchForSketchToImage", new Object[0]);
        imageActionComponent.m4937e(bitmapM4976c, false);
        return Unit.f28134a;
    }
}
