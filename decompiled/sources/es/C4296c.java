package es;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5747e0;
import io.ktor.utils.p222io.C5797m0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11337ua;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: es.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4296c extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f21557H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21558e = 0;

    /* JADX INFO: renamed from: f */
    public int f21559f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5747e0 f21560s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4296c(C5743c0 c5743c0, C5747e0 c5747e0, Continuation continuation) {
        super(2, continuation);
        this.f21557H = c5743c0;
        this.f21560s = c5747e0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21558e) {
            case 0:
                return new C4296c(this.f21557H, this.f21560s, continuation);
            default:
                return new C4296c(this.f21560s, this.f21557H, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C5797m0 c5797m0 = (C5797m0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21558e) {
            case 0:
                break;
        }
        return ((C4296c) create(c5797m0, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f21558e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f21559f;
                C5743c0 c5743c0 = this.f21557H;
                try {
                    if (i11 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C5747e0 c5747e0 = this.f21560s;
                        this.f21559f = 1;
                        if (AbstractC11337ua.m20580b(c5743c0, c5747e0, Long.MAX_VALUE, this) == enumC9174a) {
                            return enumC9174a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    break;
                } catch (Throwable th2) {
                    c5743c0.mo13305b(th2);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21559f;
                C5747e0 c5747e1 = this.f21560s;
                try {
                    if (i12 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C5743c0 c5743c1 = this.f21557H;
                        this.f21559f = 1;
                        if (AbstractC11337ua.m20580b(c5747e1, c5743c1, Long.MAX_VALUE, this) == enumC9174a2) {
                            return enumC9174a2;
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    break;
                } catch (Throwable th3) {
                    c5747e1.mo13305b(th3);
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4296c(C5747e0 c5747e0, C5743c0 c5743c0, Continuation continuation) {
        super(2, continuation);
        this.f21560s = c5747e0;
        this.f21557H = c5743c0;
    }
}
