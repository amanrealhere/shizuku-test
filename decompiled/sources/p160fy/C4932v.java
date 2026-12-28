package p160fy;

import aq.C0731e;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.C0934w;
import p131ey.InterfaceC4390k;
import p405qu.C8703g;
import p566xx.AbstractC12166p;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fy.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C4932v extends AbstractC9529c implements InterfaceC4390k {

    /* JADX INFO: renamed from: H */
    public CoroutineContext f23415H;

    /* JADX INFO: renamed from: L */
    public Continuation f23416L;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4390k f23417e;

    /* JADX INFO: renamed from: f */
    public final CoroutineContext f23418f;

    /* JADX INFO: renamed from: s */
    public final int f23419s;

    public C4932v(InterfaceC4390k interfaceC4390k, CoroutineContext coroutineContext) {
        super(C4930t.f23413a, C8703g.f36530a);
        this.f23417e = interfaceC4390k;
        this.f23418f = coroutineContext;
        this.f23419s = ((Number) coroutineContext.mo2089P(0, new C0934w(3))).intValue();
    }

    @Override // su.AbstractC9527a, kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f23416L;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // su.AbstractC9529c, kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.f23415H;
        return coroutineContext == null ? C8703g.f36530a : coroutineContext;
    }

    @Override // su.AbstractC9527a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        try {
            Object objM12371i = m12371i(continuation, obj);
            return objM12371i == EnumC9174a.COROUTINE_SUSPENDED ? objM12371i : Unit.f28134a;
        } catch (Throwable th2) {
            this.f23415H = new C4928r(th2, continuation.getContext());
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final Object m12371i(Continuation continuation, Object obj) {
        CoroutineContext context = continuation.getContext();
        AbstractC0878d0.m2374p(context);
        CoroutineContext coroutineContext = this.f23415H;
        if (coroutineContext != context) {
            if (coroutineContext instanceof C4928r) {
                throw new IllegalStateException(AbstractC12166p.m21682c("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C4928r) coroutineContext).f23412b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.mo2089P(0, new C0731e(1, this))).intValue() != this.f23419s) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f23418f + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f23415H = context;
        }
        this.f23416L = continuation;
        Function3 function3 = AbstractC4934x.f23421a;
        InterfaceC4390k interfaceC4390k = this.f23417e;
        AbstractC6405j.m14276d(interfaceC4390k, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objInvoke = function3.invoke(interfaceC4390k, obj, this);
        if (!AbstractC6405j.m14274b(objInvoke, EnumC9174a.COROUTINE_SUSPENDED)) {
            this.f23416L = null;
        }
        return objInvoke;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Throwable thM14262a = Result.m14262a(obj);
        if (thM14262a != null) {
            this.f23415H = new C4928r(thM14262a, getContext());
        }
        Continuation continuation = this.f23416L;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return EnumC9174a.COROUTINE_SUSPENDED;
    }
}
