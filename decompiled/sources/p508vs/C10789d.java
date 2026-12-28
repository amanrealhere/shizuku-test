package p508vs;

import io.ktor.utils.p222io.C5743c0;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: vs.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10789d extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f43049e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f43050f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10789d(Object obj, Continuation continuation, int i11) {
        super(1, continuation);
        this.f43049e = i11;
        this.f43050f = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        switch (this.f43049e) {
            case 0:
                return new C10789d((C5743c0) this.f43050f, continuation, 0);
            case 1:
                return new C10789d((C5743c0) this.f43050f, continuation, 1);
            default:
                return new C10789d((Function0) this.f43050f, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f43049e) {
            case 0:
                C10789d c10789d = (C10789d) create(continuation);
                Unit unit = Unit.f28134a;
                c10789d.invokeSuspend(unit);
                return unit;
            case 1:
                C10789d c10789d2 = (C10789d) create(continuation);
                Unit unit2 = Unit.f28134a;
                c10789d2.invokeSuspend(unit2);
                return unit2;
            default:
                return ((C10789d) create(continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f43049e;
        Unit unit = Unit.f28134a;
        Object obj2 = this.f43050f;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C5743c0) obj2).mo13305b(new SocketTimeoutException());
                return unit;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C5743c0) obj2).mo13305b(new SocketTimeoutException());
                return unit;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return ((Function0) obj2).invoke();
        }
    }
}
