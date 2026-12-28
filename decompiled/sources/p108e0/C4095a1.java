package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6414s;
import p021ay.AbstractC0878d0;
import p494v2.C10653n;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4095a1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f20997H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f20998L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C4104d1 f20999M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C6414s f21000Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ long f21001X;

    /* JADX INFO: renamed from: e */
    public C4104d1 f21002e;

    /* JADX INFO: renamed from: f */
    public C6414s f21003f;

    /* JADX INFO: renamed from: s */
    public long f21004s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4095a1(C4104d1 c4104d1, C6414s c6414s, long j11, Continuation continuation) {
        super(2, continuation);
        this.f20999M = c4104d1;
        this.f21000Q = c6414s;
        this.f21001X = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C4095a1 c4095a1 = new C4095a1(this.f20999M, this.f21000Q, this.f21001X, continuation);
        c4095a1.f20998L = obj;
        return c4095a1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4095a1) create((C4098b1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C4104d1 c4104d1;
        C6414s c6414s;
        C4104d1 c4104d2;
        long j11;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f20997H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4098b1 c4098b1 = (C4098b1) this.f20998L;
            c4104d1 = this.f20999M;
            C4161z0 c4161z0 = new C4161z0(c4104d1, c4098b1);
            C4129m c4129m = c4104d1.f21027c;
            c6414s = this.f21000Q;
            long j12 = c6414s.f28154a;
            EnumC4118i0 enumC4118i0 = c4104d1.f21028d;
            EnumC4118i0 enumC4118i1 = EnumC4118i0.Horizontal;
            long j13 = this.f21001X;
            float fM11547c = c4104d1.m11547c(enumC4118i0 == enumC4118i1 ? C10653n.m19985b(j13) : C10653n.m19986c(j13));
            this.f20998L = c4104d1;
            this.f21002e = c4104d1;
            this.f21003f = c6414s;
            this.f21004s = j12;
            this.f20997H = 1;
            c4129m.getClass();
            obj = AbstractC0878d0.m2355M(c4129m.f21133b, new C4126l(fM11547c, c4129m, c4161z0, null), this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
            c4104d2 = c4104d1;
            j11 = j12;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = this.f21004s;
            c6414s = this.f21003f;
            c4104d1 = this.f21002e;
            c4104d2 = (C4104d1) this.f20998L;
            AbstractC11267qe.m20542b(obj);
        }
        float fM11547c2 = c4104d2.m11547c(((Number) obj).floatValue());
        c6414s.f28154a = c4104d1.f21028d == EnumC4118i0.Horizontal ? C10653n.m19984a(fM11547c2, 0.0f, 2, j11) : C10653n.m19984a(0.0f, fM11547c2, 1, j11);
        return Unit.f28134a;
    }
}
