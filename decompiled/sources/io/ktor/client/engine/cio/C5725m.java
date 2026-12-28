package io.ktor.client.engine.cio;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p155ft.AbstractC4881a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5725m extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25958e;

    /* JADX INFO: renamed from: f */
    public int f25959f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f25960s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5725m(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f25958e = i11;
        this.f25960s = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f25958e) {
            case 0:
                return new C5725m((C5726n) this.f25960s, continuation, 0);
            default:
                return new C5725m((InterfaceC5753h0) this.f25960s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f25958e) {
            case 0:
                break;
        }
        return ((C5725m) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        switch (this.f25958e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f25959f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        AbstractC11267qe.m20542b(obj);
                    } catch (Throwable unused) {
                    }
                }
                do {
                    long j11 = ((C5726n) this.f25960s).lastActivity + ((C5726n) this.f25960s).f25963L;
                    TimeZone timeZone = AbstractC4881a.f23307a;
                    jCurrentTimeMillis = j11 - System.currentTimeMillis();
                    if (jCurrentTimeMillis <= 0) {
                        ((C5726n) this.f25960s).f25962H.mo11472b(null);
                        ((C5726n) this.f25960s).f25971s.invoke();
                        return Unit.f28134a;
                    }
                    this.f25959f = 1;
                } while (AbstractC0878d0.m2373o(jCurrentTimeMillis, this) != enumC9174a);
                return enumC9174a;
            default:
                Unit unit = Unit.f28134a;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f25959f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                InterfaceC5753h0 interfaceC5753h0 = (InterfaceC5753h0) this.f25960s;
                this.f25959f = 1;
                Object objM13294R = ((C5743c0) interfaceC5753h0).m13294R(1, this);
                if (objM13294R != enumC9174a2) {
                    objM13294R = unit;
                }
                return objM13294R == enumC9174a2 ? enumC9174a2 : unit;
        }
    }
}
