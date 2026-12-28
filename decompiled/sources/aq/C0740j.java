package aq;

import bo.C1148c;
import bo.C1164k;
import bo.C1166l;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.C0918q1;
import p099dq.AbstractC4012c;
import p153fq.AbstractC4837f;
import p522w9.AbstractC11075gb;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: aq.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C0740j extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0745o f3559H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Function2 f3560L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ List f3561M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3562e = 0;

    /* JADX INFO: renamed from: f */
    public int f3563f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f3564s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0740j(String str, C0745o c0745o, List list, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f3564s = str;
        this.f3559H = c0745o;
        this.f3561M = list;
        this.f3560L = function2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f3562e) {
            case 0:
                return new C0740j(this.f3564s, this.f3559H, this.f3561M, this.f3560L, continuation);
            default:
                return new C0740j(this.f3564s, this.f3559H, this.f3560L, this.f3561M, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f3562e) {
            case 0:
                break;
        }
        return ((C0740j) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f3562e;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f3563f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                ThreadLocal threadLocal = AbstractC4837f.f23190a;
                String str = this.f3564s;
                if (str != null) {
                    AbstractC4837f.f23190a.set(str);
                }
                C0745o c0745o = this.f3559H;
                List list = this.f3561M;
                this.f3563f = 1;
                try {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            C1148c c1148c = (C1148c) it.next();
                            C1164k c1164kM2834w = C1166l.m2834w();
                            c1164kM2834w.m10468c();
                            C1166l.m2832u((C1166l) c1164kM2834w.f19181b, c1148c);
                            if (!c0745o.m2280m((C1166l) c1164kM2834w.m10466a())) {
                                AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Failed to send request chunk", null);
                            }
                        } else {
                            c0745o.f3604j.m2418d0(unit);
                        }
                    }
                    break;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e11) {
                    AbstractC4012c.m11452d("GrpcStreamOrchestrator", "Exception sending chunks: " + e11.getMessage(), null);
                    c0745o.m2278k(this.f3560L, "Exception sending chunks - " + e11.getMessage(), 800100);
                }
                return unit == enumC9174a ? enumC9174a : unit;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f3563f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C0741k c0741k = new C0741k(this.f3564s, this.f3559H, this.f3560L, this.f3561M, (Continuation) null, 0);
                this.f3563f = 1;
                C0918q1 c0918q1 = new C0918q1(getContext(), this, 0);
                return AbstractC11075gb.m20388a(c0918q1, c0918q1, c0741k) == enumC9174a2 ? enumC9174a2 : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0740j(String str, C0745o c0745o, Function2 function2, List list, Continuation continuation) {
        super(2, continuation);
        this.f3564s = str;
        this.f3559H = c0745o;
        this.f3560L = function2;
        this.f3561M = list;
    }
}
