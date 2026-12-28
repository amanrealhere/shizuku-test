package com.samsung.android.aidrawing.imagen;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider;
import com.samsung.android.aidrawing.scs.ScsService;
import java.util.List;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1", m18691f = "ImagenComponent.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ List f9013H;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f9014e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ImagenComponent f9015f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f9016s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1(ImagenComponent imagenComponent, Bitmap bitmap, List list, Continuation continuation) {
        super(2, continuation);
        this.f9015f = imagenComponent;
        this.f9016s = bitmap;
        this.f9013H = list;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1 imagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1 = new ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1(this.f9015f, this.f9016s, this.f9013H, continuation);
        imagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1.f9014e = obj;
        return imagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1 imagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1 = (ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        imagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f9014e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        AiDrawingRune.f8676a.getClass();
        if (AiDrawingRune.f8679d) {
            ImagenComponent imagenComponent = this.f9015f;
            imagenComponent.f8986e.m4853d("Request to SCS Service", new Object[0]);
            ScsService scsService = imagenComponent.f8994m;
            BitmapProvider bitmapProvider = BitmapProvider.f9156a;
            DrawingActivity drawingActivity = imagenComponent.f8397a;
            Bitmap bitmap = this.f9016s;
            AbstractC6405j.m14275c(bitmap);
            List list = this.f9013H;
            String str = (String) list.get(0);
            bitmapProvider.getClass();
            scsService.m5025e(coroutineScope, BitmapProvider.m4949d(drawingActivity, bitmap, str), (String) list.get(0));
        }
        return Unit.f28134a;
    }
}
