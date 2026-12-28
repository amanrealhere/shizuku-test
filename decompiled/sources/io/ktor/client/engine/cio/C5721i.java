package io.ktor.client.engine.cio;

import androidx.datastore.preferences.protobuf.C0374l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p154fs.C4858i0;
import p154fs.C4862k0;
import p154fs.C4864l0;
import p267ks.C6432e;
import p508vs.C10795j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5721i extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f25934H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f25935L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25936e = 1;

    /* JADX INFO: renamed from: f */
    public int f25937f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f25938s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5721i(long j11, CoroutineContext coroutineContext, C6432e c6432e, Continuation continuation) {
        super(2, continuation);
        this.f25938s = j11;
        this.f25934H = coroutineContext;
        this.f25935L = c6432e;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f25936e) {
            case 0:
                return new C5721i((C5726n) this.f25934H, (C10795j) this.f25935L, this.f25938s, continuation);
            default:
                return new C5721i(this.f25938s, (CoroutineContext) this.f25934H, (C6432e) this.f25935L, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f25936e) {
            case 0:
                break;
        }
        return ((C5721i) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i11 = this.f25936e;
        Object obj2 = this.f25935L;
        Object obj3 = this.f25934H;
        long j11 = this.f25938s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f25937f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C5720h c5720h = new C5720h(0, j11);
                this.f25937f = 1;
                Object objM218l = ((C5726n) obj3).f25969e.m218l((C10795j) obj2, c5720h, this);
                return objM218l == enumC9174a ? enumC9174a : objM218l;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f25937f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f25937f = 1;
                    if (AbstractC0878d0.m2373o(j11, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                Job jobM2379u = AbstractC0878d0.m2379u((CoroutineContext) obj3);
                C6432e c6432e = (C6432e) obj2;
                String str = c6432e.f28192a.f33881h;
                C4862k0 c4862k0 = C4864l0.f23253d;
                C4858i0 c4858i0 = (C4858i0) c6432e.m14319a();
                jobM2379u.mo2419e(AbstractC0878d0.m2359a("Request is timed out", new C0374l(str, c4858i0 != null ? c4858i0.f23239a : null)));
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5721i(C5726n c5726n, C10795j c10795j, long j11, Continuation continuation) {
        super(2, continuation);
        this.f25934H = c5726n;
        this.f25935L = c10795j;
        this.f25938s = j11;
    }
}
