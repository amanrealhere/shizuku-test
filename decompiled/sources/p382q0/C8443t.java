package p382q0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p080d1.C3714t;
import p131ey.C4371d1;
import p134f0.C4462i;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: q0.t */
/* JADX INFO: loaded from: classes.dex */
public final class C8443t extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3714t f35822H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f35823e;

    /* JADX INFO: renamed from: f */
    public int f35824f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4462i f35825s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8443t(C4462i c4462i, C3714t c3714t, Continuation continuation, int i11) {
        super(2, continuation);
        this.f35823e = i11;
        this.f35825s = c4462i;
        this.f35822H = c3714t;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f35823e) {
            case 0:
                return new C8443t(this.f35825s, this.f35822H, continuation, 0);
            default:
                return new C8443t(this.f35825s, this.f35822H, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f35823e) {
            case 0:
                break;
        }
        return ((C8443t) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f35823e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f35824f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C4371d1 c4371d1 = this.f35825s.f21987a;
                    C8439s c8439s = new C8439s(this.f35822H, 0);
                    this.f35824f = 1;
                    c4371d1.getClass();
                    if (C4371d1.m11818n(c4371d1, c8439s, this) == enumC9174a) {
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
                int i12 = this.f35824f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C4371d1 c4371d2 = this.f35825s.f21987a;
                    C8439s c8439s2 = new C8439s(this.f35822H, 1);
                    this.f35824f = 1;
                    c4371d2.getClass();
                    if (C4371d1.m11818n(c4371d2, c8439s2, this) == enumC9174a2) {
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
