package com.samsung.android.app.smartcapture.screenshot.textextraction;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.CaptureTextExtractionDataHolder$setData$1", m18691f = "CaptureTextExtractionDataHolder.kt", m18692l = {23}, m18693m = "invokeSuspend", m18694v = 1)
final class CaptureTextExtractionDataHolder$setData$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f15106e;

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new CaptureTextExtractionDataHolder$setData$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CaptureTextExtractionDataHolder$setData$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f15106e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            this.f15106e = 1;
            if (AbstractC0878d0.m2373o(60000L, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        CaptureTextExtractionDataHolder.f15102b.set(null);
        return Unit.f28134a;
    }
}
