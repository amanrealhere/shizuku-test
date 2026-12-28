package com.samsung.android.aidrawing.imagen;

import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.imagen.vertex.ImagenDelegate;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$handleEvent$generateImageJob$1", m18691f = "ImagenComponent.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$handleEvent$generateImageJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f8996e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ImagenComponent f8997f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$handleEvent$generateImageJob$1(ImagenComponent imagenComponent, Continuation continuation) {
        super(2, continuation);
        this.f8997f = imagenComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenComponent$handleEvent$generateImageJob$1 imagenComponent$handleEvent$generateImageJob$1 = new ImagenComponent$handleEvent$generateImageJob$1(this.f8997f, continuation);
        imagenComponent$handleEvent$generateImageJob$1.f8996e = obj;
        return imagenComponent$handleEvent$generateImageJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImagenComponent$handleEvent$generateImageJob$1 imagenComponent$handleEvent$generateImageJob$1 = (ImagenComponent$handleEvent$generateImageJob$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        imagenComponent$handleEvent$generateImageJob$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f8996e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ImagenComponent imagenComponent = this.f8997f;
        ImagenDelegate imagenDelegate = imagenComponent.f8993l;
        StateFlow stateFlow = imagenComponent.f8399c;
        imagenDelegate.m4991c(coroutineScope, (String) stateFlow.f8590a.f21943a.getValue(), (String) stateFlow.f8604o.f21943a.getValue());
        return Unit.f28134a;
    }
}
