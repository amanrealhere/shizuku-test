package com.samsung.android.aidrawing.imagen.executor;

import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.prompt.StyleSet;
import java.io.IOException;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/aidrawing/imagen/data/resultdto/GenerationImageDto;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.executor.SketchToImageExecutor$makeImageBySketch$1$deferred$1", m18691f = "SketchToImageExecutor.kt", m18692l = {89}, m18693m = "invokeSuspend", m18694v = 1)
final class SketchToImageExecutor$makeImageBySketch$1$deferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9251H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9252L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ StyleSet f9253M;

    /* JADX INFO: renamed from: e */
    public int f9254e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SketchToImageExecutor f9255f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f9256s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SketchToImageExecutor$makeImageBySketch$1$deferred$1(SketchToImageExecutor sketchToImageExecutor, String str, String str2, String str3, StyleSet styleSet, Continuation continuation) {
        super(2, continuation);
        this.f9255f = sketchToImageExecutor;
        this.f9256s = str;
        this.f9251H = str2;
        this.f9252L = str3;
        this.f9253M = styleSet;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SketchToImageExecutor$makeImageBySketch$1$deferred$1(this.f9255f, this.f9256s, this.f9251H, this.f9252L, this.f9253M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SketchToImageExecutor$makeImageBySketch$1$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9254e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        ControlNetDelegate controlNetDelegate = this.f9255f.f9229c;
        this.f9254e = 1;
        Object objM4954c = controlNetDelegate.m4954c(4, this.f9256s, this.f9251H, this.f9252L, 0.8f, this);
        return objM4954c == enumC9174a ? enumC9174a : objM4954c;
    }
}
