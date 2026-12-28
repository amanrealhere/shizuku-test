package p463ty;

import g10.C5031p;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import lu.C6853b;
import p403qr.C8627g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9533g;
import sy.AbstractC9575m;

/* JADX INFO: renamed from: ty.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C9919r extends AbstractC9533g implements Function3 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8627g f40600H;

    /* JADX INFO: renamed from: f */
    public int f40601f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ C6853b f40602s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9919r(C8627g c8627g, Continuation continuation) {
        super(3, continuation);
        this.f40600H = c8627g;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C9919r c9919r = new C9919r(this.f40600H, (Continuation) obj3);
        c9919r.f40602s = (C6853b) obj;
        return c9919r.invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C8627g c8627g = this.f40600H;
        C5031p c5031p = (C5031p) c8627g.f36361e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f40601f;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6853b c6853b = this.f40602s;
            byte bM12486G = c5031p.m12486G();
            if (bM12486G == 1) {
                return c8627g.m17746e(true);
            }
            if (bM12486G == 0) {
                return c8627g.m17746e(false);
            }
            if (bM12486G != 6) {
                if (bM12486G == 8) {
                    return c8627g.m17745d();
                }
                C5031p.m12479z(c5031p, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f40601f = 1;
            obj = C8627g.m17742a(c8627g, c6853b, this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return (AbstractC9575m) obj;
    }
}
