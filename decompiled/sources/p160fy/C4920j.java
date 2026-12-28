package p160fy;

import androidx.room.C0643g1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: fy.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4920j extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4922l f23378H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC4390k f23379L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f23380e = 0;

    /* JADX INFO: renamed from: f */
    public int f23381f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f23382s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4920j(C4922l c4922l, InterfaceC4390k interfaceC4390k, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f23378H = c4922l;
        this.f23379L = interfaceC4390k;
        this.f23382s = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f23380e) {
            case 0:
                return new C4920j(this.f23378H, this.f23379L, this.f23382s, continuation);
            default:
                C4920j c4920j = new C4920j(this.f23378H, this.f23379L, continuation);
                c4920j.f23382s = obj;
                return c4920j;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f23380e) {
            case 0:
                break;
        }
        return ((C4920j) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.functions.Function3, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f23380e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f23381f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    ?? r11 = this.f23378H.f23389e;
                    Object obj2 = this.f23382s;
                    this.f23381f = 1;
                    if (r11.invoke(this.f23379L, obj2, this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f23381f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f23382s;
                    C6415t c6415t = new C6415t();
                    C4922l c4922l = this.f23378H;
                    InterfaceC4387j interfaceC4387j = c4922l.f23377d;
                    C0643g1 c0643g1 = new C0643g1(c6415t, coroutineScope, c4922l, this.f23379L);
                    this.f23381f = 1;
                    if (interfaceC4387j.mo2086c(c0643g1, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4920j(C4922l c4922l, InterfaceC4390k interfaceC4390k, Continuation continuation) {
        super(2, continuation);
        this.f23378H = c4922l;
        this.f23379L = interfaceC4390k;
    }
}
