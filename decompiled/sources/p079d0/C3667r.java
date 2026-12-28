package p079d0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p021ay.AbstractC0878d0;
import p108e0.C4127l0;
import p134f0.C4462i;
import p274l1.C6518c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3667r extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3669s f19715H;

    /* JADX INFO: renamed from: e */
    public int f19716e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ C4127l0 f19717f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ long f19718s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3667r(C3669s c3669s, Continuation continuation) {
        super(3, continuation);
        this.f19715H = c3669s;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j11 = ((C6518c) obj2).f28596a;
        C3667r c3667r = new C3667r(this.f19715H, (Continuation) obj3);
        c3667r.f19717f = (C4127l0) obj;
        c3667r.f19718s = j11;
        return c3667r.invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objM2372n;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f19716e;
        Unit unit = Unit.f28134a;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        C4127l0 c4127l0 = this.f19717f;
        long j11 = this.f19718s;
        C3669s c3669s = this.f19715H;
        if (c3669s.f19723k2) {
            this.f19716e = 1;
            C4462i c4462i = c3669s.f19720h2;
            if (c4462i == null || (objM2372n = AbstractC0878d0.m2372n(new C3628b(c4127l0, j11, c4462i, c3669s, null), this)) != enumC9174a) {
                objM2372n = unit;
            }
            if (objM2372n == enumC9174a) {
                return enumC9174a;
            }
        }
        return unit;
    }
}
