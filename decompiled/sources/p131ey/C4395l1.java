package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4395l1 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4401n1 f21830H;

    /* JADX INFO: renamed from: e */
    public int f21831e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ InterfaceC4390k f21832f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ int f21833s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4395l1(C4401n1 c4401n1, Continuation continuation) {
        super(3, continuation);
        this.f21830H = c4401n1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        C4395l1 c4395l1 = new C4395l1(this.f21830H, (Continuation) obj3);
        c4395l1.f21832f = (InterfaceC4390k) obj;
        c4395l1.f21833s = iIntValue;
        return c4395l1.invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[PHI: r1
      0x0062: PHI (r1v3 ey.k) = (r1v2 ey.k), (r1v6 ey.k) binds: [B:25:0x005f, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r1.mo2071h(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r1.mo2071h(r8, r7) == r0) goto L32;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4390k interfaceC4390k;
        EnumC4380g1 enumC4380g1;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f21831e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            interfaceC4390k = this.f21832f;
            if (this.f21833s > 0) {
                EnumC4380g1 enumC4380g2 = EnumC4380g1.START;
                this.f21831e = 1;
            } else {
                this.f21832f = interfaceC4390k;
                this.f21831e = 2;
                if (AbstractC0878d0.m2373o(0L, this) != enumC9174a) {
                    enumC4380g1 = EnumC4380g1.STOP;
                    this.f21832f = interfaceC4390k;
                    this.f21831e = 3;
                    if (interfaceC4390k.mo2071h(enumC4380g1, this) != enumC9174a) {
                        this.f21832f = interfaceC4390k;
                        this.f21831e = 4;
                        if (AbstractC0878d0.m2373o(Long.MAX_VALUE, this) != enumC9174a) {
                            EnumC4380g1 enumC4380g3 = EnumC4380g1.STOP_AND_RESET_REPLAY_CACHE;
                            this.f21832f = null;
                            this.f21831e = 5;
                        }
                    }
                }
            }
            return enumC9174a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                interfaceC4390k = this.f21832f;
                AbstractC11267qe.m20542b(obj);
                enumC4380g1 = EnumC4380g1.STOP;
                this.f21832f = interfaceC4390k;
                this.f21831e = 3;
                if (interfaceC4390k.mo2071h(enumC4380g1, this) != enumC9174a) {
                    this.f21832f = interfaceC4390k;
                    this.f21831e = 4;
                    if (AbstractC0878d0.m2373o(Long.MAX_VALUE, this) != enumC9174a) {
                    }
                }
                return enumC9174a;
            }
            if (i11 == 3) {
                interfaceC4390k = this.f21832f;
                AbstractC11267qe.m20542b(obj);
                this.f21832f = interfaceC4390k;
                this.f21831e = 4;
                if (AbstractC0878d0.m2373o(Long.MAX_VALUE, this) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i11 == 4) {
                interfaceC4390k = this.f21832f;
                AbstractC11267qe.m20542b(obj);
            } else if (i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            EnumC4380g1 enumC4380g4 = EnumC4380g1.STOP_AND_RESET_REPLAY_CACHE;
            this.f21832f = null;
            this.f21831e = 5;
        }
        AbstractC11267qe.m20542b(obj);
        return Unit.f28134a;
    }
}
