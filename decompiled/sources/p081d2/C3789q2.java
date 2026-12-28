package p081d2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d2.q2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3789q2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f20158e;

    /* JADX INFO: renamed from: f */
    public int f20159f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3797s2 f20160s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3789q2(C3797s2 c3797s2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f20158e = i11;
        this.f20160s = c3797s2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f20158e) {
            case 0:
                return new C3789q2(this.f20160s, continuation, 0);
            default:
                return new C3789q2(this.f20160s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f20158e) {
            case 0:
                break;
        }
        return ((C3789q2) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f20158e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f20159f;
                Unit unit = Unit.f28134a;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C3790r c3790r = this.f20160s.f20260a;
                    this.f20159f = 1;
                    Object objM11058c = c3790r.f20207h2.m11058c(this);
                    if (objM11058c != enumC9174a) {
                        objM11058c = unit;
                    }
                    if (objM11058c == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return unit;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f20159f;
                Unit unit2 = Unit.f28134a;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C3790r c3790r2 = this.f20160s.f20260a;
                    this.f20159f = 1;
                    Object objM12737a = c3790r2.f20209i2.m12737a(this);
                    if (objM12737a != enumC9174a2) {
                        objM12737a = unit2;
                    }
                    if (objM12737a == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return unit2;
        }
    }
}
