package p382q0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: q0.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8402i2 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C8418m2 f35635e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8402i2(C8418m2 c8418m2, Continuation continuation) {
        super(3, continuation);
        this.f35635e = c8418m2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws NoSuchMethodException, ClassNotFoundException {
        ((Number) obj2).floatValue();
        C8402i2 c8402i2 = new C8402i2(this.f35635e, (Continuation) obj3);
        Unit unit = Unit.f28134a;
        c8402i2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f35635e.f35706j.invoke();
        return Unit.f28134a;
    }
}
