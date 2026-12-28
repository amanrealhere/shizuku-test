package p363p0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p040c0.AbstractC1273e;
import p040c0.AbstractC1315z;
import p040c0.C1271d;
import p040c0.C1302s0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: p0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8082h extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f34171e;

    /* JADX INFO: renamed from: f */
    public int f34172f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8084j f34173s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8082h(C8084j c8084j, Continuation continuation, int i11) {
        super(2, continuation);
        this.f34171e = i11;
        this.f34173s = c8084j;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f34171e) {
            case 0:
                return new C8082h(this.f34173s, continuation, 0);
            case 1:
                return new C8082h(this.f34173s, continuation, 1);
            case 2:
                return new C8082h(this.f34173s, continuation, 2);
            default:
                return new C8082h(this.f34173s, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f34171e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((C8082h) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f34171e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f34172f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C1271d c1271d = this.f34173s.f34182f;
                    Float f11 = new Float(1.0f);
                    C1302s0 c1302s0M3011i = AbstractC1273e.m3011i(75, AbstractC1315z.f5426c, 2);
                    this.f34172f = 1;
                    if (C1271d.m3000c(c1271d, f11, c1302s0M3011i, this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f34172f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C1271d c1271d2 = this.f34173s.f34183g;
                    Float f12 = new Float(1.0f);
                    C1302s0 c1302s0M3011i2 = AbstractC1273e.m3011i(225, AbstractC1315z.f5424a, 2);
                    this.f34172f = 1;
                    if (C1271d.m3000c(c1271d2, f12, c1302s0M3011i2, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f34172f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C1271d c1271d3 = this.f34173s.f34184h;
                    Float f13 = new Float(1.0f);
                    C1302s0 c1302s0M3011i3 = AbstractC1273e.m3011i(225, AbstractC1315z.f5426c, 2);
                    this.f34172f = 1;
                    if (C1271d.m3000c(c1271d3, f13, c1302s0M3011i3, this) == enumC9174a3) {
                        return enumC9174a3;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f34172f;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C1271d c1271d4 = this.f34173s.f34182f;
                    Float f14 = new Float(0.0f);
                    C1302s0 c1302s0M3011i4 = AbstractC1273e.m3011i(150, AbstractC1315z.f5426c, 2);
                    this.f34172f = 1;
                    if (C1271d.m3000c(c1271d4, f14, c1302s0M3011i4, this) == enumC9174a4) {
                        return enumC9174a4;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
        }
    }
}
