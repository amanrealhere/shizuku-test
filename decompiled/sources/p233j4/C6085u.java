package p233j4;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j4.u */
/* JADX INFO: loaded from: classes.dex */
public final class C6085u extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6093y f27128H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ int f27129L;

    /* JADX INFO: renamed from: M */
    public Object f27130M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27131e;

    /* JADX INFO: renamed from: f */
    public int f27132f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ boolean f27133s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6085u(C6093y c6093y, int i11, Continuation continuation, int i12) {
        super(2, continuation);
        this.f27131e = i12;
        this.f27128H = c6093y;
        this.f27129L = i11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f27131e) {
            case 0:
                C6085u c6085u = new C6085u(this.f27128H, this.f27129L, continuation, 0);
                c6085u.f27133s = ((Boolean) obj).booleanValue();
                return c6085u;
            default:
                C6085u c6085u2 = new C6085u(this.f27128H, this.f27129L, continuation, 1);
                c6085u2.f27133s = ((Boolean) obj).booleanValue();
                return c6085u2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i11 = this.f27131e;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        Continuation continuation = (Continuation) obj2;
        switch (i11) {
            case 0:
                break;
        }
        return ((C6085u) create(bool, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Throwable th2;
        boolean z9;
        AbstractC6047c1 c6084t0;
        ?? r1;
        ?? r5;
        boolean z11;
        int iIntValue2;
        Object obj2;
        int iHashCode;
        switch (this.f27131e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                ?? r11 = this.f27132f;
                C6093y c6093y = this.f27128H;
                try {
                    if (r11 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        boolean z12 = this.f27133s;
                        this.f27133s = z12;
                        this.f27132f = 1;
                        obj = C6093y.m13870g(c6093y, z12, this);
                        r11 = z12;
                        if (obj == enumC9174a) {
                            return enumC9174a;
                        }
                    } else {
                        if (r11 != 1) {
                            if (r11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z9 = this.f27133s;
                            th2 = (Throwable) this.f27130M;
                            AbstractC11267qe.m20542b(obj);
                            iIntValue = ((Number) obj).intValue();
                            r5 = z9;
                            c6084t0 = new C6084t0(th2, iIntValue);
                            r1 = r5;
                            return new Pair(c6084t0, Boolean.valueOf((boolean) r1));
                        }
                        boolean z13 = this.f27133s;
                        AbstractC11267qe.m20542b(obj);
                        r11 = z13;
                    }
                    c6084t0 = (AbstractC6047c1) obj;
                    r1 = r11;
                    break;
                } catch (Throwable th3) {
                    if (r11 != 0) {
                        InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                        this.f27130M = th3;
                        this.f27133s = r11;
                        this.f27132f = 2;
                        Object objMo13854d = interfaceC6062i0M13871h.mo13854d(this);
                        if (objMo13854d == enumC9174a) {
                            return enumC9174a;
                        }
                        obj = objMo13854d;
                        th2 = th3;
                        z9 = r11 == true ? 1 : 0;
                    } else {
                        iIntValue = this.f27129L;
                        th2 = th3;
                        r5 = r11;
                    }
                    c6084t0 = new C6084t0(th2, iIntValue);
                    r1 = r5;
                    return new Pair(c6084t0, Boolean.valueOf((boolean) r1));
                }
                return new Pair(c6084t0, Boolean.valueOf((boolean) r1));
            default:
                Object c6048d = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f27132f;
                C6093y c6093y2 = this.f27128H;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    z11 = this.f27133s;
                    this.f27133s = z11;
                    this.f27132f = 1;
                    obj = c6093y2.m13872i(this);
                    if (obj != c6048d) {
                    }
                    return c6048d;
                }
                if (i11 == 1) {
                    z11 = this.f27133s;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f27130M;
                    AbstractC11267qe.m20542b(obj);
                }
                iIntValue2 = ((Number) obj).intValue();
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                c6048d = new C6048d(iHashCode, iIntValue2, obj2);
                return c6048d;
                if (z11) {
                    InterfaceC6062i0 interfaceC6062i0M13871h2 = c6093y2.m13871h();
                    this.f27130M = obj;
                    this.f27132f = 2;
                    Object objMo13854d2 = interfaceC6062i0M13871h2.mo13854d(this);
                    if (objMo13854d2 != c6048d) {
                        Object obj3 = obj;
                        obj = objMo13854d2;
                        obj2 = obj3;
                        iIntValue2 = ((Number) obj).intValue();
                        if (obj2 != null) {
                            iHashCode = obj2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        c6048d = new C6048d(iHashCode, iIntValue2, obj2);
                    }
                } else {
                    Object obj4 = obj;
                    iIntValue2 = this.f27129L;
                    obj2 = obj4;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    c6048d = new C6048d(iHashCode, iIntValue2, obj2);
                }
                return c6048d;
        }
    }
}
