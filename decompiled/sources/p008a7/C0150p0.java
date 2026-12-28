package p008a7;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p522w9.AbstractC11267qe;
import p606z6.C13066y;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: a7.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0150p0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f414e;

    /* JADX INFO: renamed from: f */
    public int f415f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0156s0 f416s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0150p0(C0156s0 c0156s0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f414e = i11;
        this.f416s = c0156s0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f414e) {
            case 0:
                return new C0150p0(this.f416s, continuation, 0);
            default:
                return new C0150p0(this.f416s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f414e) {
            case 0:
                break;
        }
        return ((C0150p0) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object c0140k0;
        switch (this.f414e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f415f;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                this.f415f = 1;
                Object objM384a = C0156s0.m384a(this.f416s, this);
                return objM384a == enumC9174a ? enumC9174a : objM384a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f415f;
                C0156s0 c0156s0 = this.f416s;
                try {
                    if (i12 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C0873b1 c0873b1 = c0156s0.f453n;
                        C0150p0 c0150p0 = new C0150p0(c0156s0, null, 0);
                        this.f415f = 1;
                        obj = AbstractC0878d0.m2355M(c0873b1, c0150p0, this);
                        if (obj == enumC9174a2) {
                            return enumC9174a2;
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    c0140k0 = (AbstractC0146n0) obj;
                    break;
                } catch (C0128e0 e2) {
                    c0140k0 = new C0144m0(e2.f344a);
                } catch (CancellationException unused) {
                    c0140k0 = new C0140k0();
                } catch (Throwable th2) {
                    C13066y.m22547e().m22552d(AbstractC0160u0.f460a, "Unexpected error in WorkerWrapper", th2);
                    c0140k0 = new C0140k0();
                }
                Object objRunInTransaction = c0156s0.f448i.runInTransaction(new CallableC0148o0(0, c0140k0, c0156s0));
                AbstractC6405j.m14277e(objRunInTransaction, "runInTransaction(...)");
                return objRunInTransaction;
        }
    }
}
