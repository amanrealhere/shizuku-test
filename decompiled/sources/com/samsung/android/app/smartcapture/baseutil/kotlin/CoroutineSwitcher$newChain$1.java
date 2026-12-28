package com.samsung.android.app.smartcapture.baseutil.kotlin;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher$newChain$1", m18691f = "CoroutineSwitcher.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class CoroutineSwitcher$newChain$1 extends AbstractC9534h implements Function1 {
    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new CoroutineSwitcher$newChain$1(1, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineSwitcher$newChain$1 coroutineSwitcher$newChain$1 = (CoroutineSwitcher$newChain$1) create((Continuation) obj);
        Unit unit = Unit.f28134a;
        coroutineSwitcher$newChain$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        return Unit.f28134a;
    }
}
