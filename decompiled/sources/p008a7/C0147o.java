package p008a7;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020av.InterfaceC0796l;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import p606z6.C13066y;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: a7.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0147o extends AbstractC9534h implements InterfaceC0796l {

    /* JADX INFO: renamed from: e */
    public int f406e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Throwable f407f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ long f408s;

    @Override // p020av.InterfaceC0796l
    /* JADX INFO: renamed from: f */
    public final Object mo373f(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        C0147o c0147o = new C0147o(4, (Continuation) obj4);
        c0147o.f407f = (Throwable) obj2;
        c0147o.f408s = jLongValue;
        return c0147o.invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f406e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            Throwable th2 = this.f407f;
            long j11 = this.f408s;
            C13066y.m22547e().m22552d(AbstractC0151q.f417a, "Cannot check for unfinished work", th2);
            long jMin = Math.min(j11 * ((long) 30000), AbstractC0151q.f418b);
            this.f406e = 1;
            if (AbstractC0878d0.m2373o(jMin, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Boolean.TRUE;
    }
}
