package com.samsung.android.app.smartcapture.baseutil.kotlin;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher$Chain$start$1", m18691f = "CoroutineSwitcher.kt", m18692l = {86}, m18693m = "invokeSuspend", m18694v = 1)
final class CoroutineSwitcher$Chain$start$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Function1 f13175H;

    /* JADX INFO: renamed from: e */
    public int f13176e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ CoroutineSwitcher.Chain f13177f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function1 f13178s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineSwitcher$Chain$start$1(CoroutineSwitcher.Chain chain, Function1 function1, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.f13177f = chain;
        this.f13178s = function1;
        this.f13175H = function2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoroutineSwitcher$Chain$start$1(this.f13177f, this.f13178s, this.f13175H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoroutineSwitcher$Chain$start$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [kotlin.jvm.functions.Function1, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f13176e;
        Object obj2 = null;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                ?? r11 = this.f13177f.f13153b;
                this.f13176e = 1;
                obj = r11.invoke(this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            obj2 = obj;
        } catch (CancellationException unused) {
        } catch (Throwable th2) {
            Function1 function2 = this.f13178s;
            if (function2 != null) {
                Log.m6504d(CoroutineSwitcher.f13151b, "onError : " + th2.getMessage());
                function2.invoke(th2);
            }
        }
        if (obj2 != null && (function1 = this.f13175H) != null) {
            Log.m6504d(CoroutineSwitcher.f13151b, "onSuccess : " + obj2);
            function1.invoke(obj2);
        }
        return Unit.f28134a;
    }
}
