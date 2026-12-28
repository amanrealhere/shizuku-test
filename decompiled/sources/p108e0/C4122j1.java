package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import p274l1.C6518c;
import p517w1.C10909n;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4122j1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4127l0 f21096H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C10909n f21097L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21098e;

    /* JADX INFO: renamed from: f */
    public int f21099f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function3 f21100s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4122j1(Function3 function3, C4127l0 c4127l0, C10909n c10909n, Continuation continuation, int i11) {
        super(2, continuation);
        this.f21098e = i11;
        this.f21100s = function3;
        this.f21096H = c4127l0;
        this.f21097L = c10909n;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21098e) {
            case 0:
                return new C4122j1(this.f21100s, this.f21096H, this.f21097L, continuation, 0);
            default:
                return new C4122j1(this.f21100s, this.f21096H, this.f21097L, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21098e) {
            case 0:
                break;
        }
        return ((C4122j1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f21098e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f21099f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6518c c6518c = new C6518c(this.f21097L.f43472c);
                    this.f21099f = 1;
                    if (this.f21100s.invoke(this.f21096H, c6518c, this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21099f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6518c c6518c2 = new C6518c(this.f21097L.f43472c);
                    this.f21099f = 1;
                    if (this.f21100s.invoke(this.f21096H, c6518c2, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
        }
    }
}
