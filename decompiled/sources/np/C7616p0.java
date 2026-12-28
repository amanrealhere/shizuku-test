package np;

import com.sec.spac.core.data.local.C3298b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: np.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7616p0 extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f31918e;

    /* JADX INFO: renamed from: f */
    public int f31919f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7608l1 f31920s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7616p0(C7608l1 c7608l1, Continuation continuation, int i11) {
        super(1, continuation);
        this.f31918e = i11;
        this.f31920s = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        switch (this.f31918e) {
            case 0:
                return new C7616p0(this.f31920s, continuation, 0);
            default:
                return new C7616p0(this.f31920s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f31918e) {
            case 0:
                break;
        }
        return ((C7616p0) create(continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f31918e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f31919f;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C3298b c3298b = this.f31920s.f31863c;
                this.f31919f = 1;
                Object objM10053B = c3298b.m10053B(this);
                return objM10053B == enumC9174a ? enumC9174a : objM10053B;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f31919f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f31919f = 1;
                    obj = this.f31920s.m16134s(this);
                    if (obj == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Boolean.valueOf(obj != null);
        }
    }
}
