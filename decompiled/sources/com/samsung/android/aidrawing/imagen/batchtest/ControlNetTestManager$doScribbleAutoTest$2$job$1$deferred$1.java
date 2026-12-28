package com.samsung.android.aidrawing.imagen.batchtest;

import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doScribbleAutoTest$2$job$1$deferred$1", m18691f = "ControlNetTestManager.kt", m18692l = {197}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetTestManager$doScribbleAutoTest$2$job$1$deferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9074H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9075L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9076M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ float f9077Q;

    /* JADX INFO: renamed from: e */
    public int f9078e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ControlNetTestManager f9079f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f9080s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doScribbleAutoTest$2$job$1$deferred$1(ControlNetTestManager controlNetTestManager, int i11, String str, String str2, String str3, float f11, Continuation continuation) {
        super(2, continuation);
        this.f9079f = controlNetTestManager;
        this.f9080s = i11;
        this.f9074H = str;
        this.f9075L = str2;
        this.f9076M = str3;
        this.f9077Q = f11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ControlNetTestManager$doScribbleAutoTest$2$job$1$deferred$1(this.f9079f, this.f9080s, this.f9074H, this.f9075L, this.f9076M, this.f9077Q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ControlNetTestManager$doScribbleAutoTest$2$job$1$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9078e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        ControlNetDelegate controlNetDelegate = this.f9079f.f9048b;
        this.f9078e = 1;
        Object objM4954c = controlNetDelegate.m4954c(this.f9080s, this.f9074H, this.f9075L, this.f9076M, this.f9077Q, this);
        return objM4954c == enumC9174a ? enumC9174a : objM4954c;
    }
}
