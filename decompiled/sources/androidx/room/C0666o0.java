package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p605z5.C13007j;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0666o0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Function1 f3257H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3258e;

    /* JADX INFO: renamed from: f */
    public int f3259f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3260s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0666o0(Function1 function1, int i11, Continuation continuation) {
        super(2, continuation);
        this.f3258e = i11;
        this.f3257H = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f3258e) {
            case 0:
                C0666o0 c0666o0 = new C0666o0(this.f3257H, continuation);
                c0666o0.f3260s = obj;
                return c0666o0;
            case 1:
                C0666o0 c0666o1 = new C0666o0(this.f3257H, 1, continuation);
                c0666o1.f3260s = obj;
                return c0666o1;
            default:
                C0666o0 c0666o2 = new C0666o0(this.f3257H, 2, continuation);
                c0666o2.f3260s = obj;
                return c0666o2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3258e) {
            case 0:
                return ((C0666o0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C0666o0) create((C13007j) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0666o0) create((C13007j) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f3258e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f3259f;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                if (((CoroutineScope) this.f3260s).mo1514d().mo2090U(C0689z0.f3325b) == null) {
                    throw new IllegalStateException("Expected a TransactionElement in the CoroutineContext but none was found.");
                }
                this.f3259f = 1;
                Object objInvoke = this.f3257H.invoke(this);
                return objInvoke == enumC9174a ? enumC9174a : objInvoke;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f3259f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                this.f3259f = 1;
                Object objInvoke2 = this.f3257H.invoke(this);
                return objInvoke2 == enumC9174a2 ? enumC9174a2 : objInvoke2;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f3259f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                this.f3259f = 1;
                Object objInvoke3 = this.f3257H.invoke(this);
                return objInvoke3 == enumC9174a3 ? enumC9174a3 : objInvoke3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0666o0(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f3258e = 0;
        this.f3257H = function1;
    }
}
