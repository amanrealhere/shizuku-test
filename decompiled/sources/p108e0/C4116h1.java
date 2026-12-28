package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4116h1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21073e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4127l0 f21074f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4116h1(C4127l0 c4127l0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f21073e = i11;
        this.f21074f = c4127l0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21073e) {
            case 0:
                return new C4116h1(this.f21074f, continuation, 0);
            case 1:
                return new C4116h1(this.f21074f, continuation, 1);
            case 2:
                return new C4116h1(this.f21074f, continuation, 2);
            case 3:
                return new C4116h1(this.f21074f, continuation, 3);
            case 4:
                return new C4116h1(this.f21074f, continuation, 4);
            case 5:
                return new C4116h1(this.f21074f, continuation, 5);
            case 6:
                return new C4116h1(this.f21074f, continuation, 6);
            default:
                return new C4116h1(this.f21074f, continuation, 7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21073e) {
            case 0:
                C4116h1 c4116h1 = (C4116h1) create(coroutineScope, continuation);
                Unit unit = Unit.f28134a;
                c4116h1.invokeSuspend(unit);
                return unit;
            case 1:
                C4116h1 c4116h2 = (C4116h1) create(coroutineScope, continuation);
                Unit unit2 = Unit.f28134a;
                c4116h2.invokeSuspend(unit2);
                return unit2;
            case 2:
                C4116h1 c4116h3 = (C4116h1) create(coroutineScope, continuation);
                Unit unit3 = Unit.f28134a;
                c4116h3.invokeSuspend(unit3);
                return unit3;
            case 3:
                C4116h1 c4116h4 = (C4116h1) create(coroutineScope, continuation);
                Unit unit4 = Unit.f28134a;
                c4116h4.invokeSuspend(unit4);
                return unit4;
            case 4:
                C4116h1 c4116h5 = (C4116h1) create(coroutineScope, continuation);
                Unit unit5 = Unit.f28134a;
                c4116h5.invokeSuspend(unit5);
                return unit5;
            case 5:
                C4116h1 c4116h6 = (C4116h1) create(coroutineScope, continuation);
                Unit unit6 = Unit.f28134a;
                c4116h6.invokeSuspend(unit6);
                return unit6;
            case 6:
                C4116h1 c4116h7 = (C4116h1) create(coroutineScope, continuation);
                Unit unit7 = Unit.f28134a;
                c4116h7.invokeSuspend(unit7);
                return unit7;
            default:
                C4116h1 c4116h8 = (C4116h1) create(coroutineScope, continuation);
                Unit unit8 = Unit.f28134a;
                c4116h8.invokeSuspend(unit8);
                return unit8;
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f21073e;
        Unit unit = Unit.f28134a;
        C4127l0 c4127l0 = this.f21074f;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21120c = true;
                c4127l0.f21121d.mo14315d(null);
                break;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21119b = true;
                c4127l0.f21121d.mo14315d(null);
                break;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21119b = true;
                c4127l0.f21121d.mo14315d(null);
                break;
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21120c = true;
                c4127l0.f21121d.mo14315d(null);
                break;
            case 4:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21119b = true;
                c4127l0.f21121d.mo14315d(null);
                break;
            case 5:
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21119b = true;
                c4127l0.f21121d.mo14315d(null);
                break;
            case 6:
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21119b = true;
                c4127l0.f21121d.mo14315d(null);
                break;
            default:
                EnumC9174a enumC9174a8 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                c4127l0.f21120c = true;
                c4127l0.f21121d.mo14315d(null);
                break;
        }
        return unit;
    }
}
