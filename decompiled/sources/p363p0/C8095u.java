package p363p0;

import g10.C5020e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p040c0.C1271d;
import p040c0.InterfaceC1289m;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: p0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C8095u extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC1289m f34217H;

    /* JADX INFO: renamed from: e */
    public int f34218e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5020e f34219f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f34220s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8095u(C5020e c5020e, float f11, InterfaceC1289m interfaceC1289m, Continuation continuation) {
        super(2, continuation);
        this.f34219f = c5020e;
        this.f34220s = f11;
        this.f34217H = interfaceC1289m;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C8095u(this.f34219f, this.f34220s, this.f34217H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8095u) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f34218e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C1271d c1271d = (C1271d) this.f34219f.f23658b;
            Float f11 = new Float(this.f34220s);
            this.f34218e = 1;
            if (C1271d.m3000c(c1271d, f11, this.f34217H, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
