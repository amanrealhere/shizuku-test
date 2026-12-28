package com.samsung.android.aidrawing.imagen;

import com.samsung.android.aidrawing.common.data.SgeBitmaps;
import com.samsung.android.aidrawing.imagen.executor.SketchGuidedEditExecutor;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1", m18691f = "ImagenComponent.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f8998e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SgeBitmaps f8999f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ImagenComponent f9000s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1(SgeBitmaps sgeBitmaps, ImagenComponent imagenComponent, Continuation continuation) {
        super(2, continuation);
        this.f8999f = sgeBitmaps;
        this.f9000s = imagenComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1 imagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1 = new ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1(this.f8999f, this.f9000s, continuation);
        imagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1.f8998e = obj;
        return imagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1 imagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1 = (ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        imagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f8998e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        SgeBitmaps sgeBitmaps = this.f8999f;
        if (sgeBitmaps != null) {
            ImagenComponent imagenComponent = this.f9000s;
            new SketchGuidedEditExecutor(imagenComponent.f8397a, sgeBitmaps).m4960c(coroutineScope, imagenComponent.f8989h);
        }
        return Unit.f28134a;
    }
}
