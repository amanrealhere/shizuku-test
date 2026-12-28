package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p274l1.C6518c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4100c0 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21017e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4100c0(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f21017e = i12;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f21017e) {
            case 0:
                long j11 = ((C6518c) obj2).f28596a;
                C4100c0 c4100c0 = new C4100c0(3, (Continuation) obj3, 0);
                Unit unit = Unit.f28134a;
                c4100c0.invokeSuspend(unit);
                return unit;
            case 1:
                ((Number) obj2).floatValue();
                C4100c0 c4100c1 = new C4100c0(3, (Continuation) obj3, 1);
                Unit unit2 = Unit.f28134a;
                c4100c1.invokeSuspend(unit2);
                return unit2;
            default:
                long j12 = ((C6518c) obj2).f28596a;
                C4100c0 c4100c2 = new C4100c0(3, (Continuation) obj3, 2);
                Unit unit3 = Unit.f28134a;
                c4100c2.invokeSuspend(unit3);
                return unit3;
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f21017e;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                break;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                break;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                break;
        }
        return unit;
    }
}
