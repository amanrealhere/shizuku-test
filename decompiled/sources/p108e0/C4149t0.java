package p108e0;

import androidx.compose.foundation.gestures.AbstractC0287a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p079d0.EnumC3670s0;
import p079d0.InterfaceC3684z0;
import p274l1.C6518c;
import p494v2.C10653n;
import p517w1.C10904i;
import p517w1.C10916u;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4149t0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ long f21188H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21189e;

    /* JADX INFO: renamed from: f */
    public int f21190f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f21191s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4149t0(long j11, C10916u c10916u, Continuation continuation) {
        super(2, continuation);
        this.f21189e = 4;
        this.f21188H = j11;
        this.f21191s = c10916u;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21189e) {
            case 0:
                return new C4149t0((C4155w0) this.f21191s, this.f21188H, continuation, 0);
            case 1:
                return new C4149t0((C4155w0) this.f21191s, this.f21188H, continuation, 1);
            case 2:
                return new C4149t0((C4155w0) this.f21191s, this.f21188H, continuation, 2);
            case 3:
                C4149t0 c4149t0 = new C4149t0((C4155w0) this.f21191s, continuation);
                c4149t0.f21188H = ((C6518c) obj).f28596a;
                return c4149t0;
            default:
                return new C4149t0(this.f21188H, (C10916u) this.f21191s, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21189e) {
            case 0:
                return ((C4149t0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C4149t0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C4149t0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                long j11 = ((C6518c) obj).f28596a;
                C4149t0 c4149t0 = new C4149t0((C4155w0) this.f21191s, (Continuation) obj2);
                c4149t0.f21188H = j11;
                return c4149t0.invokeSuspend(Unit.f28134a);
            default:
                return ((C4149t0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objInvokeSuspend;
        C0904m c0904m;
        switch (this.f21189e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f21190f;
                Unit unit = Unit.f28134a;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C4104d1 c4104d1 = ((C4155w0) this.f21191s).f21217u2;
                    long j11 = this.f21188H;
                    this.f21190f = 1;
                    long jM19984a = c4104d1.f21028d == EnumC4118i0.Horizontal ? C10653n.m19984a(0.0f, 0.0f, 1, j11) : C10653n.m19984a(0.0f, 0.0f, 2, j11);
                    C4101c1 c4101c1 = new C4101c1(c4104d1, null);
                    InterfaceC3684z0 interfaceC3684z0 = c4104d1.f21026b;
                    if (interfaceC3684z0 == null || !(c4104d1.f21025a.mo10868l() || c4104d1.f21025a.mo10867k())) {
                        C4101c1 c4101c2 = new C4101c1(c4104d1, this);
                        c4101c2.f21021s = jM19984a;
                        objInvokeSuspend = c4101c2.invokeSuspend(unit);
                        if (objInvokeSuspend != enumC9174a) {
                            objInvokeSuspend = unit;
                        }
                    } else {
                        objInvokeSuspend = interfaceC3684z0.mo10874e(jM19984a, c4101c1, this);
                        if (objInvokeSuspend != enumC9174a) {
                            objInvokeSuspend = unit;
                        }
                    }
                    if (objInvokeSuspend == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return unit;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21190f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C4104d1 c4104d2 = ((C4155w0) this.f21191s).f21217u2;
                    EnumC3670s0 enumC3670s0 = EnumC3670s0.UserInput;
                    C4151u0 c4151u0 = new C4151u0(this.f21188H, 0, null);
                    this.f21190f = 1;
                    if (c4104d2.m11549e(enumC3670s0, c4151u0, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f21190f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C4104d1 c4104d3 = ((C4155w0) this.f21191s).f21217u2;
                    EnumC3670s0 enumC3670s1 = EnumC3670s0.UserInput;
                    C4151u0 c4151u1 = new C4151u0(this.f21188H, 1, null);
                    this.f21190f = 1;
                    if (c4104d3.m11549e(enumC3670s1, c4151u1, this) == enumC9174a3) {
                        return enumC9174a3;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f21190f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                long j12 = this.f21188H;
                C4104d1 c4104d4 = ((C4155w0) this.f21191s).f21217u2;
                this.f21190f = 1;
                Object objM740a = AbstractC0287a.m740a(c4104d4, j12, this);
                return objM740a == enumC9174a4 ? enumC9174a4 : objM740a;
            default:
                long j13 = this.f21188H;
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f21190f;
                if (i15 != 0) {
                    if (i15 == 1) {
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i15 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    c0904m = ((C10916u) this.f21191s).f43506c;
                    if (c0904m != null) {
                        c0904m.resumeWith(AbstractC11267qe.m20541a(new C10904i(j13)));
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj);
                this.f21190f = 1;
                if (AbstractC0878d0.m2373o(j13 - 1, this) == enumC9174a5) {
                    return enumC9174a5;
                }
                this.f21190f = 2;
                if (AbstractC0878d0.m2373o(1L, this) == enumC9174a5) {
                    return enumC9174a5;
                }
                c0904m = ((C10916u) this.f21191s).f43506c;
                if (c0904m != null) {
                    c0904m.resumeWith(AbstractC11267qe.m20541a(new C10904i(j13)));
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4149t0(C4155w0 c4155w0, long j11, Continuation continuation, int i11) {
        super(2, continuation);
        this.f21189e = i11;
        this.f21191s = c4155w0;
        this.f21188H = j11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4149t0(C4155w0 c4155w0, Continuation continuation) {
        super(2, continuation);
        this.f21189e = 3;
        this.f21191s = c4155w0;
    }
}
