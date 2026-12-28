package p180h0;

import g10.C5020e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p040c0.AbstractC1273e;
import p040c0.C1286k0;
import p040c0.C1291n;
import p042c2.C1433h0;
import p108e0.InterfaceC4130m0;
import p450t0.C9691x0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: h0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C5221u extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f24384e;

    /* JADX INFO: renamed from: f */
    public int f24385f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5222v f24386s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5221u(C5222v c5222v, int i11, Continuation continuation) {
        super(2, continuation);
        this.f24384e = 0;
        this.f24386s = c5222v;
        this.f24385f = i11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f24384e) {
            case 0:
                return new C5221u(this.f24386s, this.f24385f, continuation);
            case 1:
                return new C5221u(this.f24386s, continuation, 1);
            default:
                return new C5221u(this.f24386s, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24384e) {
            case 0:
                C5221u c5221u = (C5221u) create((InterfaceC4130m0) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                c5221u.invokeSuspend(unit);
                return unit;
            case 1:
                return ((C5221u) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C5221u) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f24384e;
        Unit unit = Unit.f28134a;
        C5222v c5222v = this.f24386s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                int i12 = this.f24385f;
                C5020e c5020e = c5222v.f24399d;
                if (((C9691x0) c5020e.f23660d).m18965d() != i12 || ((C9691x0) c5020e.f23658b).m18965d() != 0) {
                    c5222v.f24394Y.m768c();
                }
                c5020e.m12460q(i12, 0);
                c5020e.f23661e = null;
                C1433h0 c1433h0 = c5222v.f24390M;
                if (c1433h0 != null) {
                    c1433h0.m3176k();
                }
                return unit;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f24385f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C1291n c1291n = c5222v.f24408n2;
                Float f11 = new Float(0.0f);
                C1286k0 c1286k0M3010h = AbstractC1273e.m3010h(1, new Float(0.5f));
                this.f24385f = 1;
                return AbstractC1273e.m3005c(c1291n, f11, c1286k0M3010h, this) == enumC9174a2 ? enumC9174a2 : unit;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f24385f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C1291n c1291n2 = c5222v.f24408n2;
                Float f12 = new Float(0.0f);
                C1286k0 c1286k0M3010h2 = AbstractC1273e.m3010h(1, new Float(0.5f));
                this.f24385f = 1;
                return AbstractC1273e.m3005c(c1291n2, f12, c1286k0M3010h2, this) == enumC9174a3 ? enumC9174a3 : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5221u(C5222v c5222v, Continuation continuation, int i11) {
        super(2, continuation);
        this.f24384e = i11;
        this.f24386s = c5222v;
    }
}
