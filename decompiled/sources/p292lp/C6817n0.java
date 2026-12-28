package p292lp;

import androidx.room.C0656l;
import im.C5685a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p559xq.C12067g;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: lp.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6817n0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f29676e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6819o0 f29677f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6817n0(C6819o0 c6819o0, Continuation continuation) {
        super(2, continuation);
        this.f29677f = c6819o0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C6817n0(this.f29677f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6817n0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f29676e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        C5685a c5685a = new C5685a(24);
        C6810k c6810k = new C6810k(2, this.f29677f, C6819o0.class, "fetchOnce", "fetchOnce(Ljava/lang/String;)Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult;", 4, 1);
        this.f29676e = 1;
        Object objM14987a = AbstractC6808j.m14987a(C12067g.f45924d, C12067g.f45925e, new C0656l(1, C12067g.f45921a, C12067g.class, "updatePolicyServerTarget", "updatePolicyServerTarget(Ljava/lang/String;)V", 0, 12), "policy", c5685a, true, c6810k, this);
        return objM14987a == enumC9174a ? enumC9174a : objM14987a;
    }
}
