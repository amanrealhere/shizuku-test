package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4113g1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21064e;

    /* JADX INFO: renamed from: f */
    public int f21065f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4127l0 f21066s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4113g1(C4127l0 c4127l0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f21064e = i11;
        this.f21066s = c4127l0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21064e) {
            case 0:
                return new C4113g1(this.f21066s, continuation, 0);
            case 1:
                return new C4113g1(this.f21066s, continuation, 1);
            default:
                return new C4113g1(this.f21066s, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21064e) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C4113g1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f21064e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f21065f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f21065f = 1;
                    if (this.f21066s.m11557a(this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21065f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f21065f = 1;
                    if (this.f21066s.m11557a(this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f21065f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f21065f = 1;
                    if (this.f21066s.m11557a(this) == enumC9174a3) {
                        return enumC9174a3;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
        }
    }
}
