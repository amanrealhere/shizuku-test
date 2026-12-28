package np;

import com.sec.spac.core.domain.model.tuf.TufBootstrapResult;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: np.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7575a1 extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public int f31680e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f31681f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7608l1 f31682s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7575a1(boolean z9, C7608l1 c7608l1, Continuation continuation) {
        super(1, continuation);
        this.f31681f = z9;
        this.f31682s = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new C7575a1(this.f31681f, this.f31682s, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C7575a1) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r5 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f31680e;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
                return (TufBootstrapResult) obj;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return (TufBootstrapResult) obj;
        }
        AbstractC11267qe.m20542b(obj);
        boolean z9 = this.f31681f;
        C7608l1 c7608l1 = this.f31682s;
        if (z9) {
            this.f31680e = 1;
            obj = c7608l1.m16133r(this);
        } else {
            this.f31680e = 2;
            obj = c7608l1.m16132q(this);
        }
        return enumC9174a;
    }
}
