package com.samsung.android.app.smartcapture.baseutil.kotlin;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import cy.C3583d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, m14256d2 = {"<anonymous>", "Return"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher$Chain$onMain$1", m18691f = "CoroutineSwitcher.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER}, m18693m = "invokeSuspend", m18694v = 1)
final class CoroutineSwitcher$Chain$onMain$1 extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public int f13172e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ CoroutineSwitcher.Chain f13173f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AbstractC9534h f13174s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutineSwitcher$Chain$onMain$1(CoroutineSwitcher.Chain chain, Function2 function2, Continuation continuation) {
        super(1, continuation);
        this.f13173f = chain;
        this.f13174s = (AbstractC9534h) function2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new CoroutineSwitcher$Chain$onMain$1(this.f13173f, this.f13174s, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((CoroutineSwitcher$Chain$onMain$1) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f13172e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        C3583d c3583d = DefaultDispatcherProvider.f13180b;
        this.f13172e = 1;
        Object objM6488a = CoroutineSwitcher.Chain.m6488a(this.f13173f, c3583d, this.f13174s, this);
        return objM6488a == enumC9174a ? enumC9174a : objM6488a;
    }
}
