package io.ktor.client.engine.cio;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11319ta;
import ps.AbstractC8259e;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5730r extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC5793k0 f25986H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25987e;

    /* JADX INFO: renamed from: f */
    public int f25988f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f25989s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5730r(InterfaceC5793k0 interfaceC5793k0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f25987e = i11;
        this.f25986H = interfaceC5793k0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f25987e) {
            case 0:
                C5730r c5730r = new C5730r(this.f25986H, continuation, 0);
                c5730r.f25989s = obj;
                return c5730r;
            default:
                C5730r c5730r2 = new C5730r(this.f25986H, continuation, 1);
                c5730r2.f25989s = obj;
                return c5730r2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C5797m0 c5797m0 = (C5797m0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f25987e) {
            case 0:
                break;
        }
        return ((C5730r) create(c5797m0, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f25987e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f25988f;
                InterfaceC5793k0 interfaceC5793k0 = this.f25986H;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C5743c0 c5743c0 = ((C5797m0) this.f25989s).f26214a;
                    this.f25988f = 1;
                    if (AbstractC11319ta.m20566a(c5743c0, interfaceC5793k0, Long.MAX_VALUE, this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                ((C5743c0) interfaceC5793k0).m13334s(1);
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f25988f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C5743c0 c5743c1 = ((C5797m0) this.f25989s).f26214a;
                    this.f25988f = 1;
                    if (AbstractC8259e.m17353b(this.f25986H, c5743c1, this) == enumC9174a2) {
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
