package ws;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ws.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11508w0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C11510x0 f44527H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f44528e;

    /* JADX INFO: renamed from: f */
    public int f44529f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f44530s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11508w0(C11510x0 c11510x0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f44528e = i11;
        this.f44527H = c11510x0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f44528e) {
            case 0:
                C11508w0 c11508w0 = new C11508w0(this.f44527H, continuation, 0);
                c11508w0.f44530s = obj;
                return c11508w0;
            default:
                C11508w0 c11508w1 = new C11508w0(this.f44527H, continuation, 1);
                c11508w1.f44530s = obj;
                return c11508w1;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C5797m0 c5797m0 = (C5797m0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f44528e) {
            case 0:
                break;
        }
        return ((C11508w0) create(c5797m0, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f44528e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f44529f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C5743c0 c5743c0 = ((C5797m0) this.f44530s).f26214a;
                    this.f44529f = 1;
                    if (C11510x0.m20727j(this.f44527H, c5743c0, this) == enumC9174a) {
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
                int i12 = this.f44529f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C5743c0 c5743c1 = ((C5797m0) this.f44530s).f26214a;
                    this.f44529f = 1;
                    if (C11510x0.m20728l(this.f44527H, c5743c1, this) == enumC9174a2) {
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
