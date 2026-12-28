package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p302m4.C7149a;
import p302m4.C7154f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9840i extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long f40364H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f40365e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f40366f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7154f f40367s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9840i(C7154f c7154f, long j11, Continuation continuation, int i11) {
        super(2, continuation);
        this.f40365e = i11;
        this.f40367s = c7154f;
        this.f40364H = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40365e) {
            case 0:
                C9840i c9840i = new C9840i(this.f40367s, this.f40364H, continuation, 0);
                c9840i.f40366f = obj;
                return c9840i;
            case 1:
                C9840i c9840i2 = new C9840i(this.f40367s, this.f40364H, continuation, 1);
                c9840i2.f40366f = obj;
                return c9840i2;
            case 2:
                C9840i c9840i3 = new C9840i(this.f40367s, this.f40364H, continuation, 2);
                c9840i3.f40366f = obj;
                return c9840i3;
            case 3:
                C9840i c9840i4 = new C9840i(this.f40367s, this.f40364H, continuation, 3);
                c9840i4.f40366f = obj;
                return c9840i4;
            default:
                C9840i c9840i5 = new C9840i(this.f40367s, this.f40364H, continuation, 4);
                c9840i5.f40366f = obj;
                return c9840i5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C7149a c7149a = (C7149a) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40365e) {
            case 0:
                C9840i c9840i = (C9840i) create(c7149a, continuation);
                Unit unit = Unit.f28134a;
                c9840i.invokeSuspend(unit);
                return unit;
            case 1:
                C9840i c9840i2 = (C9840i) create(c7149a, continuation);
                Unit unit2 = Unit.f28134a;
                c9840i2.invokeSuspend(unit2);
                return unit2;
            case 2:
                C9840i c9840i3 = (C9840i) create(c7149a, continuation);
                Unit unit3 = Unit.f28134a;
                c9840i3.invokeSuspend(unit3);
                return unit3;
            case 3:
                C9840i c9840i4 = (C9840i) create(c7149a, continuation);
                Unit unit4 = Unit.f28134a;
                c9840i4.invokeSuspend(unit4);
                return unit4;
            default:
                C9840i c9840i5 = (C9840i) create(c7149a, continuation);
                Unit unit5 = Unit.f28134a;
                c9840i5.invokeSuspend(unit5);
                return unit5;
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f40365e;
        Unit unit = Unit.f28134a;
        long j11 = this.f40364H;
        C7154f c7154f = this.f40367s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a = (C7149a) this.f40366f;
                if (c7149a.m15494c(c7154f) == null) {
                    c7149a.m15496e(c7154f, new Long(j11));
                }
                break;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a2 = (C7149a) this.f40366f;
                if (c7149a2.m15494c(c7154f) == null) {
                    c7149a2.m15496e(c7154f, new Long(j11));
                }
                break;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a3 = (C7149a) this.f40366f;
                if (c7149a3.m15494c(c7154f) == null) {
                    c7149a3.m15496e(c7154f, new Long(j11));
                }
                break;
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a4 = (C7149a) this.f40366f;
                if (c7149a4.m15494c(c7154f) == null) {
                    c7149a4.m15496e(c7154f, new Long(j11));
                }
                break;
            default:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a5 = (C7149a) this.f40366f;
                if (c7149a5.m15494c(c7154f) == null) {
                    c7149a5.m15496e(c7154f, new Long(j11));
                }
                break;
        }
        return unit;
    }
}
