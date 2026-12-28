package p405qu;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import lu.C6864m;
import ru.EnumC9174a;

/* JADX INFO: renamed from: qu.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8704h implements Continuation, CoroutineStackFrame {

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater f36531b = AtomicReferenceFieldUpdater.newUpdater(C8704h.class, Object.class, "result");

    /* JADX INFO: renamed from: a */
    public final Continuation f36532a;
    private volatile Object result;

    public C8704h(Continuation continuation, EnumC9174a enumC9174a) {
        this.f36532a = continuation;
        this.result = enumC9174a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m17859b() throws Throwable {
        Object obj = this.result;
        EnumC9174a enumC9174a = EnumC9174a.UNDECIDED;
        if (obj == enumC9174a) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36531b;
            EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
            if (atomicReferenceFieldUpdater.compareAndSet(this, enumC9174a, enumC9174a2)) {
                return enumC9174a2;
            }
            obj = this.result;
        }
        if (obj == EnumC9174a.RESUMED) {
            return EnumC9174a.COROUTINE_SUSPENDED;
        }
        if (obj instanceof C6864m) {
            throw ((C6864m) obj).f29831a;
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f36532a;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f36532a.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC9174a enumC9174a = EnumC9174a.UNDECIDED;
            if (obj2 != enumC9174a) {
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                if (obj2 != enumC9174a2) {
                    throw new IllegalStateException("Already resumed");
                }
                if (f36531b.compareAndSet(this, enumC9174a2, EnumC9174a.RESUMED)) {
                    this.f36532a.resumeWith(obj);
                    return;
                }
            } else if (f36531b.compareAndSet(this, enumC9174a, obj)) {
                return;
            }
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f36532a;
    }

    public C8704h(Continuation continuation) {
        EnumC9174a enumC9174a = EnumC9174a.UNDECIDED;
        this.f36532a = continuation;
        this.result = enumC9174a;
    }
}
