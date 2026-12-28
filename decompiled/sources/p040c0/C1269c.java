package p040c0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p494v2.C10644e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1269c extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1271d f5265e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C10644e f5266f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1269c(C1271d c1271d, C10644e c10644e, Continuation continuation) {
        super(1, continuation);
        this.f5265e = c1271d;
        this.f5266f = c10644e;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new C1269c(this.f5265e, this.f5266f, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C1269c c1269c = (C1269c) create((Continuation) obj);
        Unit unit = Unit.f28134a;
        c1269c.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        C1271d c1271d = this.f5265e;
        C1271d.m2999b(c1271d);
        Object objM2998a = C1271d.m2998a(c1271d, this.f5266f);
        c1271d.f5271c.f5333b.setValue(objM2998a);
        c1271d.f5273e.setValue(objM2998a);
        return Unit.f28134a;
    }
}
