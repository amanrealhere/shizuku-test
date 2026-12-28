package com.samsung.android.aidrawing.imagen.batchtest;

import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import java.io.IOException;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/aidrawing/imagen/data/resultdto/GenerationImageDto;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager$doWeightTest$job$1$deferred$1", m18691f = "ControlNetTestManager.kt", m18692l = {128}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetTestManager$doWeightTest$job$1$deferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9140H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9141L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9142M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ String f9143Q;

    /* JADX INFO: renamed from: e */
    public int f9144e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ControlNetTestManager f9145f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f9146s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doWeightTest$job$1$deferred$1(int i11, ControlNetTestManager controlNetTestManager, String str, String str2, String str3, String str4, Continuation continuation) {
        super(2, continuation);
        this.f9145f = controlNetTestManager;
        this.f9146s = i11;
        this.f9140H = str;
        this.f9141L = str2;
        this.f9142M = str3;
        this.f9143Q = str4;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ControlNetTestManager$doWeightTest$job$1$deferred$1(this.f9146s, this.f9145f, this.f9140H, this.f9141L, this.f9142M, this.f9143Q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ControlNetTestManager$doWeightTest$job$1$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9144e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        ControlNetDelegate controlNetDelegate = this.f9145f.f9048b;
        String str = this.f9143Q;
        AbstractC6405j.m14275c(str);
        float f11 = Float.parseFloat(str);
        this.f9144e = 1;
        Object objM4954c = controlNetDelegate.m4954c(this.f9146s, this.f9140H, this.f9141L, this.f9142M, f11, this);
        return objM4954c == enumC9174a ? enumC9174a : objM4954c;
    }
}
