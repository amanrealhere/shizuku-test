package p108e0;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p023b0.C0960d;
import p079d0.C3667r;
import p079d0.C3669s;
import p382q0.C8386e2;
import p382q0.C8418m2;
import p517w1.C10909n;
import p517w1.C10916u;
import p517w1.EnumC10903h;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9533g;

/* JADX INFO: renamed from: e0.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4119i1 extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f21076H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ CoroutineScope f21077L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C4127l0 f21078M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Object f21079Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Serializable f21080X;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f21081f;

    /* JADX INFO: renamed from: s */
    public int f21082s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4119i1(CoroutineScope coroutineScope, Object obj, Serializable serializable, C4127l0 c4127l0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f21081f = i11;
        this.f21077L = coroutineScope;
        this.f21079Q = obj;
        this.f21080X = serializable;
        this.f21078M = c4127l0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21081f) {
            case 0:
                C4119i1 c4119i1 = new C4119i1(this.f21077L, (C3667r) this.f21079Q, (C0960d) this.f21080X, this.f21078M, continuation, 0);
                c4119i1.f21076H = obj;
                return c4119i1;
            default:
                C4119i1 c4119i2 = new C4119i1(this.f21077L, (C8386e2) this.f21079Q, (C6415t) this.f21080X, this.f21078M, continuation, 1);
                c4119i2.f21076H = obj;
                return c4119i2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10916u c10916u = (C10916u) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21081f) {
            case 0:
                break;
        }
        return ((C4119i1) create(c10916u, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        C10916u c10916u;
        C10909n c10909n;
        C3669s c3669s;
        switch (this.f21081f) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f21082s;
                CoroutineScope coroutineScope = this.f21077L;
                C4127l0 c4127l0 = this.f21078M;
                Continuation continuation = null;
                if (i11 != 0) {
                    if (i11 == 1) {
                        c10916u = (C10916u) this.f21076H;
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    c10909n = (C10909n) obj;
                    if (c10909n == null) {
                        AbstractC0878d0.m2345C(coroutineScope, null, null, new C4116h1(c4127l0, null, 0), 3);
                    } else {
                        c10909n.m20299a();
                        AbstractC0878d0.m2345C(coroutineScope, null, null, new C4116h1(c4127l0, null, 1), 3);
                        c3669s = (C3669s) ((C0960d) this.f21080X).f4035c;
                        if (c3669s.f19723k2) {
                            c3669s.f19724l2.invoke();
                        }
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj);
                c10916u = (C10916u) this.f21076H;
                AbstractC0878d0.m2345C(coroutineScope, null, null, new C4113g1(c4127l0, null, 0), 3);
                this.f21076H = c10916u;
                this.f21082s = 1;
                obj = AbstractC4134n1.m11561b(c10916u, (2 & 1) != 0, EnumC10903h.Main, this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
                C10909n c10909n2 = (C10909n) obj;
                c10909n2.m20299a();
                C3667r c3667r = (C3667r) this.f21079Q;
                if (c3667r != AbstractC4134n1.f21141a) {
                    AbstractC0878d0.m2345C(coroutineScope, null, null, new C0154r0(c3667r, c4127l0, c10909n2, continuation, 16), 3);
                }
                this.f21076H = null;
                this.f21082s = 2;
                obj = AbstractC4134n1.m11563d(c10916u, EnumC10903h.Main, this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
                c10909n = (C10909n) obj;
                if (c10909n == null) {
                    AbstractC0878d0.m2345C(coroutineScope, null, null, new C4116h1(c4127l0, null, 0), 3);
                } else {
                    c10909n.m20299a();
                    AbstractC0878d0.m2345C(coroutineScope, null, null, new C4116h1(c4127l0, null, 1), 3);
                    c3669s = (C3669s) ((C0960d) this.f21080X).f4035c;
                    if (c3669s.f19723k2) {
                        c3669s.f19724l2.invoke();
                    }
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21082s;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C10916u c10916u2 = (C10916u) this.f21076H;
                    this.f21082s = 1;
                    obj = AbstractC4134n1.m11563d(c10916u2, EnumC10903h.Main, this);
                    if (obj == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                C10909n c10909n3 = (C10909n) obj;
                CoroutineScope coroutineScope2 = this.f21077L;
                C4127l0 c4127l1 = this.f21078M;
                if (c10909n3 != null) {
                    c10909n3.m20299a();
                    AbstractC0878d0.m2345C(coroutineScope2, null, null, new C4116h1(c4127l1, null, 6), 3);
                    throw null;
                }
                AbstractC0878d0.m2345C(coroutineScope2, null, null, new C4116h1(c4127l1, null, 7), 3);
                C8386e2 c8386e2 = (C8386e2) this.f21079Q;
                long j11 = ((C10909n) ((C6415t) this.f21080X).f28155a).f43472c;
                C8418m2 c8418m2 = c8386e2.f35553c;
                c8418m2.m17511a(0.0f);
                c8418m2.f35706j.invoke();
                return Unit.f28134a;
        }
    }
}
