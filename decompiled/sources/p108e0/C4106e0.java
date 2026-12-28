package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import p274l1.C6518c;
import p494v2.C10653n;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4106e0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4109f0 f21039H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long f21040L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21041e;

    /* JADX INFO: renamed from: f */
    public int f21042f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f21043s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4106e0(C4109f0 c4109f0, long j11, Continuation continuation, int i11) {
        super(2, continuation);
        this.f21041e = i11;
        this.f21039H = c4109f0;
        this.f21040L = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21041e) {
            case 0:
                C4106e0 c4106e0 = new C4106e0(this.f21039H, this.f21040L, continuation, 0);
                c4106e0.f21043s = obj;
                return c4106e0;
            default:
                C4106e0 c4106e1 = new C4106e0(this.f21039H, this.f21040L, continuation, 1);
                c4106e1.f21043s = obj;
                return c4106e1;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21041e) {
            case 0:
                break;
        }
        return ((C4106e0) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f21041e;
        Unit unit = Unit.f28134a;
        long j11 = this.f21040L;
        C4109f0 c4109f0 = this.f21039H;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21042f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f21043s;
                Function3 function3 = c4109f0.f21053s2;
                C6518c c6518c = new C6518c(j11);
                this.f21042f = 1;
                return function3.invoke(coroutineScope, c6518c, this) == enumC9174a ? enumC9174a : unit;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f21042f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f21043s;
                Function3 function4 = c4109f0.f21054t2;
                long jM19989f = C10653n.m19989f(j11, c4109f0.f21055u2 ? -1.0f : 1.0f);
                EnumC4118i0 enumC4118i0 = c4109f0.f21051q2;
                C4100c0 c4100c0 = AbstractC4103d0.f21023a;
                Float f11 = new Float(enumC4118i0 == EnumC4118i0.Vertical ? C10653n.m19986c(jM19989f) : C10653n.m19985b(jM19989f));
                this.f21042f = 1;
                return function4.invoke(coroutineScope2, f11, this) == enumC9174a2 ? enumC9174a2 : unit;
        }
    }
}
