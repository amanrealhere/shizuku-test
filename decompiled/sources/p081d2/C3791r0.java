package p081d2;

import android.view.Choreographer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.InterfaceC4390k;
import p517w1.C10918w;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d2.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3791r0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f20235e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3791r0(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f20235e = i12;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f20235e) {
            case 0:
                return new C3791r0(2, continuation, 0);
            case 1:
                return new C3791r0(2, continuation, 1);
            case 2:
                return new C3791r0(2, continuation, 2);
            default:
                return new C3791r0(2, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20235e) {
            case 0:
                return ((C3791r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                C3791r0 c3791r0 = (C3791r0) create((InterfaceC4390k) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                c3791r0.invokeSuspend(unit);
                return unit;
            case 2:
                C3791r0 c3791r1 = (C3791r0) create((C10918w) obj, (Continuation) obj2);
                Unit unit2 = Unit.f28134a;
                c3791r1.invokeSuspend(unit2);
                return unit2;
            default:
                return ((C3791r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f20235e;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return Choreographer.getInstance();
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return unit;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return unit;
            default:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return Choreographer.getInstance();
        }
    }
}
