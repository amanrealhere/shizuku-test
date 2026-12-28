package p206i0;

import aq.C0725b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p040c0.AbstractC1273e;
import p040c0.C1271d;
import p040c0.C1302s0;
import p079d0.EnumC3670s0;
import p180h0.C5204d;
import p180h0.C5221u;
import p180h0.C5222v;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: i0.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5555f0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f25447H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25448e;

    /* JADX INFO: renamed from: f */
    public int f25449f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f25450s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5555f0(Object obj, int i11, Continuation continuation, int i12) {
        super(2, continuation);
        this.f25448e = i12;
        this.f25447H = obj;
        this.f25450s = i11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f25448e) {
            case 0:
                return new C5555f0((C5557g0) this.f25447H, this.f25450s, continuation, 0);
            default:
                return new C5555f0((C1271d) this.f25447H, this.f25450s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f25448e) {
            case 0:
                break;
        }
        return ((C5555f0) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f25448e;
        Unit unit = Unit.f28134a;
        int i12 = this.f25450s;
        Object obj2 = this.f25447H;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f25449f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C5204d c5204d = ((C5557g0) obj2).f25453V1;
                this.f25449f = 1;
                C5222v c5222v = c5204d.f24297a;
                C0725b c0725b = C5222v.f24387o2;
                c5222v.getClass();
                Object objMo10866f = c5222v.mo10866f(EnumC3670s0.Default, new C5221u(c5222v, i12, (Continuation) null), this);
                if (objMo10866f != enumC9174a) {
                    objMo10866f = unit;
                }
                if (objMo10866f != enumC9174a) {
                    objMo10866f = unit;
                }
                return objMo10866f == enumC9174a ? enumC9174a : unit;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f25449f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                Integer num = new Integer(i12);
                C1302s0 c1302s0M3011i = AbstractC1273e.m3011i(350, null, 6);
                this.f25449f = 1;
                return C1271d.m3000c((C1271d) obj2, num, c1302s0M3011i, this) == enumC9174a2 ? enumC9174a2 : unit;
        }
    }
}
