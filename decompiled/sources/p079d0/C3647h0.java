package p079d0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d0.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3647h0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19653e;

    /* JADX INFO: renamed from: f */
    public int f19654f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3650i0 f19655s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3647h0(C3650i0 c3650i0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f19653e = i11;
        this.f19655s = c3650i0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19653e) {
            case 0:
                return new C3647h0(this.f19655s, continuation, 0);
            default:
                return new C3647h0(this.f19655s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19653e) {
            case 0:
                break;
        }
        return ((C3647h0) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19653e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f19654f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f19654f = 1;
                    if (C3650i0.m10884v0(this.f19655s, this) == enumC9174a) {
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
                int i12 = this.f19654f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f19654f = 1;
                    if (C3650i0.m10885w0(this.f19655s, this) == enumC9174a2) {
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
}
