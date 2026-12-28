package com.samsung.android.aidrawing.imagen.delegate;

import com.samsung.android.aidrawing.imageaction.FileSaveTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate$savePrompt$1", m18691f = "ControlNetDelegate.kt", m18692l = {101}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetDelegate$savePrompt$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9186H;

    /* JADX INFO: renamed from: e */
    public int f9187e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ControlNetDelegate f9188f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f9189s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetDelegate$savePrompt$1(ControlNetDelegate controlNetDelegate, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9188f = controlNetDelegate;
        this.f9189s = str;
        this.f9186H = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ControlNetDelegate$savePrompt$1(this.f9188f, this.f9189s, this.f9186H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ControlNetDelegate$savePrompt$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9187e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            FileSaveTask fileSaveTask = new FileSaveTask(this.f9188f.f9182a, null, null, this.f9189s);
            C6237f c6237f = AbstractC0899k0.f3948a;
            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ControlNetDelegate$savePrompt$1$fileSaveJob$1(fileSaveTask, this.f9186H, null), 3);
            this.f9187e = 1;
            if (c0915p1M2345C.mo2426l(this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
